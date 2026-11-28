package p548a9;

import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.social.fragments.onboarding.C15208w;
import com.apple.android.music.social.fragments.onboarding.SharePlaylistStepFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p170I.C2052F0;
import p378S0.C5656f;
import p418U.InterfaceC6502E;
import p438V0.InterfaceC6991f0;
import p712ja.C19403T0;
import p803oi.InterfaceC21233l;
import p920w0.C23877B5;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: a9.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C8446c implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29276a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29277b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f29278c;

    public /* synthetic */ C8446c(Object obj, int i10, Object obj2) {
        this.f29276a = i10;
        this.f29277b = obj;
        this.f29278c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f29276a) {
            case 0:
                InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-1925626290, new C8450g((String) this.f29277b, (C1852h) this.f29278c), true), 3);
                return Unit.f64582a;
            case 1:
                SharePlaylistStepFragment sharePlaylistStepFragment = (SharePlaylistStepFragment) this.f29277b;
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f29278c;
                C11590T0 c11590t0 = (C11590T0) obj;
                EnumC11592U0 enumC11592U0 = c11590t0.f41890a;
                int i10 = enumC11592U0 == null ? -1 : C15208w.a.f51635a[enumC11592U0.ordinal()];
                if (i10 == 1) {
                    SharePlaylistStepFragment.m19152g1(interfaceC25623t0, true);
                } else if (i10 != 2) {
                    SharePlaylistStepFragment.m19152g1(interfaceC25623t0, false);
                    SharePlaylistStepFragment.m19153h1(sharePlaylistStepFragment, null);
                } else {
                    SharePlaylistStepFragment.m19152g1(interfaceC25623t0, false);
                    synchronized (C19403T0.f62133a) {
                        Unit unit = Unit.f64582a;
                    }
                    C19403T0.m25717e().m25683h(C19403T0.f62143k, null);
                    C19403T0.m25717e().m25683h(C19403T0.f62140h, null);
                    SharePlaylistStepFragment.m19153h1(sharePlaylistStepFragment, (String) c11590t0.f41892c);
                }
                return Unit.f64582a;
            default:
                C5656f c5656f = (C5656f) obj;
                return c5656f.m8253b(new C2052F0(((InterfaceC6991f0) this.f29277b).mo4869a(c5656f.f19163a.mo8250c(), c5656f.f19163a.getLayoutDirection(), c5656f), 6, (C23877B5.a) this.f29278c));
        }
    }
}
