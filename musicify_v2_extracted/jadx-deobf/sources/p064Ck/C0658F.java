package p064Ck;

import com.apple.android.music.R;
import com.apple.android.music.concerts.ConcertHubRoomFragment;
import com.apple.android.music.concerts.ConcertHubRoomViewModel;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0304a0;
import p388Sa.EnumC5818w;
import p418U.C6509L;
import p469Wb.C7435A;
import p558b0.C9641U0;
import p712ja.C19367B;
import p740l0.C20101t;
import p803oi.InterfaceC21222a;
import p807p0.InterfaceC21356r;
import p941x0.C24841v;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0658F implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2206a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2207b;

    public /* synthetic */ C0658F(Object obj, int i10) {
        this.f2206a = i10;
        this.f2207b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, java.util.Map] */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        float fM1250b;
        Object obj = this.f2207b;
        switch (this.f2206a) {
            case 0:
                C0663K c0663k = (C0663K) obj;
                InterfaceC0700l interfaceC0700lM1256d = c0663k.m1256d();
                if (interfaceC0700lM1256d != null) {
                    float fMo1273k = c0663k.f2216a.mo1279n0().mo1273k();
                    long jMo1265d = interfaceC0700lM1256d.mo1265d();
                    fM1250b = (fMo1273k - C0653A0.m1250b((((long) Float.floatToRawIntBits((int) (jMo1265d >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jMo1265d & 4294967295L))) & 4294967295L), c0663k.m1258f())) - 1.0f;
                } else {
                    fM1250b = 0.0f;
                }
                return Float.valueOf(fM1250b);
            case 1:
                return Integer.valueOf(((Number) ((InterfaceC25623t0) obj).getValue()).intValue());
            case 2:
                return Float.valueOf(Math.abs(((C7435A) obj).f25182e.mo31756a()));
            case 3:
                int i10 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsFragment internalDebugSettingsFragment = (InternalDebugSettingsFragment) obj;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelM19002v1 = internalDebugSettingsFragment.m19002v1();
                EnumC5818w enumC5818w = EnumC5818w.PRESTO_APP_ID;
                String string = internalDebugSettingsFragment.getString(R.string.presto_prod_package_name);
                C19981l.m26524f(string, "getString(...)");
                C19367B c19367b = C19367B.f61946a;
                internalDebugSettingsViewModelM19002v1.showSelectionDialog(enumC5818w, (String) C19367B.m25674b().m25679d(C19367B.f61964s, string));
                return Unit.f64582a;
            case 4:
                return HTTPResponse.decodedObject_delegate$lambda$3((HTTPResponse) obj);
            case 5:
                ConcertHubRoomFragment concertHubRoomFragment = (ConcertHubRoomFragment) obj;
                return new ConcertHubRoomViewModel.C12234a(concertHubRoomFragment.f44009a, concertHubRoomFragment.f44010b);
            case 6:
                C20101t c20101t = (C20101t) obj;
                C0304a0 c0304a0 = c20101t.f64993U.f34939w;
                int i11 = c20101t.f64998Z.f3157e;
                c0304a0.getClass();
                ((C9641U0) c0304a0.f1058b).f34934r.m13989b(i11);
                Unit unit = Unit.f64582a;
                return Boolean.TRUE;
            case 7:
                return Boolean.valueOf((((InterfaceC21356r) obj).mo13967a() & 9223372034707292159L) != 9205357640488583168L);
            case 8:
                return Integer.valueOf(((C6509L) obj).m8757h());
            default:
                return ((C24841v) obj).m30891e();
        }
    }
}
