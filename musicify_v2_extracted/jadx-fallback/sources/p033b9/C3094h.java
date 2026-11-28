package p033b9;

/* JADX INFO: renamed from: b9.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3094h implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f35527c;

    public /* synthetic */ C3094h(Nj.G r2, p308oi.l r3) {
            r1 = this;
            r0 = 1
            r1.f35525a = r0
            r1.<init>()
            r1.f35526b = r2
            gi.i r3 = (p150gi.i) r3
            r1.f35527c = r3
            return
    }

    public /* synthetic */ C3094h(java.lang.Object r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f35525a = r2
            r0.f35526b = r1
            r0.f35527c = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r11 = this;
            r0 = 1
            java.lang.Object r1 = r11.f35527c
            java.lang.Object r2 = r11.f35526b
            int r11 = r11.f35525a
            switch(r11) {
                case 0: goto L41;
                case 1: goto L2f;
                default: goto La;
            }
        La:
            z0.t0 r2 = (p506z0.InterfaceC7000t0) r2
            java.lang.Object r11 = r2.getValue()
            java.util.Map r11 = (java.util.Map) r11
            D7.p$b r1 = (D7.p.b) r1
            D7.h r0 = r1.f2734a
            java.lang.String r1 = "trackStates"
            kotlin.jvm.internal.l.g(r11, r1)
            java.lang.String r1 = "item"
            kotlin.jvm.internal.l.g(r0, r1)
            D7.n r0 = r0.f2693c
            java.lang.String r0 = r0.f2711a
            java.lang.Object r11 = r11.get(r0)
            D7.u r11 = (D7.u) r11
            if (r11 != 0) goto L2e
            D7.u$b r11 = D7.u.b.f2752a
        L2e:
            return r11
        L2f:
            Nj.I r11 = Nj.I.UNDISPATCHED
            p0.x0 r3 = new p0.x0
            gi.i r1 = (p150gi.i) r1
            r4 = 0
            r3.<init>(r1, r4)
            Nj.G r2 = (Nj.G) r2
            Nj.C1699g.c(r2, r4, r11, r3, r0)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L41:
            java.util.Date r2 = (java.util.Date) r2
            if (r2 == 0) goto Le0
            int r11 = com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment.f43318e
            com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment r1 = (com.apple.android.music.icloud2.fragment.ChildAccountCreationBirthdayFragment) r1
            com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r11 = r1.y1()
            if (r11 == 0) goto L63
            java.text.SimpleDateFormat r3 = new java.text.SimpleDateFormat
            java.lang.String r4 = "yyyy/MM/dd"
            java.util.Locale r5 = java.util.Locale.ROOT
            r3.<init>(r4, r5)
            java.lang.String r3 = r3.format(r2)
            java.lang.String r4 = "format(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            r11.birthday = r3
        L63:
            java.util.GregorianCalendar r11 = new java.util.GregorianCalendar
            r11.<init>()
            java.util.Calendar r3 = java.util.Calendar.getInstance()
            r3.setTime(r2)
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            int r4 = r2.get(r0)
            int r5 = r3.get(r0)
            int r4 = r4 - r5
            r5 = 6
            int r6 = r2.get(r5)
            int r7 = r2.get(r0)
            boolean r7 = r11.isLeapYear(r7)
            r8 = 2
            if (r7 == 0) goto L94
            int r2 = r2.get(r8)
            if (r2 <= r0) goto L94
            int r6 = r6 + (-1)
        L94:
            int r2 = r3.get(r5)
            int r5 = r3.get(r0)
            boolean r11 = r11.isLeapYear(r5)
            if (r11 == 0) goto Laa
            int r11 = r3.get(r8)
            if (r11 <= r0) goto Laa
            int r2 = r2 + (-1)
        Laa:
            if (r6 >= r2) goto Lae
            int r4 = r4 + (-1)
        Lae:
            if (r4 < 0) goto Lca
            com.apple.android.music.common.viewmodel.FamilyViewModel r11 = r1.t1()
            int r11 = r11.getMaximumChildAge()
            if (r4 >= r11) goto Lca
            O4.w r5 = E1.M.g(r1)
            r8 = 0
            r9 = 0
            r6 = 2131362759(0x7f0a03c7, float:1.8345308E38)
            r7 = 0
            r10 = 14
            M9.p.p(r5, r6, r7, r8, r9, r10)
            goto Le0
        Lca:
            r11 = 2132018366(0x7f1404be, float:1.9675037E38)
            java.lang.String r11 = r1.getString(r11)
            r2 = 2132018365(0x7f1404bd, float:1.9675035E38)
            java.lang.String r2 = r1.getString(r2)
            Ba.k0 r3 = new Ba.k0
            r3.<init>(r0)
            r1.w1(r11, r2, r3)
        Le0:
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
    }
}
