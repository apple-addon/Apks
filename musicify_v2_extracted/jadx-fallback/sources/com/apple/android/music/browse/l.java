package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p446w0.C6461n4 f38381b;

    public /* synthetic */ l(p446w0.C6461n4 r1, int r2) {
            r0 = this;
            r0.f38380a = r2
            r0.f38381b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            w0.n4 r0 = r1.f38381b
            int r1 = r1.f38380a
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            switch(r1) {
                case 0: goto L1a;
                default: goto L9;
            }
        L9:
            boolean r1 = r0.d()
            if (r1 != 0) goto L17
            com.apple.android.music.library.fragments.h r1 = com.apple.android.music.library.fragments.C3625h.f44011a
            z0.C0 r1 = com.apple.android.music.library.fragments.C3625h.f44012b
            r2 = 0
            r1.setValue(r2)
        L17:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        L1a:
            boolean r1 = r0.d()
            if (r1 != 0) goto L29
            com.apple.android.music.browse.m r1 = com.apple.android.music.browse.m.f38382a
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r2 = com.apple.android.music.browse.m.f38383b
            r2.setValue(r1)
        L29:
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
    }
}
