package com.apple.android.music.player2;

import android.view.View;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p112F3.C1255m;
import p118F9.C1360f;
import p150H.AbstractC1761M0;
import p150H.AbstractC1765O0;
import p150H.C1763N0;
import p150H.C1767P0;
import p150H.C1771S;
import p150H.C1824p0;
import p150H.InterfaceC1775U;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2096b0;
import p170I.C2110g;
import p170I.C2128m;
import p195J3.C2533x;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5643x1;
import p377S.C5647z;
import p420U1.AbstractC6550D;
import p420U1.AbstractC6565j;
import p420U1.C6552F;
import p420U1.C6559d;
import p420U1.C6560e;
import p420U1.C6561f;
import p420U1.C6562g;
import p420U1.C6564i;
import p420U1.C6574s;
import p420U1.C6579x;
import p420U1.InterfaceC6549C;
import p420U1.InterfaceC6555I;
import p420U1.InterfaceC6581z;
import p438V0.C6981a0;
import p438V0.C6993g0;
import p499Y1.C7893f;
import p499Y1.C7894g;
import p568bc.C9916a;
import p568bc.C9927l;
import p757m1.C20480L;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p888u1.C23396a;
import p921w1.C24281v;
import p984z0.C25509B0;
import p984z0.C25512C0;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.C25629v0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25620s0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.player2.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13951Y {

    /* JADX INFO: renamed from: com.apple.android.music.player2.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f48607a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C6579x f48608b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ FullScreenVideoViewModel f48609c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ String f48610d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f48611e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f48612f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ long f48613g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String f48614h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f48615j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC21222a<Unit> f48616k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f48617l;

        /* JADX INFO: renamed from: x */
        public final /* synthetic */ InterfaceC21222a<Unit> f48618x;

        /* JADX INFO: renamed from: y */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f48619y;

        public a(long j10, C6579x c6579x, FullScreenVideoViewModel fullScreenVideoViewModel, String str, long j11, String str2, long j12, String str3, String str4, InterfaceC21222a interfaceC21222a, String str5, InterfaceC21222a interfaceC21222a2, InterfaceC25623t0 interfaceC25623t0) {
            this.f48607a = j10;
            this.f48608b = c6579x;
            this.f48609c = fullScreenVideoViewModel;
            this.f48610d = str;
            this.f48611e = j11;
            this.f48612f = str2;
            this.f48613g = j12;
            this.f48614h = str3;
            this.f48615j = str4;
            this.f48616k = interfaceC21222a;
            this.f48617l = str5;
            this.f48618x = interfaceC21222a2;
            this.f48619y = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2;
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5605l.m8222a(C5589f1.m8193d(C3058w.m4886b(AnimatedVisibility.mo3006b(aVar, C1824p0.m3042e(null, 3), C1824p0.m3043f(null, 3)), this.f48607a, C6981a0.f23513a), 1.0f), interfaceC25604n3, 0);
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            interfaceC25604n3.mo31810P(-1998673515);
            Object objMo31795A = interfaceC25604n3.mo31795A();
            Object obj = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj) {
                objMo31795A = new C25509B0(0L);
                interfaceC25604n3.mo31830t(objMo31795A);
            }
            Object objMo31795A2 = interfaceC25604n3.mo31795A();
            if (objMo31795A2 == obj) {
                Object c25512c0 = new C25512C0(Unit.f64582a, C25629v0.f88111a);
                interfaceC25604n3.mo31830t(c25512c0);
                objMo31795A2 = c25512c0;
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n3.mo31835y(C21471o0.f69651h);
            Object objMo31795A3 = interfaceC25604n3.mo31795A();
            if (objMo31795A3 == obj) {
                objMo31795A3 = new C6552F(interfaceC4289c);
                interfaceC25604n3.mo31830t(objMo31795A3);
            }
            C6552F c6552f = (C6552F) objMo31795A3;
            boolean zMo31797C = interfaceC25604n3.mo31797C(c6552f);
            C6579x c6579x = this.f48608b;
            boolean zMo31809O = zMo31797C | interfaceC25604n3.mo31809O(c6579x) | interfaceC25604n3.mo31815e(C13449BR.isSwipingActionSupported);
            Object objMo31795A4 = interfaceC25604n3.mo31795A();
            if (zMo31809O || objMo31795A4 == obj) {
                objMo31795A4 = new C13946T(interfaceC25623t0, c6552f, c6579x);
                interfaceC25604n3.mo31830t(objMo31795A4);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A4;
            InterfaceC6549C interfaceC6549C = c6579x instanceof InterfaceC6549C ? (InterfaceC6549C) c6579x : null;
            c6552f.f22036a = interfaceC6549C;
            if (interfaceC6549C != null) {
                interfaceC6549C.mo8839a();
            }
            boolean zIsNaN = Float.isNaN(c6552f.f22044i);
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f48609c;
            String str = this.f48610d;
            long j10 = this.f48611e;
            String str2 = this.f48612f;
            long j11 = this.f48613g;
            String str3 = this.f48614h;
            String str4 = this.f48615j;
            InterfaceC21222a<Unit> interfaceC21222a = this.f48616k;
            String str5 = this.f48617l;
            InterfaceC21222a<Unit> interfaceC21222a2 = this.f48618x;
            InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f48619y;
            if (zIsNaN) {
                interfaceC25604n3.mo31810P(-1996827620);
                boolean zMo31797C2 = interfaceC25604n3.mo31797C(c6552f);
                Object objMo31795A5 = interfaceC25604n3.mo31795A();
                if (zMo31797C2 || objMo31795A5 == obj) {
                    objMo31795A5 = new C13949W(c6552f);
                    interfaceC25604n3.mo31830t(objMo31795A5);
                }
                InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8193d, false, (InterfaceC21233l) objMo31795A5);
                C13950X c13950x = new C13950X(interfaceC25623t0, fullScreenVideoViewModel, AnimatedVisibility, str, j10, str2, j11, str3, str4, interfaceC21222a, str5, interfaceC21222a2, interfaceC25623t1);
                InterfaceC25604n interfaceC25604n4 = interfaceC25604n3;
                C20480L.m27024a(interfaceC4280iM30493b, C1853i.m3073c(-207512644, true, c13950x, interfaceC25604n4), interfaceC20508a0, interfaceC25604n4, 48);
                interfaceC25604n4.mo31804J();
                interfaceC25604n2 = interfaceC25604n4;
            } else {
                interfaceC25604n3.mo31810P(-1997256040);
                float f10 = c6552f.f22044i;
                InterfaceC4280i interfaceC4280iM2184I = C1255m.m2184I(interfaceC4280iM8193d, f10, f10);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iM31805K = interfaceC25604n3.m31805K();
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n3.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n3);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n3.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n3.mo31801G();
                if (interfaceC25604n3.mo31817g()) {
                    interfaceC25604n3.mo31802H(aVar2);
                } else {
                    interfaceC25604n3.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n3);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n3);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                if (interfaceC25604n3.mo31817g() || !C19981l.m26521c(interfaceC25604n3.mo31795A(), Integer.valueOf(iM31805K))) {
                    C1360f.m2288d(iM31805K, interfaceC25604n3, iM31805K, bVar);
                }
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n3);
                boolean zMo31797C3 = interfaceC25604n3.mo31797C(c6552f);
                Object objMo31795A6 = interfaceC25604n3.mo31795A();
                if (zMo31797C3 || objMo31795A6 == obj) {
                    objMo31795A6 = new C13947U(c6552f);
                    interfaceC25604n3.mo31830t(objMo31795A6);
                }
                C20480L.m27024a(C24281v.m30493b(interfaceC4280iM2184I, false, (InterfaceC21233l) objMo31795A6), C1853i.m3073c(1131308473, true, new C13948V(fullScreenVideoViewModel, AnimatedVisibility, str, j10, str2, j11, str3, str4, interfaceC21222a, str5, interfaceC21222a2, interfaceC25623t1), interfaceC25604n3), interfaceC20508a0, interfaceC25604n3, 48);
                interfaceC25604n3.mo31831u();
                interfaceC25604n3.mo31804J();
                interfaceC25604n2 = interfaceC25604n3;
            }
            interfaceC25604n2.mo31804J();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.Y$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f48620a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FullScreenVideoViewModel f48621b;

        public b(float f10, FullScreenVideoViewModel fullScreenVideoViewModel) {
            this.f48620a = f10;
            this.f48621b = fullScreenVideoViewModel;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            float f10 = this.f48620a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8194e, f10, 0.0f, f10, 0.0f, 10);
            C13974k0.m17550a(this.f48621b.getMediaSubtitle(), interfaceC4280iM8152j, interfaceC25604n, 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.Y$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f48622a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ FullScreenVideoViewModel f48623b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ long f48624c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ long f48625d;

        public c(float f10, FullScreenVideoViewModel fullScreenVideoViewModel, long j10, long j11) {
            this.f48622a = f10;
            this.f48623b = fullScreenVideoViewModel;
            this.f48624c = j10;
            this.f48625d = j11;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            float f10 = this.f48622a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8194e, f10, 0.0f, f10, 0.0f, 10);
            String mediaTitle = this.f48623b.getMediaTitle();
            long j10 = this.f48625d;
            C13992t0.m17557a(interfaceC4280iM8152j, mediaTitle, this.f48624c, j10, interfaceC25604n, 0);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.player2.Y$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21238q<InterfaceC1775U, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6579x f48626a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f48627b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f48628c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f48629d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC25620s0 f48630e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC25623t0 f48631f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ FullScreenVideoViewModel f48632g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ String f48633h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ float f48634j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC25516D1<C4292f> f48635k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC25623t0<Boolean> f48636l;

        public d(C6579x c6579x, String str, String str2, InterfaceC25623t0 interfaceC25623t0, InterfaceC25620s0 interfaceC25620s0, InterfaceC25623t0 interfaceC25623t1, FullScreenVideoViewModel fullScreenVideoViewModel, String str3, float f10, InterfaceC25516D1 interfaceC25516D1, InterfaceC25623t0 interfaceC25623t2) {
            this.f48626a = c6579x;
            this.f48627b = str;
            this.f48628c = str2;
            this.f48629d = interfaceC25623t0;
            this.f48630e = interfaceC25620s0;
            this.f48631f = interfaceC25623t1;
            this.f48632g = fullScreenVideoViewModel;
            this.f48633h = str3;
            this.f48634j = f10;
            this.f48635k = interfaceC25516D1;
            this.f48636l = interfaceC25623t2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC1775U interfaceC1775U, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC1775U AnimatedVisibility = interfaceC1775U;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            num.intValue();
            C19981l.m26525g(AnimatedVisibility, "$this$AnimatedVisibility");
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 6, 0.0f, 0.0f, 13);
            interfaceC25604n2.mo31810P(-1998673515);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            Object obj = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj) {
                objMo31795A = new C25509B0(0L);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == obj) {
                Object c25512c0 = new C25512C0(Unit.f64582a, C25629v0.f88111a);
                interfaceC25604n2.mo31830t(c25512c0);
                objMo31795A2 = c25512c0;
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A2;
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (objMo31795A3 == obj) {
                objMo31795A3 = new C6552F(interfaceC4289c);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            C6552F c6552f = (C6552F) objMo31795A3;
            boolean zMo31797C = interfaceC25604n2.mo31797C(c6552f);
            C6579x c6579x = this.f48626a;
            boolean zMo31809O = zMo31797C | interfaceC25604n2.mo31809O(c6579x) | interfaceC25604n2.mo31815e(C13449BR.isSwipingActionSupported);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A4 == obj) {
                objMo31795A4 = new C13960d0(interfaceC25623t0, c6552f, c6579x);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A4;
            InterfaceC6549C interfaceC6549C = c6579x instanceof InterfaceC6549C ? (InterfaceC6549C) c6579x : null;
            c6552f.f22036a = interfaceC6549C;
            if (interfaceC6549C != null) {
                interfaceC6549C.mo8839a();
            }
            boolean zIsNaN = Float.isNaN(c6552f.f22044i);
            InterfaceC25623t0<Boolean> interfaceC25623t1 = this.f48629d;
            FullScreenVideoViewModel fullScreenVideoViewModel = this.f48632g;
            InterfaceC25516D1<C4292f> interfaceC25516D1 = this.f48635k;
            InterfaceC25623t0<Boolean> interfaceC25623t2 = this.f48636l;
            String str = this.f48627b;
            String str2 = this.f48628c;
            InterfaceC25620s0 interfaceC25620s0 = this.f48630e;
            InterfaceC25623t0 interfaceC25623t3 = this.f48631f;
            String str3 = this.f48633h;
            float f10 = this.f48634j;
            if (zIsNaN) {
                interfaceC25604n2.mo31810P(-1996827620);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(c6552f);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A5 == obj) {
                    objMo31795A5 = new C6993g0(c6552f, 1);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                C20480L.m27024a(C24281v.m30493b(interfaceC4280iM8152j, false, (InterfaceC21233l) objMo31795A5), C1853i.m3073c(-207512644, true, new C13966g0(interfaceC25623t0, str, str2, interfaceC25623t1, interfaceC25620s0, interfaceC25623t3, fullScreenVideoViewModel, str3, f10, interfaceC25516D1, interfaceC25623t2), interfaceC25604n2), interfaceC20508a0, interfaceC25604n2, 48);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1997256040);
                float f11 = c6552f.f22044i;
                InterfaceC4280i interfaceC4280iM2184I = C1255m.m2184I(interfaceC4280iM8152j, f11, f11);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iM31805K = interfaceC25604n2.m31805K();
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                if (interfaceC25604n2.mo31817g() || !C19981l.m26521c(interfaceC25604n2.mo31795A(), Integer.valueOf(iM31805K))) {
                    C1360f.m2288d(iM31805K, interfaceC25604n2, iM31805K, bVar);
                }
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(c6552f);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A6 == obj) {
                    objMo31795A6 = new C13962e0(c6552f);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                C20480L.m27024a(C24281v.m30493b(interfaceC4280iM2184I, false, (InterfaceC21233l) objMo31795A6), C1853i.m3073c(1131308473, true, new C13964f0(str, str2, interfaceC25623t1, interfaceC25620s0, interfaceC25623t3, fullScreenVideoViewModel, str3, f10, interfaceC25516D1, interfaceC25623t2), interfaceC25604n2), interfaceC20508a0, interfaceC25604n2, 48);
                interfaceC25604n2.mo31831u();
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31804J();
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m17546a(InterfaceC21222a<Unit> onVolumeMuteToggleClick, InterfaceC21222a<Unit> onExitClick, InterfaceC25604n interfaceC25604n, int i10) {
        final String str;
        final String str2;
        String str3;
        int i11;
        float f10;
        int i12;
        C1763N0 c1763n0M2991b;
        boolean z10;
        C1767P0 c1767p0M2993b;
        final int i13;
        boolean z11;
        C1763N0 c1763n0M2991b2;
        boolean z12;
        C1767P0 c1767p0M2993b2;
        C25613q c25613q;
        C19981l.m26525g(onVolumeMuteToggleClick, "onVolumeMuteToggleClick");
        C19981l.m26525g(onExitClick, "onExitClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1921199316);
        if (((i10 | (c25613qMo31819i.mo31797C(onVolumeMuteToggleClick) ? 4 : 2) | (c25613qMo31819i.mo31797C(onExitClick) ? 32 : 16)) & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            FullScreenVideoViewModel fullScreenVideoViewModel = (FullScreenVideoViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(FullScreenVideoViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.black_alpha_25);
            long jM29690a2 = C23396a.m29690a(c25613qMo31819i, R.color.white_alpha_94);
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
            C25519E1 c25519e1 = C5068n.f17224c;
            final float f11 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b;
            String[] strArr = {"rewindId", "playPauseSwitcherId", "fastForwardId", "exitId", "volumeMuteSwitcherId"};
            final String str4 = strArr[0];
            final String str5 = strArr[1];
            String str6 = strArr[2];
            final String str7 = strArr[3];
            String str8 = strArr[4];
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            final float fMo8156d = C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19120m, c25613qMo31819i).mo8156d();
            final float f12 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36393y;
            final float f13 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36394z;
            c25613qMo31819i.mo31810P(-159177467);
            boolean zMo31809O = c25613qMo31819i.mo31809O(str4) | c25613qMo31819i.mo31809O(str5) | c25613qMo31819i.mo31809O(str6) | c25613qMo31819i.mo31809O(str7) | c25613qMo31819i.mo31809O(str8) | c25613qMo31819i.mo31814d(fMo8156d) | c25613qMo31819i.mo31814d(f12) | c25613qMo31819i.mo31814d(f13) | c25613qMo31819i.mo31814d(f11);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                str = str8;
                str2 = str6;
                objMo31795A = new InterfaceC21233l() { // from class: com.apple.android.music.player2.L
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) throws C7894g {
                        C6574s ConstraintSet = (C6574s) obj;
                        C19981l.m26525g(ConstraintSet, "$this$ConstraintSet");
                        C6562g c6562g = new C6562g(str4);
                        C6562g c6562g2 = new C6562g(str5);
                        C6562g c6562g3 = new C6562g(str2);
                        C6562g c6562g4 = new C6562g(str7);
                        C6562g c6562g5 = new C6562g(str);
                        AbstractC6565j.a aVarM8863g = ConstraintSet.m8863g(fMo8156d);
                        AbstractC6565j.b bVarM8861e = ConstraintSet.m8861e(f12);
                        AbstractC6565j.b bVarM8861e2 = ConstraintSet.m8861e(f13);
                        float f14 = f11;
                        AbstractC6565j.b bVarM8862f = ConstraintSet.m8862f(f14);
                        AbstractC6565j.b bVarM8860d = ConstraintSet.m8860d(f14);
                        C6561f c6561f = new C6561f(c6562g.f22069c, ConstraintSet.m8858b(c6562g));
                        C6561f.m8852a(c6561f, c6562g2);
                        InterfaceC6555I.m8849a(c6561f.f22062d, bVarM8861e, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f.f22064f, c6562g2.f22070d, 0.0f, 6);
                        Unit unit = Unit.f64582a;
                        C6561f c6561f2 = new C6561f(c6562g2.f22069c, ConstraintSet.m8858b(c6562g2));
                        C6561f.m8852a(c6561f2, c6561f2.f22061c);
                        InterfaceC6555I.m8849a(c6561f2.f22062d, c6562g.f22072f, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f2.f22064f, c6562g3.f22070d, 0.0f, 6);
                        Unit unit2 = Unit.f64582a;
                        C6561f c6561f3 = new C6561f(c6562g3.f22069c, ConstraintSet.m8858b(c6562g3));
                        C6561f.m8852a(c6561f3, c6562g2);
                        InterfaceC6555I.m8849a(c6561f3.f22062d, c6562g2.f22072f, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f3.f22064f, bVarM8861e2, 0.0f, 6);
                        Unit unit3 = Unit.f64582a;
                        C7893f c7893fM8858b = ConstraintSet.m8858b(ConstraintSet.m8865i(new AbstractC6550D[]{c6562g, c6562g2, c6562g3}, C6559d.f22054c));
                        new C6562g("parent");
                        C6560e c6560e = new C6560e(c7893fM8858b, -2);
                        C6560e c6560e2 = new C6560e(c7893fM8858b, -1);
                        InterfaceC6555I.m8849a(c6560e, bVarM8861e, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6560e2, bVarM8861e2, 0.0f, 6);
                        Unit unit4 = Unit.f64582a;
                        C6561f c6561f4 = new C6561f(c6562g4.f22069c, ConstraintSet.m8858b(c6562g4));
                        InterfaceC6581z.m8877b(c6561f4.f22063e, aVarM8863g, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f4.f22062d, bVarM8862f, 0.0f, 6);
                        C6561f c6561f5 = new C6561f(c6562g5.f22069c, ConstraintSet.m8858b(c6562g5));
                        InterfaceC6581z.m8877b(c6561f5.f22063e, aVarM8863g, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f5.f22064f, bVarM8860d, 0.0f, 6);
                        return Unit.f64582a;
                    }
                };
                str3 = str5;
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                str = str8;
                str3 = str5;
                str2 = str6;
            }
            c25613qMo31819i.m31917Y(false);
            C6579x c6579x = new C6579x((InterfaceC21233l) objMo31795A);
            c25613qMo31819i.mo31810P(-159116762);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C2096b0(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            C2096b0 c2096b0 = (C2096b0) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c2096b0.m3477I(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
            c25613qMo31819i.mo31810P(-159109978);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C2096b0(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            C2096b0 c2096b1 = (C2096b0) objMo31795A3;
            c25613qMo31819i.m31917Y(false);
            c2096b1.m3477I(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
            c25613qMo31819i.mo31810P(-159103290);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C2096b0(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            C2096b0 c2096b2 = (C2096b0) objMo31795A4;
            c25613qMo31819i.m31917Y(false);
            c2096b2.m3477I(Boolean.valueOf(fullScreenVideoViewModel.getArePlayerControlsVisible()));
            c25613qMo31819i.mo31810P(-159090303);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A5;
            c25613qMo31819i.m31917Y(false);
            if (c2096b0.m3475C() && ((Boolean) c2096b0.f6777b.getValue()).booleanValue() && c2096b1.m3475C() && ((Boolean) c2096b1.f6777b.getValue()).booleanValue() && c2096b2.m3475C() && ((Boolean) c2096b2.f6777b.getValue()).booleanValue()) {
                interfaceC25623t0.setValue(Boolean.FALSE);
            }
            C1771S.m2997b(c2096b0, null, AbstractC1761M0.f5720a, AbstractC1765O0.f5725a, null, C1853i.m3073c(-157206130, true, new a(jM29690a, c6579x, fullScreenVideoViewModel, str4, jM29690a2, str3, j10, str2, str7, onExitClick, str, onVolumeMuteToggleClick, interfaceC25623t0), c25613qMo31819i), c25613qMo31819i, 196608);
            c25613qMo31819i.mo31810P(-158817439);
            Object objMo31795A6 = c25613qMo31819i.mo31795A();
            if (objMo31795A6 == c26305a) {
                objMo31795A6 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A6);
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A6;
            c25613qMo31819i.m31917Y(false);
            if (((Boolean) interfaceC25623t1.getValue()).booleanValue()) {
                i11 = 2;
                f10 = C13938K.f48553b * 2;
            } else {
                i11 = 2;
                f10 = C13938K.f48553b;
            }
            int i14 = i11;
            InterfaceC25516D1 interfaceC25516D1M3486a = C2110g.m3486a(f10, C2128m.m3508e(0.0f, 200.0f, null, 5), "timeSliderHeight", c25613qMo31819i, C13449BR.textColorOverride, 8);
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar, InterfaceC4274c.a.f14527h);
            float fMo8153a = C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19120m, c25613qMo31819i).mo8153a();
            float f14 = ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36362A;
            if (fMo8153a < f14) {
                fMo8153a = f14;
            }
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8152j(interfaceC4280iMo8226a, 0.0f, 0.0f, 0.0f, fMo8153a - ((((C4292f) interfaceC25516D1M3486a.getValue()).f14580a - C13938K.f48553b) / i14), 7), 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            final int iM19300f = ExtensionsKt.m19300f(C13938K.f48552a, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1792966791);
            if (m17547b(interfaceC25623t0)) {
                i12 = 3;
                c1763n0M2991b = C1824p0.m3042e(null, 3);
            } else {
                i12 = 3;
                C1763N0 c1763n0M3042e = C1824p0.m3042e(null, 3);
                c25613qMo31819i.mo31810P(1792971835);
                boolean zMo31815e = c25613qMo31819i.mo31815e(iM19300f);
                Object objMo31795A7 = c25613qMo31819i.mo31795A();
                if (zMo31815e || objMo31795A7 == c26305a) {
                    objMo31795A7 = new InterfaceC21233l() { // from class: com.apple.android.music.player2.M
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(iM19300f);
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A7);
                }
                c25613qMo31819i.m31917Y(false);
                c1763n0M2991b = c1763n0M3042e.m2991b(C1824p0.m3048k((InterfaceC21233l) objMo31795A7, 1));
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(1792976713);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                c1767p0M2993b = C1824p0.m3043f(null, i12);
                z10 = true;
            } else {
                C1767P0 c1767p0M3043f = C1824p0.m3043f(null, i12);
                c25613qMo31819i.mo31810P(1792981819);
                boolean zMo31815e2 = c25613qMo31819i.mo31815e(iM19300f);
                Object objMo31795A8 = c25613qMo31819i.mo31795A();
                if (zMo31815e2 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new InterfaceC21233l() { // from class: com.apple.android.music.player2.M
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(iM19300f);
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A8);
                }
                c25613qMo31819i.m31917Y(false);
                z10 = true;
                c1767p0M2993b = c1767p0M3043f.m2993b(C1824p0.m3049l((InterfaceC21233l) objMo31795A8, 1));
            }
            c25613qMo31819i.m31917Y(false);
            C1771S.m3000e(c2096b1, null, c1763n0M2991b, c1767p0M2993b, null, C1853i.m3073c(-1304390184, z10, new b(f11, fullScreenVideoViewModel), c25613qMo31819i), c25613qMo31819i, 1572870);
            c25613qMo31819i.mo31810P(1793001639);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                c1763n0M2991b2 = C1824p0.m3042e(null, 3);
                i13 = iM19300f;
                z11 = false;
            } else {
                C1763N0 c1763n0M3042e2 = C1824p0.m3042e(null, 3);
                c25613qMo31819i.mo31810P(1793006683);
                i13 = iM19300f;
                boolean zMo31815e3 = c25613qMo31819i.mo31815e(i13);
                Object objMo31795A9 = c25613qMo31819i.mo31795A();
                if (zMo31815e3 || objMo31795A9 == c26305a) {
                    objMo31795A9 = new InterfaceC21233l() { // from class: com.apple.android.music.player2.M
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(i13);
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A9);
                }
                z11 = false;
                c25613qMo31819i.m31917Y(false);
                c1763n0M2991b2 = c1763n0M3042e2.m2991b(C1824p0.m3048k((InterfaceC21233l) objMo31795A9, 1));
            }
            c25613qMo31819i.m31917Y(z11);
            c25613qMo31819i.mo31810P(1793011561);
            if (((Boolean) interfaceC25623t0.getValue()).booleanValue()) {
                c1767p0M2993b2 = C1824p0.m3043f(null, 3);
                z12 = true;
            } else {
                C1767P0 c1767p0M3043f2 = C1824p0.m3043f(null, 3);
                c25613qMo31819i.mo31810P(1793016667);
                boolean zMo31815e4 = c25613qMo31819i.mo31815e(i13);
                Object objMo31795A10 = c25613qMo31819i.mo31795A();
                if (zMo31815e4 || objMo31795A10 == c26305a) {
                    objMo31795A10 = new InterfaceC21233l() { // from class: com.apple.android.music.player2.M
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            ((Integer) obj).intValue();
                            return Integer.valueOf(i13);
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A10);
                }
                c25613qMo31819i.m31917Y(z11);
                z12 = true;
                c1767p0M2993b2 = c1767p0M3043f2.m2993b(C1824p0.m3049l((InterfaceC21233l) objMo31795A10, 1));
            }
            C1767P0 c1767p0 = c1767p0M2993b2;
            c25613qMo31819i.m31917Y(z11);
            final int i15 = i13;
            boolean z13 = z11;
            boolean z14 = z12;
            C1771S.m3000e(c2096b2, null, c1763n0M2991b2, c1767p0, null, C1853i.m3073c(1124784897, z14, new c(f11, fullScreenVideoViewModel, jM29690a2, j10), c25613qMo31819i), c25613qMo31819i, 1572870);
            String[] strArr2 = {"elapsedTimeId", "remainingTimeId", "timeSliderId"};
            final String str9 = strArr2[z13 ? 1 : 0];
            final String str10 = strArr2[z14 ? 1 : 0];
            final String str11 = strArr2[2];
            c25613qMo31819i.mo31810P(1793047789);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(str9) | c25613qMo31819i.mo31809O(str10) | c25613qMo31819i.mo31809O(str11) | c25613qMo31819i.mo31814d(f11);
            Object objMo31795A11 = c25613qMo31819i.mo31795A();
            if (zMo31809O2 || objMo31795A11 == c26305a) {
                objMo31795A11 = new InterfaceC21233l() { // from class: com.apple.android.music.player2.N
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) throws C7894g {
                        C6574s ConstraintSet = (C6574s) obj;
                        C19981l.m26525g(ConstraintSet, "$this$ConstraintSet");
                        C6562g c6562g = new C6562g(str9);
                        C6562g c6562g2 = new C6562g(str10);
                        C6562g c6562g3 = new C6562g(str11);
                        float f15 = f11;
                        AbstractC6565j.b bVarM8862f = ConstraintSet.m8862f(f15);
                        AbstractC6565j.b bVarM8860d = ConstraintSet.m8860d(f15);
                        C6561f c6561f = new C6561f(c6562g.f22069c, ConstraintSet.m8858b(c6562g));
                        C6564i c6564i = c6561f.f22063e;
                        AbstractC6565j.a aVar3 = c6562g3.f22073g;
                        InterfaceC6581z.m8877b(c6564i, aVar3, 0.0f, 6);
                        InterfaceC6581z.m8877b(c6561f.f22065g, c6561f.f22061c.f22073g, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f.f22062d, bVarM8862f, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f.f22064f, c6562g2.f22070d, 0.0f, 6);
                        Unit unit = Unit.f64582a;
                        C6561f c6561f2 = new C6561f(c6562g2.f22069c, ConstraintSet.m8858b(c6562g2));
                        InterfaceC6581z.m8877b(c6561f2.f22063e, aVar3, 0.0f, 6);
                        InterfaceC6581z.m8877b(c6561f2.f22065g, c6561f2.f22061c.f22073g, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f2.f22062d, c6562g.f22072f, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f2.f22064f, bVarM8860d, 0.0f, 6);
                        Unit unit2 = Unit.f64582a;
                        C6561f c6561f3 = new C6561f(c6562g3.f22069c, ConstraintSet.m8858b(c6562g3));
                        InterfaceC6581z.m8877b(c6561f3.f22063e, c6561f3.f22061c.f22071e, 0.0f, 6);
                        InterfaceC6581z.m8877b(c6561f3.f22065g, c6562g.f22071e, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f3.f22062d, bVarM8862f, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6561f3.f22064f, bVarM8860d, 0.0f, 6);
                        Unit unit3 = Unit.f64582a;
                        C7893f c7893fM8858b = ConstraintSet.m8858b(ConstraintSet.m8865i(new AbstractC6550D[]{c6562g, c6562g2}, C6559d.f22055d));
                        new C6562g("parent");
                        C6560e c6560e = new C6560e(c7893fM8858b, -2);
                        C6560e c6560e2 = new C6560e(c7893fM8858b, -1);
                        InterfaceC6555I.m8849a(c6560e, bVarM8862f, 0.0f, 6);
                        InterfaceC6555I.m8849a(c6560e2, bVarM8860d, 0.0f, 6);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A11);
            }
            c25613qMo31819i.m31917Y(z13);
            C6579x c6579x2 = new C6579x((InterfaceC21233l) objMo31795A11);
            InterfaceC25623t0 interfaceC25623t0M1089c = C0558f.m1089c(fullScreenVideoViewModel.getPlaybackPositionMillis(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(1793105193);
            Object objMo31795A12 = c25613qMo31819i.mo31795A();
            if (objMo31795A12 == c26305a) {
                objMo31795A12 = new C25509B0(0L);
                c25613qMo31819i.mo31830t(objMo31795A12);
            }
            InterfaceC25620s0 interfaceC25620s0 = (InterfaceC25620s0) objMo31795A12;
            c25613qMo31819i.m31917Y(z13);
            boolean z15 = (fullScreenVideoViewModel.getArePlayerControlsVisible() || ((Boolean) interfaceC25623t1.getValue()).booleanValue()) ? true : z13 ? 1 : 0;
            C1763N0 c1763n0M3042e3 = C1824p0.m3042e(null, 3);
            c25613qMo31819i.mo31810P(1793114003);
            boolean zMo31815e5 = c25613qMo31819i.mo31815e(i15);
            Object objMo31795A13 = c25613qMo31819i.mo31795A();
            if (zMo31815e5 || objMo31795A13 == c26305a) {
                objMo31795A13 = new InterfaceC21233l() { // from class: com.apple.android.music.player2.M
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        ((Integer) obj).intValue();
                        return Integer.valueOf(i15);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A13);
            }
            c25613qMo31819i.m31917Y(false);
            C1763N0 c1763n0M2991b3 = c1763n0M3042e3.m2991b(C1824p0.m3048k((InterfaceC21233l) objMo31795A13, 1));
            C1767P0 c1767p0M3043f3 = C1824p0.m3043f(null, 3);
            c25613qMo31819i.mo31810P(1793119891);
            boolean zMo31815e6 = c25613qMo31819i.mo31815e(i15);
            Object objMo31795A14 = c25613qMo31819i.mo31795A();
            if (zMo31815e6 || objMo31795A14 == c26305a) {
                objMo31795A14 = new InterfaceC21233l() { // from class: com.apple.android.music.player2.M
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        ((Integer) obj).intValue();
                        return Integer.valueOf(i15);
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A14);
            }
            c25613qMo31819i.m31917Y(false);
            C1767P0 c1767p0M2993b3 = c1767p0M3043f3.m2993b(C1824p0.m3049l((InterfaceC21233l) objMo31795A14, 1));
            C1852h c1852hM3073c = C1853i.m3073c(990202208, true, new d(c6579x2, str9, str10, interfaceC25623t1, interfaceC25620s0, interfaceC25623t0M1089c, fullScreenVideoViewModel, str11, f11, interfaceC25516D1M3486a, interfaceC25623t0), c25613qMo31819i);
            c25613q = c25613qMo31819i;
            C1771S.m3001f(z15, null, c1763n0M2991b3, c1767p0M2993b3, null, c1852hM3073c, c25613q, 1572870, 18);
            c25613q.m31917Y(true);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C13942O(i10, 0, onVolumeMuteToggleClick, onExitClick);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m17547b(InterfaceC25623t0<Boolean> interfaceC25623t0) {
        return interfaceC25623t0.getValue().booleanValue();
    }
}
