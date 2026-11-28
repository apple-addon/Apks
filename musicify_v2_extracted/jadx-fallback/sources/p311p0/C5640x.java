package p311p0;

/* JADX INFO: renamed from: p0.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5640x implements p311p0.InterfaceC5635s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f67733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.Context f67734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p311p0.C f67735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final G1.c f67736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Zj.c f67737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public android.view.textclassifier.TextClassifier f67738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f67739g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final java.lang.Object f67740h;

    public C5640x(p108ei.e r1, android.content.Context r2, p311p0.C r3, G1.c r4) {
            r0 = this;
            r0.<init>()
            r0.f67733a = r1
            r0.f67734b = r2
            r0.f67735c = r3
            r0.f67736d = r4
            Zj.c r1 = Zj.d.a()
            r0.f67737e = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f67739g = r1
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            r0.f67740h = r1
            return
    }

    public static final java.lang.Object d(p311p0.C5640x r16, java.lang.CharSequence r17, long r18, android.view.textclassifier.TextClassifier r20, p150gi.c r21) {
            r0 = r16
            r1 = r21
            r0.getClass()
            boolean r2 = r1 instanceof p311p0.C5636t
            if (r2 == 0) goto L1a
            r2 = r1
            p0.t r2 = (p311p0.C5636t) r2
            int r3 = r2.f67705g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1a
            int r3 = r3 - r4
            r2.f67705g = r3
            goto L1f
        L1a:
            p0.t r2 = new p0.t
            r2.<init>(r0, r1)
        L1f:
            java.lang.Object r1 = r2.f67703e
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            int r4 = r2.f67705g
            r5 = 1
            z0.C0 r6 = r0.f67739g
            Zj.c r7 = r0.f67737e
            r8 = 2
            r9 = 0
            if (r4 == 0) goto L57
            if (r4 == r5) goto L49
            if (r4 != r8) goto L41
            long r3 = r2.f67702d
            Zj.c r7 = r2.f67701c
            java.lang.Object r0 = r2.f67700b
            android.view.textclassifier.TextClassification r0 = (android.view.textclassifier.TextClassification) r0
            java.lang.CharSequence r2 = r2.f67699a
            p020ai.r.b(r1)
            goto Ld0
        L41:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L49:
            long r10 = r2.f67702d
            Zj.c r4 = r2.f67701c
            java.lang.Object r12 = r2.f67700b
            android.view.textclassifier.TextClassifier r12 = (android.view.textclassifier.TextClassifier) r12
            java.lang.CharSequence r13 = r2.f67699a
            p020ai.r.b(r1)
            goto L74
        L57:
            p020ai.r.b(r1)
            r1 = r17
            r2.f67699a = r1
            r4 = r20
            r2.f67700b = r4
            r2.f67701c = r7
            r10 = r18
            r2.f67702d = r10
            r2.f67705g = r5
            java.lang.Object r12 = r7.a(r2)
            if (r12 != r3) goto L71
            goto Lcd
        L71:
            r13 = r1
            r12 = r4
            r4 = r7
        L74:
            java.lang.Object r1 = r6.getValue()     // Catch: java.lang.Throwable -> L99
            p0.e0 r1 = (p311p0.e0) r1     // Catch: java.lang.Throwable -> L99
            if (r1 == 0) goto L9b
            z0.E1 r14 = p311p0.C5642z.f67743a     // Catch: java.lang.Throwable -> L99
            long r14 = r1.f67594b     // Catch: java.lang.Throwable -> L99
            boolean r14 = p507z1.W.c(r10, r14)     // Catch: java.lang.Throwable -> L99
            if (r14 == 0) goto L90
            java.lang.CharSequence r1 = r1.f67593a     // Catch: java.lang.Throwable -> L99
            boolean r1 = kotlin.jvm.internal.l.c(r13, r1)     // Catch: java.lang.Throwable -> L99
            if (r1 == 0) goto L90
            r1 = r5
            goto L91
        L90:
            r1 = 0
        L91:
            if (r1 != r5) goto L9b
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L99
            r4.b(r9)
            return r0
        L99:
            r0 = move-exception
            goto Le5
        L9b:
            kotlin.Unit r1 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> L99
            r4.b(r9)
            android.view.textclassifier.TextClassification$Request$Builder r1 = new android.view.textclassifier.TextClassification$Request$Builder
            int r4 = p507z1.W.g(r10)
            int r5 = p507z1.W.f(r10)
            r1.<init>(r13, r4, r5)
            android.os.LocaleList r0 = r0.e()
            android.view.textclassifier.TextClassification$Request$Builder r0 = r1.setDefaultLocales(r0)
            android.view.textclassifier.TextClassification$Request r0 = r0.build()
            android.view.textclassifier.TextClassification r0 = r12.classifyText(r0)
            r2.f67699a = r13
            r2.f67700b = r0
            r2.f67701c = r7
            r2.f67702d = r10
            r2.f67705g = r8
            java.lang.Object r1 = r7.a(r2)
            if (r1 != r3) goto Lce
        Lcd:
            return r3
        Lce:
            r3 = r10
            r2 = r13
        Ld0:
            p0.e0 r1 = new p0.e0     // Catch: java.lang.Throwable -> Le0
            r1.<init>(r2, r3, r0)     // Catch: java.lang.Throwable -> Le0
            r6.setValue(r1)     // Catch: java.lang.Throwable -> Le0
            kotlin.Unit r0 = kotlin.Unit.f62964a     // Catch: java.lang.Throwable -> Le0
            r7.b(r9)
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
        Le0:
            r0 = move-exception
            r7.b(r9)
            throw r0
        Le5:
            r4.b(r9)
            throw r0
    }

    @Override // p311p0.InterfaceC5635s
    public final java.lang.Object a(java.lang.CharSequence r7, long r8, p150gi.i r10) {
            r6 = this;
            int r0 = r7.length()
            if (r0 != 0) goto L7
            goto Ld
        L7:
            boolean r0 = p507z1.W.d(r8)
            if (r0 == 0) goto L10
        Ld:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            goto L25
        L10:
            p0.u r0 = new p0.u
            r4 = 0
            r5 = r6
            r3 = r7
            r1 = r8
            r0.<init>(r1, r3, r4, r5)
            p0.v r6 = new p0.v
            r7 = 0
            r6.<init>(r5, r0, r7)
            ei.e r7 = r5.f67733a
            java.lang.Object r6 = Nj.C1699g.f(r7, r6, r10)
        L25:
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L2a
            return r6
        L2a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    @Override // p311p0.InterfaceC5635s
    public final java.lang.Object b(java.lang.CharSequence r9, long r10, p150gi.i r12) {
            r8 = this;
            int r0 = r9.length()
            r1 = 0
            if (r0 != 0) goto L8
            goto Le
        L8:
            boolean r0 = p507z1.W.d(r10)
            if (r0 == 0) goto Lf
        Le:
            return r1
        Lf:
            p0.w r2 = new p0.w
            r6 = 0
            r7 = r8
            r5 = r9
            r3 = r10
            r2.<init>(r3, r5, r6, r7)
            p0.v r8 = new p0.v
            r8.<init>(r7, r2, r1)
            ei.e r9 = r7.f67733a
            java.lang.Object r8 = Nj.C1699g.f(r9, r8, r12)
            return r8
    }

    @Override // p311p0.InterfaceC5635s
    public final java.lang.Object c(java.lang.CharSequence r7, long r8, p150gi.i r10) {
            r6 = this;
            int r0 = r7.length()
            if (r0 != 0) goto L7
            goto Ld
        L7:
            boolean r0 = p507z1.W.d(r8)
            if (r0 == 0) goto L10
        Ld:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            goto L25
        L10:
            p0.u r0 = new p0.u
            r4 = 0
            r5 = r6
            r3 = r7
            r1 = r8
            r0.<init>(r1, r3, r4, r5)
            p0.v r6 = new p0.v
            r7 = 0
            r6.<init>(r5, r0, r7)
            ei.e r7 = r5.f67733a
            java.lang.Object r6 = Nj.C1699g.f(r7, r6, r10)
        L25:
            fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
            if (r6 != r7) goto L2a
            return r6
        L2a:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    public final android.os.LocaleList e() {
            r3 = this;
            r0 = 0
            G1.c r3 = r3.f67736d
            if (r3 == 0) goto L3d
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = p042bi.p.A(r3, r2)
            r1.<init>(r2)
            java.util.List<G1.b> r3 = r3.f4538a
            java.util.Iterator r3 = r3.iterator()
        L16:
            boolean r2 = r3.hasNext()
            if (r2 == 0) goto L28
            java.lang.Object r2 = r3.next()
            G1.b r2 = (G1.b) r2
            java.util.Locale r2 = r2.f4536a
            r1.add(r2)
            goto L16
        L28:
            java.util.Locale[] r3 = new java.util.Locale[r0]
            java.lang.Object[] r3 = r1.toArray(r3)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            int r0 = r3.length
            java.lang.Object[] r3 = java.util.Arrays.copyOf(r3, r0)
            java.util.Locale[] r3 = (java.util.Locale[]) r3
            android.os.LocaleList r0 = new android.os.LocaleList
            r0.<init>(r3)
            return r0
        L3d:
            android.os.LocaleList r3 = new android.os.LocaleList
            G1.a r1 = G1.d.f4540a
            G1.c r1 = r1.a()
            java.util.List<G1.b> r1 = r1.f4538a
            java.lang.Object r0 = r1.get(r0)
            G1.b r0 = (G1.b) r0
            java.util.Locale r0 = r0.f4536a
            java.util.Locale[] r0 = new java.util.Locale[]{r0}
            r3.<init>(r0)
            return r3
    }
}
