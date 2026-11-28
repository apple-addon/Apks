package p731k8;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p555ui.platform.ComposeView;
import androidx.databinding.C8878g;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p151H0.C1853i;
import p292Nj.C4060K;
import p293O.C4240p0;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p358R1.C4926e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5632u;
import p377S.InterfaceC5635v;
import p710j8.C19328B;
import p710j8.C19329C;
import p710j8.EnumC19337K;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p829q8.AbstractC22108O0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.G1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19712G1 {

    /* JADX INFO: renamed from: k8.G1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f63577a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ float f63578b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Context f63579c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63580d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C19329C f63581e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63582f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ C19329C f63583g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, float f10, Context context, InterfaceC21233l<? super C19329C, Unit> interfaceC21233l, C19329C c19329c, InterfaceC21233l<? super C19329C, Unit> interfaceC21233l2, C19329C c19329c2) {
            this.f63577a = str;
            this.f63578b = f10;
            this.f63579c = context;
            this.f63580d = interfaceC21233l;
            this.f63581e = c19329c;
            this.f63582f = interfaceC21233l2;
            this.f63583g = c19329c2;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5635v BoxWithConstraints = interfaceC5635v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C5589f1.m8208s(InterfaceC4280i.a.f14547a, Math.min(BoxWithConstraints.mo8236d() * 0.75f, C13449BR.structureController)), "concert_hub_location_tooltip", interfaceC25604n2);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                interfaceC25604n2.mo31810P(961640139);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C4240p0(5);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(961654178);
                final String str = this.f63577a;
                boolean zMo31809O = interfaceC25604n2.mo31809O(str);
                final float f10 = this.f63578b;
                boolean zMo31814d = zMo31809O | interfaceC25604n2.mo31814d(f10);
                final Context context = this.f63579c;
                boolean zMo31797C = zMo31814d | interfaceC25604n2.mo31797C(context);
                final InterfaceC21233l<C19329C, Unit> interfaceC21233l2 = this.f63580d;
                boolean zMo31809O2 = zMo31797C | interfaceC25604n2.mo31809O(interfaceC21233l2);
                final C19329C c19329c = this.f63581e;
                boolean zMo31809O3 = zMo31809O2 | interfaceC25604n2.mo31809O(c19329c);
                final InterfaceC21233l<C19329C, Unit> interfaceC21233l3 = this.f63582f;
                boolean zMo31809O4 = zMo31809O3 | interfaceC25604n2.mo31809O(interfaceC21233l3);
                final C19329C c19329c2 = this.f63583g;
                boolean zMo31809O5 = interfaceC25604n2.mo31809O(c19329c2) | zMo31809O4;
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O5 || objMo31795A2 == c26305a) {
                    InterfaceC21233l interfaceC21233l4 = new InterfaceC21233l() { // from class: k8.C1
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            ImageView imageView;
                            View view = (View) obj;
                            C19981l.m26525g(view, "view");
                            DataBinderMapperImpl dataBinderMapperImpl = C8878g.f31038a;
                            AbstractC22108O0 abstractC22108O0 = (AbstractC22108O0) ViewDataBinding.m11676o(view);
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28690x0(R.string.nearby_location_change_title);
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28689w0(str);
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28686t0(true);
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28687u0(f10);
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28688v0(view.getResources().getDimension(R.dimen.tooltip_arrow_height));
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28691y0(true);
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28681o0(view.getResources().getDimension(R.dimen.endMargin));
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28685s0(view.getResources().getDimension(R.dimen.tooltip_image_width));
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28682p0(view.getResources().getDimension(R.dimen.tooltip_image_height));
                            }
                            Context context2 = context;
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28684r0(Integer.valueOf(context2.getColor(R.color.secondary_label_color)));
                            }
                            if (abstractC22108O0 != null) {
                                abstractC22108O0.mo28683q0(context2.getDrawable(R.drawable.concerts_bubbletip_button_locationfill));
                            }
                            final InterfaceC21233l interfaceC21233l5 = interfaceC21233l2;
                            final InterfaceC21233l interfaceC21233l6 = interfaceC21233l3;
                            final C19329C c19329c3 = c19329c2;
                            if (abstractC22108O0 != null && (imageView = abstractC22108O0.f72392Y) != null) {
                                final C19329C c19329c4 = c19329c;
                                imageView.setOnClickListener(new View.OnClickListener() { // from class: k8.D1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        C19329C c19329c5 = c19329c4;
                                        C19328B c19328b = c19329c5.f61815a;
                                        double d10 = c19328b.f61811a;
                                        EnumC19337K placeType = c19328b.f61814d;
                                        C19981l.m26525g(placeType, "placeType");
                                        C19328B c19328b2 = new C19328B(d10, c19328b.f61812b, false, placeType);
                                        String geoHash = c19329c5.f61816b;
                                        C19981l.m26525g(geoHash, "geoHash");
                                        String displayName = c19329c5.f61817c;
                                        C19981l.m26525g(displayName, "displayName");
                                        String title = c19329c5.f61818d;
                                        C19981l.m26525g(title, "title");
                                        String subtitle = c19329c5.f61819e;
                                        C19981l.m26525g(subtitle, "subtitle");
                                        interfaceC21233l5.invoke(new C19329C(c19328b2, geoHash, displayName, title, subtitle));
                                        interfaceC21233l6.invoke(c19329c3);
                                    }
                                });
                            }
                            ((ComposeView) view.findViewById(R.id.composeView)).setContent(new C1852h(-1049693234, new C19709F1(interfaceC21233l5, c19329c3, interfaceC21233l6), true));
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(interfaceC21233l4);
                    objMo31795A2 = interfaceC21233l4;
                }
                interfaceC25604n2.mo31804J();
                C4926e.m7171b(interfaceC21233l, null, (InterfaceC21233l) objMo31795A2, interfaceC25604n2, 6, 2);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m26280a(final InterfaceC21233l<? super C19329C, Unit> onLocationUpdated, final InterfaceC21233l<? super C19329C, Unit> dismissLocationTooltip, final C19329C showTooltip, final float f10, final C19329C locationFilterState, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613q;
        C19981l.m26525g(onLocationUpdated, "onLocationUpdated");
        C19981l.m26525g(dismissLocationTooltip, "dismissLocationTooltip");
        C19981l.m26525g(showTooltip, "showTooltip");
        C19981l.m26525g(locationFilterState, "locationFilterState");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1896578166);
        if ((((c25613qMo31819i.mo31797C(onLocationUpdated) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(dismissLocationTooltip) ? 32 : 16) | (c25613qMo31819i.mo31809O(showTooltip) ? 256 : 128) | (c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31809O(locationFilterState) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ)) & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            c25613q = c25613qMo31819i;
            C5632u.m8234a(null, null, C1853i.m3073c(-1165616160, true, new a(C4303q.m6520s(c25613qMo31819i, R.string.nearby_location_change_subtitle), f10, (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b), onLocationUpdated, locationFilterState, dismissLocationTooltip, showTooltip), c25613qMo31819i), c25613q, 3072, 7);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(dismissLocationTooltip, showTooltip, f10, locationFilterState, i10) { // from class: k8.B1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f63512b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C19329C f63513c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f63514d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C19329C f63515e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    float f11 = this.f63514d;
                    C19329C c19329c = this.f63515e;
                    C19712G1.m26280a(this.f63511a, this.f63512b, this.f63513c, f11, c19329c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
