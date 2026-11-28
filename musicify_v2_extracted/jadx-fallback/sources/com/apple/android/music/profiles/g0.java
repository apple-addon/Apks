package com.apple.android.music.profiles;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p069d1.a f47740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f47741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.List f47743e;

    public /* synthetic */ g0(p069d1.a r1, p308oi.p r2, int r3, java.util.List r4, int r5) {
            r0 = this;
            r0.f47739a = r5
            r0.f47740b = r1
            r0.f47741c = r2
            r0.f47742d = r3
            r0.f47743e = r4
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r2 = this;
            int r0 = r2.f47739a
            switch(r0) {
                case 0: goto L1b;
                default: goto L5;
            }
        L5:
            r0 = 0
            d1.a r1 = r2.f47740b
            r1.a(r0)
            int r0 = r2.f47742d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r1 = r2.f47743e
            oi.p r2 = r2.f47741c
            r2.invoke(r0, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
        L1b:
            r0 = 0
            d1.a r1 = r2.f47740b
            r1.a(r0)
            int r0 = r2.f47742d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.List r1 = r2.f47743e
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            oi.p r2 = r2.f47741c
            r2.invoke(r0, r1)
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
