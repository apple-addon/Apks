package com.apple.android.music.ui.modal;

import H.InterfaceC1175m;
import K.C1539i0;
import S.C2057e;
import S.C2062f1;
import S.C2099x;
import S.C2103z;
import T0.C2337e;
import android.content.Context;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p057cb.C3182q;
import p252m1.C5467r0;
import p291o1.InterfaceC5563g;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.ui.modal.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4108l implements p308oi.r<InterfaceC1175m, Boolean, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Boolean, Unit> f50939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Unit> f50940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f50942d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<String, Unit> f50943e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6996r0 f50944f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0<String> f50945g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ PlaylistEditViewModel f50946h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Context f50947j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q<EnumC4126u0> f50948k;
    public final /* synthetic */ InterfaceC7000t0<String> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ InterfaceC7000t0 f50950y;

    public C4108l(p308oi.l lVar, p308oi.l lVar2, InterfaceC7000t0 interfaceC7000t0, p308oi.l lVar3, p308oi.l lVar4, InterfaceC6996r0 interfaceC6996r0, InterfaceC7000t0 interfaceC7000t1, PlaylistEditViewModel playlistEditViewModel, Context context, p482xh.Q q2, InterfaceC7000t0 interfaceC7000t2, InterfaceC7000t0 interfaceC7000t3, InterfaceC7000t0 interfaceC7000t4) {
        this.f50939a = lVar;
        this.f50940b = lVar2;
        this.f50941c = interfaceC7000t0;
        this.f50942d = lVar3;
        this.f50943e = lVar4;
        this.f50944f = interfaceC6996r0;
        this.f50945g = interfaceC7000t1;
        this.f50946h = playlistEditViewModel;
        this.f50947j = context;
        this.f50948k = q2;
        this.l = interfaceC7000t2;
        this.f50949x = interfaceC7000t3;
        this.f50950y = interfaceC7000t4;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // p308oi.r
    public final Unit invoke(InterfaceC1175m interfaceC1175m, Boolean bool, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC1175m AnimatedContent = interfaceC1175m;
        boolean zBooleanValue = bool.booleanValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        kotlin.jvm.internal.l.g(AnimatedContent, "$this$AnimatedContent");
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        O0.i.a aVar = O0.i.a.f14365a;
        InterfaceC7000t0<String> interfaceC7000t0 = this.f50941c;
        p308oi.l<Integer, Unit> lVar = this.f50940b;
        if (zBooleanValue) {
            interfaceC6988n2.P(-1307123921);
            Unit unit = Unit.f62964a;
            interfaceC6988n2.P(-1289088154);
            boolean zO = interfaceC6988n2.O(lVar);
            Object objA = interfaceC6988n2.A();
            if (zO || objA == c0912a) {
                objA = new C4106k(lVar, null);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            p506z0.V.g(unit, (p308oi.p) objA, interfaceC6988n2);
            boolean z10 = false;
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, interfaceC6988n2, 0);
            int iHashCode = Long.hashCode(interfaceC6988n2.m());
            p506z0.J0 j0Q = interfaceC6988n2.q();
            O0.i iVarC = O0.h.c(aVar, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            o1.E.a aVar2 = InterfaceC5563g.a.f66767b;
            if (interfaceC6988n2.k() == null) {
                Nj.K.g();
                throw null;
            }
            interfaceC6988n2.G();
            if (interfaceC6988n2.g()) {
                interfaceC6988n2.H(aVar2);
            } else {
                interfaceC6988n2.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            if (this.f50948k.b() == EnumC4126u0.COLLAPSED) {
                interfaceC6988n2.P(-1728352773);
                E1.M.c(C2062f1.f(aVar, L.f50722k), interfaceC6988n2);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-1728241948);
                E1.M.c(C2062f1.f(aVar, L.f50716e), interfaceC6988n2);
                interfaceC6988n2.J();
            }
            O0.i iVarH = S.O0.h(C2062f1.h(C2062f1.e(aVar, 1.0f), 46, 0.0f, 2), 0.0f, L.f50713b, 1);
            String value = this.l.getValue();
            InterfaceC7000t0 interfaceC7000t1 = this.f50949x;
            Ub.a aVar3 = ((Boolean) interfaceC7000t1.getValue()).booleanValue() ? Ub.a.SHIMMER : Ub.a.STATIC;
            if (((Boolean) interfaceC7000t1.getValue()).booleanValue() && Ta.a0.d((com.apple.android.music.collection.mediaapi.viewmodel.j) this.f50950y.getValue())) {
                z10 = true;
            }
            p378s7.G.a(iVarH, value, 3, 2, aVar3, z10, null, null, interfaceC6988n2, 3078, BR.totalTime);
            interfaceC6988n2.u();
            interfaceC7000t0.setValue("");
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(-1309581477);
            interfaceC6988n2.P(-1289167046);
            p308oi.l<Boolean, Unit> lVar2 = this.f50939a;
            boolean zO2 = interfaceC6988n2.O(lVar2);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new R4.n(lVar2, 9);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            O0.i iVarH2 = C2062f1.h(C2062f1.e(C1539i0.b(C2337e.a(aVar, (p308oi.l) objA2), null, 3), 1.0f), 46, 0.0f, 2);
            interfaceC6988n2.P(-1289156758);
            boolean zO3 = interfaceC6988n2.O(lVar);
            Object objA3 = interfaceC6988n2.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = new Q5.c(this.f50944f, 3, lVar);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            O0.i iVarA = C5467r0.a(iVarH2, (p308oi.l) objA3);
            String value2 = interfaceC7000t0.getValue();
            p507z1.X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).l.d(interfaceC6988n2);
            interfaceC6988n2.P(-1289132421);
            boolean zO4 = interfaceC6988n2.O(interfaceC7000t0);
            p308oi.l<String, Unit> lVar3 = this.f50942d;
            boolean zO5 = zO4 | interfaceC6988n2.O(lVar3);
            Object objA4 = interfaceC6988n2.A();
            if (zO5 || objA4 == c0912a) {
                objA4 = new C3182q(lVar3, interfaceC7000t0, this.f50945g);
                interfaceC6988n2.t(objA4);
            }
            p308oi.l lVar4 = (p308oi.l) objA4;
            interfaceC6988n2.J();
            H0.h hVarC = H0.i.c(1630735656, true, new com.apple.android.music.browse.o(this.f50946h, 1, this.f50947j), interfaceC6988n2);
            interfaceC6988n2.P(-1289096747);
            p308oi.l<String, Unit> lVar5 = this.f50943e;
            boolean zO6 = interfaceC6988n2.O(lVar5);
            Object objA5 = interfaceC6988n2.A();
            if (zO6 || objA5 == c0912a) {
                objA5 = new Ba.X(lVar5, 7);
                interfaceC6988n2.t(objA5);
            }
            interfaceC6988n2.J();
            p378s7.m.a(iVarA, value2, lVar4, xD, hVarC, R.drawable.playlist_editing_music_sparkles, null, 0L, 8, (p308oi.l) objA5, interfaceC6988n2, 100884480, 192);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
