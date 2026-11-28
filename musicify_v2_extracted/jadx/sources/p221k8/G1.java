package p221k8;

import Nj.K;
import O.C1769p0;
import O0.c;
import O0.h;
import O0.i;
import R1.e;
import S.C2062f1;
import S.C2076l;
import S.C2093u;
import S.InterfaceC2095v;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.g;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p200j8.B;
import p200j8.C;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p338q8.O0;
import p506z0.C6994q;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p506z0.S0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class G1 {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f61971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ float f61972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Context f61973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ l<C, Unit> f61974d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ C f61975e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ l<C, Unit> f61976f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ C f61977g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, float f10, Context context, l<? super C, Unit> lVar, C c10, l<? super C, Unit> lVar2, C c11) {
            this.f61971a = str;
            this.f61972b = f10;
            this.f61973c = context;
            this.f61974d = lVar;
            this.f61975e = c10;
            this.f61976f = lVar2;
            this.f61977g = c11;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2095v BoxWithConstraints = interfaceC2095v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                i iVarB = ExtensionsKt.b(C2062f1.s(i.a.f14365a, Math.min(BoxWithConstraints.d() * 0.75f, BR.structureController)), "concert_hub_location_tooltip", interfaceC6988n2);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                i iVarC = h.c(iVarB, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                interfaceC6988n2.P(961640139);
                Object objA = interfaceC6988n2.A();
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (objA == c0912a) {
                    objA = new C1769p0(5);
                    interfaceC6988n2.t(objA);
                }
                l lVar = (l) objA;
                interfaceC6988n2.J();
                interfaceC6988n2.P(961654178);
                final String str = this.f61971a;
                boolean zO = interfaceC6988n2.O(str);
                final float f10 = this.f61972b;
                boolean zD = zO | interfaceC6988n2.d(f10);
                final Context context = this.f61973c;
                boolean zC = zD | interfaceC6988n2.C(context);
                final l<C, Unit> lVar2 = this.f61974d;
                boolean zO2 = zC | interfaceC6988n2.O(lVar2);
                final C c10 = this.f61975e;
                boolean zO3 = zO2 | interfaceC6988n2.O(c10);
                final l<C, Unit> lVar3 = this.f61976f;
                boolean zO4 = zO3 | interfaceC6988n2.O(lVar3);
                final C c11 = this.f61977g;
                boolean zO5 = interfaceC6988n2.O(c11) | zO4;
                Object objA2 = interfaceC6988n2.A();
                if (zO5 || objA2 == c0912a) {
                    l lVar4 = new l() { // from class: k8.C1
                        @Override // p308oi.l
                        public final Object invoke(Object obj) {
                            ImageView imageView;
                            View view = (View) obj;
                            kotlin.jvm.internal.l.g(view, "view");
                            DataBinderMapperImpl dataBinderMapperImpl = g.f30584a;
                            O0 o10 = (O0) ViewDataBinding.o(view);
                            if (o10 != null) {
                                o10.x0(R.string.nearby_location_change_title);
                            }
                            if (o10 != null) {
                                o10.w0(str);
                            }
                            if (o10 != null) {
                                o10.t0(true);
                            }
                            if (o10 != null) {
                                o10.u0(f10);
                            }
                            if (o10 != null) {
                                o10.v0(view.getResources().getDimension(R.dimen.tooltip_arrow_height));
                            }
                            if (o10 != null) {
                                o10.y0(true);
                            }
                            if (o10 != null) {
                                o10.o0(view.getResources().getDimension(R.dimen.endMargin));
                            }
                            if (o10 != null) {
                                o10.s0(view.getResources().getDimension(R.dimen.tooltip_image_width));
                            }
                            if (o10 != null) {
                                o10.p0(view.getResources().getDimension(R.dimen.tooltip_image_height));
                            }
                            Context context2 = context;
                            if (o10 != null) {
                                o10.r0(Integer.valueOf(context2.getColor(R.color.secondary_label_color)));
                            }
                            if (o10 != null) {
                                o10.q0(context2.getDrawable(R.drawable.concerts_bubbletip_button_locationfill));
                            }
                            final l lVar5 = lVar2;
                            final l lVar6 = lVar3;
                            final C c12 = c11;
                            if (o10 != null && (imageView = o10.f70684Y) != null) {
                                final C c13 = c10;
                                imageView.setOnClickListener(new View.OnClickListener() { // from class: k8.D1
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        C c14 = c13;
                                        B b10 = c14.f60244a;
                                        double d10 = b10.f60240a;
                                        p200j8.K placeType = b10.f60243d;
                                        kotlin.jvm.internal.l.g(placeType, "placeType");
                                        B b11 = new B(d10, b10.f60241b, false, placeType);
                                        String geoHash = c14.f60245b;
                                        kotlin.jvm.internal.l.g(geoHash, "geoHash");
                                        String displayName = c14.f60246c;
                                        kotlin.jvm.internal.l.g(displayName, "displayName");
                                        String title = c14.f60247d;
                                        kotlin.jvm.internal.l.g(title, "title");
                                        String subtitle = c14.f60248e;
                                        kotlin.jvm.internal.l.g(subtitle, "subtitle");
                                        lVar5.invoke(new C(b11, geoHash, displayName, title, subtitle));
                                        lVar6.invoke(c12);
                                    }
                                });
                            }
                            ((ComposeView) view.findViewById(R.id.composeView)).setContent(new H0.h(-1049693234, new F1(lVar5, c12, lVar6), true));
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(lVar4);
                    objA2 = lVar4;
                }
                interfaceC6988n2.J();
                e.b(lVar, null, (l) objA2, interfaceC6988n2, 6, 2);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    public static final void a(final l<? super C, Unit> onLocationUpdated, final l<? super C, Unit> dismissLocationTooltip, final C showTooltip, final float f10, final C locationFilterState, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994q;
        kotlin.jvm.internal.l.g(onLocationUpdated, "onLocationUpdated");
        kotlin.jvm.internal.l.g(dismissLocationTooltip, "dismissLocationTooltip");
        kotlin.jvm.internal.l.g(showTooltip, "showTooltip");
        kotlin.jvm.internal.l.g(locationFilterState, "locationFilterState");
        C6994q c6994qI = interfaceC6988n.i(-1896578166);
        if ((((c6994qI.C(onLocationUpdated) ? 4 : 2) | i10 | (c6994qI.C(dismissLocationTooltip) ? 32 : 16) | (c6994qI.O(showTooltip) ? 256 : 128) | (c6994qI.d(f10) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.O(locationFilterState) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ)) & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            c6994q = c6994qI;
            C2093u.a(null, null, H0.i.c(-1165616160, true, new a(O1.q.s(c6994qI, R.string.nearby_location_change_subtitle), f10, (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b), onLocationUpdated, locationFilterState, dismissLocationTooltip, showTooltip), c6994qI), c6994q, 3072, 7);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(dismissLocationTooltip, showTooltip, f10, locationFilterState, i10) { // from class: k8.B1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ l f61908b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ C f61909c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ float f61910d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ C f61911e;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    float f11 = this.f61910d;
                    C c10 = this.f61911e;
                    G1.a(this.f61907a, this.f61908b, this.f61909c, f11, c10, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
