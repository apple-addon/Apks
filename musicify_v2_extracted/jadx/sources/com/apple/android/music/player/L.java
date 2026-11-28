package com.apple.android.music.player;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import p338q8.AbstractC6079q9;
import p338q8.AbstractC6112s9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L extends RecyclerView.f<a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LayoutInflater f45976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f45977e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f45978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f45979g;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final ViewDataBinding f45980u;

        public a(ViewDataBinding viewDataBinding) {
            super(viewDataBinding.f30564d);
            this.f45980u = viewDataBinding;
        }
    }

    public L(Context context) {
        this.f45976d = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        if (this.f45977e == null || TextUtils.isEmpty(this.f45978f)) {
            return TextUtils.isEmpty(this.f45978f) ? 1 : 0;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        if (this.f45977e == null) {
            return -1;
        }
        return (i10 != 0 || TextUtils.isEmpty(this.f45978f)) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        int iF = f(i10);
        ViewDataBinding viewDataBinding = ((a) d10).f45980u;
        if (iF == 0) {
            ((AbstractC6079q9) viewDataBinding).o0(this.f45977e);
        } else {
            ((AbstractC6112s9) viewDataBinding).o0(this.f45978f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f45976d;
        if (i10 == 0) {
            return new a((AbstractC6079q9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_line_static, viewGroup, false, androidx.databinding.g.f30585b));
        }
        AbstractC6112s9 abstractC6112s9 = (AbstractC6112s9) androidx.databinding.g.d(layoutInflater, R.layout.lyrics_line_static_writers_credits, viewGroup, false, androidx.databinding.g.f30585b);
        abstractC6112s9.f73455X.setTextColor(viewGroup.getContext().getColor(R.color.player_vibrant_primary));
        return new a(abstractC6112s9);
    }
}
