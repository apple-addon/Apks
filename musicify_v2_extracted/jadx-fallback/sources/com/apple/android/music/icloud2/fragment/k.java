package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f43460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment f43461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse f43462d;

    public k(p506z0.InterfaceC7000t0<java.lang.String> r1, boolean r2, com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r3, com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r4) {
            r0 = this;
            r0.<init>()
            r0.f43459a = r1
            r0.f43460b = r2
            r0.f43461c = r3
            r0.f43462d = r4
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
            goto La2
        L29:
            int r1 = com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment.f43411f
            z0.t0<java.lang.String> r1 = r0.f43459a
            java.lang.Object r2 = r1.getValue()
            java.lang.String r2 = (java.lang.String) r2
            r3 = -1091487297(0xffffffffbef139bf, float:-0.4711437)
            r13.P(r3)
            boolean r3 = r13.O(r1)
            java.lang.Object r4 = r13.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != 0) goto L47
            if (r4 != r5) goto L50
        L47:
            b9.W r4 = new b9.W
            r3 = 0
            r4.<init>(r1, r3)
            r13.t(r4)
        L50:
            r3 = r4
            oi.l r3 = (p308oi.l) r3
            r13.J()
            boolean r4 = r0.f43460b
            if (r4 == 0) goto L5e
            r4 = 2132018486(0x7f140536, float:1.967528E38)
            goto L61
        L5e:
            r4 = 2132018487(0x7f140537, float:1.9675282E38)
        L61:
            java.lang.String r7 = O1.q.s(r13, r4)
            r4 = -1091472181(0xffffffffbef174cb, float:-0.47159418)
            r13.P(r4)
            com.apple.android.music.icloud2.fragment.ICloudCVVVerificationFragment r4 = r0.f43461c
            boolean r6 = r13.O(r4)
            com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse r0 = r0.f43462d
            boolean r8 = r13.C(r0)
            r6 = r6 | r8
            boolean r8 = r13.O(r1)
            r6 = r6 | r8
            java.lang.Object r8 = r13.A()
            if (r6 != 0) goto L85
            if (r8 != r5) goto L8d
        L85:
            b9.X r8 = new b9.X
            r8.<init>(r4, r0, r1)
            r13.t(r8)
        L8d:
            r11 = r8
            oi.a r11 = (p308oi.a) r11
            r13.J()
            r15 = 0
            r16 = 1116(0x45c, float:1.564E-42)
            r4 = 0
            r5 = 0
            r6 = 0
            r8 = 0
            r9 = 3
            r10 = 7
            r12 = 0
            r14 = 113246208(0x6c00000, float:7.2222373E-35)
            p011a9.s.c(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        La2:
            kotlin.Unit r0 = kotlin.Unit.f62964a
            return r0
    }
}
