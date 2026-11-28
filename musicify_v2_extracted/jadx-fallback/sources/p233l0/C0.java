package p233l0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0 implements p312p1.P0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f63011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p233l0.C5306t0 f63012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p308oi.l<? super java.util.List<? extends E1.InterfaceC1051j>, kotlin.Unit> f63013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p308oi.l<? super E1.C1057p, kotlin.Unit> f63014d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p024b0.U0 f63015e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p311p0.p0 f63016f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p312p1.p1 f63017g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public E1.L f63018h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public E1.C1058q f63019i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final java.util.ArrayList f63020j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final java.lang.Object f63021k;
    public android.graphics.Rect l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p233l0.C5318z0 f63022m;

    public C0(android.view.View r5, p233l0.C5270b.a.C0749b r6, p233l0.C5306t0 r7) {
            r4 = this;
            r4.<init>()
            r4.f63011a = r5
            r4.f63012b = r7
            I.h1 r5 = new I.h1
            r0 = 5
            r5.<init>(r0)
            r4.f63013c = r5
            Dc.a r5 = new Dc.a
            r0 = 9
            r5.<init>(r0)
            r4.f63014d = r5
            E1.L r5 = new E1.L
            long r0 = p507z1.W.f86327b
            r2 = 4
            java.lang.String r3 = ""
            r5.<init>(r2, r0, r3)
            r4.f63018h = r5
            E1.q r5 = E1.C1058q.f3147g
            r4.f63019i = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f63020j = r5
            ai.m r5 = p020ai.m.NONE
            Ck.D r0 = new Ck.D
            r1 = 5
            r0.<init>(r4, r1)
            ai.k r5 = p020ai.l.a(r5, r0)
            r4.f63021k = r5
            l0.z0 r5 = new l0.z0
            r5.<init>(r6, r7)
            r4.f63022m = r5
            return
    }

    @Override // p312p1.P0
    public final android.view.inputmethod.InputConnection a(android.view.inputmethod.EditorInfo r9) {
            r8 = this;
            E1.L r0 = r8.f63018h
            z1.c r1 = r0.f3071a
            java.lang.String r3 = r1.f86347b
            E1.q r6 = r8.f63019i
            r7 = 0
            long r4 = r0.f3072b
            r2 = r9
            p233l0.G.a(r2, r3, r4, r6, r7)
            l0.B0$a r9 = p233l0.B0.f63004a
            boolean r9 = androidx.emoji2.text.c.d()
            if (r9 != 0) goto L18
            goto L1f
        L18:
            androidx.emoji2.text.c r9 = androidx.emoji2.text.c.a()
            r9.i(r2)
        L1f:
            E1.L r1 = r8.f63018h
            E1.q r9 = r8.f63019i
            boolean r3 = r9.f3150c
            I.l1 r2 = new I.l1
            r2.<init>(r8)
            b0.U0 r4 = r8.f63015e
            p0.p0 r5 = r8.f63016f
            p1.p1 r6 = r8.f63017g
            l0.F0 r0 = new l0.F0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.ArrayList r8 = r8.f63020j
            java.lang.ref.WeakReference r9 = new java.lang.ref.WeakReference
            r9.<init>(r0)
            r8.add(r9)
            return r0
    }
}
