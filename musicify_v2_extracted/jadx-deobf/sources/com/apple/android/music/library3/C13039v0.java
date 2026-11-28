package com.apple.android.music.library3;

import ai.C8541r;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.controller.C10746b;
import com.apple.android.music.collection.mediaapi.fragment.C10831K0;
import com.apple.android.music.collection.mediaapi.fragment.C10938U0;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.C11937d;
import com.apple.android.music.library.model.LibrarySections;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.C12851a;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.AlbumLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0300X;
import p035Bd.C0354c;
import p047C3.C0514b;
import p048C4.C0558f;
import p064Ck.InterfaceC0710q;
import p089E1.C0953M;
import p116F7.C1320c;
import p116F7.C1327j;
import p118F9.C1364j;
import p149Gj.C1708A;
import p149Gj.C1733x;
import p150H.C1800e0;
import p151H0.C1853i;
import p170I.C2042A0;
import p170I.C2047D;
import p170I.C2069O;
import p170I.C2082V;
import p170I.C2128m;
import p170I.EnumC2114h0;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2980U;
import p212K.C3037p;
import p212K.C3058w;
import p214K1.C3076h;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p343Q7.C4746e;
import p363R6.C5033b;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5621q0;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.EnumC5624r0;
import p377S.InterfaceC5512A;
import p379S1.C5691O;
import p389Sb.C5923O2;
import p389Sb.C5925O4;
import p389Sb.C6108o;
import p397T.C6218a;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p420U1.C6552F;
import p420U1.C6569n;
import p420U1.C6572q;
import p424U5.C6663x;
import p438V0.C6981a0;
import p438V0.C7010r;
import p438V0.C7017y;
import p477X.C7544g;
import p488Xb.C7782f;
import p539a0.C8365h;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p581cb.C10172C0;
import p609e.ActivityC18198i;
import p628f.C18348g;
import p689i7.C19116a;
import p757m1.C20480L;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p865s3.AbstractC23015a;
import p876t3.C23265b;
import p888u1.C23396a;
import p888u1.C23401f;
import p920w0.C23871B;
import p920w0.C23880C1;
import p920w0.C23941L;
import p920w0.C23962O;
import p920w0.C23995S5;
import p920w0.C23996T;
import p920w0.C24010V;
import p920w0.C24017W;
import p920w0.C24062c0;
import p920w0.C24158o0;
import p920w0.C24173q0;
import p920w0.C24218w3;
import p921w1.C24281v;
import p984z0.C25512C0;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.C25629v0;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.library3.v0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13039v0 {

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12891H f46028a;

        public a(C12891H c12891h) {
            this.f46028a = c12891h;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(C5589f1.m8194e(aVar, 1.0f), InterfaceC4274c.a.f14524e, 2);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8212w, interfaceC25604n2);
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
                C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                C12891H c12891h = this.f46028a;
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36255i.m24823d(interfaceC25604n2);
                C23995S5.m30325b(c12891h.f45570a, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 130042);
                C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.error_page_bottom_padding)), interfaceC25604n2);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12891H f46029a;

        public b(C12891H c12891h) {
            this.f46029a = c12891h;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C12891H c12891h = this.f46029a;
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36254h.m24823d(interfaceC25604n2);
                C23995S5.m30325b(c12891h.f45571b, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, interfaceC25604n2, 0, 0, 130042);
                C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, C0953M.m1665f(interfaceC25604n2, R.dimen.error_page_bottom_padding)), interfaceC25604n2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12891H f46030a;

        public c(C12891H c12891h) {
            this.f46030a = c12891h;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                C0953M.m1662c(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.default_top_margin)), interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8211v(C5589f1.m8194e(aVar, 1.0f), null, 3), C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), 0.0f, 2);
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, interfaceC25604n2);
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
                C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                interfaceC25604n2.mo31810P(-901221582);
                C12891H c12891h = this.f46030a;
                boolean zMo31809O = interfaceC25604n2.mo31809O(c12891h);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C1327j(c12891h, 5);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C23941L.m30292a((InterfaceC21222a) objMo31795A, C5589f1.m8194e(C5589f1.m8195f(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.button_a_height)), 1.0f), false, C8365h.m10884a(C0953M.m1665f(interfaceC25604n2, R.dimen.corner_radius_l)), new C23871B(C23396a.m29690a(interfaceC25604n2, R.color.color_primary), C23396a.m29690a(interfaceC25604n2, R.color.white), C23396a.m29690a(interfaceC25604n2, R.color.white), C23396a.m29690a(interfaceC25604n2, R.color.color_primary)), null, null, null, null, C1853i.m3073c(-1418510884, true, new C13041w0(c12891h), interfaceC25604n2), interfaceC25604n2, C16311C.ENCODING_PCM_32BIT, 484);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4746e f46031a;

        public e(C4746e c4746e) {
            this.f46031a = c4746e;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A Card = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8211v(InterfaceC4280i.a.f14547a, null, 3), 1.0f);
                interfaceC25604n2.mo31810P(-1003410150);
                interfaceC25604n2.mo31810P(212064437);
                interfaceC25604n2.mo31804J();
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C6552F(interfaceC4289c);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                C6552F c6552f = (C6552F) objMo31795A;
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C6569n();
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                C6569n c6569n = (C6569n) objMo31795A2;
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (objMo31795A4 == c26305a) {
                    objMo31795A4 = new C6572q(c6569n);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                C6572q c6572q = (C6572q) objMo31795A4;
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (objMo31795A5 == c26305a) {
                    C25512C0 c25512c0 = new C25512C0(Unit.f64582a, C25629v0.f88111a);
                    interfaceC25604n2.mo31830t(c25512c0);
                    objMo31795A5 = c25512c0;
                }
                InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A5;
                boolean zMo31797C = interfaceC25604n2.mo31797C(c6552f) | interfaceC25604n2.mo31815e(C13449BR.isSwipingActionSupported);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C12878A0(interfaceC25623t1, c6552f, c6572q, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A6;
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (objMo31795A7 == c26305a) {
                    objMo31795A7 = new C12880B0(interfaceC25623t0, c6572q);
                    interfaceC25604n2.mo31830t(objMo31795A7);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A7;
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(c6552f);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new C5691O(c6552f, 1);
                    interfaceC25604n2.mo31830t(objMo31795A8);
                }
                C20480L.m27024a(C24281v.m30493b(interfaceC4280iM8194e, false, (InterfaceC21233l) objMo31795A8), C1853i.m3073c(1200550679, true, new C12882C0(interfaceC25623t1, c6569n, interfaceC21222a, this.f46031a), interfaceC25604n2), interfaceC20508a0, interfaceC25604n2, 48);
                interfaceC25604n2.mo31804J();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21238q<InterfaceC5512A, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4746e f46032a;

        public f(C4746e c4746e) {
            this.f46032a = c4746e;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5512A interfaceC5512A, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5512A Card = interfaceC5512A;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Card, "$this$Card");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5589f1.m8211v(InterfaceC4280i.a.f14547a, null, 3), 1.0f);
                interfaceC25604n2.mo31810P(-1003410150);
                interfaceC25604n2.mo31810P(212064437);
                interfaceC25604n2.mo31804J();
                InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (objMo31795A == c26305a) {
                    objMo31795A = new C6552F(interfaceC4289c);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                C6552F c6552f = (C6552F) objMo31795A;
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C6569n();
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                C6569n c6569n = (C6569n) objMo31795A2;
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (objMo31795A3 == c26305a) {
                    objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (objMo31795A4 == c26305a) {
                    objMo31795A4 = new C6572q(c6569n);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                C6572q c6572q = (C6572q) objMo31795A4;
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (objMo31795A5 == c26305a) {
                    C25512C0 c25512c0 = new C25512C0(Unit.f64582a, C25629v0.f88111a);
                    interfaceC25604n2.mo31830t(c25512c0);
                    objMo31795A5 = c25512c0;
                }
                InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) objMo31795A5;
                boolean zMo31797C = interfaceC25604n2.mo31797C(c6552f) | interfaceC25604n2.mo31815e(C13449BR.isSwipingActionSupported);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C12894I0(interfaceC25623t1, c6552f, c6572q, interfaceC25623t0);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                InterfaceC20508a0 interfaceC20508a0 = (InterfaceC20508a0) objMo31795A6;
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (objMo31795A7 == c26305a) {
                    objMo31795A7 = new C12896J0(interfaceC25623t0, c6572q);
                    interfaceC25604n2.mo31830t(objMo31795A7);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A7;
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(c6552f);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new C1800e0(c6552f, 1);
                    interfaceC25604n2.mo31830t(objMo31795A8);
                }
                C20480L.m27024a(C24281v.m30493b(interfaceC4280iM8194e, false, (InterfaceC21233l) objMo31795A8), C1853i.m3073c(1200550679, true, new C12898K0(interfaceC25623t1, c6569n, interfaceC21222a, this.f46032a), interfaceC25604n2), interfaceC20508a0, interfaceC25604n2, 48);
                interfaceC25604n2.mo31804J();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.library3.v0$g */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class g {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f46033a;

        static {
            int[] iArr = new int[C4746e.a.values().length];
            try {
                iArr[C4746e.a.MLI_INITIATE_IMPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C4746e.a.MLI_PROGRESS_INDICATOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C4746e.a.MLI_CONNECTIVITY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C4746e.a.MLI_COMPLETION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f46033a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m16772a(InterfaceC4280i modifier, InterfaceC25604n interfaceC25604n, int i10) {
        C19981l.m26525g(modifier, "modifier");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1869298709);
        if ((((c25613qMo31819i.mo31809O(modifier) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C2942A0.m4780b(C23401f.m29694b(R.drawable.tooltip_bubble_tip_close, c25613qMo31819i, 54), C4303q.m6520s(c25613qMo31819i, R.string.ax_close_button), C5550O0.m8149g(C5589f1.m8212w(modifier, null, 3), C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_margin_horizontal), C0953M.m1665f(c25613qMo31819i, R.dimen.tooltip_margin_vertical)), new C7010r(C23396a.m29690a(c25613qMo31819i, R.color.quaternary_label_color), 5), c25613qMo31819i, 0, 56);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12942O(i10, 0, modifier);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m16773b(C4746e c4746e, C6663x c6663x, C10938U0 c10938u0, C7544g c7544g, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-328166780);
        int i11 = (c25613qMo31819i.mo31797C(c4746e) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c6663x) ? 32 : 16) | (c25613qMo31819i.mo31797C(c10938u0) ? 256 : 128) | (c25613qMo31819i.mo31797C(c7544g) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(-1562651836);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                Method enclosingMethod = C12957W.class.getEnclosingMethod();
                objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            Objects.toString(c4746e != null ? c4746e.f15894a : null);
            C4746e.a aVar = c4746e != null ? c4746e.f15894a : null;
            int i12 = aVar == null ? -1 : g.f46033a[aVar.ordinal()];
            if (i12 == 1) {
                c25613qMo31819i.mo31810P(-1197343210);
                m16776e(c4746e, c6663x, c10938u0, c25613qMo31819i, i11 & 1022);
                c25613qMo31819i.m31917Y(false);
            } else if (i12 == 2) {
                c25613qMo31819i.mo31810P(-1197098992);
                m16781j(c4746e, c25613qMo31819i, i11 & 14);
                c25613qMo31819i.m31917Y(false);
            } else if (i12 == 3) {
                c25613qMo31819i.mo31810P(-1196947526);
                m16780i(c4746e, c25613qMo31819i, i11 & 14);
                c25613qMo31819i.m31917Y(false);
            } else if (i12 != 4) {
                c25613qMo31819i.mo31810P(-1196572674);
                c25613qMo31819i.m31917Y(false);
                Objects.toString(c4746e != null ? c4746e.f15894a : null);
            } else {
                c25613qMo31819i.mo31810P(-1196804027);
                m16775d(c4746e, c6663x, c7544g, c25613qMo31819i, ((i11 >> 3) & 896) | (i11 & 126));
                c25613qMo31819i.m31917Y(false);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12895J(c4746e, c6663x, c10938u0, c7544g, i10, 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m16774c(final C12851a c12851a, final C1320c c1320c, final C2042A0 c2042a0, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(932709201);
        if ((((c25613qMo31819i.mo31809O(c12851a) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c1320c) ? 32 : 16) | (c25613qMo31819i.mo31797C(c2042a0) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(InterfaceC4280i.a.f14547a, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.endMargin), 1);
            C25519E1 c25519e1 = C5068n.f17225d;
            C23996T.m30327a(interfaceC4280iM8150h, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h, C23962O.m30311a(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36207q, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36207q, c25613qMo31819i, 0, 12), null, null, C1853i.m3073c(-1109432801, true, new C12959X(c1320c, c2042a0, c12851a), c25613qMo31819i), c25613qMo31819i, 196608, 24);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(c1320c, c2042a0, i10) { // from class: com.apple.android.music.library3.I

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ C1320c f45577b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ C2042A0 f45578c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C13039v0.m16774c(this.f45576a, this.f45577b, this.f45578c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m16775d(C4746e c4746e, C6663x c6663x, C7544g c7544g, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1866871655);
        int i11 = (c25613qMo31819i.mo31797C(c4746e) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c6663x) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c7544g) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23996T.m30327a(C3300f.m5179f(C5589f1.m8211v(InterfaceC4280i.a.f14547a, null, 3), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h), null, C23962O.m30311a(C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), c25613qMo31819i, 0, 12), C23962O.m30312b(0, 62), null, C1853i.m3073c(-1565281305, true, new C12990i0(c4746e, c7544g, c6663x), c25613qMo31819i), c25613qMo31819i, 196608, 18);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12949S(c4746e, c6663x, c7544g, i10, 0);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m16776e(C4746e c4746e, C6663x c6663x, C10938U0 c10938u0, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1314464278);
        if ((((c25613qMo31819i.mo31797C(c4746e) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(c6663x) ? 32 : 16) | (c25613qMo31819i.mo31797C(c10938u0) ? 256 : 128)) & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23996T.m30327a(C3300f.m5179f(C5589f1.m8211v(InterfaceC4280i.a.f14547a, null, 3), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h), null, C23962O.m30311a(C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), c25613qMo31819i, 0, 12), C23962O.m30312b(0, 62), null, C1853i.m3073c(-1707930660, true, new C13037u0(c6663x, c4746e, c10938u0), c25613qMo31819i), c25613qMo31819i, 196608, 18);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10831K0(c4746e, c6663x, c10938u0, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: f */
    public static final void m16777f(final InterfaceC0710q interfaceC0710q, LibrarySections librarySections, LibraryState libraryState, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        LibrarySections librarySections2;
        InterfaceC21000g.a.b bVar;
        C20956E.a aVar;
        InterfaceC4280i.a aVar2;
        Object obj;
        ?? r10;
        C25613q c25613q;
        InterfaceC4280i.a aVar3;
        InterfaceC4280i interfaceC4280iM7328d;
        C25613q c25613q2;
        C20956E.a aVar4;
        LibraryState libraryState2;
        LibraryState libraryState3;
        C25613q c25613q3;
        Object obj2;
        LibrarySections librarySections3;
        C25613q c25613q4;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-399576404);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC0710q) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(librarySections) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31809O(libraryState) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            librarySections2 = librarySections;
            libraryState2 = libraryState;
            c25613q4 = c25613qMo31819i;
        } else {
            c25613qMo31819i.mo31810P(931667427);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            Object obj3 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj3) {
                objMo31795A = C0558f.m1093h(Boolean.valueOf(librarySections.isEnabled()));
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-351148074);
            ComponentCallbacks2 componentCallbacks2 = (Activity) c25613qMo31819i.mo31835y(C18348g.f58979a);
            if (!(componentCallbacks2 instanceof ActivityC18198i)) {
                throw new ActivityNotFoundException(C1364j.m2297c("Activity (", componentCallbacks2 != null ? C0514b.m948f(componentCallbacks2) : null, ") is not a ViewModelStoreOwner"));
            }
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) componentCallbacks2;
            AbstractC9159b0 abstractC9159b0M29556a = C23265b.m29556a(C19965G.f64588a.mo26494b(LibraryViewModel.class), interfaceC9169g0, interfaceC9169g0 instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            LibraryViewModel libraryViewModel = (LibraryViewModel) abstractC9159b0M29556a;
            InterfaceC4280i.a aVar5 = InterfaceC4280i.a.f14547a;
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar6 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar6, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar5, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar7 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar7);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1645186349);
            int i12 = i11 & 112;
            boolean z10 = ((i11 & 896) == 256) | (i12 == 32) | ((i11 & 7168) == 2048);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == obj3) {
                objMo31795A2 = new C12944P(libraryState, librarySections, interfaceC21222a, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(aVar5, false, null, null, (InterfaceC21222a) objMo31795A2, 15);
            C4276e.b bVar3 = InterfaceC4274c.a.f14530k;
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(kVar, bVar3, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar7);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-228435068);
            LibraryState libraryState4 = LibraryState.LIBRARY_EDIT_CATEGORIES;
            if (libraryState == libraryState4) {
                boolean zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(aVar5, "library_edit_categories-" + C4303q.m6520s(c25613qMo31819i, librarySections.getTitleResourceId()), c25613qMo31819i);
                float f10 = C24017W.f80492a;
                C25519E1 c25519e1 = C5068n.f17225d;
                long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                long j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z;
                long j12 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36206p;
                long j13 = C7017y.f23612i;
                C24010V c24010vM30350a = C24017W.m30350a((C24158o0) c25613qMo31819i.mo31835y(C24173q0.f81449a));
                long j14 = C7017y.f23611h;
                if (j12 == 16) {
                    j12 = c24010vM30350a.f80446a;
                }
                C24010V c24010v = new C24010V(j12, j14 != 16 ? j14 : c24010vM30350a.f80447b, j10 != 16 ? j10 : c24010vM30350a.f80448c, r7 != 0 ? j14 : c24010vM30350a.f80449d, j13 != 16 ? j13 : c24010vM30350a.f80450e, j14 != 16 ? j14 : c24010vM30350a.f80451f, r7 != 0 ? j13 : c24010vM30350a.f80452g, j10 != 16 ? j10 : c24010vM30350a.f80453h, j11 != 16 ? j11 : c24010vM30350a.f80454i, r7 != 0 ? j13 : c24010vM30350a.f80455j, r7 != 0 ? j13 : c24010vM30350a.f80456k, j13 != 16 ? j13 : c24010vM30350a.f80457l);
                c25613qMo31819i.mo31810P(-228425184);
                boolean z11 = i12 == 32;
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (z11) {
                    obj2 = obj3;
                } else {
                    obj2 = obj3;
                    if (objMo31795A3 != obj2) {
                        librarySections3 = librarySections;
                    }
                    c25613qMo31819i.m31917Y(false);
                    obj = obj2;
                    librarySections2 = librarySections3;
                    aVar2 = aVar5;
                    aVar = aVar7;
                    bVar = bVar2;
                    r10 = 0;
                    C24062c0.m30361a(zBooleanValue, (InterfaceC21233l) objMo31795A3, interfaceC4280iM19296b, false, c24010v, c25613qMo31819i, 0, 40);
                    c25613q = c25613qMo31819i;
                }
                librarySections3 = librarySections;
                objMo31795A3 = new C11937d(librarySections3, 1, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A3);
                c25613qMo31819i.m31917Y(false);
                obj = obj2;
                librarySections2 = librarySections3;
                aVar2 = aVar5;
                aVar = aVar7;
                bVar = bVar2;
                r10 = 0;
                C24062c0.m30361a(zBooleanValue, (InterfaceC21233l) objMo31795A3, interfaceC4280iM19296b, false, c24010v, c25613qMo31819i, 0, 40);
                c25613q = c25613qMo31819i;
            } else {
                librarySections2 = librarySections;
                bVar = bVar2;
                aVar = aVar7;
                aVar2 = aVar5;
                obj = obj3;
                r10 = 0;
                c25613q = c25613qMo31819i;
            }
            c25613q.m31917Y(r10);
            c25613q.mo31810P(-228401232);
            LibrarySections librarySections4 = LibrarySections.CURRENTLY_DOWNLOADING;
            if (librarySections2 == librarySections4 && libraryState == LibraryState.DOWNLOADED_MUSIC && libraryViewModel.getRemainingDownloadsCount() > 0) {
                C25613q c25613q5 = c25613q;
                C2069O.a aVarM3467a = C2082V.m3467a(C2082V.m3469c("pulseTransition", c25613q, r10), 0.3f, 1.0f, C2128m.m3504a(C2128m.m3509f(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, r10, C2047D.f6661c, 2), EnumC2114h0.Reverse, 4), "pulseAlphaAnimation", c25613q5, 29112, 0);
                c25613q2 = c25613q5;
                aVar3 = aVar2;
                interfaceC4280iM7328d = C5033b.m7328d(aVar3, ((Number) aVarM3467a.f6710d.getValue()).floatValue());
            } else {
                aVar3 = aVar2;
                interfaceC4280iM7328d = aVar3;
                c25613q2 = c25613q;
            }
            c25613q2.m31917Y(false);
            C9743d c9743dM29694b = C23401f.m29694b(librarySections2.getIconResource(), c25613q2, 6);
            C25519E1 c25519e2 = C5068n.f17225d;
            C2942A0.m4780b(c9743dM29694b, null, interfaceC4280iM7328d, new C7010r(((C9916a) c25613q2.mo31835y(c25519e2)).f36216z, 5), c25613q2, 3120, 48);
            C0953M.m1662c(C5589f1.m8208s(aVar3, C0953M.m1665f(c25613q2, R.dimen.link_list_glyph_margin_horizontal)), c25613q2);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            float f11 = Float.MAX_VALUE;
            if (1.0f <= Float.MAX_VALUE) {
                f11 = 1.0f;
            }
            C5642x0 c5642x0 = new C5642x0(f11, true);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar6, c25613q2, 0);
            int iHashCode3 = Long.hashCode(c25613q2.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q2.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613q2);
            c25613q2.mo31801G();
            if (c25613q2.f88052S) {
                aVar4 = aVar;
                c25613q2.mo31802H(aVar4);
            } else {
                aVar4 = aVar;
                c25613q2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613q2);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q2);
            InterfaceC21000g.a.b bVar4 = bVar;
            C2533x.m4044f(iHashCode3, c25613q2, bVar4, c25613q2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q2);
            InterfaceC4280i interfaceC4280iM8230a = C5621q0.m8230a(C5589f1.m8194e(aVar3, 1.0f), EnumC5624r0.Min);
            C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(kVar, bVar3, c25613q2, 48);
            int iHashCode4 = Long.hashCode(c25613q2.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q2.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8230a, c25613q2);
            c25613q2.mo31801G();
            if (c25613q2.f88052S) {
                c25613q2.mo31802H(aVar4);
            } else {
                c25613q2.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a2, cVar, c25613q2);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613q2);
            C2533x.m4044f(iHashCode4, c25613q2, bVar4, c25613q2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613q2);
            String strM6520s = C4303q.m6520s(c25613q2, librarySections2.getTitleResourceId());
            long j15 = ((C9916a) c25613q2.mo31835y(c25519e2)).f36216z;
            C25519E1 c25519e3 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613q2.mo31835y(c25519e3)).f36258l.m24823d(c25613q2);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(ExtensionsKt.m19296b(aVar3, "library_categories-" + C4303q.m6520s(c25613q2, librarySections2.getTitleResourceId()), c25613q2), 0.0f, C0953M.m1665f(c25613q2, R.dimen.library_section_list_label_margin_vertical), 1);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C25613q c25613q6 = c25613q2;
            InterfaceC4280i.a aVar8 = aVar3;
            C23995S5.m30325b(strM6520s, interfaceC4280iM8150h.mo6436d1(new C5642x0(1.0f > f11 ? Float.MAX_VALUE : 1.0f, true)), j15, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, c25665xM24823d, c25613q6, 0, 0, 130040);
            C25613q c25613q7 = c25613q6;
            c25613q7.mo31810P(-618980260);
            if (librarySections2 == LibrarySections.DOWNLOADED) {
                libraryState2 = libraryState;
                if (libraryState2 == libraryState4 || !libraryViewModel.isServiceDownloading()) {
                    libraryState3 = libraryState4;
                    c25613q3 = c25613q7;
                } else {
                    libraryState3 = libraryState4;
                    C24218w3.m30442a(C5540J0.m8136a(C5589f1.m8192c(aVar8, 0.5f), 1.0f, false), ((C9916a) c25613q7.mo31835y(c25519e2)).f36161A, 0.0f, ((C9916a) c25613q7.mo31835y(c25519e2)).f36165E, 0, 0.0f, c25613q7, 6, 52);
                    c25613q3 = c25613q7;
                }
            } else {
                libraryState2 = libraryState;
                libraryState3 = libraryState4;
                c25613q3 = c25613q7;
            }
            c25613q3.m31917Y(false);
            c25613q3.mo31810P(-618952613);
            C25613q c25613q8 = c25613q3;
            if (librarySections2 == librarySections4) {
                c25613q8 = c25613q3;
                if (libraryState2 == LibraryState.DOWNLOADED_MUSIC) {
                    c25613q8 = c25613q3;
                    if (libraryViewModel.getRemainingDownloadsCount() > 0) {
                        C25613q c25613q9 = c25613q3;
                        C23995S5.m30325b(String.valueOf(libraryViewModel.getRemainingDownloadsCount()), null, ((C9916a) c25613q3.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q3.mo31835y(c25519e3)).f36258l.m24823d(c25613q3), c25613q9, 0, 0, 131066);
                        c25613q8 = c25613q9;
                    }
                }
            }
            c25613q8.m31917Y(false);
            c25613q8.mo31810P(-618932576);
            if (libraryState2 == libraryState3) {
                C9743d c9743dM29694b2 = C23401f.m29694b(R.drawable.ic_nowplaying_drag_handle, c25613q8, 54);
                String strM6519r = C4303q.m6519r(R.string.ax_drag_instructions_with_title, new Object[]{C4303q.m6520s(c25613q8, librarySections2.getTitleResourceId())}, c25613q8);
                InterfaceC4280i interfaceC4280iM1291a = InterfaceC0710q.a.m1291a(interfaceC0710q, aVar8, false, null, null, 31);
                c25613q8.mo31810P(-618912051);
                Object objMo31795A4 = c25613q8.mo31795A();
                if (objMo31795A4 == obj) {
                    objMo31795A4 = new C5925O4(1);
                    c25613q8.mo31830t(objMo31795A4);
                }
                c25613q8.m31917Y(false);
                C2942A0.m4780b(c9743dM29694b2, strM6519r, C24281v.m30492a(interfaceC4280iM1291a, (InterfaceC21233l) objMo31795A4), new C7010r(C23396a.m29690a(c25613q8, R.color.tertiary_label_color), 5), c25613q8, 3072, 48);
            }
            c25613q8.m31917Y(false);
            c25613q8.m31917Y(true);
            m16779h(null, c25613q8, 0);
            c25613q8.m31917Y(true);
            c25613q8.m31917Y(true);
            c25613q8.m31917Y(true);
            c25613q4 = c25613q8;
        }
        C25550S0 c25550s0M31919a0 = c25613q4.m31919a0();
        if (c25550s0M31919a0 != null) {
            final LibrarySections librarySections5 = librarySections2;
            final LibraryState libraryState5 = libraryState2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.library3.Q
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj4, Object obj5) {
                    ((Integer) obj5).intValue();
                    C13039v0.m16777f(interfaceC0710q, librarySections5, libraryState5, interfaceC21222a, (InterfaceC25604n) obj4, C13017o.m16738m(i10 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: g */
    public static final void m16778g(C12891H c12891h, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1270579288);
        int i11 = (c25613qMo31819i.mo31809O(c12891h) ? 4 : 2) | i10;
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            c25613qMo31819i.mo31810P(661755836);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                Method enclosingMethod = d.class.getEnclosingMethod();
                objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C3058w.m4886b(C5589f1.m8193d(InterfaceC4280i.a.f14547a, 1.0f), C23396a.m29690a(c25613qMo31819i, R.color.background_color), C6981a0.f23513a), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 2);
            C5584e.c cVar = C5584e.f18976e;
            c25613qMo31819i.mo31810P(661775143);
            boolean z10 = (i11 & 14) == 4;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0300X(c12891h, 5);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8768a(interfaceC4280iM8150h, null, null, cVar, null, null, false, null, (InterfaceC21233l) objMo31795A2, c25613qMo31819i, 24576, 494);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C1733x(c12891h, i10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m16779h(InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1657012735);
        if (((i10 | 6) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            aVar = InterfaceC4280i.a.f14547a;
            C23880C1.m30274a(C5589f1.m8194e(aVar, 1.0f), (float) 0.5d, C23396a.m29690a(c25613qMo31819i, R.color.translucent_separator_color), c25613qMo31819i, 48, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C5923O2(i10, 1, aVar);
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m16780i(C4746e c4746e, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-264947203);
        if ((((c25613qMo31819i.mo31797C(c4746e) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23996T.m30327a(C3300f.m5179f(InterfaceC4280i.a.f14547a, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h), null, C23962O.m30311a(C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), c25613qMo31819i, 0, 12), C23962O.m30312b(0, 62), null, C1853i.m3073c(1084093039, true, new e(c4746e), c25613qMo31819i), c25613qMo31819i, 196608, 18);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10172C0(i10, 1, c4746e);
        }
    }

    /* JADX INFO: renamed from: j */
    public static final void m16781j(C4746e c4746e, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2004544708);
        if ((((c25613qMo31819i.mo31797C(c4746e) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            C23996T.m30327a(C3300f.m5179f(C5589f1.m8211v(InterfaceC4280i.a.f14547a, null, 3), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h), null, C23962O.m30311a(C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), C23396a.m29690a(c25613qMo31819i, R.color.action_banner_background_color), c25613qMo31819i, 0, 12), C23962O.m30312b(0, 62), null, C1853i.m3073c(624911662, true, new f(c4746e), c25613qMo31819i), c25613qMo31819i, 196608, 18);
            c25613qMo31819i = c25613qMo31819i;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C12940N(i10, 0, c4746e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x020f  */
    /* JADX WARN: Code duplicated, block: B:103:0x0211  */
    /* JADX WARN: Code duplicated, block: B:107:0x021b  */
    /* JADX WARN: Code duplicated, block: B:110:0x0250  */
    /* JADX WARN: Code duplicated, block: B:111:0x0254  */
    /* JADX WARN: Code duplicated, block: B:114:0x0296  */
    /* JADX WARN: Code duplicated, block: B:115:0x029a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0359  */
    /* JADX WARN: Code duplicated, block: B:98:0x0203  */
    /* JADX WARN: Code duplicated, block: B:99:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v0, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v42, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r2v49, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v28, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v35, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: k */
    public static final void m16782k(final MediaEntity mediaEntity, final int i10, final LibraryViewModel libraryViewModel, final C12989i c12989i, final C6108o c6108o, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        boolean z10;
        InterfaceC25623t0 interfaceC25623t0;
        ?? r11;
        InterfaceC25604n.a.C26305a c26305a;
        Object obj;
        ?? r10;
        ?? r12;
        int i13;
        Object obj2;
        C20956E.a aVar;
        C25519E1 c25519e1;
        ?? r13;
        String title;
        boolean zM15436g;
        String subtitle;
        String subtitle2;
        int i14;
        Long l;
        boolean z11;
        Object obj3;
        Map<ArtworkVariantType, String> allArtworkTokens;
        ?? r14;
        ?? Mo31819i = interfaceC25604n.mo31819i(1203588573);
        if ((i11 & 6) == 0) {
            i12 = (Mo31819i.mo31797C(mediaEntity) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= Mo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= Mo31819i.mo31797C(libraryViewModel) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= Mo31819i.mo31797C(c12989i) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= Mo31819i.mo31797C(c6108o) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && Mo31819i.mo31820j()) {
            Mo31819i.mo31803I();
            r14 = Mo31819i;
        } else {
            Mo31819i.mo31810P(678216189);
            Object objMo31795A = Mo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a2) {
                Method enclosingMethod = C12941N0.class.getEnclosingMethod();
                objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
                Mo31819i.mo31830t(objMo31795A);
            }
            Mo31819i.m31917Y(false);
            String fetchableArtworkToken = mediaEntity.getFetchableArtworkToken();
            EnumC11551N.INSTANCE.getClass();
            String str = (String) objMo31795A;
            String strM15825s = EnumC11551N.m15825s(mediaEntity);
            Context context = (Context) Mo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null) {
                libraryAttributes.getIsDownloaded();
            }
            Long persistentId = mediaEntity.getPersistentId();
            Mo31819i.mo31810P(678227250);
            boolean zMo31809O = Mo31819i.mo31809O(persistentId) | Mo31819i.mo31809O(fetchableArtworkToken);
            Object objMo31795A2 = Mo31819i.mo31795A();
            Object obj4 = objMo31795A2;
            if (zMo31809O || objMo31795A2 == c26305a2) {
                C25512C0 c25512c0M1093h = C0558f.m1093h(strM15825s);
                Mo31819i.mo31830t(c25512c0M1093h);
                obj4 = c25512c0M1093h;
            }
            InterfaceC25623t0 interfaceC25623t1 = (InterfaceC25623t0) obj4;
            Mo31819i.m31917Y(false);
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            Set<Map.Entry<ArtworkVariantType, String>> setEntrySet = (libraryAttributes2 == null || (allArtworkTokens = libraryAttributes2.getAllArtworkTokens()) == null) ? null : allArtworkTokens.entrySet();
            Mo31819i.mo31810P(678233561);
            if (setEntrySet == null) {
                z10 = false;
            } else {
                Set<Map.Entry<ArtworkVariantType, String>> set = setEntrySet;
                Mo31819i.mo31810P(678234522);
                Object objMo31795A3 = Mo31819i.mo31795A();
                Object obj5 = objMo31795A3;
                if (objMo31795A3 == c26305a2) {
                    C3037p c3037p = new C3037p(1);
                    Mo31819i.mo31830t(c3037p);
                    obj5 = c3037p;
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) obj5;
                z10 = false;
                Mo31819i.m31917Y(false);
                C10083v.m14454j0(set, "\n", null, null, interfaceC21233l, 30);
            }
            Mo31819i.m31917Y(z10);
            mediaEntity.getTitle();
            mediaEntity.getPersistentId();
            boolean zIsUserCreatedPlaylist = mediaEntity.isUserCreatedPlaylist();
            Mo31819i.mo31810P(678258365);
            if (C19116a.m25333k((String) interfaceC25623t1.getValue())) {
                c26305a2 = c26305a2;
                interfaceC25623t0 = interfaceC25623t1;
                str = str;
                r11 = 0;
            } else {
                Long persistentId2 = mediaEntity.getPersistentId();
                Mo31819i.mo31810P(678262079);
                boolean zMo31797C = Mo31819i.mo31797C(mediaEntity) | Mo31819i.mo31809O(strM15825s) | Mo31819i.mo31797C(context) | Mo31819i.mo31809O(interfaceC25623t1) | Mo31819i.mo31797C(libraryViewModel);
                Object objMo31795A4 = Mo31819i.mo31795A();
                if (zMo31797C || objMo31795A4 == c26305a2) {
                    l = persistentId2;
                    z11 = false;
                    interfaceC25623t0 = interfaceC25623t1;
                    C12900L0 c12900l0 = new C12900L0(mediaEntity, strM15825s, context, libraryViewModel, interfaceC25623t0, null);
                    Mo31819i.mo31830t(c12900l0);
                    obj3 = c12900l0;
                } else {
                    l = persistentId2;
                    interfaceC25623t0 = interfaceC25623t1;
                    z11 = false;
                    obj3 = objMo31795A4;
                }
                Mo31819i.m31917Y(z11);
                C25555V.m31753f(l, fetchableArtworkToken, (InterfaceC21237p) obj3, Mo31819i);
                r11 = z11;
            }
            Mo31819i.m31917Y(r11);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            Mo31819i.mo31810P(678298782);
            int i15 = i12 & 112;
            ?? r15 = (Mo31819i.mo31797C(mediaEntity) ? 1 : 0) | ((57344 & i12) == 16384 ? 1 : r11) | (i15 == 32 ? 1 : r11);
            Object objMo31795A5 = Mo31819i.mo31795A();
            if (r15 == 0) {
                c26305a = c26305a2;
                obj = objMo31795A5;
                if (objMo31795A5 == c26305a) {
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj;
                Mo31819i.m31917Y(r11);
                Mo31819i.mo31810P(678295866);
                if ((i12 & 7168) == 2048) {
                    r10 = 1;
                } else {
                    r10 = r11;
                }
                int i16 = r10 | (Mo31819i.mo31797C(mediaEntity) ? 1 : 0);
                if (i15 == 32) {
                    r12 = 1;
                } else {
                    r12 = r11;
                }
                i13 = r12 | i16;
                Object objMo31795A6 = Mo31819i.mo31795A();
                obj2 = objMo31795A6;
                if (i13 == 0 || objMo31795A6 == c26305a) {
                    InterfaceC21222a interfaceC21222a2 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.L
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            c12989i.invoke(mediaEntity, Integer.valueOf(i10));
                            return Unit.f64582a;
                        }
                    };
                    Mo31819i.mo31830t(interfaceC21222a2);
                    obj2 = interfaceC21222a2;
                }
                Mo31819i.m31917Y(r11);
                InterfaceC4280i interfaceC4280iM4803e = C2980U.m4803e(aVar2, interfaceC21222a, (InterfaceC21222a) obj2);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, Mo31819i, r11);
                int iHashCode = Long.hashCode(Mo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = Mo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4803e, Mo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                Mo31819i.mo31801G();
                if (Mo31819i.f88052S) {
                    Mo31819i.mo31802H(aVar);
                } else {
                    Mo31819i.mo31828r();
                }
                InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a, cVar, Mo31819i);
                InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T, eVar, Mo31819i);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(Mo31819i, numValueOf, bVar);
                InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(Mo31819i, c26255a);
                InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, Mo31819i);
                InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(aVar2, 1.0f, false);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode2 = Long.hashCode(Mo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = Mo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8136a, Mo31819i);
                Mo31819i.mo31801G();
                if (Mo31819i.f88052S) {
                    Mo31819i.mo31802H(aVar);
                } else {
                    Mo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, Mo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, Mo31819i);
                C2533x.m4044f(iHashCode2, Mo31819i, bVar, Mo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, Mo31819i);
                InterfaceC4280i interfaceC4280iM8136a2 = C5540J0.m8136a(aVar2, mediaEntity.getImageAspectRatio(), false);
                c25519e1 = C5068n.f17225d;
                r13 = Mo31819i;
                C23996T.m30327a(interfaceC4280iM8136a2, ((C9921f) r13.mo31835y(C5068n.f17227f)).f36231g, C23962O.m30311a(((C9916a) Mo31819i.mo31835y(c25519e1)).f36183W, ((C9916a) Mo31819i.mo31835y(c25519e1)).f36183W, Mo31819i, 0, 12), null, C0354c.m558b(((C9916a) r13.mo31835y(c25519e1)).f36176P, C0953M.m1665f(r13, R.dimen.library_pin_item_card_border)), C1853i.m3073c(-1516978513, true, new C12939M0(str, mediaEntity, zIsUserCreatedPlaylist, interfaceC25623t0), r13), r13, 196608, 8);
                r13.m31917Y(true);
                C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(r13, R.dimen.standard_swoosh_title_margin_top)), r13);
                title = mediaEntity.getTitle();
                zM15436g = C10746b.c.m15436g(mediaEntity);
                mediaEntity.isExplicit();
                r13.mo31810P(-1288959901);
                if (title != null && !C1708A.m2860Q(title)) {
                    long j10 = ((C9916a) r13.mo31835y(c25519e1)).f36216z;
                    C25665X c25665xM24823d = ((C9922g) r13.mo31835y(C5068n.f17226e)).f36266t.m24823d(r13);
                    subtitle2 = mediaEntity.getSubtitle();
                    if (subtitle2 != null || subtitle2.length() == 0) {
                        i14 = 2;
                    } else {
                        i14 = 1;
                    }
                    C7782f.m10248a(null, title, c25665xM24823d, i14, 0, j10, 0L, 0L, zM15436g, mediaEntity.isExplicit(), null, r13, 0, 1233);
                }
                r13.m31917Y(false);
                subtitle = mediaEntity.getSubtitle();
                r13.mo31810P(-1288943051);
                if (subtitle != null && subtitle.length() != 0) {
                    C23995S5.m30325b(subtitle, ExtensionsKt.m19296b(aVar2, "recently_added_subtitle-".concat(subtitle), r13), ((C9916a) r13.mo31835y(c25519e1)).f36189b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) r13.mo31835y(C5068n.f17226e)).f36266t.m24823d(r13), r13, 0, 24960, 110584);
                }
                r13.m31917Y(false);
                C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(r13, R.dimen.padding_20)), r13);
                r13.m31917Y(true);
                r14 = r13;
            } else {
                c26305a = c26305a2;
            }
            InterfaceC21222a interfaceC21222a3 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.K
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    c6108o.invoke(mediaEntity, Integer.valueOf(i10));
                    return Unit.f64582a;
                }
            };
            Mo31819i.mo31830t(interfaceC21222a3);
            obj = interfaceC21222a3;
            InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) obj;
            Mo31819i.m31917Y(r11);
            Mo31819i.mo31810P(678295866);
            if ((i12 & 7168) == 2048) {
                r10 = 1;
            } else {
                r10 = r11;
            }
            int i17 = r10 | (Mo31819i.mo31797C(mediaEntity) ? 1 : 0);
            if (i15 == 32) {
                r12 = 1;
            } else {
                r12 = r11;
            }
            i13 = r12 | i17;
            Object objMo31795A7 = Mo31819i.mo31795A();
            obj2 = objMo31795A7;
            if (i13 == 0) {
                InterfaceC21222a interfaceC21222a5 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.L
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        c12989i.invoke(mediaEntity, Integer.valueOf(i10));
                        return Unit.f64582a;
                    }
                };
                Mo31819i.mo31830t(interfaceC21222a5);
                obj2 = interfaceC21222a5;
            } else {
                InterfaceC21222a interfaceC21222a6 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.L
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        c12989i.invoke(mediaEntity, Integer.valueOf(i10));
                        return Unit.f64582a;
                    }
                };
                Mo31819i.mo31830t(interfaceC21222a6);
                obj2 = interfaceC21222a6;
            }
            Mo31819i.m31917Y(r11);
            InterfaceC4280i interfaceC4280iM4803e2 = C2980U.m4803e(aVar2, interfaceC21222a4, (InterfaceC21222a) obj2);
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, Mo31819i, r11);
            int iHashCode3 = Long.hashCode(Mo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = Mo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM4803e2, Mo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            Mo31819i.mo31801G();
            if (Mo31819i.f88052S) {
                Mo31819i.mo31802H(aVar);
            } else {
                Mo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a2, cVar2, Mo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, Mo31819i);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(Mo31819i, numValueOf2, bVar2);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(Mo31819i, c26255a2);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, Mo31819i);
            InterfaceC4280i interfaceC4280iM8136a3 = C5540J0.m8136a(aVar2, 1.0f, false);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode4 = Long.hashCode(Mo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = Mo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8136a3, Mo31819i);
            Mo31819i.mo31801G();
            if (Mo31819i.f88052S) {
                Mo31819i.mo31802H(aVar);
            } else {
                Mo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar2, Mo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar2, Mo31819i);
            C2533x.m4044f(iHashCode4, Mo31819i, bVar2, Mo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar2, Mo31819i);
            InterfaceC4280i interfaceC4280iM8136a4 = C5540J0.m8136a(aVar2, mediaEntity.getImageAspectRatio(), false);
            c25519e1 = C5068n.f17225d;
            r13 = Mo31819i;
            C23996T.m30327a(interfaceC4280iM8136a4, ((C9921f) r13.mo31835y(C5068n.f17227f)).f36231g, C23962O.m30311a(((C9916a) Mo31819i.mo31835y(c25519e1)).f36183W, ((C9916a) Mo31819i.mo31835y(c25519e1)).f36183W, Mo31819i, 0, 12), null, C0354c.m558b(((C9916a) r13.mo31835y(c25519e1)).f36176P, C0953M.m1665f(r13, R.dimen.library_pin_item_card_border)), C1853i.m3073c(-1516978513, true, new C12939M0(str, mediaEntity, zIsUserCreatedPlaylist, interfaceC25623t0), r13), r13, 196608, 8);
            r13.m31917Y(true);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(r13, R.dimen.standard_swoosh_title_margin_top)), r13);
            title = mediaEntity.getTitle();
            zM15436g = C10746b.c.m15436g(mediaEntity);
            mediaEntity.isExplicit();
            r13.mo31810P(-1288959901);
            if (title != null) {
                long j11 = ((C9916a) r13.mo31835y(c25519e1)).f36216z;
                C25665X c25665xM24823d2 = ((C9922g) r13.mo31835y(C5068n.f17226e)).f36266t.m24823d(r13);
                subtitle2 = mediaEntity.getSubtitle();
                if (subtitle2 != null) {
                    i14 = 2;
                } else {
                    i14 = 2;
                }
                C7782f.m10248a(null, title, c25665xM24823d2, i14, 0, j11, 0L, 0L, zM15436g, mediaEntity.isExplicit(), null, r13, 0, 1233);
            }
            r13.m31917Y(false);
            subtitle = mediaEntity.getSubtitle();
            r13.mo31810P(-1288943051);
            if (subtitle != null) {
                C23995S5.m30325b(subtitle, ExtensionsKt.m19296b(aVar2, "recently_added_subtitle-".concat(subtitle), r13), ((C9916a) r13.mo31835y(c25519e1)).f36189b, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) r13.mo31835y(C5068n.f17226e)).f36266t.m24823d(r13), r13, 0, 24960, 110584);
            }
            r13.m31917Y(false);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(r13, R.dimen.padding_20)), r13);
            r13.m31917Y(true);
            r14 = r13;
        }
        C25550S0 c25550s0M31919a0 = r14.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: com.apple.android.music.library3.M
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj6, Object obj7) {
                    ((Integer) obj7).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    LibraryViewModel libraryViewModel2 = libraryViewModel;
                    C12989i c12989i2 = c12989i;
                    C6108o c6108o2 = c6108o;
                    C13039v0.m16782k(mediaEntity, i10, libraryViewModel2, c12989i2, c6108o2, (InterfaceC25604n) obj6, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Serializable m16783l(MediaEntity mediaEntity, CollectionItemView collectionItemView, LibraryViewModel libraryViewModel, AbstractC18775c abstractC18775c) throws Exception {
        C12976d1 c12976d1;
        if (abstractC18775c instanceof C12976d1) {
            c12976d1 = (C12976d1) abstractC18775c;
            int i10 = c12976d1.f45817c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c12976d1.f45817c = i10 - Integer.MIN_VALUE;
            } else {
                c12976d1 = new C12976d1(abstractC18775c);
            }
        } else {
            c12976d1 = new C12976d1(abstractC18775c);
        }
        Object objQueryRepresentativeAlbumContent$app_fuseRelease = c12976d1.f45816b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c12976d1.f45817c;
        if (i11 == 0) {
            C8541r.m11034b(objQueryRepresentativeAlbumContent$app_fuseRelease);
            if (mediaEntity instanceof Album) {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes = libraryAttributes instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes : null;
                int albumMediaType = albumLibraryAttributes != null ? albumLibraryAttributes.getAlbumMediaType() : 6;
                LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
                AlbumLibraryAttributes albumLibraryAttributes2 = libraryAttributes2 instanceof AlbumLibraryAttributes ? (AlbumLibraryAttributes) libraryAttributes2 : null;
                if ((albumLibraryAttributes2 != null ? albumLibraryAttributes2.getRepresentativeItemPersistentId() : 0L) > 0 && (albumMediaType != 6 || C19981l.m26521c(mediaEntity.getId(), "0"))) {
                    c12976d1.f45815a = collectionItemView;
                    c12976d1.f45817c = 1;
                    objQueryRepresentativeAlbumContent$app_fuseRelease = libraryViewModel.queryRepresentativeAlbumContent$app_fuseRelease((Album) mediaEntity, c12976d1);
                    if (objQueryRepresentativeAlbumContent$app_fuseRelease == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return collectionItemView;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        collectionItemView = c12976d1.f45815a;
        C8541r.m11034b(objQueryRepresentativeAlbumContent$app_fuseRelease);
        CollectionItemView collectionItemView2 = (CollectionItemView) objQueryRepresentativeAlbumContent$app_fuseRelease;
        return collectionItemView2 == null ? collectionItemView : collectionItemView2;
    }
}
