package com.apple.android.music.player.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.playback.BR;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3894a extends RecyclerView.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC3902e f46726a;

    public C3894a(AbstractC3902e abstractC3902e) {
        this.f46726a = abstractC3902e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void a(RecyclerView recyclerView, int i10) {
        AbstractC3902e abstractC3902e = this.f46726a;
        if (i10 == 0) {
            abstractC3902e.a2();
        } else {
            if (i10 != 1) {
                return;
            }
            abstractC3902e.O1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        AbstractC3902e abstractC3902e = this.f46726a;
        if (abstractC3902e.f46748b0 != null) {
            return;
        }
        View viewS1 = abstractC3902e.S1();
        int i12 = abstractC3902e.f46755i0;
        if ((i12 > 0 && i11 < 0) || (i12 < 0 && i11 > 0)) {
            abstractC3902e.f46755i0 = 0;
        }
        int i13 = 4;
        if (abstractC3902e.f46753g0) {
            if (i11 < 0 && viewS1.getVisibility() != 4) {
                int i14 = abstractC3902e.f46755i0;
                if (i14 <= 0) {
                    abstractC3902e.f46755i0 = i14 + i11;
                } else {
                    abstractC3902e.f46755i0 = i11;
                }
            } else if (i11 <= 0 || viewS1.getVisibility() == 0) {
                i13 = -1;
            } else {
                int i15 = abstractC3902e.f46755i0;
                if (i15 >= 0) {
                    abstractC3902e.f46755i0 = i15 + i11;
                } else {
                    abstractC3902e.f46755i0 = i11;
                }
                i13 = 0;
            }
        } else if (i11 > 0 && viewS1.getVisibility() != 4) {
            int i16 = abstractC3902e.f46755i0;
            if (i16 >= 0) {
                abstractC3902e.f46755i0 = i16 + i11;
            } else {
                abstractC3902e.f46755i0 = i11;
            }
        } else if (i11 >= 0 || viewS1.getVisibility() == 0) {
            i13 = -1;
        } else {
            int i17 = abstractC3902e.f46755i0;
            if (i17 <= 0) {
                abstractC3902e.f46755i0 = i17 + i11;
            } else {
                abstractC3902e.f46755i0 = i11;
            }
            i13 = 0;
        }
        boolean z10 = abstractC3902e.f46753g0;
        int i18 = BR.isSeeAllInvisible;
        int i19 = z10 ? 150 : 250;
        if (!z10) {
            i18 = 150;
        }
        int iAbs = Math.abs(abstractC3902e.f46755i0);
        if (abstractC3902e.f46755i0 <= 0) {
            i19 = i18;
        }
        boolean z11 = iAbs > i19;
        if (i13 == -1 || !z11) {
            return;
        }
        abstractC3902e.f46755i0 = 0;
        abstractC3902e.N1(i13, 100);
    }
}
