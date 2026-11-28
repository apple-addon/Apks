package p731k8;

import ai.C8541r;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0748c;
import p151H0.C1853i;
import p212K.C3018i1;
import p212K.C3039p1;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5833B3;
import p539a0.C8365h;
import p559b1.C9743d;
import p710j8.C19329C;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p862s0.C23007c;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.n1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19823n1 {

    /* JADX INFO: renamed from: k8.n1$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.concerts.composables.ConcertHubLocationRecentSectionKt$ConcertHubLocationRecentSection$1$1", m24904f = "ConcertHubLocationRecentSection.kt", m24905l = {30}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f64072a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C3039p1 f64073b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3039p1 c3039p1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f64073b = c3039p1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f64073b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f64072a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                this.f64072a = 1;
                C3039p1 c3039p1 = this.f64073b;
                if (C0748c.m1382w(c3039p1, 0 - c3039p1.f9871a.mo31950p(), this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: k8.n1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3039p1 f64074a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C5833B3<C19329C> f64075b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f64076c;

        /* JADX WARN: Multi-variable type inference failed */
        public b(C3039p1 c3039p1, C5833B3<C19329C> c5833b3, InterfaceC21233l<? super C19329C, Unit> interfaceC21233l) {
            this.f64074a = c3039p1;
            this.f64075b = c5833b3;
            this.f64076c = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM4850c = C3018i1.m4850c(InterfaceC4280i.a.f14547a, this.f64074a, true, true);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4850c, interfaceC25604n2);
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
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                interfaceC25604n2.mo31810P(-1792847102);
                C5833B3<C19329C> c5833b3 = this.f64075b;
                int i10 = 0;
                for (C19329C c19329c : c5833b3.f19609a) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        C10076o.m14396z();
                        throw null;
                    }
                    C19329C c19329c2 = c19329c;
                    int i12 = i10;
                    C9743d c9743dM29346a = C23007c.m29346a();
                    interfaceC25604n2.mo31810P(-1776182012);
                    InterfaceC21233l<C19329C, Unit> interfaceC21233l = this.f64076c;
                    boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(c19329c2);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C19806j0(interfaceC21233l, 1, c19329c2);
                        interfaceC25604n2.mo31830t(objMo31795A);
                    }
                    InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                    interfaceC25604n2.mo31804J();
                    List list = c5833b3.f19609a;
                    C19832q1.m26324a(c19329c2, c9743dM29346a, interfaceC21222a, i12 < list.size() - 1, list.size() == 1, false, interfaceC25604n2, 0, 32);
                    i10 = i11;
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00be  */
    /* JADX WARN: Code duplicated, block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static final void m26318a(final C5833B3<C19329C> recentLocationsState, final InterfaceC21233l<? super C19329C, Unit> onUpdateSelection, InterfaceC21222a<Unit> clearRecentLocations, final float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21222a<Unit> interfaceC21222a;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(recentLocationsState, "recentLocationsState");
        C19981l.m26525g(onUpdateSelection, "onUpdateSelection");
        C19981l.m26525g(clearRecentLocations, "clearRecentLocations");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-777658406);
        int i11 = (c25613qMo31819i.mo31809O(recentLocationsState) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(onUpdateSelection) ? 32 : 16) | (c25613qMo31819i.mo31797C(clearRecentLocations) ? 256 : 128) | (c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) != 1170 || !c25613qMo31819i.mo31820j()) {
            if (!recentLocationsState.f19609a.isEmpty()) {
                C3039p1 c3039p1M4849b = C3018i1.m4849b(c25613qMo31819i);
                Object objM14448d0 = C10083v.m14448d0(recentLocationsState);
                c25613qMo31819i.mo31810P(-2088716331);
                boolean zMo31809O = c25613qMo31819i.mo31809O(c3039p1M4849b);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new a(c3039p1M4849b, null);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                C25555V.m31754g(objM14448d0, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
                interfaceC21222a = clearRecentLocations;
                C19856y1.m26331a(C4303q.m6520s(c25613qMo31819i, R.string.recent_locations), interfaceC21222a, C5589f1.m8197h(InterfaceC4280i.a.f14547a, 0.0f, f10, 1), C1853i.m3073c(230238248, true, new b(c3039p1M4849b, recentLocationsState, onUpdateSelection), c25613qMo31819i), C8365h.m10884a(C19826o1.f64084a), c25613qMo31819i, ((i11 >> 3) & 112) | 3072, 0);
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                final InterfaceC21222a<Unit> interfaceC21222a2 = interfaceC21222a;
                c25550s0M31919a0.f87827d = new InterfaceC21237p(onUpdateSelection, interfaceC21222a2, f10, i10) { // from class: k8.m1

                    /* JADX INFO: renamed from: b */
                    public final /* synthetic */ InterfaceC21233l f64058b;

                    /* JADX INFO: renamed from: c */
                    public final /* synthetic */ InterfaceC21222a f64059c;

                    /* JADX INFO: renamed from: d */
                    public final /* synthetic */ float f64060d;

                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(1);
                        InterfaceC21222a interfaceC21222a3 = this.f64059c;
                        float f11 = this.f64060d;
                        C19823n1.m26318a(this.f64057a, this.f64058b, interfaceC21222a3, f11, (InterfaceC25604n) obj, iM16738m);
                        return Unit.f64582a;
                    }
                };
            }
        }
        c25613qMo31819i.mo31803I();
        interfaceC21222a = clearRecentLocations;
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21222a interfaceC21222a3 = interfaceC21222a;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onUpdateSelection, interfaceC21222a3, f10, i10) { // from class: k8.m1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21233l f64058b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f64059c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ float f64060d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a4 = this.f64059c;
                    float f11 = this.f64060d;
                    C19823n1.m26318a(this.f64057a, this.f64058b, interfaceC21222a4, f11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
