package com.apple.android.music.lyrics;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.C8878g;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import p712ja.C19441i0;
import p829q8.AbstractC21879A9;
import p829q8.AbstractC22241Vf;
import p829q8.AbstractC22356c9;
import p829q8.AbstractC22392e9;
import p829q8.AbstractC22428g9;

/* JADX INFO: renamed from: com.apple.android.music.lyrics.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13207a extends RecyclerView.AbstractC9405f<a> {

    /* JADX INFO: renamed from: d */
    public LayoutInflater f46540d;

    /* JADX INFO: renamed from: e */
    public PlaybackItem f46541e;

    /* JADX INFO: renamed from: f */
    public EnumC13208b f46542f;

    /* JADX INFO: renamed from: g */
    public String[] f46543g;

    /* JADX INFO: renamed from: h */
    public String[] f46544h;

    /* JADX INFO: renamed from: com.apple.android.music.lyrics.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends RecyclerView.AbstractC9399D {

        /* JADX INFO: renamed from: u */
        public final ViewDataBinding f46545u;

        public a(ViewDataBinding viewDataBinding) {
            super(viewDataBinding.f31017d);
            this.f46545u = viewDataBinding;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        EnumC13208b enumC13208b = this.f46542f;
        if (enumC13208b != EnumC13208b.LOADING && enumC13208b == EnumC13208b.SUCCESS) {
            return this.f46543g.length + 2;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: f */
    public final int mo10768f(int i10) {
        if (i10 == 0) {
            return 0;
        }
        EnumC13208b enumC13208b = this.f46542f;
        if (enumC13208b == EnumC13208b.LOADING) {
            return 2;
        }
        if (enumC13208b == EnumC13208b.SUCCESS) {
            return i10 < mo8627d() - 1 ? 1 : 4;
        }
        return 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: l */
    public final void mo196l(RecyclerView.AbstractC9399D abstractC9399D, int i10) {
        int iMo10768f = mo10768f(i10);
        PlaybackItem playbackItem = this.f46541e;
        ViewDataBinding viewDataBinding = ((a) abstractC9399D).f46545u;
        if (iMo10768f == 0) {
            viewDataBinding.mo11688j0(92, playbackItem);
        } else if (iMo10768f == 1) {
            int i11 = i10 - 1;
            String str = this.f46543g[i11];
            String[] strArr = this.f46544h;
            String str2 = null;
            String str3 = strArr != null ? strArr[i11] : null;
            if (!str.equalsIgnoreCase(str3) && C19441i0.m25795g()) {
                str2 = str3;
            }
            viewDataBinding.mo11688j0(C13449BR.lyrics, str);
            viewDataBinding.mo11688j0(C13449BR.translation, str2);
        } else if (iMo10768f == 2) {
            viewDataBinding.f31017d.setVisibility(0);
        } else if (iMo10768f != 3) {
            if (iMo10768f != 4) {
                throw new IllegalArgumentException("Undefined view type: " + mo10768f(i10));
            }
            viewDataBinding.mo11688j0(92, playbackItem);
            viewDataBinding.mo11688j0(95, new C11663e(viewDataBinding.f31017d.getContext(), playbackItem));
        }
        viewDataBinding.m11694n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: n */
    public final RecyclerView.AbstractC9399D mo197n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f46540d;
        if (i10 == 0) {
            int i11 = AbstractC22428g9.f74137c0;
            return new a((AbstractC22428g9) ViewDataBinding.m11680w(layoutInflater, R.layout.lyrics_header, viewGroup, false, C8878g.f31039b));
        }
        if (i10 == 1) {
            int i12 = AbstractC22356c9.f73712c0;
            return new a((AbstractC22356c9) ViewDataBinding.m11680w(layoutInflater, R.layout.lyrics_body, viewGroup, false, C8878g.f31039b));
        }
        if (i10 == 2) {
            return new a((AbstractC22241Vf) C8878g.m11715d(layoutInflater, R.layout.view_loader_include, viewGroup, false, C8878g.f31039b));
        }
        if (i10 == 3) {
            return new a((AbstractC22392e9) C8878g.m11715d(layoutInflater, R.layout.lyrics_error, viewGroup, false, C8878g.f31039b));
        }
        if (i10 != 4) {
            return null;
        }
        return new a((AbstractC21879A9) C8878g.m11715d(layoutInflater, R.layout.lyrics_report_concern, viewGroup, false, C8878g.f31039b));
    }
}
