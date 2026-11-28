package com.apple.android.music.player;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import p829q8.AbstractC22603q9;
import p829q8.AbstractC22637s9;

/* JADX INFO: renamed from: com.apple.android.music.player.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13605L extends RecyclerView.AbstractC9405f<a> {

    /* JADX INFO: renamed from: d */
    public final LayoutInflater f47241d;

    /* JADX INFO: renamed from: e */
    public String f47242e = "";

    /* JADX INFO: renamed from: f */
    public CharSequence f47243f;

    /* JADX INFO: renamed from: g */
    public long f47244g;

    /* JADX INFO: renamed from: com.apple.android.music.player.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final ViewDataBinding f47245u;

        public a(ViewDataBinding viewDataBinding) {
            super(viewDataBinding.f31017d);
            this.f47245u = viewDataBinding;
        }
    }

    public C13605L(Context context) {
        this.f47241d = LayoutInflater.from(context);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        if (this.f47242e == null || TextUtils.isEmpty(this.f47243f)) {
            return TextUtils.isEmpty(this.f47243f) ? 1 : 0;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        if (this.f47242e == null) {
            return -1;
        }
        return (i10 != 0 || TextUtils.isEmpty(this.f47243f)) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        int iMo10768f = mo10768f(i10);
        ViewDataBinding viewDataBinding = ((a) abstractC9399D).f47245u;
        if (iMo10768f == 0) {
            ((AbstractC22603q9) viewDataBinding).mo29028o0(this.f47242e);
        } else {
            ((AbstractC22637s9) viewDataBinding).mo29041o0(this.f47243f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f47241d;
        if (i10 == 0) {
            return new a((AbstractC22603q9) C8878g.m11715d(layoutInflater, R.layout.lyrics_line_static, viewGroup, false, C8878g.f31039b));
        }
        AbstractC22637s9 abstractC22637s9 = (AbstractC22637s9) C8878g.m11715d(layoutInflater, R.layout.lyrics_line_static_writers_credits, viewGroup, false, C8878g.f31039b);
        abstractC22637s9.f75163X.setTextColor(viewGroup.getContext().getColor(R.color.player_vibrant_primary));
        return new a(abstractC22637s9);
    }
}
