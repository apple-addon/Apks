package p617e7;

import android.content.Context;
import com.apple.android.music.foothill.impl.C12381c;
import com.apple.android.music.utils.C15564i;
import com.apple.mediaservices.amsfacade.AmsApi;
import com.apple.mediaservices.amsfacade.AmsApiBuilder;
import com.apple.mediaservices.amskit.AMSKit;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import com.apple.mediaservices.amskit.accounts.BasicAccountProvider;
import com.apple.mediaservices.amskit.device.IDeviceInfo;
import com.apple.mediaservices.amskit.fairplay.AnisetteProviderOption;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import p032Ba.C0293P;
import p047C3.RunnableC0518d;
import p067D1.C0767v;
import p170I.C2124k1;
import p306Oc.C4446c;
import p598d7.InterfaceC18064b;
import p712ja.C19422c;
import p713jb.C19484i;
import p796ob.C21172e;

/* JADX INFO: renamed from: e7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18245a implements InterfaceC18064b<AmsApi> {

    /* JADX INFO: renamed from: b */
    public static final a f58638b = new a();

    /* JADX INFO: renamed from: a */
    public final String f58639a = C18245a.class.getSimpleName();

    /* JADX INFO: renamed from: e7.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements AndroidBundleInfo {
        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final AndroidBundleInfo.BagProfile getBagProfile() {
            if (C4446c.m6770h().f65930a == null) {
                C19981l.m26531m("applicationConnector");
                throw null;
            }
            if (C4446c.m6770h().f65930a != null) {
                return new AndroidBundleInfo.BagProfile("AndroidMusic", "1");
            }
            C19981l.m26531m("applicationConnector");
            throw null;
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final String getIdentifier() {
            if (C4446c.m6770h().f65930a != null) {
                return "musicAndroid";
            }
            C19981l.m26531m("applicationConnector");
            throw null;
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final String getName() {
            C4446c.m6770h().m26777b();
            return "Music";
        }

        @Override // com.apple.mediaservices.amskit.AndroidBundleInfo
        public final String getVersion() {
            C4446c.m6770h().m26786l();
            return "7.0.3";
        }
    }

    @Override // p598d7.InterfaceC18064b
    /* JADX INFO: renamed from: a */
    public final Object mo24071a(Context context, LinkedHashMap linkedHashMap) {
        AMSKit.INSTANCE.init();
        C12381c c12381c = C0767v.m1394e().m26796h().f65952a;
        C21172e c21172e = new C21172e(C0767v.m1394e().m26796h().f65953b);
        AccountChangedSubject accountChangedSubject = new AccountChangedSubject();
        C19484i c19484i = C19484i.f62639a;
        RunnableC0518d runnableC0518d = new RunnableC0518d(this, 4, accountChangedSubject);
        c19484i.getClass();
        C19484i.f62640b.add(runnableC0518d);
        BasicAccountProvider.Companion companion = BasicAccountProvider.INSTANCE;
        AmsApiBuilder amsApiBuilderAnisetteProvider = new AmsApiBuilder(context).bundleInfo(f58638b).deviceInfo(new IDeviceInfo(context, C20236f0.m26744z().m6894a().m16345a(), null, null, null, null, null, null, null, null, null, false, null, 8188, null)).networkProvider(new C18256l(context)).metricsMode(C19422c.m25781g() ? AMSKit.MetricsMode.Async : AMSKit.MetricsMode.Disabled).databaseMode(AMSKit.DatabaseMode.FileSystem).mescalProvider(new C18254j(c21172e)).fairPlayDeviceIdentityProvider(new C18252h(C0767v.m1394e().m26796h().f65955d, C0767v.m1394e().m26796h().f65956e)).fairPlayCoreProvider(new C2124k1(c12381c)).accountProvider(companion.make(new C18249e(), accountChangedSubject)).anisetteProvider(new AnisetteProviderOption.AnisetteProvider(new C18248d()));
        if (C15564i.m19440w(context)) {
            amsApiBuilderAnisetteProvider.externalAppIntegrityProvider(new C18253i());
        }
        return amsApiBuilderAnisetteProvider.nativeAnisetteProvider(new C18255k(C0767v.m1394e().m26796h().f65954c)).environmentProvider(new C0293P(this, 8)).iCloudConfig(new C18246b(this)).dialogHandler(new C18247c()).pageViewWrapper(C18251g.f58668a).build();
    }
}
