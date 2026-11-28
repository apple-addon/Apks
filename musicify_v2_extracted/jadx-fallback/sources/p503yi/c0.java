package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p503yi.e0 f85718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.a f85719b;

    public c0(p503yi.e0 r1, p308oi.a r2) {
            r0 = this;
            r0.<init>()
            r0.f85718a = r1
            r0.f85719b = r2
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            yi.e0 r0 = r11.f85718a
            uj.z r1 = r0.f85726a
            java.util.List r1 = r1.y()
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L11
            bi.x r11 = p042bi.x.f36258a
            return r11
        L11:
            ai.m r2 = p020ai.m.PUBLICATION
            com.apple.android.music.library3.b0 r3 = new com.apple.android.music.library3.b0
            r4 = 2
            r3.<init>(r0, r4)
            ai.k r2 = p020ai.l.a(r2, r3)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r3 = new java.util.ArrayList
            r4 = 10
            int r4 = p042bi.p.A(r1, r4)
            r3.<init>(r4)
            java.util.Iterator r1 = r1.iterator()
            r4 = 0
        L2f:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L9c
            java.lang.Object r5 = r1.next()
            int r6 = r4 + 1
            r7 = 0
            if (r4 < 0) goto L98
            uj.d0 r5 = (p426uj.d0) r5
            boolean r8 = r5.b()
            if (r8 == 0) goto L49
            vi.r r4 = p445vi.r.f77887c
            goto L93
        L49:
            yi.e0 r8 = new yi.e0
            uj.z r9 = r5.getType()
            java.lang.String r10 = "getType(...)"
            kotlin.jvm.internal.l.f(r9, r10)
            oi.a r10 = r11.f85719b
            if (r10 != 0) goto L59
            goto L5e
        L59:
            yi.d0 r7 = new yi.d0
            r7.<init>(r0, r4, r2)
        L5e:
            r8.<init>(r9, r7)
            uj.p0 r4 = r5.c()
            int[] r5 = yi.e0.a.f85730a
            int r4 = r4.ordinal()
            r4 = r5[r4]
            r5 = 1
            if (r4 == r5) goto L8c
            r5 = 2
            if (r4 == r5) goto L84
            r5 = 3
            if (r4 != r5) goto L7e
            vi.r r4 = new vi.r
            vi.s r5 = p445vi.s.OUT
            r4.<init>(r5, r8)
            goto L93
        L7e:
            ai.n r11 = new ai.n
            r11.<init>()
            throw r11
        L84:
            vi.r r4 = new vi.r
            vi.s r5 = p445vi.s.IN
            r4.<init>(r5, r8)
            goto L93
        L8c:
            vi.r r4 = new vi.r
            vi.s r5 = p445vi.s.INVARIANT
            r4.<init>(r5, r8)
        L93:
            r3.add(r4)
            r4 = r6
            goto L2f
        L98:
            p042bi.o.z()
            throw r7
        L9c:
            return r3
    }
}
