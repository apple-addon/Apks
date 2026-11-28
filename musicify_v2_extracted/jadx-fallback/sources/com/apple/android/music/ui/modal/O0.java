package com.apple.android.music.ui.modal;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<com.apple.android.music.ui.modal.Z> f50747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.C4134y0 f50748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final O0.i f50749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.ui.modal.b1 f50750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f50751e;

    public /* synthetic */ O0(java.util.List r3, com.apple.android.music.ui.modal.C4134y0 r4, O0.i r5, com.apple.android.music.ui.modal.b1 r6, int r7) {
            r2 = this;
            r0 = r7 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r4 = r1
        L6:
            r0 = r7 & 4
            if (r0 == 0) goto Lc
            O0.i$a r5 = O0.i.a.f14365a
        Lc:
            r7 = r7 & 8
            if (r7 == 0) goto L11
            r6 = r1
        L11:
            r7 = 1
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    public O0(java.util.List<com.apple.android.music.ui.modal.Z> r2, com.apple.android.music.ui.modal.C4134y0 r3, O0.i r4, com.apple.android.music.ui.modal.b1 r5, boolean r6) {
            r1 = this;
            java.lang.String r0 = "modifier"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f50747a = r2
            r1.f50748b = r3
            r1.f50749c = r4
            r1.f50750d = r5
            r1.f50751e = r6
            return
    }
}
