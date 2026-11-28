package p377S;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9187u;
import androidx.lifecycle.InterfaceC9129A;
import androidx.lifecycle.InterfaceC9131C;
import androidx.navigation.fragment.FragmentNavigator;
import com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl;
import com.apple.android.music.player.C13834m0;
import com.apple.android.music.player.C13834m0.a;
import com.apple.android.music.player.C13834m0.b;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.gms.internal.cast.BinderC16690Z;
import com.google.android.gms.internal.cast.C16674X;
import com.google.android.gms.internal.cast.C16726d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import ne.C20856m;
import p149Gj.C1709B;
import p278N4.C3832m;
import p298O4.C4386s;
import p315P0.InterfaceC4570p;
import p478X0.InterfaceC7568e;
import p558b0.C9641U0;
import p582ce.C10309b;
import p582ce.C10312e;
import p649g1.C18623c;
import p731k8.C19754V;
import p740l0.C20101t;
import p757m1.AbstractC20556y0;
import p786o1.C20962H;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p850r9.C22936f;
import p902ui.C23530a;
import p921w1.C24249H;
import p921w1.C24270k;
import p921w1.InterfaceC24253L;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: S.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5616o1 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19071a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19072b;

    public /* synthetic */ C5616o1(Object obj, int i10) {
        this.f19071a = i10;
        this.f19072b = obj;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f19072b;
        switch (this.f19071a) {
            case 0:
                AbstractC20556y0.a.m27088k((AbstractC20556y0.a) obj, (AbstractC20556y0) obj2, 0, 0);
                return Unit.f64582a;
            case 1:
                AbstractC20556y0.a layout = (AbstractC20556y0.a) obj;
                C19981l.m26525g(layout, "$this$layout");
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    layout.m27094h((AbstractC20556y0) it.next(), 0, 0, 0.0f);
                }
                return Unit.f64582a;
            case 2:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 0);
                C24249H.m30468h((String) obj2, semantics);
                return Unit.f64582a;
            case 3:
                final C4386s entry = (C4386s) obj;
                C19981l.m26525g(entry, "entry");
                final FragmentNavigator fragmentNavigator = (FragmentNavigator) obj2;
                return new InterfaceC9129A() { // from class: androidx.navigation.fragment.d
                    @Override // androidx.lifecycle.InterfaceC9129A
                    /* JADX INFO: renamed from: i */
                    public final void mo205i(InterfaceC9131C interfaceC9131C, AbstractC9187u.a aVar) {
                        AbstractC9187u.a aVar2 = AbstractC9187u.a.ON_RESUME;
                        FragmentNavigator fragmentNavigator2 = fragmentNavigator;
                        C4386s c4386s = entry;
                        if (aVar == aVar2 && ((List) fragmentNavigator2.m6691b().f14890e.f16334a.getValue()).contains(c4386s)) {
                            if (FragmentNavigator.m13108n()) {
                                Objects.toString(c4386s);
                                interfaceC9131C.toString();
                            }
                            fragmentNavigator2.m6691b().mo6700b(c4386s);
                        }
                        if (aVar == AbstractC9187u.a.ON_DESTROY) {
                            fragmentNavigator2.getClass();
                            if (FragmentNavigator.m13108n()) {
                                Objects.toString(c4386s);
                                interfaceC9131C.toString();
                            }
                            fragmentNavigator2.m6691b().mo6700b(c4386s);
                        }
                    }
                };
            case 4:
                String it2 = (String) obj;
                C19981l.m26525g(it2, "it");
                ((InterfaceC25623t0) obj2).setValue(C1709B.m2886q0(64, it2));
                return Unit.f64582a;
            case 5:
                C22936f c22936f = (C22936f) obj;
                String str = JoinCollabUpsellFragment.f39929h;
                Objects.toString(c22936f);
                Error error = c22936f.f76603a;
                JoinCollabUpsellFragment joinCollabUpsellFragment = (JoinCollabUpsellFragment) obj2;
                if (error != null) {
                    Objects.toString(error);
                    JoinSocialSessionModel.INSTANCE.getClass();
                    String str2 = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                    Bundle arguments = joinCollabUpsellFragment.getArguments();
                    C19981l.m26522d(arguments);
                    C19754V.m26291d(arguments, joinCollabUpsellFragment, str2);
                } else {
                    JoinSocialSessionModel.INSTANCE.getClass();
                    String str3 = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                    Bundle arguments2 = joinCollabUpsellFragment.getArguments();
                    C19981l.m26522d(arguments2);
                    Long l = c22936f.f76605c;
                    C19981l.m26522d(l);
                    arguments2.putLong("collab_new_PID", l.longValue());
                    Unit unit = Unit.f64582a;
                    C19754V.m26291d(arguments2, joinCollabUpsellFragment, str3);
                }
                ExtensionsKt.m19317w(joinCollabUpsellFragment);
                return Unit.f64582a;
            case 6:
                return MediaApiRepositoryImpl.adjustRecommendationModuleIfNeeded$lambda$32$lambda$24((MediaApiRepositoryImpl) obj2, (Throwable) obj);
            case 7:
                C10309b c10309b = (C10309b) obj;
                C13834m0 c13834m0 = (C13834m0) obj2;
                c13834m0.f48264e = c10309b;
                C13834m0.a aVar = c13834m0.new a();
                c10309b.m14783c().m14802a(aVar, C10312e.class);
                c13834m0.f48266g = aVar;
                C13834m0.b bVar = c13834m0.new b();
                C20856m.m27423d("Must be called from the main thread.");
                BinderC16690Z binderC16690Z = c10309b.f37810h;
                C16726d0 c16726d0 = binderC16690Z.f54477i;
                if (c16726d0 != null) {
                    c16726d0.m20515a(bVar);
                    C16674X c16674x = new C16674X(c16726d0);
                    binderC16690Z.f54474f.getClass();
                    C3832m.m5878b();
                    C3832m.m5879c().f12876f = c16674x;
                }
                c13834m0.f48265f = bVar;
                return Unit.f64582a;
            case 8:
                C20101t c20101t = (C20101t) obj2;
                C9641U0 c9641u0 = c20101t.f64993U;
                Boolean bool = Boolean.TRUE;
                c9641u0.f34936t.setValue(bool);
                c20101t.f64993U.f34935s.setValue(bool);
                C9641U0 c9641u1 = c20101t.f64993U;
                CharSequence charSequenceMo6862a = ((InterfaceC4570p) obj).mo6862a();
                C19981l.m26523e(charSequenceMo6862a, "null cannot be cast to non-null type kotlin.String");
                C20101t.m26643u2(c9641u1, (String) charSequenceMo6862a, c20101t.f64994V);
                return bool;
            case 9:
                InterfaceC7568e record = (InterfaceC7568e) obj;
                C19981l.m26525g(record, "$this$record");
                C18623c.m24753h((C20962H) obj2);
                return Unit.f64582a;
            default:
                InterfaceC24253L interfaceC24253L = (InterfaceC24253L) obj;
                Object objInvoke = ((InterfaceC21222a) obj2).invoke();
                if (Float.isNaN(((Number) objInvoke).floatValue())) {
                    objInvoke = null;
                }
                Float f10 = (Float) objInvoke;
                C24249H.m30473m(interfaceC24253L, new C24270k(f10 != null ? f10.floatValue() : 0.0f, new C23530a(0.0f, 1.0f), 0));
                return Unit.f64582a;
        }
    }
}
