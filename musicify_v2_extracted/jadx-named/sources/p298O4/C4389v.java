package p298O4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.utils.C15493F;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0322j0;
import p032Ba.C0326l0;
import p295O1.C4303q;
import p377S.C5533H;
import p377S.C5541K;
import p377S.InterfaceC5631t1;
import p742l2.C20117a;
import p803oi.InterfaceC21233l;
import p822q0.C21810k0;
import p829q8.AbstractC22146Q4;

/* JADX INFO: renamed from: O4.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4389v implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14919a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14920b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14921c;

    public /* synthetic */ C4389v(Object obj, int i10, Object obj2) {
        this.f14919a = i10;
        this.f14920b = obj;
        this.f14921c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        C4350G c4350g;
        C4350G c4350gM7307f;
        int i10;
        Object obj2 = this.f14920b;
        Object obj3 = this.f14921c;
        switch (this.f14919a) {
            case 0:
                C4356M navOptions = (C4356M) obj;
                C19981l.m26525g(navOptions, "$this$navOptions");
                Unit unit = Unit.f64582a;
                C4355L.a aVar = navOptions.f14854a;
                aVar.f14850f = 0;
                aVar.f14851g = 0;
                aVar.f14852h = -1;
                aVar.f14853i = -1;
                C4350G c4350g2 = (C4350G) obj2;
                if (c4350g2 instanceof C4351H) {
                    int i11 = C4350G.f14818f;
                    Iterator it = C4350G.a.m6669b(c4350g2).iterator();
                    do {
                        C4390w c4390w = (C4390w) obj3;
                        if (it.hasNext()) {
                            c4350g = (C4350G) it.next();
                            c4350gM7307f = c4390w.f14923b.m7307f();
                        } else {
                            int i12 = C4351H.f14830h;
                            navOptions.f14857d = C4351H.a.m6674a(c4390w.f14923b.m7308g()).f14820b.f17135e;
                            new C4303q(1);
                            Unit unit2 = Unit.f64582a;
                            navOptions.f14858e = true;
                        }
                    } while (!C19981l.m26521c(c4350g, c4350gM7307f != null ? c4350gM7307f.f14821c : null));
                }
                return Unit.f64582a;
            case 1:
                C0326l0 c0326l0 = (C0326l0) obj;
                MusicContentFragment musicContentFragment = (MusicContentFragment) obj2;
                LayerDrawable layerDrawable = musicContentFragment.f42635b;
                if (layerDrawable != null) {
                    C19981l.m26522d(c0326l0);
                    C0322j0.m543c(layerDrawable, c0326l0);
                }
                View view = (View) obj3;
                int color = view.getContext().getColor(R.color.bottom_navigation_active_indicator);
                AbstractC22146Q4 abstractC22146Q4 = musicContentFragment.f42634a;
                if (abstractC22146Q4 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                BottomNavigationView bottomNavigationView = abstractC22146Q4.f72575Z;
                if (bottomNavigationView != null) {
                    if (!C19981l.m26521c(c0326l0, C0326l0.f1142c)) {
                        color = C15493F.m19321a(color, c0326l0.f1144b.invoke().intValue(), c0326l0.f1143a);
                    }
                    bottomNavigationView.setItemActiveIndicatorColor(ColorStateList.valueOf(color));
                }
                AbstractC22146Q4 abstractC22146Q5 = musicContentFragment.f42634a;
                if (abstractC22146Q5 == null) {
                    C19981l.m26531m("binding");
                    throw null;
                }
                Context context = view.getContext();
                if (C19981l.m26521c(c0326l0, C0326l0.f1142c)) {
                    i10 = R.color.selector_bottom_navigation_text;
                } else {
                    i10 = c0326l0.f1143a ? R.color.selector_bottom_navigation_text_dark : R.color.selector_bottom_navigation_text_light;
                }
                abstractC22146Q5.mo28710o0(C20117a.m26662b(context, i10));
                return Unit.f64582a;
            default:
                ((C21810k0) obj2).f70915a.setValue(new C5533H((C5541K) obj3, (InterfaceC5631t1) obj));
                return Unit.f64582a;
        }
    }
}
