package p097e7;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements p075d7.b<com.apple.mediaservices.amsfacade.AmsApi> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p097e7.a.C0669a f57123b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f57124a;

    /* JADX INFO: renamed from: e7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0669a implements com.apple.mediaservices.amskit.AndroidBundleInfo {
        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final com.apple.mediaservices.amskit.AndroidBundleInfo.BagProfile getBagProfile() {
                r3 = this;
                com.apple.mediaservices.amskit.AndroidBundleInfo$BagProfile r3 = new com.apple.mediaservices.amskit.AndroidBundleInfo$BagProfile
                lb.a r0 = Oc.c.h()
                Ck.b0 r0 = r0.f64289a
                r1 = 0
                java.lang.String r2 = "applicationConnector"
                if (r0 == 0) goto L21
                lb.a r0 = Oc.c.h()
                Ck.b0 r0 = r0.f64289a
                if (r0 == 0) goto L1d
                java.lang.String r0 = "1"
                java.lang.String r1 = "AndroidMusic"
                r3.<init>(r1, r0)
                return r3
            L1d:
                kotlin.jvm.internal.l.m(r2)
                throw r1
            L21:
                kotlin.jvm.internal.l.m(r2)
                throw r1
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final java.lang.String getIdentifier() {
                r0 = this;
                lb.a r0 = Oc.c.h()
                Ck.b0 r0 = r0.f64289a
                if (r0 == 0) goto Lb
                java.lang.String r0 = "musicAndroid"
                return r0
            Lb:
                java.lang.String r0 = "applicationConnector"
                kotlin.jvm.internal.l.m(r0)
                r0 = 0
                throw r0
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final java.lang.String getName() {
                r0 = this;
                lb.a r0 = Oc.c.h()
                r0.b()
                java.lang.String r0 = "Music"
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final java.lang.String getVersion() {
                r0 = this;
                lb.a r0 = Oc.c.h()
                r0.l()
                java.lang.String r0 = "7.0.3"
                return r0
        }
    }

    static {
            e7.a$a r0 = new e7.a$a
            r0.<init>()
            p097e7.a.f57123b = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            java.lang.Class<e7.a> r0 = p097e7.a.class
            java.lang.String r0 = r0.getSimpleName()
            r1.f57124a = r0
            return
    }

    @Override // p075d7.b
    public final java.lang.Object a(android.content.Context r23, java.util.LinkedHashMap r24) {
            r22 = this;
            r0 = r22
            r2 = r23
            com.apple.mediaservices.amskit.AMSKit$Companion r1 = com.apple.mediaservices.amskit.AMSKit.Companion
            r1.init()
            lb.b r1 = D1.v.e()
            lb.b$b r1 = r1.h()
            com.apple.android.music.foothill.impl.c r1 = r1.f64310a
            ob.e r3 = new ob.e
            lb.b r4 = D1.v.e()
            lb.b$b r4 = r4.h()
            com.apple.android.music.foothill.impl.e r4 = r4.f64311b
            r3.<init>(r4)
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r4 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject
            r4.<init>()
            jb.i r5 = p203jb.i.f61050a
            C3.d r6 = new C3.d
            r7 = 4
            r6.<init>(r0, r7, r4)
            r5.getClass()
            java.util.ArrayList<java.lang.Runnable> r5 = p203jb.i.f61051b
            r5.add(r6)
            com.apple.mediaservices.amskit.accounts.BasicAccountProvider$Companion r5 = com.apple.mediaservices.amskit.accounts.BasicAccountProvider.Companion
            e7.e r6 = new e7.e
            e7.a$a r7 = p097e7.a.f57123b
            r6.<init>()
            com.apple.mediaservices.amskit.AccountProviderOverride r4 = r5.make(r6, r4)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r5 = new com.apple.mediaservices.amsfacade.AmsApiBuilder
            r5.<init>(r2)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r5 = r5.bundleInfo(r7)
            r6 = r1
            com.apple.mediaservices.amskit.device.IDeviceInfo r1 = new com.apple.mediaservices.amskit.device.IDeviceInfo
            P8.a r7 = p242la.C5335f0.z()
            com.apple.android.music.foothill.impl.d r7 = r7.a()
            java.lang.String r7 = r7.a()
            r15 = 8188(0x1ffc, float:1.1474E-41)
            r16 = 0
            r8 = r4
            r4 = 0
            r9 = r5
            r5 = 0
            r10 = r6
            r6 = 0
            r11 = r3
            r3 = r7
            r7 = 0
            r12 = r8
            r8 = 0
            r13 = r9
            r9 = 0
            r14 = r10
            r10 = 0
            r17 = r11
            r11 = 0
            r18 = r12
            r12 = 0
            r19 = r13
            r13 = 0
            r20 = r14
            r14 = 0
            r21 = r18
            r0 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.deviceInfo(r1)
            e7.l r1 = new e7.l
            r1.<init>(r2)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.networkProvider(r1)
            boolean r1 = p202ja.C5107c.g()
            if (r1 == 0) goto L98
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r1 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Async
            goto L9a
        L98:
            com.apple.mediaservices.amskit.AMSKit$MetricsMode r1 = com.apple.mediaservices.amskit.AMSKit.MetricsMode.Disabled
        L9a:
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.metricsMode(r1)
            com.apple.mediaservices.amskit.AMSKit$DatabaseMode r1 = com.apple.mediaservices.amskit.AMSKit.DatabaseMode.FileSystem
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.databaseMode(r1)
            e7.j r1 = new e7.j
            r11 = r17
            r1.<init>(r11)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.mescalProvider(r1)
            e7.h r1 = new e7.h
            lb.b r3 = D1.v.e()
            lb.b$b r3 = r3.h()
            ob.b r3 = r3.f64313d
            lb.b r4 = D1.v.e()
            lb.b$b r4 = r4.h()
            ob.b r4 = r4.f64314e
            r1.<init>(r3, r4)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.fairPlayDeviceIdentityProvider(r1)
            I.k1 r1 = new I.k1
            r14 = r20
            r1.<init>(r14)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.fairPlayCoreProvider(r1)
            r8 = r21
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.accountProvider(r8)
            com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$AnisetteProvider r1 = new com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption$AnisetteProvider
            e7.d r3 = new e7.d
            r3.<init>()
            r1.<init>(r3)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.anisetteProvider(r1)
            boolean r1 = com.apple.android.music.utils.C4153i.w(r2)
            if (r1 == 0) goto Lf9
            e7.i r1 = new e7.i
            r1.<init>()
            r0.externalAppIntegrityProvider(r1)
        Lf9:
            e7.k r1 = new e7.k
            lb.b r2 = D1.v.e()
            lb.b$b r2 = r2.h()
            com.apple.android.music.foothill.impl.a r2 = r2.f64312c
            r1.<init>(r2)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.nativeAnisetteProvider(r1)
            Ba.P r1 = new Ba.P
            r2 = 8
            r3 = r22
            r1.<init>(r3, r2)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.environmentProvider(r1)
            e7.b r1 = new e7.b
            r1.<init>(r3)
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.iCloudConfig(r1)
            e7.c r1 = new e7.c
            r1.<init>()
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.dialogHandler(r1)
            H0.h r1 = p097e7.g.f57153a
            com.apple.mediaservices.amsfacade.AmsApiBuilder r0 = r0.pageViewWrapper(r1)
            com.apple.mediaservices.amsfacade.AmsApi r0 = r0.build()
            return r0
    }
}
