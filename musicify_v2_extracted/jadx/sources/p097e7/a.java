package p097e7;

import Ba.P;
import C3.RunnableC0986d;
import D1.v;
import I.k1;
import Oc.c;
import android.content.Context;
import com.apple.android.music.utils.C4153i;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiBuilder;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import com.apple.mediaservices.amskit.accounts.BasicAccountProvider;
import com.apple.mediaservices.amskit.device.IDeviceInfo;
import com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;
import p075d7.b;
import p202ja.C5107c;
import p203jb.i;
import p242la.C5335f0;
import p301ob.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements b<AmsApi> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0669a f57123b = new C0669a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57124a = a.class.getSimpleName();

    /* JADX INFO: renamed from: e7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0669a implements AndroidBundleInfo {
        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final AndroidBundleInfo.BagProfile getBagProfile() {
            if (c.h().f64289a == null) {
                l.m("applicationConnector");
                throw null;
            }
            if (c.h().f64289a != null) {
                return new AndroidBundleInfo.BagProfile("AndroidMusic", "1");
            }
            l.m("applicationConnector");
            throw null;
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final String getIdentifier() {
            if (c.h().f64289a != null) {
                return "musicAndroid";
            }
            l.m("applicationConnector");
            throw null;
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final String getName() {
            c.h().b();
            return "Music";
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final String getVersion() {
            c.h().l();
            return "7.0.3";
        }
    }

    @Override // p075d7.b
    public final Object a(Context context, LinkedHashMap linkedHashMap) {
        AMSKit.INSTANCE.init();
        com.apple.android.music.foothill.impl.c cVar = v.e().h().f64310a;
        e eVar = new e(v.e().h().f64311b);
        AccountChangedSubject accountChangedSubject = new AccountChangedSubject();
        i iVar = i.f61050a;
        RunnableC0986d runnableC0986d = new RunnableC0986d(this, 4, accountChangedSubject);
        iVar.getClass();
        i.f61051b.add(runnableC0986d);
        BasicAccountProvider.Companion companion = BasicAccountProvider.INSTANCE;
        AmsApiBuilder amsApiBuilderAnisetteProvider = new AmsApiBuilder(context).bundleInfo(f57123b).deviceInfo(new IDeviceInfo(context, C5335f0.z().a().a(), null, null, null, null, null, null, null, null, null, false, null, 8188, null)).networkProvider(new l(context)).metricsMode(C5107c.g() ? AMSKit.MetricsMode.Async : AMSKit.MetricsMode.Disabled).databaseMode(AMSKit.DatabaseMode.FileSystem).mescalProvider(new j(eVar)).fairPlayDeviceIdentityProvider(new h(v.e().h().f64313d, v.e().h().f64314e)).fairPlayCoreProvider(new k1(cVar)).accountProvider(companion.make(new e(), accountChangedSubject)).anisetteProvider(new AnisetteProviderOption.AnisetteProvider(new d()));
        if (C4153i.w(context)) {
            amsApiBuilderAnisetteProvider.externalAppIntegrityProvider(new i());
        }
        return amsApiBuilderAnisetteProvider.nativeAnisetteProvider(new k(v.e().h().f64312c)).environmentProvider(new P(this, 8)).iCloudConfig(new b(this)).dialogHandler(new c()).pageViewWrapper(g.f57153a).build();
    }
}
