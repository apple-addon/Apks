package com.apple.android.music.lyrics;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.R;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import p202ja.C5120i0;
import p338q8.A9;
import p338q8.AbstractC5842c9;
import p338q8.AbstractC5876e9;
import p338q8.AbstractC5910g9;
import p338q8.Vf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends RecyclerView.f<C0540a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public LayoutInflater f45305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PlaybackItem f45306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f45307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String[] f45308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String[] f45309h;

    /* JADX INFO: renamed from: com.apple.android.music.lyrics.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0540a extends RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final ViewDataBinding f45310u;

        public C0540a(ViewDataBinding viewDataBinding) {
            super(viewDataBinding.f30564d);
            this.f45310u = viewDataBinding;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        b bVar = this.f45307f;
        if (bVar != b.LOADING && bVar == b.SUCCESS) {
            return this.f45308g.length + 2;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int i10) {
        if (i10 == 0) {
            return 0;
        }
        b bVar = this.f45307f;
        if (bVar == b.LOADING) {
            return 2;
        }
        if (bVar == b.SUCCESS) {
            return i10 < d() - 1 ? 1 : 4;
        }
        return 3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(RecyclerView.D d10, int i10) {
        int iF = f(i10);
        PlaybackItem playbackItem = this.f45306e;
        ViewDataBinding viewDataBinding = ((C0540a) d10).f45310u;
        if (iF == 0) {
            viewDataBinding.j0(92, playbackItem);
        } else if (iF == 1) {
            int i11 = i10 - 1;
            String str = this.f45308g[i11];
            String[] strArr = this.f45309h;
            String str2 = null;
            String str3 = strArr != null ? strArr[i11] : null;
            if (!str.equalsIgnoreCase(str3) && C5120i0.g()) {
                str2 = str3;
            }
            viewDataBinding.j0(BR.lyrics, str);
            viewDataBinding.j0(BR.translation, str2);
        } else if (iF == 2) {
            viewDataBinding.f30564d.setVisibility(0);
        } else if (iF != 3) {
            if (iF != 4) {
                throw new IllegalArgumentException("Undefined view type: " + f(i10));
            }
            viewDataBinding.j0(92, playbackItem);
            viewDataBinding.j0(95, new C3413e(viewDataBinding.f30564d.getContext(), playbackItem));
        }
        viewDataBinding.n();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final RecyclerView.D n(ViewGroup viewGroup, int i10) {
        LayoutInflater layoutInflater = this.f45305d;
        if (i10 == 0) {
            int i11 = AbstractC5910g9.f72429c0;
            return new C0540a((AbstractC5910g9) ViewDataBinding.w(layoutInflater, R.layout.lyrics_header, viewGroup, false, g.f30585b));
        }
        if (i10 == 1) {
            int i12 = AbstractC5842c9.f72004c0;
            return new C0540a((AbstractC5842c9) ViewDataBinding.w(layoutInflater, R.layout.lyrics_body, viewGroup, false, g.f30585b));
        }
        if (i10 == 2) {
            return new C0540a((Vf) g.d(layoutInflater, R.layout.view_loader_include, viewGroup, false, g.f30585b));
        }
        if (i10 == 3) {
            return new C0540a((AbstractC5876e9) g.d(layoutInflater, R.layout.lyrics_error, viewGroup, false, g.f30585b));
        }
        if (i10 != 4) {
            return null;
        }
        return new C0540a((A9) g.d(layoutInflater, R.layout.lyrics_report_concern, viewGroup, false, g.f30585b));
    }
}
