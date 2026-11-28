package C3;

/* JADX INFO: renamed from: C3.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0987e implements java.lang.Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f1737c;

    public /* synthetic */ RunnableC0987e(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1735a = r2
            r0.f1736b = r1
            r0.f1737c = r3
            r0.<init>()
            return
    }

    @Override // java.lang.Runnable
    public final void run() {
            r4 = this;
            int r0 = r4.f1735a
            switch(r0) {
                case 0: goto L7b;
                case 1: goto L5b;
                case 2: goto L41;
                case 3: goto L21;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f1737c
            q8.Bb r0 = (p338q8.Bb) r0
            com.apple.android.music.common.views.CustomTextView r1 = r0.f69640i0
            int r1 = r1.getLineCount()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object r4 = r4.f1736b
            com.apple.android.music.listennow.ListenNowEpoxyController$C r4 = (com.apple.android.music.listennow.ListenNowEpoxyController.C) r4
            r4.f44877b = r1
            java.lang.Integer r1 = r4.f44876a
            if (r1 == 0) goto L20
            r4.a(r0)
        L20:
            return
        L21:
            java.lang.String r0 = "$transitionInfo"
            java.lang.Object r1 = r4.f1736b
            androidx.fragment.app.i$c r1 = (androidx.fragment.app.C2861i.c) r1
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "$operation"
            java.lang.Object r4 = r4.f1737c
            androidx.fragment.app.d0$b r4 = (androidx.fragment.app.d0.b) r4
            kotlin.jvm.internal.l.g(r4, r0)
            r1.a()
            r0 = 2
            boolean r0 = androidx.fragment.app.G.M(r0)
            if (r0 == 0) goto L40
            r4.toString()
        L40:
            return
        L41:
            java.lang.Object r0 = r4.f1736b
            J4.G2 r0 = (J4.G2) r0
            J4.i4 r0 = r0.f8083g
            java.lang.Object r4 = r4.f1737c
            J4.q2$e r4 = (J4.C1452q2.e) r4
            A6.m r1 = new A6.m
            r1.<init>()
            D9.o r1 = J4.i4.R3(r1)
            r2 = 3
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.P3(r4, r3, r2, r1)
            return
        L5b:
            java.lang.Object r0 = r4.f1736b
            J4.D r0 = (J4.D) r0
            java.lang.Object r4 = r4.f1737c
            J4.B r4 = (J4.B) r4
            r0.f8026j = r4
            boolean r1 = r0.f8027k
            if (r1 == 0) goto L6c
            r0.l(r4)
        L6c:
            J4.C r1 = new J4.C
            r1.<init>(r0, r4)
            E1.V r4 = new E1.V
            r2 = 1
            r4.<init>(r0, r2)
            r0.o(r1, r4)
            return
        L7b:
            java.lang.Object r0 = r4.f1736b
            C3.f r0 = (C3.C0988f) r0
            int r1 = r0.f1746f
            int r1 = r1 + (-1)
            r0.f1746f = r1
            if (r1 != 0) goto L8c
            java.lang.Object r4 = r4.f1737c
            r0.b(r4)
        L8c:
            return
    }
}
