package p212K;

import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p040Bi.C0414e;
import p196J4.C2806x;
import p418U.C6540z;
import p660gk.C18812g;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21233l;
import p815p9.C21534a;
import p921w1.C24249H;
import p921w1.C24270k;
import p921w1.InterfaceC24253L;
import p985z1.C25682m;

/* JADX INFO: renamed from: K.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C3009f1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9785a;

    public /* synthetic */ C3009f1(int i10) {
        this.f9785a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f9785a) {
            case 0:
                C24249H.m30473m((InterfaceC24253L) obj, C24270k.f81966d);
                return Unit.f64582a;
            case 1:
                return MediaHlsAssetData.json$lambda$0((C18812g) obj);
            case 2:
                return Unit.f64582a;
            case 3:
                return NativeAnisetteProviderAdaptor.request$lambda$3$lambda$2((INativeAnisetteProvider.OTPResponse) obj);
            case 4:
                return FamilyViewModel.json$lambda$0((C18812g) obj);
            case 5:
                C2806x it = (C2806x) obj;
                C19981l.m26525g(it, "it");
                it.seekTo(it.getCurrentPosition() + 30000);
                return Unit.f64582a;
            case 6:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("SELECT * FROM cached_entity ORDER BY expiration ASC");
                try {
                    int iM737f = C0414e.m737f(interfaceC21052cMo24558J0, "id");
                    int iM737f2 = C0414e.m737f(interfaceC21052cMo24558J0, "type");
                    int iM737f3 = C0414e.m737f(interfaceC21052cMo24558J0, "urlParamsHash");
                    int iM737f4 = C0414e.m737f(interfaceC21052cMo24558J0, "expiration");
                    int iM737f5 = C0414e.m737f(interfaceC21052cMo24558J0, "data");
                    int iM737f6 = C0414e.m737f(interfaceC21052cMo24558J0, "dataSize");
                    int iM737f7 = C0414e.m737f(interfaceC21052cMo24558J0, "customPath");
                    ArrayList arrayList = new ArrayList();
                    while (interfaceC21052cMo24558J0.mo13839H0()) {
                        C21534a c21534a = new C21534a();
                        String strMo13849y0 = interfaceC21052cMo24558J0.mo13849y0(iM737f);
                        C19981l.m26525g(strMo13849y0, "<set-?>");
                        c21534a.f69846a = strMo13849y0;
                        String strMo13849y1 = interfaceC21052cMo24558J0.mo13849y0(iM737f2);
                        C19981l.m26525g(strMo13849y1, "<set-?>");
                        c21534a.f69847b = strMo13849y1;
                        c21534a.f69848c = (int) interfaceC21052cMo24558J0.mo13845n0(iM737f3);
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f4)) {
                            c21534a.f69849d = null;
                        } else {
                            c21534a.f69849d = Long.valueOf(interfaceC21052cMo24558J0.mo13845n0(iM737f4));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f5)) {
                            c21534a.f69850e = null;
                        } else {
                            c21534a.f69850e = interfaceC21052cMo24558J0.mo13849y0(iM737f5);
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f6)) {
                            c21534a.f69851f = null;
                        } else {
                            c21534a.f69851f = Integer.valueOf((int) interfaceC21052cMo24558J0.mo13845n0(iM737f6));
                        }
                        if (interfaceC21052cMo24558J0.mo13841N(iM737f7)) {
                            c21534a.f69852g = null;
                        } else {
                            c21534a.f69852g = interfaceC21052cMo24558J0.mo13849y0(iM737f7);
                        }
                        arrayList.add(c21534a);
                        break;
                    }
                    return arrayList;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C25682m(((Integer) obj).intValue());
        }
    }

    public /* synthetic */ C3009f1(int i10, C6540z c6540z) {
        this.f9785a = 2;
    }
}
