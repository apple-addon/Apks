package C3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class X implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1700c;

    public /* synthetic */ X(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1698a = r2
            r0.f1699b = r1
            r0.f1700c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r2 = this;
            int r0 = r2.f1698a
            switch(r0) {
                case 0: goto L40;
                case 1: goto L31;
                case 2: goto L19;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r2.f1699b
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            java.lang.Object r2 = r2.f1700c
            androidx.room.E r2 = (androidx.room.E) r2
            r0.run()     // Catch: java.lang.Throwable -> L14
            r2.a()
            return
        L14:
            r0 = move-exception
            r2.a()
            throw r0
        L19:
            java.lang.Object r0 = r2.f1699b
            androidx.fragment.app.d0 r0 = (androidx.fragment.app.d0) r0
            java.lang.String r1 = "this$0"
            kotlin.jvm.internal.l.g(r0, r1)
            java.lang.Object r2 = r2.f1700c
            androidx.fragment.app.d0$a r2 = (androidx.fragment.app.d0.a) r2
            java.util.ArrayList r1 = r0.f31053b
            r1.remove(r2)
            java.util.ArrayList r0 = r0.f31054c
            r0.remove(r2)
            return
        L31:
            r0 = 0
            java.lang.Object r1 = r2.f1699b
            M3.b$b r1 = (M3.b.C0112b) r1
            r1.f12007k = r0
            java.lang.Object r2 = r2.f1700c
            android.net.Uri r2 = (android.net.Uri) r2
            r1.b(r2)
            return
        L40:
            java.lang.Object r0 = r2.f1699b
            Zf.v r0 = (Zf.v) r0
            java.lang.Object r2 = r2.f1700c
            Zf.q r2 = (Zf.q) r2
            java.lang.Object r0 = r0.f28391a
            boolean r0 = r0 instanceof Zf.b.C0323b
            if (r0 == 0) goto L52
            r0 = 0
            r2.cancel(r0)
        L52:
            return
    }
}
