package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43454b;

    public g(p506z0.InterfaceC7000t0<java.lang.String> r1, p506z0.InterfaceC7000t0<java.lang.String> r2) {
            r0 = this;
            r0.<init>()
            r0.f43453a = r1
            r0.f43454b = r2
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r19, p506z0.InterfaceC6988n r20, java.lang.Integer r21) {
            r18 = this;
            r0 = r18
            r1 = 0
            r2 = r19
            S.A r2 = (S.A) r2
            r14 = r20
            z0.n r14 = (p506z0.InterfaceC6988n) r14
            r3 = r21
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r4 = "$this$PreferenceCard"
            kotlin.jvm.internal.l.g(r2, r4)
            r2 = r3 & 17
            r3 = 16
            if (r2 != r3) goto L2a
            boolean r2 = r14.j()
            if (r2 != 0) goto L25
            goto L2a
        L25:
            r14.I()
            goto Lb3
        L2a:
            int r2 = com.apple.android.music.icloud2.fragment.ChildAccountCreationPasswordFragment.f43342f
            z0.t0<java.lang.String> r2 = r0.f43453a
            java.lang.Object r3 = r2.getValue()
            java.lang.String r3 = (java.lang.String) r3
            r4 = -1995809834(0xffffffff890a5bd6, float:-1.6654327E-33)
            r14.P(r4)
            boolean r4 = r14.O(r2)
            java.lang.Object r5 = r14.A()
            z0.n$a$a r6 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != 0) goto L48
            if (r5 != r6) goto L51
        L48:
            Sa.L r5 = new Sa.L
            r4 = 1
            r5.<init>(r2, r4)
            r14.t(r5)
        L51:
            r4 = r5
            oi.l r4 = (p308oi.l) r4
            r14.J()
            r2 = 2132018342(0x7f1404a6, float:1.9674988E38)
            java.lang.String r8 = O1.q.s(r14, r2)
            r16 = 0
            r17 = 1820(0x71c, float:2.55E-42)
            r5 = 0
            r2 = r6
            r6 = 0
            r7 = 0
            r9 = 1
            r10 = 7
            r11 = 0
            r12 = 0
            r13 = 0
            r15 = 14155776(0xd80000, float:1.9836467E-38)
            p011a9.s.c(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            p011a9.s.b(r14, r1)
            z0.t0<java.lang.String> r0 = r0.f43454b
            java.lang.Object r3 = r0.getValue()
            java.lang.String r3 = (java.lang.String) r3
            r4 = -1995797827(0xffffffff890a8abd, float:-1.667638E-33)
            r14.P(r4)
            boolean r4 = r14.O(r0)
            java.lang.Object r5 = r14.A()
            if (r4 != 0) goto L8d
            if (r5 != r2) goto L95
        L8d:
            b9.q r5 = new b9.q
            r5.<init>(r0, r1)
            r14.t(r5)
        L95:
            r4 = r5
            oi.l r4 = (p308oi.l) r4
            r14.J()
            r0 = 2132018038(0x7f140376, float:1.9674371E38)
            java.lang.String r8 = O1.q.s(r14, r0)
            r16 = 0
            r17 = 1564(0x61c, float:2.192E-42)
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 1
            r10 = 7
            r11 = 7
            r12 = 0
            r13 = 0
            r15 = 114819072(0x6d80000, float:8.125017E-35)
            p011a9.s.c(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        Lb3:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
