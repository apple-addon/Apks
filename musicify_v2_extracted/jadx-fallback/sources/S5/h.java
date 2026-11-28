package S5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f19127c;

    public /* synthetic */ h(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f19125a = r2
            r0.f19126b = r1
            r0.f19127c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r3 = this;
            java.lang.Object r0 = r3.f19126b
            java.lang.Object r1 = r3.f19127c
            int r3 = r3.f19125a
            switch(r3) {
                case 0: goto L3e;
                case 1: goto L21;
                default: goto L9;
            }
        L9:
            q8.Me r1 = (p338q8.Me) r1
            com.apple.android.music.common.views.CustomTextView r3 = r1.f70587d0
            int r3 = r3.getLineCount()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            com.apple.android.music.listennow.ListenNowEpoxyController$m r0 = (com.apple.android.music.listennow.ListenNowEpoxyController.C3737m) r0
            r0.f45015a = r3
            java.lang.Integer r3 = r0.f45016b
            if (r3 == 0) goto L20
            r0.a(r1)
        L20:
            return
        L21:
            X3.I r0 = (X3.I) r0
            r0.getClass()
            int r3 = C3.d0.f1720a
            androidx.media3.exoplayer.c$b r3 = r0.f25573b
            androidx.media3.exoplayer.c r3 = r3.f31752a
            z3.W r1 = (p509z3.W) r1
            r3.f31728j0 = r1
            C2.c r0 = new C2.c
            r2 = 2
            r0.<init>(r1, r2)
            r1 = 25
            C3.w<z3.F$c> r3 = r3.f31732m
            r3.f(r1, r0)
            return
        L3e:
            java.util.List r0 = (java.util.List) r0
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r3 = r0.iterator()
        L46:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r3.next()
            Q5.a r0 = (Q5.a) r0
            r2 = r1
            S5.i r2 = (S5.i) r2
            T r2 = r2.f19132e
            r0.a(r2)
            goto L46
        L5b:
            return
    }
}
