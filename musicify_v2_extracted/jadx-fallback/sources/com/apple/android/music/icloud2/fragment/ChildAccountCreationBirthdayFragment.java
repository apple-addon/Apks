package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationBirthdayFragment;", "Lb9/b;", "<init>", "()V", "", "chosenDateMillis", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationBirthdayFragment extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43318e = 0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.util.Date f43319a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment f43320b;

        public a(java.util.Date r1, com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment r2) {
                r0 = this;
                r0.<init>()
                r0.f43319a = r1
                r0.f43320b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                r4 = r8
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r4.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L59
            L19:
                r8 = 2132018036(0x7f140374, float:1.9674367E38)
                java.lang.String r0 = O1.q.s(r4, r8)
                java.util.Date r8 = r7.f43319a
                if (r8 == 0) goto L27
                r9 = 1
            L25:
                r1 = r9
                goto L29
            L27:
                r9 = 0
                goto L25
            L29:
                r9 = -1993456807(0xffffffff892e4359, float:-2.0976155E-33)
                r4.P(r9)
                boolean r9 = r4.C(r8)
                com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment r7 = r7.f43320b
                boolean r2 = r4.O(r7)
                r9 = r9 | r2
                java.lang.Object r2 = r4.A()
                if (r9 != 0) goto L44
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r9) goto L4d
            L44:
                b9.h r2 = new b9.h
                r9 = 0
                r2.<init>(r8, r9, r7)
                r4.t(r2)
            L4d:
                r3 = r2
                oi.a r3 = (p308oi.a) r3
                r4.J()
                r2 = 0
                r5 = 0
                r6 = 4
                p011a9.o.a(r0, r1, r2, r3, r4, r5, r6)
            L59:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public ChildAccountCreationBirthdayFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r20, int r21) {
            r19 = this;
            r0 = r19
            r9 = r20
            r1 = 0
            r2 = 1
            r3 = -835266684(0xffffffffce36d784, float:-7.6689434E8)
            r9.P(r3)
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r4 = 487579432(0x1d0fdf28, float:1.9041261E-21)
            r9.P(r4)
            java.lang.Object r4 = r9.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            if (r4 != r5) goto L24
            b9.g r4 = new b9.g
            r4.<init>(r1)
            r9.t(r4)
        L24:
            oi.a r4 = (p308oi.a) r4
            r9.J()
            r6 = 48
            java.lang.Object r3 = L0.d.d(r3, r4, r9, r6)
            z0.t0 r3 = (p506z0.InterfaceC7000t0) r3
            java.lang.Object r4 = r3.getValue()
            java.lang.Long r4 = (java.lang.Long) r4
            r6 = 0
            if (r4 == 0) goto L44
            long r7 = r4.longValue()
            java.util.Date r4 = new java.util.Date
            r4.<init>(r7)
            goto L45
        L44:
            r4 = r6
        L45:
            r7 = 2132017510(0x7f140166, float:1.96733E38)
            java.lang.String r11 = O1.q.s(r9, r7)
            java.lang.Object r7 = r3.getValue()
            java.lang.Long r7 = (java.lang.Long) r7
            r8 = 487589962(0x1d10084a, float:1.9062527E-21)
            r9.P(r8)
            boolean r7 = r9.O(r7)
            boolean r8 = r9.O(r11)
            r7 = r7 | r8
            java.lang.Object r8 = r9.A()
            if (r7 != 0) goto L69
            if (r8 != r5) goto Ld3
        L69:
            b0.D1 r5 = new b0.D1
            r5.<init>(r3, r2)
            if (r4 == 0) goto Laf
            com.apple.android.music.AppleMusicApplication r3 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r3 = com.apple.android.music.AppleMusicApplication.a.a()
            android.content.ContentResolver r7 = r3.getContentResolver()
            java.lang.String r8 = "date_format"
            java.lang.String r7 = android.provider.Settings.System.getString(r7, r8)
            if (r7 == 0) goto L93
            int r8 = r7.length()
            if (r8 != 0) goto L89
            goto L93
        L89:
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.util.Locale r8 = java.util.Locale.getDefault()
            r3.<init>(r7, r8)
            goto La4
        L93:
            java.text.DateFormat r3 = android.text.format.DateFormat.getDateFormat(r3)
            if (r3 != 0) goto La4
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.lang.String r7 = "MM/dd/yyyy"
            java.util.Locale r8 = java.util.Locale.getDefault()
            r3.<init>(r7, r8)
        La4:
            java.lang.String r3 = r3.format(r4)
            java.lang.String r7 = "format(...)"
            kotlin.jvm.internal.l.f(r3, r7)
            r14 = r3
            goto Lb0
        Laf:
            r14 = r6
        Lb0:
            X.f r3 = new X.f
            r3.<init>(r0, r4, r5, r2)
            com.apple.android.music.settings2.model.b$b$b r10 = new com.apple.android.music.settings2.model.b$b$b
            r13 = 0
            r15 = 0
            r12 = 0
            r17 = 494(0x1ee, float:6.92E-43)
            r16 = r3
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            java.util.List r3 = Bd.c.l(r10)
            com.apple.android.music.settings2.model.b$a r5 = new com.apple.android.music.settings2.model.b$a
            r7 = 59
            r5.<init>(r6, r3, r6, r7)
            java.util.List r8 = Bd.c.l(r5)
            r9.t(r8)
        Ld3:
            java.util.List r8 = (java.util.List) r8
            r9.J()
            O0.i$a r3 = O0.i.a.f14365a
            r5 = 1065353216(0x3f800000, float:1.0)
            O0.i r3 = S.C2062f1.d(r3, r5)
            O0.e r5 = O0.c.a.f14339a
            m1.a0 r1 = S.C2076l.d(r5, r1)
            long r10 = r9.m()
            int r5 = java.lang.Long.hashCode(r10)
            z0.J0 r7 = r9.q()
            O0.i r3 = O0.h.c(r3, r9)
            o1.g$a r10 = p291o1.InterfaceC5563g.f66765I
            r10.getClass()
            o1.E$a r10 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r11 = r9.k()
            if (r11 == 0) goto L165
            r9.G()
            boolean r6 = r9.g()
            if (r6 == 0) goto L110
            r9.H(r10)
            goto L113
        L110:
            r9.r()
        L113:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r1, r6, r9)
            o1.g$a$e r1 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r7, r1, r9)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r1, r5)
            o1.g$a$a r1 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r1)
            o1.g$a$d r1 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r3, r1, r9)
            ai.t r1 = r0.f35463b
            java.lang.Object r1 = r1.getValue()
            ja.E0 r1 = (p202ja.E0) r1
            r3 = 2132017512(0x7f140168, float:1.9673305E38)
            java.lang.String r3 = O1.q.s(r9, r3)
            H0.h r7 = p033b9.B.f35402a
            com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment$a r5 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment$a
            r5.<init>(r4, r0)
            r0 = -536710014(0xffffffffe0027482, float:-3.7601125E19)
            H0.h r0 = H0.i.c(r0, r2, r5, r9)
            r5 = 0
            r6 = 0
            r2 = 0
            r4 = r3
            r3 = 0
            r10 = 113246208(0x6c00000, float:7.2222373E-35)
            r11 = 108(0x6c, float:1.51E-43)
            r18 = r8
            r8 = r0
            r0 = r18
            Sb.C2253o2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r20.u()
            r20.J()
            return
        L165:
            Nj.K.g()
            throw r6
    }
}
