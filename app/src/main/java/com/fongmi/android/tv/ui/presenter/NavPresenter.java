package com.fongmi.android.tv.ui.presenter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.leanback.widget.Presenter;
import com.fongmi.android.tv.bean.Func;
import com.fongmi.android.tv.databinding.ItemNavBinding;

public class NavPresenter extends Presenter {

    private final OnClickListener mListener;

    public NavPresenter(OnClickListener listener) {
        mListener = listener;
    }

    public interface OnClickListener {
        void onNavClick(Func item);
    }

    @Override
    public Presenter.ViewHolder onCreateViewHolder(ViewGroup parent) {
        return new ViewHolder(ItemNavBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }

    @Override
    public void onBindViewHolder(Presenter.ViewHolder viewHolder, Object object) {
        ViewHolder holder = (ViewHolder) viewHolder;
        Func item = (Func) object;
        holder.binding.title.setText(item.getName());
        holder.view.setOnClickListener(v -> mListener.onNavClick(item));
    }

    @Override
    public void onUnbindViewHolder(Presenter.ViewHolder viewHolder) {
    }

    public static class ViewHolder extends Presenter.ViewHolder {

        private final ItemNavBinding binding;

        public ViewHolder(@NonNull ItemNavBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}