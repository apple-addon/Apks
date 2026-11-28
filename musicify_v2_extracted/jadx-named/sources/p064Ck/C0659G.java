package p064Ck;

import ai.C8537n;
import bi.C10075n;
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
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p293O.EnumC4150D0;
import p388Sa.EnumC5818w;
import p398T0.C6219A;
import p469Wb.C7435A;
import p558b0.C9641U0;
import p712ja.C19367B;
import p740l0.C20101t;
import p803oi.InterfaceC21222a;
import p807p0.InterfaceC21356r;
import p808p1.InterfaceC21430a1;
import p902ui.C23539j;
import p941x0.C24841v;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0659G implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2208a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2209b;

    public /* synthetic */ C0659G(Object obj, int i10) {
        this.f2208a = i10;
        this.f2209b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        long j10;
        MediaEntity[] data;
        float f10 = 0.0f;
        Object obj = this.f2209b;
        switch (this.f2208a) {
            case 0:
                C0663K c0663k = (C0663K) obj;
                InterfaceC0700l interfaceC0700lM1256d = c0663k.m1256d();
                if (interfaceC0700lM1256d != null) {
                    long jMo1265d = interfaceC0700lM1256d.mo1265d();
                    float fM1250b = C0653A0.m1250b((((long) Float.floatToRawIntBits((int) (jMo1265d & 4294967295L))) & 4294967295L) | (((long) Float.floatToRawIntBits((int) (jMo1265d >> 32))) << 32), c0663k.m1258f());
                    long jMo1264a = interfaceC0700lM1256d.mo1264a();
                    EnumC4150D0 orientation = c0663k.m1258f();
                    C19981l.m26525g(orientation, "orientation");
                    int i10 = C0653A0.a.f2197a[orientation.ordinal()];
                    if (i10 == 1) {
                        j10 = jMo1264a & 4294967295L;
                    } else {
                        if (i10 != 2) {
                            throw new C8537n();
                        }
                        j10 = jMo1264a >> 32;
                    }
                    f10 = (fM1250b + ((int) j10)) - 1.0f;
                }
                return Float.valueOf(f10);
            case 1:
                return (String) ((InterfaceC25623t0) obj).getValue();
            case 2:
                C7435A c7435a = (C7435A) obj;
                return Integer.valueOf(c7435a.m9884e() != 0.0f ? C23539j.m29860h((int) (c7435a.f25182e.mo31756a() / c7435a.m9884e()), 0, c7435a.f25179b.mo31950p()) : 0);
            case 3:
                return C2446B.m3847a(new StringBuilder("readFollowState(): unknown followState '"), (String) obj, "'");
            case 4:
                int i11 = MultiRoomFragment.f49942f;
                MultiRoomFragment multiRoomFragment = (MultiRoomFragment) obj;
                multiRoomFragment.getFloatingElementsViewModel().setTopGradientVisible(false);
                MediaApiResponse value = multiRoomFragment.m18844r1().getGroupingsLiveData().getValue();
                multiRoomFragment.m18845s1((value == null || (data = value.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data));
                return Unit.f64582a;
            case 5:
                int i12 = InternalDebugSettingsFragment.f50743l0;
                InternalDebugSettingsViewModel internalDebugSettingsViewModelM19002v1 = ((InternalDebugSettingsFragment) obj).m19002v1();
                EnumC5818w enumC5818w = EnumC5818w.IDMS_ENV;
                C19367B c19367b = C19367B.f61946a;
                internalDebugSettingsViewModelM19002v1.showSelectionDialog(enumC5818w, (String) C19367B.m25674b().m25679d(C19367B.f61966u, C19367B.f61967v));
                return Unit.f64582a;
            case 6:
                return AccountManager.accountProvider_delegate$lambda$0((AccountManager) obj);
            case 7:
                return HTTPResponse.url_delegate$lambda$4((HTTPResponse) obj);
            case 8:
                C20101t c20101t = (C20101t) obj;
                C9641U0 c9641u0 = c20101t.f64993U;
                C6219A c6219a = c20101t.f64999a0;
                if (c9641u0.m14002b()) {
                    InterfaceC21430a1 interfaceC21430a1 = c9641u0.f34919c;
                    if (interfaceC21430a1 != null) {
                        interfaceC21430a1.mo28177a();
                    }
                } else {
                    C6219A.m8502a(c6219a);
                }
                return Boolean.TRUE;
            case 9:
                return Boolean.valueOf((((InterfaceC21356r) obj).mo13967a() & 9223372034707292159L) != 9205357640488583168L);
            case 10:
                return ReplayRoomFragment.viewModel_delegate$lambda$0((ReplayRoomFragment) obj);
            default:
                C24841v c24841v = (C24841v) obj;
                return new Pair(c24841v.m30891e(), c24841v.f84563h.getValue());
        }
    }
}
