package com.apple.mediaservices.amskit.ageassurance;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51797b;

    public /* synthetic */ a(int r1, p308oi.a r2) {
            r0 = this;
            r0.f51796a = r1
            r0.f51797b = r2
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.f51796a
            switch(r0) {
                case 0: goto Lf;
                default: goto L5;
            }
        L5:
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            oi.a r1 = r1.f51797b
            r1.invoke()
            kotlin.Unit r1 = kotlin.Unit.f62964a
            return r1
        Lf:
            oi.a r1 = r1.f51797b
            android.content.Context r2 = (android.content.Context) r2
            Kf.d r1 = com.apple.mediaservices.amskit.ageassurance.GoogleAgeSignalsProvider.a(r1, r2)
            return r1
    }
}
