package com.apple.android.music.settings2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.util.List<Sa.e0> f49548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F7.C1126e f49549b;

    public i(java.util.List r1, F7.C1126e r2) {
            r0 = this;
            r0.<init>()
            r0.f49548a = r1
            r0.f49549b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r20, p506z0.InterfaceC6988n r21, java.lang.Integer r22) {
            r19 = this;
            r0 = r19
            r1 = r20
            S.A r1 = (S.A) r1
            r12 = r21
            z0.n r12 = (p506z0.InterfaceC6988n) r12
            r2 = r22
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$GroupedSection"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L29
            boolean r1 = r12.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r12.I()
            goto Laa
        L29:
            java.util.List<Sa.e0> r1 = r0.f49548a
            r2 = r1
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r15 = r2.iterator()
            r2 = 0
            r3 = r2
        L34:
            boolean r4 = r15.hasNext()
            if (r4 == 0) goto Laa
            java.lang.Object r4 = r15.next()
            int r16 = r3 + 1
            if (r3 < 0) goto La5
            Sa.e0 r4 = (Sa.e0) r4
            r5 = r3
            java.lang.String r3 = r4.f19284b
            r6 = 1222032581(0x48d6bcc5, float:439782.16)
            r12.P(r6)
            F7.e r6 = r0.f49549b
            boolean r7 = r12.O(r6)
            boolean r8 = r12.O(r4)
            r7 = r7 | r8
            java.lang.Object r8 = r12.A()
            if (r7 != 0) goto L62
            z0.n$a$a r7 = p506z0.InterfaceC6988n.a.f86081a
            if (r8 != r7) goto L6b
        L62:
            com.apple.android.music.collection2.fragment.c r8 = new com.apple.android.music.collection2.fragment.c
            r7 = 2
            r8.<init>(r6, r7, r4)
            r12.t(r8)
        L6b:
            r9 = r8
            oi.a r9 = (p308oi.a) r9
            r12.J()
            r13 = 27648(0x6c00, float:3.8743E-41)
            r14 = 865(0x361, float:1.212E-42)
            r6 = r2
            r2 = 0
            java.lang.String r4 = r4.f19285c
            r7 = r5
            r5 = 1
            r8 = r6
            r6 = 1
            r10 = r7
            r7 = 0
            r11 = r8
            r8 = 0
            r17 = r10
            r10 = 0
            r18 = r11
            r11 = 0
            r0 = r17
            Sb.S4.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r2 = 30202585(0x1ccdad9, float:7.5251796E-38)
            r12.P(r2)
            int r2 = p042bi.o.s(r1)
            r6 = 0
            if (r0 == r2) goto L9c
            com.apple.android.music.settings2.fragment.AccountSettingsSubscriptionFragmentKt.d(r12, r6)
        L9c:
            r12.J()
            r0 = r19
            r2 = r6
            r3 = r16
            goto L34
        La5:
            p042bi.o.z()
            r0 = 0
            throw r0
        Laa:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
