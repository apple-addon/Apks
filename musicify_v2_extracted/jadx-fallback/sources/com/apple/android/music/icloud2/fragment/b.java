package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.A f43444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.AddNewMemberFragment f43445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0 f43446c;

    public b(T0.A r1, com.apple.android.music.icloud2.fragment.AddNewMemberFragment r2, p506z0.InterfaceC7000t0 r3) {
            r0 = this;
            r0.<init>()
            r0.f43444a = r1
            r0.f43445b = r2
            r0.f43446c = r3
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
            if (r1 != r2) goto L29
            boolean r1 = r13.j()
            if (r1 != 0) goto L24
            goto L29
        L24:
            r13.I()
            goto Lab
        L29:
            O0.i$a r1 = O0.i.a.f14365a
            T0.A r2 = r0.f43444a
            O0.i r5 = T0.D.a(r1, r2)
            int r1 = com.apple.android.music.icloud2.fragment.AddNewMemberFragment.f43284g
            z0.t0 r1 = r0.f43446c
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.icloud2.model.AddNewMemberViewModel$c r2 = (com.apple.android.music.icloud2.model.AddNewMemberViewModel.c) r2
            java.lang.String r2 = r2.f43469a
            com.apple.android.music.icloud2.fragment.AddNewMemberFragment r0 = r0.f43445b
            com.apple.android.music.icloud2.model.AddNewMemberViewModel r8 = r0.A1()
            r3 = -1415612382(0xffffffffab9f7822, float:-1.1330973E-12)
            r13.P(r3)
            boolean r3 = r13.C(r8)
            java.lang.Object r4 = r13.A()
            z0.n$a$a r14 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L57
            if (r4 != r14) goto L68
        L57:
            com.apple.android.music.icloud2.fragment.a r6 = new com.apple.android.music.icloud2.fragment.a
            java.lang.String r11 = "search(Ljava/lang/String;)V"
            r12 = 0
            r7 = 1
            java.lang.Class<com.apple.android.music.icloud2.model.AddNewMemberViewModel> r9 = com.apple.android.music.icloud2.model.AddNewMemberViewModel.class
            java.lang.String r10 = "search"
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r13.t(r6)
            r4 = r6
        L68:
            vi.g r4 = (p445vi.g) r4
            r13.J()
            r3 = 2132018491(0x7f14053b, float:1.967529E38)
            java.lang.String r7 = O1.q.s(r13, r3)
            r3 = r4
            oi.l r3 = (p308oi.l) r3
            r4 = -1415599434(0xffffffffab9faab6, float:-1.1345011E-12)
            r13.P(r4)
            boolean r4 = r13.O(r1)
            boolean r6 = r13.C(r0)
            r4 = r4 | r6
            java.lang.Object r6 = r13.A()
            if (r4 != 0) goto L8e
            if (r6 != r14) goto L97
        L8e:
            androidx.work.impl.utils.b r6 = new androidx.work.impl.utils.b
            r4 = 1
            r6.<init>(r0, r4, r1)
            r13.t(r6)
        L97:
            r11 = r6
            oi.a r11 = (p308oi.a) r11
            r13.J()
            r15 = 0
            r16 = 1108(0x454, float:1.553E-42)
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 6
            r10 = 7
            r12 = 0
            r14 = 113246208(0x6c00000, float:7.2222373E-35)
            p011a9.s.c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lab:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
