package p453w7;

import A.b;
import E1.M;
import H0.h;
import I.f1;
import K.C1539i0;
import K.U;
import Nj.K;
import O0.c;
import O0.i;
import Q.k;
import S.C2047a1;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.Y0;
import S.r1;
import S0.f;
import Sa.C2136j;
import T0.A;
import T0.D;
import V0.C2558y;
import V0.L;
import X0.e;
import Z2.C2775q0;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.common.C3479m0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Association;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.utils.ExtensionsKt;
import java.util.Map;
import kotlin.Unit;
import p042bi.n;
import p252m1.C5460n0;
import p252m1.InterfaceC5434a0;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p337q7.j;
import p446w0.C1;
import p446w0.R1;
import p447w1.v;
import p493y7.O;
import p506z0.C0;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A f80411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f80412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f80413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p337q7.k f80414d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f80415e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f80416f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l<Integer, Unit> f80417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f80418h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D1<C2558y> f80419j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f80420k;
    public final /* synthetic */ j l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ h f80421x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f80422y;

    public T(A a10, k kVar, String str, p337q7.k kVar2, int i10, Context context, l lVar, boolean z10, D1 d10, MediaEntity mediaEntity, j jVar, h hVar, InterfaceC6996r0 interfaceC6996r0) {
        this.f80411a = a10;
        this.f80412b = kVar;
        this.f80413c = str;
        this.f80414d = kVar2;
        this.f80415e = i10;
        this.f80416f = context;
        this.f80417g = lVar;
        this.f80418h = z10;
        this.f80419j = d10;
        this.f80420k = mediaEntity;
        this.l = jVar;
        this.f80421x = hVar;
        this.f80422y = interfaceC6996r0;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0415  */
    /* JADX WARN: Code duplicated, block: B:114:0x041b  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        Map<String, Association> associations;
        Association association;
        MediaEntity[] entities;
        int i10;
        int i11;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            i.a aVar = i.a.f14365a;
            float f10 = C6568e.f80474a;
            i iVarB = C1539i0.b(D.a(C2062f1.h(aVar, f10, 0.0f, 2), this.f80411a), this.f80412b, 1);
            interfaceC6988n2.P(-300703070);
            String str = this.f80413c;
            boolean zO = interfaceC6988n2.O(str);
            p337q7.k kVar = this.f80414d;
            boolean zC = zO | interfaceC6988n2.C(kVar);
            final int i12 = this.f80415e;
            boolean zE = zC | interfaceC6988n2.e(i12);
            Context context = this.f80416f;
            boolean zC2 = zE | interfaceC6988n2.C(context);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zC2 || objA == c0912a) {
                objA = new C3479m0(str, kVar, i12, context);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            i iVarE = C2062f1.e(v.b(iVarB, false, (l) objA), 1.0f);
            interfaceC6988n2.P(-300678062);
            final l<Integer, Unit> lVar = this.f80417g;
            boolean zO2 = interfaceC6988n2.O(lVar) | interfaceC6988n2.e(i12);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new a() { // from class: w7.P
                    @Override // p308oi.a
                    public final Object invoke() {
                        lVar.invoke(Integer.valueOf(i12));
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            a aVar2 = (a) objA2;
            Object objC = b.c(interfaceC6988n2, -300679490);
            if (objC == c0912a) {
                objC = new C2136j(6);
                interfaceC6988n2.t(objC);
            }
            interfaceC6988n2.J();
            i iVarE2 = U.e(iVarE, aVar2, (a) objC);
            interfaceC6988n2.P(-300673314);
            final boolean z10 = this.f80418h;
            boolean zC3 = interfaceC6988n2.c(z10);
            final D1<C2558y> d10 = this.f80419j;
            boolean zO3 = zC3 | interfaceC6988n2.O(d10);
            Object objA3 = interfaceC6988n2.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = new l() { // from class: w7.Q
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        f drawWithCache = (f) obj;
                        kotlin.jvm.internal.l.g(drawWithCache, "$this$drawWithCache");
                        final boolean z11 = z10;
                        final D1 d11 = d10;
                        return drawWithCache.b(new l() { // from class: w7.O
                            @Override // p308oi.l
                            public final Object invoke(Object obj2) {
                                e onDrawBehind = (e) obj2;
                                kotlin.jvm.internal.l.g(onDrawBehind, "$this$onDrawBehind");
                                if (z11) {
                                    e.u1(onDrawBehind, ((C2558y) d11.getValue()).f23313a, 0L, 0L, 0.0f, 0, 126);
                                }
                                return Unit.f62964a;
                            }
                        });
                    }
                };
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            i iVarB2 = S0.l.b(iVarE2, (l) objA3);
            O0.e eVar = c.a.f14339a;
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar, false);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = O0.h.c(iVarB2, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar3 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
            H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
            InterfaceC5563g.a.e eVar2 = InterfaceC5563g.a.f66770e;
            H1.c(j0Q, eVar2, interfaceC6988n2);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            H1.a(interfaceC6988n2, numValueOf, bVar);
            InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
            H1.b(interfaceC6988n2, c0784a);
            InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
            H1.c(iVarC, dVar, interfaceC6988n2);
            interfaceC6988n2.P(-93381178);
            Object objA4 = interfaceC6988n2.A();
            if (objA4 == c0912a) {
                objA4 = new f1(5);
                interfaceC6988n2.t(objA4);
            }
            interfaceC6988n2.J();
            i iVarH = C2062f1.h(C2062f1.e(L.a(aVar, (l) objA4), 1.0f), f10, 0.0f, 2);
            InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar, false);
            int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q2 = interfaceC6988n2.q();
            i iVarC2 = O0.h.c(iVarH, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(interfaceC5434a0D2, cVar, interfaceC6988n2);
            H1.c(j0Q2, eVar2, interfaceC6988n2);
            F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC2, dVar, interfaceC6988n2);
            C2086q c2086q = C2086q.f18836a;
            float f11 = 4;
            i iVarU = ExtensionsKt.u(O0.j(aVar, com.apple.android.music.ui.modal.L.f50721j, f11, 0.0f, 0.0f, 12));
            C2047a1 c2047a1A = Y0.a(C2057e.f18731a, c.a.f14348j, interfaceC6988n2, 0);
            int iHashCode3 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q3 = interfaceC6988n2.q();
            i iVarC3 = O0.h.c(iVarU, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2047a1A, cVar, interfaceC6988n2);
            H1.c(j0Q3, eVar2, interfaceC6988n2);
            F9.k.e(iHashCode3, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC3, dVar, interfaceC6988n2);
            C0 c0H = C4.f.h(kVar.f69514e.invoke(Integer.valueOf(i12)));
            interfaceC6988n2.P(1239803225);
            if (kVar.f69510a) {
                boolean zBooleanValue = ((Boolean) c0H.getValue()).booleanValue();
                interfaceC6988n2.P(1239809492);
                boolean zO4 = interfaceC6988n2.O(c0H) | interfaceC6988n2.C(kVar) | interfaceC6988n2.e(i12);
                Object objA5 = interfaceC6988n2.A();
                if (zO4 || objA5 == c0912a) {
                    objA5 = new C2775q0(kVar, i12, c0H, 1);
                    interfaceC6988n2.t(objA5);
                }
                interfaceC6988n2.J();
                W.a(zBooleanValue, (l) objA5, interfaceC6988n2, 6);
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(1239823597);
            MediaEntity mediaEntity = this.f80420k;
            boolean zO5 = interfaceC6988n2.O(mediaEntity);
            Object objA6 = interfaceC6988n2.A();
            if (zO5 || objA6 == c0912a) {
                Meta meta = mediaEntity.getMeta();
                objA6 = (meta == null || (associations = meta.getAssociations()) == null || (association = associations.get("collaborators")) == null || (entities = association.getEntities()) == null) ? null : (MediaEntity) n.S(entities);
                interfaceC6988n2.t(objA6);
            }
            MediaEntity mediaEntity2 = (MediaEntity) objA6;
            interfaceC6988n2.J();
            O.a(new r1(), mediaEntity, this.l, mediaEntity2 != null ? mediaEntity2.getImageUrl() : null, mediaEntity2 != null ? mediaEntity2.getTitle() : null, interfaceC6988n2, 0);
            M.c(C2062f1.s(aVar, 12), interfaceC6988n2);
            i iVarD1 = C2062f1.e(O0.j(aVar, 0.0f, 0.0f, 6, f11, 3), 1.0f).d1(new r1());
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            i iVarD2 = iVarD1.d1(new C2100x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true));
            interfaceC6988n2.P(1239863624);
            Object objA7 = interfaceC6988n2.A();
            InterfaceC6996r0 interfaceC6996r0 = this.f80422y;
            if (objA7 == c0912a) {
                objA7 = new Ac.a(interfaceC6996r0, 9);
                interfaceC6988n2.t(objA7);
            }
            interfaceC6988n2.J();
            i iVarA = C5460n0.a(iVarD2, (l) objA7);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode4 = Long.hashCode(interfaceC6988n2.m());
            J0 j0Q4 = interfaceC6988n2.q();
            i iVarC4 = O0.h.c(iVarA, interfaceC6988n2);
            if (interfaceC6988n2.k() == null) {
                K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar3);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, cVar, interfaceC6988n2);
            H1.c(j0Q4, eVar2, interfaceC6988n2);
            F9.k.e(iHashCode4, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
            H1.c(iVarC4, dVar, interfaceC6988n2);
            String title = mediaEntity.getTitle();
            interfaceC6988n2.P(940438348);
            if (title != null) {
                ExtensionsKt.q(title, H0.i.c(-1733244677, true, new S(mediaEntity), interfaceC6988n2), interfaceC6988n2, 48);
                Unit unit = Unit.f62964a;
            }
            interfaceC6988n2.J();
            String subtitle = mediaEntity.getSubtitle();
            interfaceC6988n2.P(940461914);
            if (subtitle != null) {
                ExtensionsKt.q(subtitle, C6566c.f80466c, interfaceC6988n2, 48);
                Unit unit2 = Unit.f62964a;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            interfaceC6988n2.P(1239913362);
            Attributes attributes = mediaEntity.getAttributes();
            if (attributes != null) {
                i10 = 1;
                if (attributes.getHasSparkle()) {
                    i11 = 0;
                    R1.b(p411u1.c.a(R.drawable.playlist_editing_track_circlebadgefill, interfaceC6988n2, 6), null, C2062f1.w(new r1(), c.a.f14343e, 2), ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35619F, interfaceC6988n2, 56, 0);
                }
                interfaceC6988n2.J();
                this.f80421x.invoke(new r1(), interfaceC6988n2, Integer.valueOf(i11));
                interfaceC6988n2.u();
                interfaceC6988n2.P(-289053875);
                interfaceC6988n2.P(-289054252);
                if (z10 || !((p036bc.l) interfaceC6988n2.y(Rb.n.f17008c)).f35837x) {
                    i10 = i11;
                }
                interfaceC6988n2.J();
                if (i10 != 0) {
                    C1.a(O0.j(c2086q.a(C2062f1.e(aVar, 1.0f), c.a.f14345g), ExtensionsKt.v(interfaceC6988n2, interfaceC6996r0.p()), 0.0f, 0.0f, 0.0f, 14), M.f(interfaceC6988n2, R.dimen.line_divider_stroke), ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35619F, interfaceC6988n2, 0, 0);
                    interfaceC6988n2 = interfaceC6988n2;
                }
                interfaceC6988n2.J();
                interfaceC6988n2.u();
                interfaceC6988n2.u();
            } else {
                i10 = 1;
            }
            i11 = 0;
            interfaceC6988n2.J();
            this.f80421x.invoke(new r1(), interfaceC6988n2, Integer.valueOf(i11));
            interfaceC6988n2.u();
            interfaceC6988n2.P(-289053875);
            interfaceC6988n2.P(-289054252);
            if (z10) {
                i10 = i11;
            } else {
                i10 = i11;
            }
            interfaceC6988n2.J();
            if (i10 != 0) {
                C1.a(O0.j(c2086q.a(C2062f1.e(aVar, 1.0f), c.a.f14345g), ExtensionsKt.v(interfaceC6988n2, interfaceC6996r0.p()), 0.0f, 0.0f, 0.0f, 14), M.f(interfaceC6988n2, R.dimen.line_divider_stroke), ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35619F, interfaceC6988n2, 0, 0);
                interfaceC6988n2 = interfaceC6988n2;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.u();
            interfaceC6988n2.u();
        }
        return Unit.f62964a;
    }
}
