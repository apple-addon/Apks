package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class X implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f31017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f31018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f31019d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f31020e;

    public X(int r1, java.util.ArrayList r2, java.util.ArrayList r3, java.util.ArrayList r4, java.util.ArrayList r5) {
            r0 = this;
            r0.<init>()
            r0.f31016a = r1
            r0.f31017b = r2
            r0.f31018c = r3
            r0.f31019d = r4
            r0.f31020e = r5
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            r0 = 0
        L1:
            int r1 = r4.f31016a
            if (r0 >= r1) goto L30
            java.util.ArrayList r1 = r4.f31017b
            java.lang.Object r1 = r1.get(r0)
            android.view.View r1 = (android.view.View) r1
            java.util.ArrayList r2 = r4.f31018c
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            java.util.WeakHashMap<android.view.View, x2.Q> r3 = p468x2.E.f82782a
            x2.E.d.n(r1, r2)
            java.util.ArrayList r1 = r4.f31019d
            java.lang.Object r1 = r1.get(r0)
            android.view.View r1 = (android.view.View) r1
            java.util.ArrayList r2 = r4.f31020e
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            x2.E.d.n(r1, r2)
            int r0 = r0 + 1
            goto L1
        L30:
            return
    }
}
