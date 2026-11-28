package p389Sb;

import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.replayinapp.ReplayInAppFragment;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p424U5.C6640a;
import p424U5.C6645f;
import p790o5.InterfaceC21050a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p930wa.InterfaceC24556B0;
import p984z0.C25549S;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.Y2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5992Y2 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20221a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20222b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20223c;

    public /* synthetic */ C5992Y2(Object obj, int i10, Object obj2) {
        this.f20221a = i10;
        this.f20222b = obj;
        this.f20223c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f20222b;
        Object obj3 = this.f20223c;
        switch (this.f20221a) {
            case 0:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                String str = (String) obj2;
                if (str != null) {
                    C24249H.m30468h(str, semantics);
                }
                String str2 = (String) obj3;
                if (str2 != null) {
                    C24249H.m30476p(str2, semantics);
                }
                return Unit.f64582a;
            case 1:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                ((C6645f) obj2).f22420b.insert(_connection, (C6640a) obj3);
                return Unit.f64582a;
            default:
                C25549S DisposableEffect = (C25549S) obj;
                int i10 = ReplayInAppFragment.f49762e;
                C19981l.m26525g(DisposableEffect, "$this$DisposableEffect");
                if (((InterfaceC24556B0) ((InterfaceC25623t0) obj3).getValue()) != null) {
                    EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
                    C13332c.m16938i((ReplayInAppFragment) obj2, null);
                }
                return new ReplayInAppFragment.C14465d();
        }
    }
}
