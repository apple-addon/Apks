package com.apple.android.music.collection2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements p308oi.q<O1.f, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f39818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.collection2.fragment.AlbumPageFragment f39819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ B7.e f39820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p397t7.e f39821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ U.L f39822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p268mh.C5525w f39823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f39825h;

    public y(boolean r1, com.apple.android.music.collection2.fragment.AlbumPageFragment r2, B7.e r3, p397t7.e r4, U.L r5, p268mh.C5525w r6, p506z0.InterfaceC7000t0 r7, p506z0.InterfaceC7000t0 r8) {
            r0 = this;
            r0.<init>()
            r0.f39818a = r1
            r0.f39819b = r2
            r0.f39820c = r3
            r0.f39821d = r4
            r0.f39822e = r5
            r0.f39823f = r6
            r0.f39824g = r7
            r0.f39825h = r8
            return
    }

    @Override // p308oi.q
    public final kotlin.Unit invoke(O1.f r12, p506z0.InterfaceC6988n r13, java.lang.Integer r14) {
            r11 = this;
            r0 = 2
            O1.f r12 = (O1.f) r12
            float r7 = r12.f14397a
            r4 = r13
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Number r14 = (java.lang.Number) r14
            int r12 = r14.intValue()
            r13 = r12 & 6
            if (r13 != 0) goto L1c
            boolean r13 = r4.d(r7)
            if (r13 == 0) goto L1a
            r13 = 4
            goto L1b
        L1a:
            r13 = r0
        L1b:
            r12 = r12 | r13
        L1c:
            r13 = r12 & 19
            r14 = 18
            if (r13 != r14) goto L2e
            boolean r13 = r4.j()
            if (r13 != 0) goto L29
            goto L2e
        L29:
            r4.I()
            goto Lee
        L2e:
            com.apple.android.music.collection2.fragment.AlbumPageFragment r1 = r11.f39819b
            boolean r13 = r11.f39818a
            r14 = 0
            if (r13 == 0) goto L6e
            r13 = 401798672(0x17f2f610, float:1.5700998E-24)
            r4.P(r13)
            int r13 = com.apple.android.music.collection2.fragment.AlbumPageFragment.f39671k
            z0.t0 r13 = r11.f39824g
            java.lang.Object r13 = r13.getValue()
            A7.a r13 = (A7.a) r13
            boolean r0 = r13 instanceof A7.a.C0004a
            if (r0 == 0) goto L4c
            r14 = r13
            A7.a$a r14 = (A7.a.C0004a) r14
        L4c:
            r3 = r14
            z0.t0 r13 = r11.f39825h
            java.lang.Object r13 = r13.getValue()
            java.util.List r13 = (java.util.List) r13
            int r12 = r12 << 15
            r14 = 458752(0x70000, float:6.42848E-40)
            r10 = r12 & r14
            U.L r6 = r11.f39822e
            mh.w r8 = r11.f39823f
            B7.e r2 = r11.f39820c
            t7.e r5 = r11.f39821d
            r9 = r4
            r4 = r13
            r1.w1(r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r4 = r9
            r4.J()
            goto Lee
        L6e:
            z0.C0 r11 = r1.f39679h
            java.lang.Object r12 = r11.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.h r12 = (com.apple.android.music.collection.mediaapi.viewmodel.h) r12
            com.apple.android.music.collection.mediaapi.viewmodel.h r13 = com.apple.android.music.collection.mediaapi.viewmodel.h.CONTENT_NOT_AVAILABLE
            if (r12 != r13) goto L98
            r11 = 402449610(0x17fce4ca, float:1.6342873E-24)
            r4.P(r11)
            r11 = 2132019926(0x7f140ad6, float:1.96782E38)
            java.lang.String r1 = O1.q.s(r4, r11)
            r11 = 2132019928(0x7f140ad8, float:1.9678205E38)
            java.lang.String r2 = O1.q.s(r4, r11)
            r3 = 0
            r5 = 0
            r6 = 4
            Sb.C2189f1.c(r1, r2, r3, r4, r5, r6)
            r4.J()
            goto Lee
        L98:
            java.lang.Object r11 = r11.getValue()
            com.apple.android.music.collection.mediaapi.viewmodel.h r11 = (com.apple.android.music.collection.mediaapi.viewmodel.h) r11
            if (r11 == 0) goto Le0
            r11 = 402834847(0x1802c59f, float:1.690188E-24)
            r4.P(r11)
            r11 = 2132019075(0x7f140783, float:1.9676475E38)
            java.lang.String r11 = O1.q.s(r4, r11)
            r12 = 2132019073(0x7f140781, float:1.967647E38)
            java.lang.String r2 = O1.q.s(r4, r12)
            r12 = -1511016528(0xffffffffa5efb7b0, float:-4.1584363E-16)
            r4.P(r12)
            boolean r12 = r4.C(r1)
            java.lang.Object r13 = r4.A()
            if (r12 != 0) goto Lc8
            z0.n$a$a r12 = p506z0.InterfaceC6988n.a.f86081a
            if (r13 != r12) goto Ld0
        Lc8:
            N5.S r13 = new N5.S
            r13.<init>(r1, r0)
            r4.t(r13)
        Ld0:
            r3 = r13
            oi.a r3 = (p308oi.a) r3
            r4.J()
            r5 = 0
            r6 = 0
            r1 = r11
            Sb.C2189f1.c(r1, r2, r3, r4, r5, r6)
            r4.J()
            goto Lee
        Le0:
            r11 = 403388414(0x180b37fe, float:1.7993598E-24)
            r4.P(r11)
            r11 = 0
            r12 = 1
            Sb.E1.a(r14, r4, r11, r12)
            r4.J()
        Lee:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
