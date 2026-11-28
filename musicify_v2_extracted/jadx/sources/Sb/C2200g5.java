package Sb;

import J3.C1340h;

/* JADX INFO: renamed from: Sb.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2200g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20180b;

    /* JADX WARN: Illegal instructions before constructor call */
    public C2200g5() {
        boolean z10 = false;
        this(63, z10, z10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2200g5)) {
            return false;
        }
        C2200g5 c2200g5 = (C2200g5) obj;
        c2200g5.getClass();
        return this.f20179a == c2200g5.f20179a && this.f20180b == c2200g5.f20180b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f20180b) + F9.j.b(F9.j.b(F9.j.b(F9.j.b(Boolean.hashCode(false) * 31, 31, false), 31, false), 31, false), 31, this.f20179a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("TrackActionButtonMode(isEditMode=false, isAddToPlaylistMode=false, isItemSelected=false, isShowOffYourPlaylistMode=false, isActionDisabled=");
        sb2.append(this.f20179a);
        sb2.append(", isDownloaderStopped=");
        return C1340h.b(sb2, this.f20180b, ")");
    }

    public C2200g5(boolean z10, boolean z11) {
        this.f20179a = z10;
        this.f20180b = z11;
    }

    public /* synthetic */ C2200g5(int i10, boolean z10, boolean z11) {
        this((i10 & 16) != 0 ? false : z10, (i10 & 32) != 0 ? com.apple.android.music.download.controller.a.m() : z11);
    }
}
