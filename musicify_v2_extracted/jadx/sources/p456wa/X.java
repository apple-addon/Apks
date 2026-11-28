package p456wa;

import Ba.C;
import Ba.j0;
import C4.f;
import F7.C1130i;
import F7.m;
import F7.n;
import F7.o;
import H0.h;
import K.P;
import N8.d;
import O0.i;
import O4.C1810u;
import S.T0;
import Sb.C2298v;
import U.C2403c;
import U.E;
import U.L;
import U.O;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.J1;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.playback.BR;
import com.apple.android.music.replayinapp.ReplayInAppViewModel;
import com.apple.android.music.replayinapp.a;
import com.apple.android.music.replayinapp.b;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import com.apple.android.music.replayinapp.j;
import com.apple.android.music.replayinapp.k;
import com.apple.android.music.replayinapp.r;
import com.apple.android.music.replayinapp.s;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import p020ai.t;
import p268mh.C5525w;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.A0;
import p506z0.C7012z0;
import p506z0.D1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6995q0;
import p506z0.InterfaceC6996r0;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class X implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ p<a, Bundle, Unit> f82013H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final /* synthetic */ l<Integer, Unit> f82014L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f82015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f82016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f82017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C5525w f82018d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f82019e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f82020f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ B0 f82021g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ E0 f82022h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ l<B0, Unit> f82023j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l<ReplayRoomData, Unit> f82024k;
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ q<Integer, List<? extends MediaEntity>, Bundle, Unit> f82025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ p<String, String, Unit> f82026y;

    /* JADX WARN: Multi-variable type inference failed */
    public X(MediaEntity mediaEntity, r rVar, b bVar, C5525w c5525w, s sVar, l<? super MediaEntity, Unit> lVar, B0 b10, E0 e10, l<? super B0, Unit> lVar2, l<? super ReplayRoomData, Unit> lVar3, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar, q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> qVar2, p<? super String, ? super String, Unit> pVar, p<? super a, ? super Bundle, Unit> pVar2, l<? super Integer, Unit> lVar4) {
        this.f82015a = mediaEntity;
        this.f82016b = rVar;
        this.f82017c = bVar;
        this.f82018d = c5525w;
        this.f82019e = sVar;
        this.f82020f = lVar;
        this.f82021g = b10;
        this.f82022h = e10;
        this.f82023j = lVar2;
        this.f82024k = lVar3;
        this.l = qVar;
        this.f82025x = qVar2;
        this.f82026y = pVar;
        this.f82013H = pVar2;
        this.f82014L = lVar4;
    }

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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        Integer year;
        Attributes attributes;
        Attributes attributes2;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            L lA = O.a(0, interfaceC6988n2, 3);
            j0 j0Var = j0.f1143a;
            j0Var.g(lA, interfaceC6988n2, BR.textColorOverride);
            interfaceC6988n2.P(-1738285965);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = f.f(new C1810u(lA, 12));
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            j0Var.f(((Number) ((D1) objA).getValue()).intValue() - 1, BR.showDescription, lA, interfaceC6988n2);
            interfaceC6988n2.P(-1738272019);
            Object objA2 = interfaceC6988n2.A();
            if (objA2 == c0912a) {
                objA2 = new C7012z0(1.0f);
                interfaceC6988n2.t(objA2);
            }
            InterfaceC6995q0 alphaState = (InterfaceC6995q0) objA2;
            Object objC = A.b.c(interfaceC6988n2, -1738267603);
            if (objC == c0912a) {
                objC = new C7012z0(0.0f);
                interfaceC6988n2.t(objC);
            }
            InterfaceC6995q0 translateYState = (InterfaceC6995q0) objC;
            interfaceC6988n2.J();
            kotlin.jvm.internal.l.g(alphaState, "alphaState");
            kotlin.jvm.internal.l.g(translateYState, "translateYState");
            interfaceC6988n2.P(734103964);
            interfaceC6988n2.P(-540222230);
            Object objA3 = interfaceC6988n2.A();
            if (objA3 == c0912a) {
                objA3 = new A0(0);
                interfaceC6988n2.t(objA3);
            }
            InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) objA3;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-540208488);
            boolean zO = interfaceC6988n2.O(lA);
            Object objA4 = interfaceC6988n2.A();
            if (zO || objA4 == c0912a) {
                objA4 = new C0(lA, interfaceC6996r0, alphaState, translateYState, null);
                interfaceC6988n2.t(objA4);
            }
            interfaceC6988n2.J();
            V.g(lA, (p) objA4, interfaceC6988n2);
            interfaceC6988n2.P(-540171717);
            Object objA5 = interfaceC6988n2.A();
            if (objA5 == c0912a) {
                objA5 = new P(interfaceC6996r0, 10);
                interfaceC6988n2.t(objA5);
            }
            final l lVar = (l) objA5;
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            MediaEntity mediaEntity = this.f82015a;
            String period = (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) ? null : attributes2.getPeriod();
            if (kotlin.jvm.internal.l.c(period, "all-time")) {
                year = -1;
            } else {
                year = (!kotlin.jvm.internal.l.c(period, "year") || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getYear();
            }
            interfaceC6988n2.P(-1738239203);
            b bVar = this.f82017c;
            r rVar = this.f82016b;
            if (year != null) {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 31) {
                    interfaceC6988n2.P(1949218147);
                    int iIntValue = year.intValue();
                    interfaceC6988n2.P(-1738233244);
                    Object objA6 = interfaceC6988n2.A();
                    if (objA6 == c0912a) {
                        objA6 = new F7.l(alphaState, 15);
                        interfaceC6988n2.t(objA6);
                    }
                    p308oi.a aVar = (p308oi.a) objA6;
                    Object objC2 = A.b.c(interfaceC6988n2, -1738230487);
                    if (objC2 == c0912a) {
                        objC2 = new m(translateYState, 16);
                        interfaceC6988n2.t(objC2);
                    }
                    interfaceC6988n2.J();
                    J.c(iIntValue, aVar, (p308oi.a) objC2, interfaceC6988n2, BR.textColorOverride);
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(1949543709);
                    int iIntValue2 = year.intValue();
                    interfaceC6988n2.P(-1738222556);
                    Object objA7 = interfaceC6988n2.A();
                    if (objA7 == c0912a) {
                        objA7 = new n(alphaState, 11);
                        interfaceC6988n2.t(objA7);
                    }
                    p308oi.a aVar2 = (p308oi.a) objA7;
                    Object objC3 = A.b.c(interfaceC6988n2, -1738219799);
                    if (objC3 == c0912a) {
                        objC3 = new o(translateYState, 8);
                        interfaceC6988n2.t(objC3);
                    }
                    interfaceC6988n2.J();
                    C6693n0.b(iIntValue2, aVar2, (p308oi.a) objC3, interfaceC6988n2, BR.textColorOverride);
                    interfaceC6988n2.J();
                }
                if ((rVar instanceof r.c) && (bVar instanceof b.d)) {
                    if (i10 >= 31) {
                        interfaceC6988n2.P(1950068849);
                        J.a(year.intValue(), 0, lA, interfaceC6988n2);
                        interfaceC6988n2.J();
                    } else {
                        interfaceC6988n2.P(1950317035);
                        C6693n0.a(year.intValue(), 0, lA, interfaceC6988n2);
                        interfaceC6988n2.J();
                    }
                }
            }
            interfaceC6988n2.J();
            final d f26924a = ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a();
            i iVarK = Gj.f.k(i.a.f14365a, this.f82018d, 0.0f, 6);
            C2298v.f20504a.getClass();
            T0 t0E = C2298v.e(false, 0.0f, interfaceC6988n2, BR.showDescription, 3);
            interfaceC6988n2.P(-1738180114);
            boolean zC = interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.C(this.f82019e) | interfaceC6988n2.O(this.f82020f) | interfaceC6988n2.O(lVar) | interfaceC6988n2.C(this.f82021g) | interfaceC6988n2.C(rVar) | interfaceC6988n2.C(bVar) | interfaceC6988n2.C(f26924a) | interfaceC6988n2.C(this.f82022h) | interfaceC6988n2.O(this.f82023j) | interfaceC6988n2.O(this.f82024k) | interfaceC6988n2.O(this.l) | interfaceC6988n2.O(this.f82025x) | interfaceC6988n2.O(this.f82026y) | interfaceC6988n2.O(this.f82013H);
            Object objA8 = interfaceC6988n2.A();
            if (zC || objA8 == c0912a) {
                final p<String, String, Unit> pVar = this.f82026y;
                final p<a, Bundle, Unit> pVar2 = this.f82013H;
                final MediaEntity mediaEntity2 = this.f82015a;
                final B0 b10 = this.f82021g;
                final r rVar2 = this.f82016b;
                final b bVar2 = this.f82017c;
                final E0 e10 = this.f82022h;
                final l<B0, Unit> lVar2 = this.f82023j;
                final l<ReplayRoomData, Unit> lVar3 = this.f82024k;
                final q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar = this.l;
                final q<Integer, List<? extends MediaEntity>, Bundle, Unit> qVar2 = this.f82025x;
                final s sVar = this.f82019e;
                final l<MediaEntity, Unit> lVar4 = this.f82020f;
                l lVar5 = new l() { // from class: wa.W
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        Attributes attributes3;
                        Map<String, Relationship> relationships;
                        Relationship relationship;
                        Meta meta;
                        Views views;
                        Meta meta2;
                        E LazyColumn = (E) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        MediaEntity[] entities = null;
                        MediaEntity mediaEntity3 = mediaEntity2;
                        if (mediaEntity3 != null) {
                            E.f(LazyColumn, null, new h(-1110683537, new com.apple.android.music.replayinapp.i(sVar, mediaEntity3, lVar4, lVar), true), 3);
                        }
                        B0 b11 = b10;
                        if (b11 != null) {
                            r rVar3 = rVar2;
                            if (rVar3 instanceof r.b) {
                                E.f(LazyColumn, null, C6670c.f82046a, 3);
                            } else if (rVar3 instanceof r.a) {
                                E.f(LazyColumn, null, new h(-984423001, new com.apple.android.music.replayinapp.m(rVar3), true), 3);
                            } else {
                                if (!(rVar3 instanceof r.c)) {
                                    throw new p020ai.n();
                                }
                                boolean z10 = b11 instanceof C6666a;
                                if (!z10) {
                                    E.f(LazyColumn, null, new h(1591853101, new com.apple.android.music.replayinapp.n(rVar3, b11, lVar2), true), 3);
                                }
                                b bVar3 = bVar2;
                                boolean z11 = bVar3 instanceof b.d;
                                d dVar = f26924a;
                                if (z11 && ((b11 instanceof C6690m) || z10)) {
                                    Attributes attributes4 = ((b.d) bVar3).f48502b.getAttributes();
                                    Integer listenTimeInMinutes = attributes4 != null ? attributes4.getListenTimeInMinutes() : null;
                                    if (listenTimeInMinutes != null) {
                                        E.f(LazyColumn, null, new h(-729908581, new C6683i0(b11, listenTimeInMinutes, dVar), true), 3);
                                    }
                                }
                                if (bVar3 instanceof b.c) {
                                    E.f(LazyColumn, null, C6670c.f82047b, 3);
                                } else if (bVar3 instanceof b.C0565b) {
                                    E.f(LazyColumn, null, new h(977742262, new j(bVar3), true), 3);
                                } else if (bVar3 instanceof b.a) {
                                    E.f(LazyColumn, null, new h(843159573, new k(bVar3), true), 3);
                                } else {
                                    if (!z11) {
                                        throw new p020ai.n();
                                    }
                                    b.d dVar2 = (b.d) bVar3;
                                    B0 b12 = dVar2.f48501a;
                                    ArrayList arrayList = new ArrayList();
                                    boolean z12 = b12 instanceof Q0;
                                    MediaEntity mediaEntity4 = dVar2.f48502b;
                                    if (z12) {
                                        if (((mediaEntity4 == null || (meta2 = mediaEntity4.getMeta()) == null) ? null : meta2.getHighlightReel()) != null && ((Q0) b12).f81976b >= 2022) {
                                            arrayList.add("highlight_reel");
                                        }
                                    } else {
                                        if (!(b12 instanceof C6690m) && !(b12 instanceof C6666a)) {
                                            throw new p020ai.n();
                                        }
                                        if (((mediaEntity4 == null || (attributes3 = mediaEntity4.getAttributes()) == null) ? null : attributes3.getListenTimeInMinutes()) != null) {
                                            arrayList.add("minutes_listened");
                                        }
                                    }
                                    String[] order = (mediaEntity4 == null || (meta = mediaEntity4.getMeta()) == null || (views = meta.getViews()) == null) ? null : views.getOrder();
                                    if (order != null) {
                                        p042bi.s.E(arrayList, order);
                                    }
                                    if (mediaEntity4 != null && (relationships = mediaEntity4.getRelationships()) != null && (relationship = relationships.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) != null) {
                                        entities = relationship.getEntities();
                                    }
                                    if (entities != null && entities.length != 0) {
                                        arrayList.add("playlists");
                                    }
                                    E.d(LazyColumn, arrayList.size(), new J1(bVar3, 4, arrayList), new h(2133695293, new com.apple.android.music.replayinapp.l(arrayList, bVar3, pVar, dVar, qVar, qVar2, b12, e10, pVar2, lVar3), true), 4);
                                }
                            }
                        }
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(lVar5);
                objA8 = lVar5;
            }
            interfaceC6988n2.J();
            C2403c.a(iVarK, lA, t0E, null, null, null, false, null, (l) objA8, interfaceC6988n2, 0, 504);
            C c10 = C.f988a;
            interfaceC6988n2.P(-880383717);
            InterfaceC7000t0 interfaceC7000t0J = f.j(this.f82014L, interfaceC6988n2);
            g0 g0VarA = p393t3.a.a(interfaceC6988n2);
            if (g0VarA == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            ReplayInAppViewModel replayInAppViewModel = (ReplayInAppViewModel) p393t3.b.a(G.f62970a.b(ReplayInAppViewModel.class), g0VarA, g0VarA instanceof InterfaceC2919q ? ((InterfaceC2919q) g0VarA).getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b, interfaceC6988n2);
            InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(replayInAppViewModel.getTabBarUiStateFlow(), interfaceC6988n2);
            InterfaceC7000t0 interfaceC7000t0C2 = p333q3.b.c(replayInAppViewModel.getMainContentUiState(), interfaceC6988n2);
            Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
            boolean z10 = ((r) interfaceC7000t0C.getValue()) instanceof r.c;
            boolean z11 = !(((b) interfaceC7000t0C2.getValue()) instanceof b.a);
            interfaceC6988n2.P(783216252);
            boolean zC2 = interfaceC6988n2.c(z10) | interfaceC6988n2.c(z11) | interfaceC6988n2.O(resources);
            Object objA9 = interfaceC6988n2.A();
            if (zC2 || objA9 == c0912a) {
                t tVarB = p020ai.l.b(new C1130i(7));
                if ((((r) interfaceC7000t0C.getValue()) instanceof r.c) && !(((b) interfaceC7000t0C2.getValue()) instanceof b.a)) {
                    List list = (List) tVarB.getValue();
                    String string = resources.getString(R.string.share);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    list.add(new C.d(string, R.drawable.ic_actionsheet_share, null, null, new p132g0.s(interfaceC7000t0J, 2), 12));
                }
                List list2 = tVarB.isInitialized() ? (List) tVarB.getValue() : null;
                interfaceC6988n2.t(list2);
                objA9 = list2;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            c10.a((List) objA9, null, null, null, interfaceC6988n2, 24576, 14);
        }
        return Unit.f62964a;
    }
}
