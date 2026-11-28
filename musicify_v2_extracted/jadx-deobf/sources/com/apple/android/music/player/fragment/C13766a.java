package com.apple.android.music.player.fragment;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.playback.C13449BR;

/* JADX INFO: renamed from: com.apple.android.music.player.fragment.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13766a extends RecyclerView.AbstractC9418s {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC13774e f47998a;

    public C13766a(AbstractC13774e abstractC13774e) {
        this.f47998a = abstractC13774e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: a */
    public final void mo13322a(RecyclerView recyclerView, int i10) {
        AbstractC13774e abstractC13774e = this.f47998a;
        if (i10 == 0) {
            abstractC13774e.mo17336a2();
        } else {
            if (i10 != 1) {
                return;
            }
            abstractC13774e.m17433O1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0046  */
    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        AbstractC13774e abstractC13774e = this.f47998a;
        if (abstractC13774e.f48020b0 != null) {
            return;
        }
        View viewMo17330S1 = abstractC13774e.mo17330S1();
        int i12 = abstractC13774e.f48027i0;
        if ((i12 > 0 && i11 < 0) || (i12 < 0 && i11 > 0)) {
            abstractC13774e.f48027i0 = 0;
        }
        int i13 = 4;
        if (abstractC13774e.f48025g0) {
            if (i11 < 0 && viewMo17330S1.getVisibility() != 4) {
                int i14 = abstractC13774e.f48027i0;
                if (i14 <= 0) {
                    abstractC13774e.f48027i0 = i14 + i11;
                } else {
                    abstractC13774e.f48027i0 = i11;
                }
            } else if (i11 <= 0 || viewMo17330S1.getVisibility() == 0) {
                i13 = -1;
            } else {
                int i15 = abstractC13774e.f48027i0;
                if (i15 >= 0) {
                    abstractC13774e.f48027i0 = i15 + i11;
                } else {
                    abstractC13774e.f48027i0 = i11;
                }
                i13 = 0;
            }
        } else if (i11 > 0 && viewMo17330S1.getVisibility() != 4) {
            int i16 = abstractC13774e.f48027i0;
            if (i16 >= 0) {
                abstractC13774e.f48027i0 = i16 + i11;
            } else {
                abstractC13774e.f48027i0 = i11;
            }
        } else if (i11 >= 0 || viewMo17330S1.getVisibility() == 0) {
            i13 = -1;
        } else {
            int i17 = abstractC13774e.f48027i0;
            if (i17 <= 0) {
                abstractC13774e.f48027i0 = i17 + i11;
            } else {
                abstractC13774e.f48027i0 = i11;
            }
            i13 = 0;
        }
        boolean z10 = abstractC13774e.f48025g0;
        int i18 = C13449BR.isSeeAllInvisible;
        int i19 = z10 ? 150 : 250;
        if (!z10) {
            i18 = 150;
        }
        int iAbs = Math.abs(abstractC13774e.f48027i0);
        if (abstractC13774e.f48027i0 <= 0) {
            i19 = i18;
        }
        boolean z11 = iAbs > i19;
        if (i13 == -1 || !z11) {
            return;
        }
        abstractC13774e.f48027i0 = 0;
        abstractC13774e.m17432N1(i13, 100);
    }
}
