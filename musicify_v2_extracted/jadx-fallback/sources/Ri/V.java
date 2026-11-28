package Ri;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class V extends Hi.AbstractC1206e {
    public final Qi.i l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Ui.x f18365x;

    public V(Qi.i r11, Ui.x r12, int r13, Ei.InterfaceC1079l r14) {
            r10 = this;
            java.lang.String r0 = "javaTypeParameter"
            kotlin.jvm.internal.l.g(r12, r0)
            Qi.c r0 = r11.f15907a
            tj.c r2 = r0.f15874a
            Qi.f r4 = new Qi.f
            r1 = 0
            r4.<init>(r11, r12, r1)
            dj.f r5 = r12.getName()
            uj.p0 r6 = p426uj.p0.INVARIANT
            r7 = 0
            Ei.e0$a r9 = r0.f15885m
            r1 = r10
            r8 = r13
            r3 = r14
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.l = r11
            r1.f18365x = r12
            return
    }

    @Override // Hi.AbstractC1215n
    public final java.util.List<p426uj.AbstractC6333z> M0(java.util.List<? extends p426uj.AbstractC6333z> r12) {
            r11 = this;
            Qi.i r3 = r11.l
            Qi.c r0 = r3.f15907a
            Vi.Y r6 = r0.f15890r
            r6.getClass()
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.ArrayList r10 = new java.util.ArrayList
            r0 = 10
            int r0 = p042bi.p.A(r12, r0)
            r10.<init>(r0)
            java.util.Iterator r12 = r12.iterator()
        L1a:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L57
            java.lang.Object r0 = r12.next()
            r7 = r0
            uj.z r7 = (p426uj.AbstractC6333z) r7
            Vi.W r0 = Vi.W.f24280a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.l.g(r7, r1)
            r1 = 0
            boolean r0 = p426uj.m0.c(r7, r0, r1)
            if (r0 == 0) goto L39
            r1 = r11
            r4 = r6
            r6 = r7
            goto L50
        L39:
            Vi.a0 r0 = new Vi.a0
            Ni.b r4 = Ni.EnumC1676b.TYPE_PARAMETER_BOUNDS
            r5 = 0
            r2 = 0
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r4 = r6
            r6 = r7
            bi.x r7 = p042bi.x.f36258a
            r9 = 0
            r8 = 0
            r5 = r0
            uj.z r7 = r4.b(r5, r6, r7, r8, r9)
            if (r7 != 0) goto L51
        L50:
            r7 = r6
        L51:
            r10.add(r7)
            r11 = r1
            r6 = r4
            goto L1a
        L57:
            return r10
    }

    @Override // Hi.AbstractC1215n
    public final void N0(p426uj.AbstractC6333z r1) {
            r0 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // Hi.AbstractC1215n
    public final java.util.List<p426uj.AbstractC6333z> O0() {
            r8 = this;
            Ui.x r0 = r8.f18365x
            java.util.Collection r0 = r0.getUpperBounds()
            boolean r1 = r0.isEmpty()
            Qi.i r2 = r8.l
            if (r1 == 0) goto L2b
            Qi.c r8 = r2.f15907a
            Hi.N r8 = r8.f15887o
            Bi.m r8 = r8.f6405d
            uj.H r8 = r8.e()
            Qi.c r0 = r2.f15907a
            Hi.N r0 = r0.f15887o
            Bi.m r0 = r0.f6405d
            uj.H r0 = r0.p()
            uj.o0 r8 = p426uj.C.a(r8, r0)
            java.util.List r8 = Bd.c.l(r8)
            return r8
        L2b:
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 10
            int r3 = p042bi.p.A(r0, r3)
            r1.<init>(r3)
            java.util.Iterator r0 = r0.iterator()
        L3c:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L5a
            java.lang.Object r3 = r0.next()
            Ui.j r3 = (Ui.j) r3
            Si.d r4 = r2.f15910d
            uj.l0 r5 = p426uj.l0.COMMON
            r6 = 0
            r7 = 3
            Si.a r5 = com.apple.android.music.library3.X0.h(r5, r6, r8, r7)
            uj.z r3 = r4.d(r3, r5)
            r1.add(r3)
            goto L3c
        L5a:
            return r1
    }
}
