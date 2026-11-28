package com.apple.android.music.library.fragments;

/* JADX INFO: renamed from: com.apple.android.music.library.fragments.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3622e implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f43995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f43996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f43997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f43998e;

    public /* synthetic */ C3622e(com.apple.android.music.library.LibraryDetailsViewModel r2, p308oi.l r3, p308oi.a r4, p308oi.l r5) {
            r1 = this;
            r0 = 0
            r1.f43994a = r0
            r1.<init>()
            r1.f43996c = r2
            r1.f43997d = r3
            r1.f43995b = r4
            r1.f43998e = r5
            return
    }

    public /* synthetic */ C3622e(p308oi.a r2, Aa.f r3, p251m0.q r4, p251m0.L r5) {
            r1 = this;
            r0 = 1
            r1.f43994a = r0
            r1.<init>()
            r1.f43995b = r2
            r1.f43996c = r3
            r1.f43997d = r4
            r1.f43998e = r5
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            java.lang.Object r0 = r8.f43998e
            java.lang.Object r1 = r8.f43997d
            r2 = 1
            java.lang.Object r3 = r8.f43996c
            oi.a r4 = r8.f43995b
            r5 = 4
            int r8 = r8.f43994a
            switch(r8) {
                case 0: goto L31;
                default: goto Lf;
            }
        Lf:
            e0.g r9 = (p090e0.g) r9
            r4.invoke()
            Aa.f r3 = (Aa.f) r3
            if (r3 == 0) goto L22
            java.lang.Object r8 = r3.invoke()
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r2 = r8.booleanValue()
        L22:
            if (r2 == 0) goto L27
            r9.close()
        L27:
            m0.q r1 = (p251m0.q) r1
            m0.L r0 = (p251m0.L) r0
            r1.w(r0)
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
        L31:
            U.E r9 = (U.E) r9
            java.lang.String r8 = "$this$LazyColumnBottomSheet"
            kotlin.jvm.internal.l.g(r9, r8)
            com.apple.android.music.library.fragments.h r8 = com.apple.android.music.library.fragments.C3625h.f44011a
            z0.C0 r8 = com.apple.android.music.library.fragments.C3625h.f44012b
            java.lang.Object r8 = r8.getValue()
            java.lang.Integer r8 = (java.lang.Integer) r8
            com.apple.android.music.library.LibraryDetailsViewModel r3 = (com.apple.android.music.library.LibraryDetailsViewModel) r3
            if (r8 != 0) goto L47
            goto L86
        L47:
            int r8 = r8.intValue()
            r6 = 2131361899(0x7f0a006b, float:1.8343563E38)
            if (r8 != r6) goto L86
            r8 = 100
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r6 = 101(0x65, float:1.42E-43)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            java.lang.Integer[] r0 = new java.lang.Integer[]{r0, r7}
            boolean r3 = r3.isOnlyFavoriteFilterActive()
            if (r3 == 0) goto L67
            r8 = r6
        L67:
            Aa.l r3 = new Aa.l
            oi.l r1 = (p308oi.l) r1
            r6 = 3
            r3.<init>(r1, r6, r4)
            Sb.k0 r1 = new Sb.k0
            r1.<init>(r0, r5)
            com.apple.android.music.library.fragments.j r4 = new com.apple.android.music.library.fragments.j
            r4.<init>(r0, r3, r8)
            H0.h r8 = new H0.h
            r0 = 874746112(0x34239100, float:1.5233309E-7)
            r8.<init>(r0, r4, r2)
            r0 = 2
            U.E.d(r9, r0, r1, r8, r5)
            goto Lca
        L86:
            java.util.List r8 = r3.getAvailableSortOptions()
            java.lang.String r1 = "getAvailableSortOptions(...)"
            kotlin.jvm.internal.l.f(r8, r1)
            int r1 = r3.getSortOrderPosition()
            Oa.d[] r3 = Oa.d.values()
            int r1 = r1 - r2
            r6 = 0
            int r1 = java.lang.Math.max(r1, r6)
            int r6 = r3.length
            int r6 = r6 - r2
            int r1 = java.lang.Math.min(r1, r6)
            r1 = r3[r1]
            java.lang.String r3 = "valueOf(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            Aa.m r3 = new Aa.m
            oi.l r0 = (p308oi.l) r0
            r3.<init>(r0, r5, r4)
            int r0 = r8.size()
            Sb.j0 r4 = new Sb.j0
            r4.<init>(r8, r5)
            com.apple.android.music.library.fragments.n r6 = new com.apple.android.music.library.fragments.n
            r6.<init>(r8, r3, r1)
            H0.h r8 = new H0.h
            r1 = 608552918(0x2445c7d6, float:4.2886833E-17)
            r8.<init>(r1, r6, r2)
            U.E.d(r9, r0, r4, r8, r5)
        Lca:
            kotlin.Unit r8 = kotlin.Unit.f62964a
            return r8
    }
}
