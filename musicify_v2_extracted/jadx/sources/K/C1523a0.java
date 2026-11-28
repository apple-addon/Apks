package K;

import E1.C1049h;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.listennow.ListenNowEpoxyController;
import com.apple.mediaservices.amskit.network.ExecuteHTTPRequestTask;
import com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;

/* JADX INFO: renamed from: K.a0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1523a0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9576a;

    public /* synthetic */ C1523a0(int i10) {
        this.f9576a = i10;
    }

    @Override // p308oi.l
    public Object invoke(Object obj) {
        switch (this.f9576a) {
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                kotlin.jvm.internal.l.g(entry, "<destruct>");
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                StringBuilder sbE = A.e.e(str, " : ");
                if (value instanceof Object[]) {
                    value = Arrays.toString((Object[]) value);
                    kotlin.jvm.internal.l.f(value, "toString(...)");
                }
                sbE.append(value);
                return sbE.toString();
            case 2:
                return Boolean.TRUE;
            case 3:
                p311p0.g0 g0Var = (p311p0.g0) obj;
                Integer numD = g0Var.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue = numD.intValue();
                long j10 = g0Var.f67632f;
                int i10 = p507z1.W.f86328c;
                return new C1049h(((int) (j10 & 4294967295L)) - iIntValue, 0);
            case 4:
                ((Long) obj).longValue();
                return Unit.f62964a;
            case 5:
                return Unit.f62964a;
            case 6:
                ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                return Unit.f62964a;
            case 7:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                Objects.toString((Throwable) obj);
                return Unit.f62964a;
            case 8:
                return ListenNowEpoxyController.buildPowerSwoosh$lambda$40$lambda$37$lambda$36$lambda$32((String) obj);
            case 9:
                return UpdateTokenTask.perform$lambda$0((ExecuteHTTPRequestTask.OptionsBuilder) obj);
            case 10:
                p447w1.H.n((p447w1.L) obj, 0);
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.String");
                G1.d.f4540a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag((String) obj);
                kotlin.jvm.internal.l.c(localeForLanguageTag.toLanguageTag(), com.google.android.exoplayer2.C.LANGUAGE_UNDETERMINED);
                return new G1.b(localeForLanguageTag);
        }
    }
}
