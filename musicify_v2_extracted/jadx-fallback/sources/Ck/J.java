package Ck;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class J implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2217a;

    public /* synthetic */ J(int r1) {
            r0 = this;
            r0.f2217a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r4) {
            r3 = this;
            java.lang.String r0 = "$this$semantics"
            r1 = 1
            r2 = 0
            int r3 = r3.f2217a
            switch(r3) {
                case 0: goto Le8;
                case 1: goto Le3;
                case 2: goto Ldc;
                case 3: goto Ld1;
                case 4: goto Lc7;
                case 5: goto Lb8;
                case 6: goto Lb1;
                case 7: goto L9d;
                case 8: goto L41;
                default: goto L9;
            }
        L9:
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>"
            kotlin.jvm.internal.l.e(r4, r3)
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r3 = r4.get(r2)
            r0 = 0
            if (r3 == 0) goto L1a
            java.lang.String r3 = (java.lang.String) r3
            goto L1b
        L1a:
            r3 = r0
        L1b:
            kotlin.jvm.internal.l.d(r3)
            java.lang.Object r4 = r4.get(r1)
            L0.u r1 = p507z1.H.f86256j
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.l.c(r4, r2)
            if (r2 == 0) goto L2d
            goto L3a
        L2d:
            if (r4 == 0) goto L3a
            java.lang.Object r0 = r1.f11357b
            oi.l r0 = (p308oi.l) r0
            java.lang.Object r4 = r0.invoke(r4)
            r0 = r4
            z1.S r0 = (p507z1.S) r0
        L3a:
            z1.o$b r4 = new z1.o$b
            r1 = 4
            r4.<init>(r3, r0, r1)
            return r4
        L41:
            I.X$b r4 = (I.X.b) r4
            r3 = 6000(0x1770, float:8.408E-42)
            r4.f6689a = r3
            r0 = 1119092736(0x42b40000, float:90.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            r2 = 300(0x12c, float:4.2E-43)
            I.X$a r1 = r4.b(r2, r1)
            I.w r2 = p486y0.B.f84181b
            r1.f500b = r2
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 1500(0x5dc, float:2.102E-42)
            r4.b(r1, r0)
            r0 = 1127481344(0x43340000, float:180.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            r2 = 1800(0x708, float:2.522E-42)
            r4.b(r2, r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 3000(0xbb8, float:4.204E-42)
            r4.b(r1, r0)
            r0 = 1132920832(0x43870000, float:270.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            r2 = 3300(0xce4, float:4.624E-42)
            r4.b(r2, r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r1 = 4500(0x1194, float:6.306E-42)
            r4.b(r1, r0)
            r0 = 1135869952(0x43b40000, float:360.0)
            java.lang.Float r1 = java.lang.Float.valueOf(r0)
            r2 = 4800(0x12c0, float:6.726E-42)
            r4.b(r2, r1)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r4.b(r3, r0)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L9d:
            gk.g r4 = (gk.g) r4
            java.lang.String r3 = "$this$Json"
            kotlin.jvm.internal.l.g(r4, r3)
            r4.f58912c = r1
            r4.f58913d = r1
            r4.f58914e = r2
            r4.f58916g = r1
            r4.f58910a = r1
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Lb1:
            o5.a r4 = (p295o5.a) r4
            kotlin.Unit r3 = com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.a(r4)
            return r3
        Lb8:
            w1.L r4 = (p447w1.L) r4
            kotlin.jvm.internal.l.g(r4, r0)
            vi.l<java.lang.Object>[] r3 = p447w1.H.f80111a
            w1.K<kotlin.Unit> r3 = p447w1.D.f80073h
            kotlin.Unit r0 = kotlin.Unit.f62964a
            r4.d(r3, r0)
            return r0
        Lc7:
            java.lang.Integer r4 = (java.lang.Integer) r4
            r4.getClass()
            V.H r3 = V.c0.f23116a
            bi.x r3 = p042bi.x.f36258a
            return r3
        Ld1:
            w1.L r4 = (p447w1.L) r4
            kotlin.jvm.internal.l.g(r4, r0)
            p447w1.H.c(r4)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Ldc:
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            kotlin.Unit r3 = com.apple.android.music.settings2.model.SettingsViewModel.l(r4)
            return r3
        Le3:
            M0.l r4 = (M0.l) r4
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        Le8:
            Ck.l r4 = (Ck.InterfaceC1027l) r4
            java.lang.String r3 = "it"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
    }
}
