package O4;

import Ba.j0;
import Ba.l0;
import S.t1;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Iterator;
import kotlin.Unit;
import p331q0.C5768k0;
import p338q8.Q4;

/* JADX INFO: renamed from: O4.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1811v implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14732b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14733c;

    public /* synthetic */ C1811v(Object obj, int i10, Object obj2) {
        this.f14731a = i10;
        this.f14732b = obj;
        this.f14733c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        G g10;
        G gF;
        int i10;
        Object obj2 = this.f14732b;
        Object obj3 = this.f14733c;
        switch (this.f14731a) {
            case 0:
                M navOptions = (M) obj;
                kotlin.jvm.internal.l.g(navOptions, "$this$navOptions");
                Unit unit = Unit.f62964a;
                L.a aVar = navOptions.f14667a;
                aVar.f14663f = 0;
                aVar.f14664g = 0;
                aVar.f14665h = -1;
                aVar.f14666i = -1;
                G g11 = (G) obj2;
                if (g11 instanceof H) {
                    int i11 = G.f14631f;
                    Iterator it = G.a.b(g11).iterator();
                    do {
                        C1812w c1812w = (C1812w) obj3;
                        if (it.hasNext()) {
                            g10 = (G) it.next();
                            gF = c1812w.f14735b.f();
                        } else {
                            int i12 = H.f14643h;
                            navOptions.f14670d = H.a.a(c1812w.f14735b.g()).f14633b.f16919e;
                            new O1.q(1);
                            Unit unit2 = Unit.f62964a;
                            navOptions.f14671e = true;
                        }
                    } while (!kotlin.jvm.internal.l.c(g10, gF != null ? gF.f14634c : null));
                }
                return Unit.f62964a;
            case 1:
                l0 l0Var = (l0) obj;
                MusicContentFragment musicContentFragment = (MusicContentFragment) obj2;
                LayerDrawable layerDrawable = musicContentFragment.f41443b;
                if (layerDrawable != null) {
                    kotlin.jvm.internal.l.d(l0Var);
                    j0.c(layerDrawable, l0Var);
                }
                View view = (View) obj3;
                int color = view.getContext().getColor(R.color.bottom_navigation_active_indicator);
                Q4 q10 = musicContentFragment.f41442a;
                if (q10 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                BottomNavigationView bottomNavigationView = q10.f70867Z;
                if (bottomNavigationView != null) {
                    if (!kotlin.jvm.internal.l.c(l0Var, l0.f1160c)) {
                        color = com.apple.android.music.utils.F.a(color, l0Var.f1162b.invoke().intValue(), l0Var.f1161a);
                    }
                    bottomNavigationView.setItemActiveIndicatorColor(ColorStateList.valueOf(color));
                }
                Q4 q11 = musicContentFragment.f41442a;
                if (q11 == null) {
                    kotlin.jvm.internal.l.m("binding");
                    throw null;
                }
                Context context = view.getContext();
                if (kotlin.jvm.internal.l.c(l0Var, l0.f1160c)) {
                    i10 = R.color.selector_bottom_navigation_text;
                } else {
                    i10 = l0Var.f1161a ? R.color.selector_bottom_navigation_text_dark : R.color.selector_bottom_navigation_text_light;
                }
                q11.o0(p235l2.a.b(context, i10));
                return Unit.f62964a;
            default:
                ((C5768k0) obj2).f69215a.setValue(new S.H((S.K) obj3, (t1) obj));
                return Unit.f62964a;
        }
    }
}
