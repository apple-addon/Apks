package K;

import J4.C1483x;
import com.apple.android.music.common.viewmodel.FamilyViewModel;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetData;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.NativeAnisetteProviderAdaptor;
import java.util.ArrayList;
import kotlin.Unit;
import p447w1.C6556k;
import p507z1.C7025m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9673a;

    public /* synthetic */ f1(int i10) {
        this.f9673a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f9673a) {
            case 0:
                p447w1.H.m((p447w1.L) obj, C6556k.f80141d);
                return Unit.f62964a;
            case 1:
                return MediaHlsAssetData.json$lambda$0((gk.g) obj);
            case 2:
                return Unit.f62964a;
            case 3:
                return NativeAnisetteProviderAdaptor.request$lambda$3$lambda$2((INativeAnisetteProvider.OTPResponse) obj);
            case 4:
                return FamilyViewModel.json$lambda$0((gk.g) obj);
            case 5:
                C1483x it = (C1483x) obj;
                kotlin.jvm.internal.l.g(it, "it");
                it.seekTo(it.getCurrentPosition() + 30000);
                return Unit.f62964a;
            case 6:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM cached_entity ORDER BY expiration ASC");
                try {
                    int iF = Bi.e.f(cVarJ0, "id");
                    int iF2 = Bi.e.f(cVarJ0, "type");
                    int iF3 = Bi.e.f(cVarJ0, "urlParamsHash");
                    int iF4 = Bi.e.f(cVarJ0, "expiration");
                    int iF5 = Bi.e.f(cVarJ0, "data");
                    int iF6 = Bi.e.f(cVarJ0, "dataSize");
                    int iF7 = Bi.e.f(cVarJ0, "customPath");
                    ArrayList arrayList = new ArrayList();
                    while (cVarJ0.H0()) {
                        p319p9.a aVar = new p319p9.a();
                        String strY0 = cVarJ0.y0(iF);
                        kotlin.jvm.internal.l.g(strY0, "<set-?>");
                        aVar.f68159a = strY0;
                        String strY1 = cVarJ0.y0(iF2);
                        kotlin.jvm.internal.l.g(strY1, "<set-?>");
                        aVar.f68160b = strY1;
                        aVar.f68161c = (int) cVarJ0.n0(iF3);
                        if (cVarJ0.N(iF4)) {
                            aVar.f68162d = null;
                        } else {
                            aVar.f68162d = Long.valueOf(cVarJ0.n0(iF4));
                        }
                        if (cVarJ0.N(iF5)) {
                            aVar.f68163e = null;
                        } else {
                            aVar.f68163e = cVarJ0.y0(iF5);
                        }
                        if (cVarJ0.N(iF6)) {
                            aVar.f68164f = null;
                        } else {
                            aVar.f68164f = Integer.valueOf((int) cVarJ0.n0(iF6));
                        }
                        if (cVarJ0.N(iF7)) {
                            aVar.f68165g = null;
                        } else {
                            aVar.f68165g = cVarJ0.y0(iF7);
                        }
                        arrayList.add(aVar);
                        break;
                    }
                    return arrayList;
                } finally {
                    cVarJ0.close();
                }
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.Int");
                return new C7025m(((Integer) obj).intValue());
        }
    }

    public /* synthetic */ f1(int i10, U.z zVar) {
        this.f9673a = 2;
    }
}
