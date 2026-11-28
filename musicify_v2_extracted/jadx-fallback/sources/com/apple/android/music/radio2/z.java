package com.apple.android.music.radio2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p020ai.InterfaceC2824d
public final class z implements X8.n0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p020ai.t f48256b;

    public z() {
            r2 = this;
            r2.<init>()
            M.b r0 = new M.b
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.f48256b = r0
            return
    }

    @Override // X8.n0
    public final void a(com.apple.android.music.mediaapi.models.MediaEntity[] r5) {
            r4 = this;
            int r0 = r5.length
            r1 = 0
        L2:
            if (r1 >= r0) goto L20
            r2 = r5[r1]
            boolean r3 = r2 instanceof com.apple.android.music.mediaapi.models.EditorialElement
            if (r3 == 0) goto L1d
            com.apple.android.music.mediaapi.models.EditorialElement r2 = (com.apple.android.music.mediaapi.models.EditorialElement) r2
            java.lang.String r2 = r2.getKind()
            if (r2 == 0) goto L1d
            int r2 = java.lang.Integer.parseInt(r2)
            r3 = 488(0x1e8, float:6.84E-43)
            if (r2 != r3) goto L1d
            r2 = 1
            r4.f48255a = r2
        L1d:
            int r1 = r1 + 1
            goto L2
        L20:
            return
    }

    @Override // X8.n0
    public final boolean isValidFcKind(int r3) {
            r2 = this;
            ai.t r0 = r2.f48256b
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter r0 = (com.apple.android.music.typeadapter.MultiplyFcStructureTypeAdapter) r0
            boolean r0 = r0.isValidFcKind(r3)
            if (r0 != 0) goto L19
            r1 = 316(0x13c, float:4.43E-43)
            if (r3 != r1) goto L19
            boolean r2 = r2.f48255a
            if (r2 == 0) goto L17
            goto L19
        L17:
            r2 = 1
            return r2
        L19:
            return r0
    }
}
