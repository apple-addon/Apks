package Sb;

/* JADX INFO: renamed from: Sb.g5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2200g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f20179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f20180b;

    public C2200g5() {
            r2 = this;
            r0 = 63
            r1 = 0
            r2.<init>(r0, r1, r1)
            return
    }

    public /* synthetic */ C2200g5(int r2, boolean r3, boolean r4) {
            r1 = this;
            r0 = r2 & 16
            if (r0 == 0) goto L5
            r3 = 0
        L5:
            r2 = r2 & 32
            if (r2 == 0) goto Ld
            boolean r4 = com.apple.android.music.download.controller.a.m()
        Ld:
            r1.<init>(r3, r4)
            return
    }

    public C2200g5(boolean r1, boolean r2) {
            r0 = this;
            r0.<init>()
            r0.f20179a = r1
            r0.f20180b = r2
            return
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r2 != r3) goto L3
            goto L1c
        L3:
            boolean r0 = r3 instanceof Sb.C2200g5
            if (r0 != 0) goto L8
            goto L1a
        L8:
            Sb.g5 r3 = (Sb.C2200g5) r3
            r3.getClass()
            boolean r0 = r2.f20179a
            boolean r1 = r3.f20179a
            if (r0 == r1) goto L14
            goto L1a
        L14:
            boolean r2 = r2.f20180b
            boolean r3 = r3.f20180b
            if (r2 == r3) goto L1c
        L1a:
            r2 = 0
            return r2
        L1c:
            r2 = 1
            return r2
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            int r1 = java.lang.Boolean.hashCode(r0)
            r2 = 31
            int r1 = r1 * r2
            int r1 = F9.j.b(r1, r2, r0)
            int r1 = F9.j.b(r1, r2, r0)
            int r0 = F9.j.b(r1, r2, r0)
            boolean r1 = r3.f20179a
            int r0 = F9.j.b(r0, r2, r1)
            boolean r3 = r3.f20180b
            int r3 = java.lang.Boolean.hashCode(r3)
            int r3 = r3 + r0
            return r3
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TrackActionButtonMode(isEditMode=false, isAddToPlaylistMode=false, isItemSelected=false, isShowOffYourPlaylistMode=false, isActionDisabled="
            r0.<init>(r1)
            boolean r1 = r2.f20179a
            r0.append(r1)
            java.lang.String r1 = ", isDownloaderStopped="
            r0.append(r1)
            boolean r2 = r2.f20180b
            java.lang.String r1 = ")"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
