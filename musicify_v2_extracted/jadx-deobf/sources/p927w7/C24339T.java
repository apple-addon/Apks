package p927w7;

import android.content.Context;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.common.C11922m0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p012Ac.C0114a;
import p048C4.C0558f;
import p089E1.C0953M;
import p118F9.C1365k;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2109f1;
import p212K.C2980U;
import p212K.C3017i0;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5625r1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p378S0.C5656f;
import p378S0.C5662l;
import p388Sa.C5805j;
import p397T.C6218a;
import p398T0.C6219A;
import p398T0.C6222D;
import p438V0.C6966L;
import p438V0.C7017y;
import p478X0.InterfaceC7568e;
import p520Z2.C8149q0;
import p568bc.C9916a;
import p568bc.C9927l;
import p757m1.C20534n0;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p828q7.C21866j;
import p828q7.C21867k;
import p888u1.C23398c;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p921w1.C24281v;
import p970y7.C25304O;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;

/* JADX INFO: renamed from: w7.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24339T implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C6219A f82244a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC4709k f82245b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f82246c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C21867k f82247d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f82248e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ Context f82249f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC21233l<Integer, Unit> f82250g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ boolean f82251h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC25516D1<C7017y> f82252j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ MediaEntity f82253k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C21866j f82254l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ C1852h f82255x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC25617r0 f82256y;

    public C24339T(C6219A c6219a, InterfaceC4709k interfaceC4709k, String str, C21867k c21867k, int i10, Context context, InterfaceC21233l interfaceC21233l, boolean z10, InterfaceC25516D1 interfaceC25516D1, MediaEntity mediaEntity, C21866j c21866j, C1852h c1852h, InterfaceC25617r0 interfaceC25617r0) {
        this.f82244a = c6219a;
        this.f82245b = interfaceC4709k;
        this.f82246c = str;
        this.f82247d = c21867k;
        this.f82248e = i10;
        this.f82249f = context;
        this.f82250g = interfaceC21233l;
        this.f82251h = z10;
        this.f82252j = interfaceC25516D1;
        this.f82253k = mediaEntity;
        this.f82254l = c21866j;
        this.f82255x = c1852h;
        this.f82256y = interfaceC25617r0;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0415  */
    /* JADX WARN: Code duplicated, block: B:114:0x041b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        Map<String, Association> associations;
        Association association;
        MediaEntity[] entities;
        int i10;
        int i11;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            float f10 = C24354e.f82309a;
            InterfaceC4280i interfaceC4280iM4847b = C3017i0.m4847b(C6222D.m8504a(C5589f1.m8197h(aVar, f10, 0.0f, 2), this.f82244a), this.f82245b, 1);
            interfaceC25604n2.mo31810P(-300703070);
            String str = this.f82246c;
            boolean zMo31809O = interfaceC25604n2.mo31809O(str);
            C21867k c21867k = this.f82247d;
            boolean zMo31797C = zMo31809O | interfaceC25604n2.mo31797C(c21867k);
            final int i12 = this.f82248e;
            boolean zMo31815e = zMo31797C | interfaceC25604n2.mo31815e(i12);
            Context context = this.f82249f;
            boolean zMo31797C2 = zMo31815e | interfaceC25604n2.mo31797C(context);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C2 || objMo31795A == c26305a) {
                objMo31795A = new C11922m0(str, c21867k, i12, context);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C24281v.m30493b(interfaceC4280iM4847b, false, (InterfaceC21233l) objMo31795A), 1.0f);
            interfaceC25604n2.mo31810P(-300678062);
            final InterfaceC21233l<Integer, Unit> interfaceC21233l = this.f82250g;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31815e(i12);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: w7.P
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC21233l.invoke(Integer.valueOf(i12));
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            Object objM3c = C0001b.m3c(interfaceC25604n2, -300679490);
            if (objM3c == c26305a) {
                objM3c = new C5805j(6);
                interfaceC25604n2.mo31830t(objM3c);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM4803e = C2980U.m4803e(interfaceC4280iM8194e, interfaceC21222a, (InterfaceC21222a) objM3c);
            interfaceC25604n2.mo31810P(-300673314);
            final boolean z10 = this.f82251h;
            boolean zMo31813c = interfaceC25604n2.mo31813c(z10);
            final InterfaceC25516D1<C7017y> interfaceC25516D1 = this.f82252j;
            boolean zMo31809O3 = zMo31813c | interfaceC25604n2.mo31809O(interfaceC25516D1);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new InterfaceC21233l() { // from class: w7.Q
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C5656f drawWithCache = (C5656f) obj;
                        C19981l.m26525g(drawWithCache, "$this$drawWithCache");
                        final boolean z11 = z10;
                        final InterfaceC25516D1 interfaceC25516D2 = interfaceC25516D1;
                        return drawWithCache.m8253b(new InterfaceC21233l() { // from class: w7.O
                            @Override // p803oi.InterfaceC21233l
                            public final Object invoke(Object obj2) {
                                InterfaceC7568e onDrawBehind = (InterfaceC7568e) obj2;
                                C19981l.m26525g(onDrawBehind, "$this$onDrawBehind");
                                if (z11) {
                                    InterfaceC7568e.m10047u1(onDrawBehind, ((C7017y) interfaceC25516D2.getValue()).f23614a, 0L, 0L, 0.0f, 0, 126);
                                }
                                return Unit.f64582a;
                            }
                        });
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8257b = C5662l.m8257b(interfaceC4280iM4803e, (InterfaceC21233l) objMo31795A3);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8257b, interfaceC25604n2);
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
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(interfaceC25604n2, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-93381178);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C2109f1(5);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8194e(C6966L.m9336a(aVar, (InterfaceC21233l) objMo31795A4), 1.0f), f10, 0.0f, 2);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8197h, interfaceC25604n2);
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
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
            C5620q c5620q = C5620q.f19077a;
            float f11 = 4;
            InterfaceC4280i interfaceC4280iM19315u = ExtensionsKt.m19315u(C5550O0.m8152j(aVar, C15383L.f52095j, f11, 0.0f, 0.0f, 12));
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, interfaceC25604n2, 0);
            int iHashCode3 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM19315u, interfaceC25604n2);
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
            C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode3, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n2);
            C25512C0 c25512c0M1093h = C0558f.m1093h(c21867k.f71222e.invoke(Integer.valueOf(i12)));
            interfaceC25604n2.mo31810P(1239803225);
            if (c21867k.f71218a) {
                boolean zBooleanValue = ((Boolean) c25512c0M1093h.getValue()).booleanValue();
                interfaceC25604n2.mo31810P(1239809492);
                boolean zMo31809O4 = interfaceC25604n2.mo31809O(c25512c0M1093h) | interfaceC25604n2.mo31797C(c21867k) | interfaceC25604n2.mo31815e(i12);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31809O4 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C8149q0(c21867k, i12, c25512c0M1093h, 1);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                interfaceC25604n2.mo31804J();
                C24342W.m30541a(zBooleanValue, (InterfaceC21233l) objMo31795A5, interfaceC25604n2, 6);
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(1239823597);
            MediaEntity mediaEntity = this.f82253k;
            boolean zMo31809O5 = interfaceC25604n2.mo31809O(mediaEntity);
            Object objMo31795A6 = interfaceC25604n2.mo31795A();
            if (zMo31809O5 || objMo31795A6 == c26305a) {
                Meta meta = mediaEntity.getMeta();
                objMo31795A6 = (meta == null || (associations = meta.getAssociations()) == null || (association = associations.get("collaborators")) == null || (entities = association.getEntities()) == null) ? null : (MediaEntity) C10075n.m14359S(entities);
                interfaceC25604n2.mo31830t(objMo31795A6);
            }
            MediaEntity mediaEntity2 = (MediaEntity) objMo31795A6;
            interfaceC25604n2.mo31804J();
            C25304O.m31370a(new C5625r1(), mediaEntity, this.f82254l, mediaEntity2 != null ? mediaEntity2.getImageUrl() : null, mediaEntity2 != null ? mediaEntity2.getTitle() : null, interfaceC25604n2, 0);
            C0953M.m1662c(C5589f1.m8208s(aVar, 12), interfaceC25604n2);
            InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8194e(C5550O0.m8152j(aVar, 0.0f, 0.0f, 6, f11, 3), 1.0f).mo6436d1(new C5625r1());
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iMo6436d2 = interfaceC4280iMo6436d1.mo6436d1(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
            interfaceC25604n2.mo31810P(1239863624);
            Object objMo31795A7 = interfaceC25604n2.mo31795A();
            InterfaceC25617r0 interfaceC25617r0 = this.f82256y;
            if (objMo31795A7 == c26305a) {
                objMo31795A7 = new C0114a(interfaceC25617r0, 9);
                interfaceC25604n2.mo31830t(objMo31795A7);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM27074a = C20534n0.m27074a(interfaceC4280iMo6436d2, (InterfaceC21233l) objMo31795A7);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
            int iHashCode4 = Long.hashCode(interfaceC25604n2.mo31823m());
            InterfaceC25533J0 interfaceC25533J0Mo31827q4 = interfaceC25604n2.mo31827q();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM27074a, interfaceC25604n2);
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
            C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
            C25528H1.m31692c(interfaceC25533J0Mo31827q4, eVar, interfaceC25604n2);
            C1365k.m2301e(iHashCode4, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, interfaceC25604n2);
            String title = mediaEntity.getTitle();
            interfaceC25604n2.mo31810P(940438348);
            if (title != null) {
                ExtensionsKt.m19311q(title, C1853i.m3073c(-1733244677, true, new C24338S(mediaEntity), interfaceC25604n2), interfaceC25604n2, 48);
                Unit unit = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
            String subtitle = mediaEntity.getSubtitle();
            interfaceC25604n2.mo31810P(940461914);
            if (subtitle != null) {
                ExtensionsKt.m19311q(subtitle, C24350c.f82301c, interfaceC25604n2, 48);
                Unit unit2 = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
            interfaceC25604n2.mo31810P(1239913362);
            Attributes attributes = mediaEntity.getAttributes();
            if (attributes != null) {
                i10 = 1;
                if (attributes.getHasSparkle()) {
                    i11 = 0;
                    C23984R1.m30321b(C23398c.m29691a(R.drawable.playlist_editing_track_circlebadgefill, interfaceC25604n2, 6), null, C5589f1.m8212w(new C5625r1(), InterfaceC4274c.a.f14524e, 2), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36166F, interfaceC25604n2, 56, 0);
                }
                interfaceC25604n2.mo31804J();
                this.f82255x.invoke(new C5625r1(), interfaceC25604n2, Integer.valueOf(i11));
                interfaceC25604n2.mo31831u();
                interfaceC25604n2.mo31810P(-289053875);
                interfaceC25604n2.mo31810P(-289054252);
                if (z10 || !((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36392x) {
                    i10 = i11;
                }
                interfaceC25604n2.mo31804J();
                if (i10 != 0) {
                    C23880C1.m30274a(C5550O0.m8152j(c5620q.mo8226a(C5589f1.m8194e(aVar, 1.0f), InterfaceC4274c.a.f14526g), ExtensionsKt.m19316v(interfaceC25604n2, interfaceC25617r0.mo31950p()), 0.0f, 0.0f, 0.0f, 14), C0953M.m1665f(interfaceC25604n2, R.dimen.line_divider_stroke), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36166F, interfaceC25604n2, 0, 0);
                    interfaceC25604n2 = interfaceC25604n2;
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31831u();
                interfaceC25604n2.mo31831u();
            } else {
                i10 = 1;
            }
            i11 = 0;
            interfaceC25604n2.mo31804J();
            this.f82255x.invoke(new C5625r1(), interfaceC25604n2, Integer.valueOf(i11));
            interfaceC25604n2.mo31831u();
            interfaceC25604n2.mo31810P(-289053875);
            interfaceC25604n2.mo31810P(-289054252);
            if (z10) {
                i10 = i11;
            } else {
                i10 = i11;
            }
            interfaceC25604n2.mo31804J();
            if (i10 != 0) {
                C23880C1.m30274a(C5550O0.m8152j(c5620q.mo8226a(C5589f1.m8194e(aVar, 1.0f), InterfaceC4274c.a.f14526g), ExtensionsKt.m19316v(interfaceC25604n2, interfaceC25617r0.mo31950p()), 0.0f, 0.0f, 0.0f, 14), C0953M.m1665f(interfaceC25604n2, R.dimen.line_divider_stroke), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36166F, interfaceC25604n2, 0, 0);
                interfaceC25604n2 = interfaceC25604n2;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31831u();
            interfaceC25604n2.mo31831u();
        }
        return Unit.f64582a;
    }
}
