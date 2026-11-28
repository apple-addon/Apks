package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment f43464b;

    public l(com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1, p506z0.InterfaceC7000t0 r2) {
            r0 = this;
            r0.<init>()
            r0.f43463a = r2
            r0.f43464b = r1
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(S.A r18, p506z0.InterfaceC6988n r19, java.lang.Integer r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            S.A r1 = (S.A) r1
            r13 = r19
            z0.n r13 = (p506z0.InterfaceC6988n) r13
            r2 = r20
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            java.lang.String r3 = "$this$PreferenceCard"
            kotlin.jvm.internal.l.g(r1, r3)
            r1 = r2 & 17
            r2 = 16
            if (r1 != r2) goto L28
            boolean r1 = r13.j()
            if (r1 != 0) goto L24
            goto L28
        L24:
            r13.I()
            goto L93
        L28:
            int r1 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
            z0.t0<java.lang.String> r1 = r0.f43463a
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r3 = -1644761442(0xffffffff9df6ee9e, float:-6.5362382E-21)
            r13.P(r3)
            boolean r3 = r13.O(r1)
            java.lang.Object r4 = r13.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L46
            if (r4 != r5) goto L4f
        L46:
            K.P r4 = new K.P
            r3 = 3
            r4.<init>(r1, r3)
            r13.t(r4)
        L4f:
            r3 = r4
            oi.l r3 = (p308oi.l) r3
            r13.J()
            r4 = 2132018342(0x7f1404a6, float:1.9674988E38)
            java.lang.String r7 = O1.q.s(r13, r4)
            r4 = -1644751957(0xffffffff9df713ab, float:-6.540069E-21)
            r13.P(r4)
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r0 = r0.f43464b
            boolean r4 = r13.O(r0)
            boolean r6 = r13.O(r1)
            r4 = r4 | r6
            java.lang.Object r6 = r13.A()
            if (r4 != 0) goto L75
            if (r6 != r5) goto L7e
        L75:
            b9.e0 r6 = new b9.e0
            r4 = 0
            r6.<init>(r0, r1, r4)
            r13.t(r6)
        L7e:
            r11 = r6
            oi.a r11 = (p308oi.a) r11
            r13.J()
            r15 = 0
            r16 = 1052(0x41c, float:1.474E-42)
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 1
            r9 = 7
            r10 = 7
            r12 = 0
            r14 = 114819072(0x6d80000, float:8.125017E-35)
            p011a9.s.c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L93:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
