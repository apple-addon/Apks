package Ck;

import O.D0;
import Sa.EnumC2148w;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.replayinapp.ReplayRoomFragment;
import com.apple.android.music.room.MultiRoomFragment;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amsfacade.internal.AccountManager;
import com.apple.mediaservices.amskit.network.HTTPResponse;
import kotlin.Pair;
import kotlin.Unit;
import p024b0.U0;
import p233l0.C5305t;
import p312p1.InterfaceC5645a1;
import p466x0.C6752v;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class G implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2211b;

    public /* synthetic */ G(Object obj, int i10) {
        this.f2210a = i10;
        this.f2211b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        long j10;
        MediaEntity[] data;
        float f10 = 0.0f;
        Object obj = this.f2211b;
        switch (this.f2210a) {
            case 0:
                K k10 = (K) obj;
                InterfaceC1027l interfaceC1027lD = k10.d();
                if (interfaceC1027lD != null) {
                    long jD = interfaceC1027lD.d();
                    float fB = A0.b((((long) Float.floatToRawIntBits((int) (jD & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jD >> 32))) << 32), k10.f());
                    long jA = interfaceC1027lD.a();
                    D0 orientation = k10.f();
                    kotlin.jvm.internal.l.g(orientation, "orientation");
                    int i10 = A0.a.f2199a[orientation.ordinal()];
                    if (i10 == 1) {
                        j10 = jA & 4294967295L;
                    } else {
                        if (i10 != 2) {
                            throw new p020ai.n();
                        }
                        j10 = jA >> 32;
                    }
                    f10 = (fB + ((int) j10)) - 1.0f;
                }
                return Float.valueOf(f10);
            case 1:
                return (String) ((InterfaceC7000t0) obj).getValue();
            case 2:
                Wb.A a10 = (Wb.A) obj;
                return Integer.valueOf(a10.e() != 0.0f ? p425ui.j.h((int) (a10.f24848e.a() / a10.e()), 0, a10.f24845b.p()) : 0);
            case 3:
                return J3.B.a(new StringBuilder("readFollowState(): unknown followState '"), (String) obj, "'");
            case 4:
                int i11 = MultiRoomFragment.f48582f;
                MultiRoomFragment multiRoomFragment = (MultiRoomFragment) obj;
                multiRoomFragment.getFloatingElementsViewModel().setTopGradientVisible(false);
                MediaApiResponse value = multiRoomFragment.r1().getGroupingsLiveData().getValue();
                multiRoomFragment.s1((value == null || (data = value.getData()) == null) ? null : (MediaEntity) p042bi.n.S(data));
                return Unit.f62964a;
            case 5:
                int i12 = InternalDebugSettingsFragment.f49374l0;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelV1 = ((InternalDebugSettingsFragment) obj).v1();
                EnumC2148w enumC2148w = EnumC2148w.IDMS_ENV;
                p202ja.B b10 = p202ja.B.f60375a;
                internalDebugSettingsViewModelV1.showSelectionDialog(enumC2148w, (String) p202ja.B.b().d(p202ja.B.f60394u, p202ja.B.f60395v));
                return Unit.f62964a;
            case 6:
                return AccountManager.accountProvider_delegate$lambda$0((AccountManager) obj);
            case 7:
                return HTTPResponse.url_delegate$lambda$4((HTTPResponse) obj);
            case 8:
                C5305t c5305t = (C5305t) obj;
                U0 u9 = c5305t.f63370U;
                T0.A a11 = c5305t.f63376a0;
                if (u9.b()) {
                    InterfaceC5645a1 interfaceC5645a1 = u9.f34392c;
                    if (interfaceC5645a1 != null) {
                        interfaceC5645a1.a();
                    }
                } else {
                    T0.A.a(a11);
                }
                return Boolean.TRUE;
            case 9:
                return Boolean.valueOf((((p311p0.r) obj).a() & 9223372034707292159L) != 9205357640488583168L);
            case 10:
                return ReplayRoomFragment.viewModel_delegate$lambda$0((ReplayRoomFragment) obj);
            default:
                C6752v c6752v = (C6752v) obj;
                return new Pair(c6752v.e(), c6752v.f82716h.getValue());
        }
    }
}
