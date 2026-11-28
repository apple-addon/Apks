package p212K;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask;
import com.google.android.exoplayer2.C16311C;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p089E1.C0973h;
import p131G1.C1482b;
import p131G1.C1484d;
import p803oi.InterfaceC21233l;
import p807p0.C21335g0;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p985z1.C25664W;

/* JADX INFO: renamed from: K.a0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2993a0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f9688a;

    public /* synthetic */ C2993a0(int i10) {
        this.f9688a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public Object invoke(Object obj) {
        switch (this.f9688a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                C19981l.m26525g(entry, "<destruct>");
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                StringBuilder sbM32e = C0004e.m32e(str, " : ");
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    C19981l.m26524f(value, "toString(...)");
                }
                sbM32e.append(value);
                return sbM32e.toString();
            case 2:
                return Boolean.TRUE;
            case 3:
                C21335g0 c21335g0 = (C21335g0) obj;
                Integer numM28095d = c21335g0.m28095d();
                if (numM28095d == null) {
                    return null;
                }
                int iIntValue = numM28095d.intValue();
                long j10 = c21335g0.f69312f;
                int i10 = C25664W.f88246c;
                return new C0973h(((int) (j10 & 4294967295L)) - iIntValue, 0);
            case 4:
                ((Long) obj).longValue();
                return Unit.f64582a;
            case 5:
                return Unit.f64582a;
            case 6:
                ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                return Unit.f64582a;
            case 7:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                Objects.toString((Throwable) obj);
                return Unit.f64582a;
            case 8:
                return ListenNowEpoxyController.buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32((String) obj);
            case 9:
                return UpdateTokenTask.perform$lambda$0((ExecuteHTTPRequestTask.OptionsBuilder) obj);
            case 10:
                C24249H.m30474n((InterfaceC24253L) obj, 0);
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.String");
                C1484d.f4560a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag((String) obj);
                C19981l.m26521c(localeForLanguageTag.toLanguageTag(), C16311C.LANGUAGE_UNDETERMINED);
                return new C1482b(localeForLanguageTag);
        }
    }
}
