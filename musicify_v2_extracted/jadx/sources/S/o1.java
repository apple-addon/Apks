package S;

import O4.C1808s;
import android.os.Bundle;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import androidx.navigation.fragment.FragmentNavigator;
import com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryImpl;
import com.apple.android.music.player.C3946m0;
import com.apple.android.music.player.C3946m0.a;
import com.apple.android.music.player.C3946m0.b;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.gms.internal.cast.C4377d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p060ce.C3202b;
import p060ce.C3205e;
import p233l0.C5305t;
import p283ne.C5538m;
import p447w1.C6556k;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o1 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f18831b;

    public /* synthetic */ o1(Object obj, int i10) {
        this.f18830a = i10;
        this.f18831b = obj;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        Object obj2 = this.f18831b;
        switch (this.f18830a) {
            case 0:
                m1.y0.a.k((m1.y0.a) obj, (p252m1.y0) obj2, 0, 0);
                return Unit.f62964a;
            case 1:
                m1.y0.a layout = (m1.y0.a) obj;
                kotlin.jvm.internal.l.g(layout, "$this$layout");
                Iterator it = ((ArrayList) obj2).iterator();
                while (it.hasNext()) {
                    layout.h((p252m1.y0) it.next(), 0, 0, 0.0f);
                }
                return Unit.f62964a;
            case 2:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 0);
                p447w1.H.h((String) obj2, semantics);
                return Unit.f62964a;
            case 3:
                final C1808s entry = (C1808s) obj;
                kotlin.jvm.internal.l.g(entry, "entry");
                final FragmentNavigator fragmentNavigator = (FragmentNavigator) obj2;
                return new androidx.lifecycle.A() { // from class: androidx.navigation.fragment.d
                    @Override // androidx.lifecycle.A
                    public final void i(C c10, AbstractC2922u.a aVar) {
                        AbstractC2922u.a aVar2 = AbstractC2922u.a.ON_RESUME;
                        FragmentNavigator fragmentNavigator2 = fragmentNavigator;
                        C1808s c1808s = entry;
                        if (aVar == aVar2 && ((List) fragmentNavigator2.b().f14702e.f16135a.getValue()).contains(c1808s)) {
                            if (FragmentNavigator.n()) {
                                Objects.toString(c1808s);
                                c10.toString();
                            }
                            fragmentNavigator2.b().b(c1808s);
                        }
                        if (aVar == AbstractC2922u.a.ON_DESTROY) {
                            fragmentNavigator2.getClass();
                            if (FragmentNavigator.n()) {
                                Objects.toString(c1808s);
                                c10.toString();
                            }
                            fragmentNavigator2.b().b(c1808s);
                        }
                    }
                };
            case 4:
                String it2 = (String) obj;
                kotlin.jvm.internal.l.g(it2, "it");
                ((InterfaceC7000t0) obj2).setValue(Gj.B.q0(64, it2));
                return Unit.f62964a;
            case 5:
                p359r9.f fVar = (p359r9.f) obj;
                String str = JoinCollabUpsellFragment.f38758h;
                Objects.toString(fVar);
                Error error = fVar.f74881a;
                JoinCollabUpsellFragment joinCollabUpsellFragment = (JoinCollabUpsellFragment) obj2;
                if (error != null) {
                    Objects.toString(error);
                    JoinSocialSessionModel.INSTANCE.getClass();
                    String str2 = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                    Bundle arguments = joinCollabUpsellFragment.getArguments();
                    kotlin.jvm.internal.l.d(arguments);
                    p221k8.V.d(arguments, joinCollabUpsellFragment, str2);
                } else {
                    JoinSocialSessionModel.INSTANCE.getClass();
                    String str3 = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                    Bundle arguments2 = joinCollabUpsellFragment.getArguments();
                    kotlin.jvm.internal.l.d(arguments2);
                    Long l = fVar.f74883c;
                    kotlin.jvm.internal.l.d(l);
                    arguments2.putLong("collab_new_PID", l.longValue());
                    Unit unit = Unit.f62964a;
                    p221k8.V.d(arguments2, joinCollabUpsellFragment, str3);
                }
                ExtensionsKt.w(joinCollabUpsellFragment);
                return Unit.f62964a;
            case 6:
                return MediaApiRepositoryImpl.adjustRecommendationModuleIfNeeded$lambda$32$lambda$24((MediaApiRepositoryImpl) obj2, (Throwable) obj);
            case 7:
                C3202b c3202b = (C3202b) obj;
                C3946m0 c3946m0 = (C3946m0) obj2;
                c3946m0.f46989e = c3202b;
                C3946m0.a aVar = c3946m0.new a();
                c3202b.c().a(aVar, C3205e.class);
                c3946m0.f46991g = aVar;
                C3946m0.b bVar = c3946m0.new b();
                C5538m.d("Must be called from the main thread.");
                com.google.android.gms.internal.cast.Z z10 = c3202b.f37231h;
                C4377d0 c4377d0 = z10.f53041i;
                if (c4377d0 != null) {
                    c4377d0.a(bVar);
                    com.google.android.gms.internal.cast.X x10 = new com.google.android.gms.internal.cast.X(c4377d0);
                    z10.f53038f.getClass();
                    N4.m.b();
                    N4.m.c().f12722f = x10;
                }
                c3946m0.f46990f = bVar;
                return Unit.f62964a;
            case 8:
                C5305t c5305t = (C5305t) obj2;
                p024b0.U0 u9 = c5305t.f63370U;
                Boolean bool = Boolean.TRUE;
                u9.f34408t.setValue(bool);
                c5305t.f63370U.f34407s.setValue(bool);
                p024b0.U0 u10 = c5305t.f63370U;
                CharSequence charSequenceA = ((P0.p) obj).a();
                kotlin.jvm.internal.l.e(charSequenceA, "null cannot be cast to non-null type kotlin.String");
                C5305t.u2(u10, (String) charSequenceA, c5305t.f63371V);
                return bool;
            case 9:
                X0.e record = (X0.e) obj;
                kotlin.jvm.internal.l.g(record, "$this$record");
                p133g1.c.h((p291o1.H) obj2);
                return Unit.f62964a;
            default:
                p447w1.L l10 = (p447w1.L) obj;
                Object objInvoke = ((p308oi.a) obj2).invoke();
                if (Float.isNaN(((Number) objInvoke).floatValue())) {
                    objInvoke = null;
                }
                Float f10 = (Float) objInvoke;
                p447w1.H.m(l10, new C6556k(f10 != null ? f10.floatValue() : 0.0f, new p425ui.a(0.0f, 1.0f), 0));
                return Unit.f62964a;
        }
    }
}
