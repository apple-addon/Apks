package Vb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class Y implements p308oi.q<S.InterfaceC2052c0, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f23843a;

    public Y(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f23843a = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.InterfaceC2052c0 r29, p506z0.InterfaceC6988n r30, java.lang.Integer r31) {
            r28 = this;
            r0 = r29
            S.c0 r0 = (S.InterfaceC2052c0) r0
            r1 = r30
            z0.n r1 = (p506z0.InterfaceC6988n) r1
            r2 = r31
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$FlowRow"
            kotlin.jvm.internal.l.g(r0, r3)
            r0 = r2 & 17
            r2 = 16
            if (r0 != r2) goto L21
            boolean r0 = r1.j()
            if (r0 != 0) goto L24
        L21:
            r0 = r28
            goto L29
        L24:
            r1.I()
            goto L118
        L29:
            java.util.ArrayList r0 = r0.f23843a
            java.util.Iterator r0 = r0.iterator()
        L2f:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L118
            java.lang.Object r2 = r0.next()
            java.lang.String r2 = (java.lang.String) r2
            Gj.n r3 = p456wa.M.f81949b
            boolean r3 = r3.a(r2)
            if (r3 == 0) goto L54
            r3 = 78768006(0x4b1e786, float:4.182512E-36)
            r1.P(r3)
            r3 = 0
            Vb.X.f(r2, r1, r3)
            r1.J()
            r22 = r1
            goto L114
        L54:
            r3 = 78841228(0x4b3058c, float:4.208779E-36)
            r1.P(r3)
            m1.o r3 = com.apple.android.music.utils.ExtensionsKt.f51081a
            java.util.Locale r3 = java.util.Locale.getDefault()
            java.lang.String r4 = "locale"
            kotlin.jvm.internal.l.g(r3, r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            android.icu.text.BreakIterator r3 = android.icu.text.BreakIterator.getWordInstance(r3)
            r3.setText(r2)
            int r5 = r3.first()
            int r6 = r3.next()
        L79:
            r27 = r6
            r6 = r5
            r5 = r27
            r7 = -1
            if (r5 == r7) goto Lc1
            java.lang.String r6 = r2.substring(r6, r5)
            java.lang.String r7 = "substring(...)"
            kotlin.jvm.internal.l.f(r6, r7)
            boolean r7 = r4.isEmpty()
            if (r7 != 0) goto Lb9
            int r7 = r2.length()
            if (r5 != r7) goto Lb9
            int r7 = r6.length()
            r8 = 1
            if (r7 != r8) goto Lb9
            java.lang.Object r7 = p042bi.v.l0(r4)
            java.lang.String r7 = (java.lang.String) r7
            p042bi.s.N(r4)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r7)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            r4.add(r6)
            goto Lbc
        Lb9:
            r4.add(r6)
        Lbc:
            int r6 = r3.next()
            goto L79
        Lc1:
            java.util.Iterator r26 = r4.iterator()
        Lc5:
            boolean r2 = r26.hasNext()
            if (r2 == 0) goto L10f
            java.lang.Object r2 = r26.next()
            java.lang.String r2 = (java.lang.String) r2
            z0.E1 r3 = Rb.n.f17010e
            java.lang.Object r3 = r1.y(r3)
            bc.g r3 = (p036bc.g) r3
            g8.a r3 = r3.f35699b
            z1.X r21 = r3.d(r1)
            z0.E1 r3 = Rb.n.f17009d
            java.lang.Object r3 = r1.y(r3)
            bc.a r3 = (p036bc.a) r3
            long r3 = r3.f35614A
            r24 = 0
            r25 = 131066(0x1fffa, float:1.83663E-40)
            r22 = r1
            r1 = r2
            r2 = 0
            r5 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r23 = 0
            p446w0.S5.b(r1, r2, r3, r5, r7, r8, r9, r10, r12, r13, r14, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25)
            r1 = r22
            goto Lc5
        L10f:
            r22 = r1
            r22.J()
        L114:
            r1 = r22
            goto L2f
        L118:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
