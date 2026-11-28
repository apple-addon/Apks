package Ck;

import Sa.EnumC2148w;
import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.concerts.ConcertHubRoomViewModel;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Unit;
import p024b0.U0;
import p233l0.C5305t;
import p466x0.C6752v;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class F implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2209b;

    public /* synthetic */ F(Object obj, int i10) {
        this.f2208a = i10;
        this.f2209b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, java.util.Map] */
    @Override // p308oi.a
    public final Object invoke() {
        float fB;
        Object obj = this.f2209b;
        switch (this.f2208a) {
            case 0:
                K k10 = (K) obj;
                InterfaceC1027l interfaceC1027lD = k10.d();
                if (interfaceC1027lD != null) {
                    float fK = k10.f2218a.n0().k();
                    long jD = interfaceC1027lD.d();
                    fB = (fK - A0.b((((long) Float.floatToRawIntBits((int) (jD >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jD & 4294967295L))) & 4294967295L), k10.f())) - 1.0f;
                } else {
                    fB = 0.0f;
                }
                return Float.valueOf(fB);
            case 1:
                return Integer.valueOf(((Number) ((InterfaceC7000t0) obj).getValue()).intValue());
            case 2:
                return Float.valueOf(Math.abs(((Wb.A) obj).f24848e.a()));
            case 3:
                int i10 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelV1 = internalDebugSettingsFragment.v1();
                EnumC2148w enumC2148w = EnumC2148w.PRESTO_APP_ID;
                String string = internalDebugSettingsFragment.getString(R.string.presto_prod_package_name);
                kotlin.jvm.internal.l.f(string, "getString(...)");
                p202ja.B b10 = p202ja.B.f60375a;
                internalDebugSettingsViewModelV1.showSelectionDialog(enumC2148w, (String) p202ja.B.b().d(p202ja.B.f60392s, string));
                return Unit.f62964a;
            case 4:
                return HTTPResponse.decodedObject_delegate$lambda$3((HTTPResponse) obj);
            case 5:
                ConcertHubRoomFragment concertHubRoomFragment = (ConcertHubRoomFragment) obj;
                return new ConcertHubRoomViewModel.a(concertHubRoomFragment.f42802a, concertHubRoomFragment.f42803b);
            case 6:
                C5305t c5305t = (C5305t) obj;
                Ba.a0 a0Var = c5305t.f63370U.w;
                int i11 = c5305t.f63375Z.f3152e;
                a0Var.getClass();
                ((U0) a0Var.f1076b).f34406r.b(i11);
                Unit unit = Unit.f62964a;
                return Boolean.TRUE;
            case 7:
                return Boolean.valueOf((((p311p0.r) obj).a() & 9223372034707292159L) != 9205357640488583168L);
            case 8:
                return Integer.valueOf(((U.L) obj).h());
            default:
                return ((C6752v) obj).e();
        }
    }
}
