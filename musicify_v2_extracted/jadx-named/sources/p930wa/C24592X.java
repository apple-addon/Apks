package p930wa;

import ai.C8535l;
import ai.C8537n;
import ai.C8543t;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10080s;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10828J1;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.Views;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.replayinapp.C14516i;
import com.apple.android.music.replayinapp.C14517j;
import com.apple.android.music.replayinapp.C14518k;
import com.apple.android.music.replayinapp.C14519l;
import com.apple.android.music.replayinapp.C14520m;
import com.apple.android.music.replayinapp.C14521n;
import com.apple.android.music.replayinapp.EnumC14507a;
import com.apple.android.music.replayinapp.InterfaceC14508b;
import com.apple.android.music.replayinapp.InterfaceC14525r;
import com.apple.android.music.replayinapp.InterfaceC14526s;
import com.apple.android.music.replayinapp.ReplayInAppViewModel;
import com.apple.android.music.replayinapp.data.ReplayRoomData;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p000A.C0001b;
import p032Ba.C0280C;
import p032Ba.C0322j0;
import p048C4.C0558f;
import p116F7.C1326i;
import p116F7.C1329l;
import p116F7.C1330m;
import p116F7.C1331n;
import p116F7.C1332o;
import p149Gj.C1715f;
import p151H0.C1852h;
import p212K.C2971P;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p298O4.C4388u;
import p368Rb.C5068n;
import p377S.C5559T0;
import p389Sb.C6157v;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p648g0.C18613s;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p984z0.C25506A0;
import p984z0.C25555V;
import p984z0.C25641z0;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25614q0;
import p984z0.InterfaceC25617r0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: wa.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24592X implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: H */
    public final /* synthetic */ InterfaceC21237p<EnumC14507a, Bundle, Unit> f83856H;

    /* JADX INFO: renamed from: L */
    public final /* synthetic */ InterfaceC21233l<Integer, Unit> f83857L;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f83858a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC14525r f83859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC14508b f83860c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C20704w f83861d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ InterfaceC14526s f83862e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f83863f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ InterfaceC24556B0 f83864g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24562E0 f83865h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ InterfaceC21233l<InterfaceC24556B0, Unit> f83866j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ InterfaceC21233l<ReplayRoomData, Unit> f83867k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f83868l;

    /* JADX INFO: renamed from: x */
    public final /* synthetic */ InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> f83869x;

    /* JADX INFO: renamed from: y */
    public final /* synthetic */ InterfaceC21237p<String, String, Unit> f83870y;

    /* JADX WARN: Multi-variable type inference failed */
    public C24592X(MediaEntity mediaEntity, InterfaceC14525r interfaceC14525r, InterfaceC14508b interfaceC14508b, C20704w c20704w, InterfaceC14526s interfaceC14526s, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, InterfaceC24556B0 interfaceC24556B0, C24562E0 c24562e0, InterfaceC21233l<? super InterfaceC24556B0, Unit> interfaceC21233l2, InterfaceC21233l<? super ReplayRoomData, Unit> interfaceC21233l3, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q, InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super Bundle, Unit> interfaceC21238q2, InterfaceC21237p<? super String, ? super String, Unit> interfaceC21237p, InterfaceC21237p<? super EnumC14507a, ? super Bundle, Unit> interfaceC21237p2, InterfaceC21233l<? super Integer, Unit> interfaceC21233l4) {
        this.f83858a = mediaEntity;
        this.f83859b = interfaceC14525r;
        this.f83860c = interfaceC14508b;
        this.f83861d = c20704w;
        this.f83862e = interfaceC14526s;
        this.f83863f = interfaceC21233l;
        this.f83864g = interfaceC24556B0;
        this.f83865h = c24562e0;
        this.f83866j = interfaceC21233l2;
        this.f83867k = interfaceC21233l3;
        this.f83868l = interfaceC21238q;
        this.f83869x = interfaceC21238q2;
        this.f83870y = interfaceC21237p;
        this.f83856H = interfaceC21237p2;
        this.f83857L = interfaceC21233l4;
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
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        Integer year;
        Attributes attributes;
        Attributes attributes2;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C6509L c6509lM8762a = C6512O.m8762a(0, interfaceC25604n2, 3);
            C0322j0 c0322j0 = C0322j0.f1125a;
            c0322j0.m550g(c6509lM8762a, interfaceC25604n2, C13449BR.textColorOverride);
            interfaceC25604n2.mo31810P(-1738285965);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = C0558f.m1091f(new C4388u(c6509lM8762a, 12));
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            c0322j0.m549f(((Number) ((InterfaceC25516D1) objMo31795A).getValue()).intValue() - 1, C13449BR.showDescription, c6509lM8762a, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1738272019);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (objMo31795A2 == c26305a) {
                objMo31795A2 = new C25641z0(1.0f);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC25614q0 alphaState = (InterfaceC25614q0) objMo31795A2;
            Object objM3c = C0001b.m3c(interfaceC25604n2, -1738267603);
            if (objM3c == c26305a) {
                objM3c = new C25641z0(0.0f);
                interfaceC25604n2.mo31830t(objM3c);
            }
            InterfaceC25614q0 translateYState = (InterfaceC25614q0) objM3c;
            interfaceC25604n2.mo31804J();
            C19981l.m26525g(alphaState, "alphaState");
            C19981l.m26525g(translateYState, "translateYState");
            interfaceC25604n2.mo31810P(734103964);
            interfaceC25604n2.mo31810P(-540222230);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (objMo31795A3 == c26305a) {
                objMo31795A3 = new C25506A0(0);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) objMo31795A3;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-540208488);
            boolean zMo31809O = interfaceC25604n2.mo31809O(c6509lM8762a);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (zMo31809O || objMo31795A4 == c26305a) {
                objMo31795A4 = new C24558C0(c6509lM8762a, interfaceC25617r0, alphaState, translateYState, null);
                interfaceC25604n2.mo31830t(objMo31795A4);
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31754g(c6509lM8762a, (InterfaceC21237p) objMo31795A4, interfaceC25604n2);
            interfaceC25604n2.mo31810P(-540171717);
            Object objMo31795A5 = interfaceC25604n2.mo31795A();
            if (objMo31795A5 == c26305a) {
                objMo31795A5 = new C2971P(interfaceC25617r0, 10);
                interfaceC25604n2.mo31830t(objMo31795A5);
            }
            final InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A5;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            MediaEntity mediaEntity = this.f83858a;
            String period = (mediaEntity == null || (attributes2 = mediaEntity.getAttributes()) == null) ? null : attributes2.getPeriod();
            if (C19981l.m26521c(period, "all-time")) {
                year = -1;
            } else {
                year = (!C19981l.m26521c(period, "year") || (attributes = mediaEntity.getAttributes()) == null) ? null : attributes.getYear();
            }
            interfaceC25604n2.mo31810P(-1738239203);
            InterfaceC14508b interfaceC14508b = this.f83860c;
            InterfaceC14525r interfaceC14525r = this.f83859b;
            if (year != null) {
                int i10 = Build.VERSION.SDK_INT;
                if (i10 >= 31) {
                    interfaceC25604n2.mo31810P(1949218147);
                    int iIntValue = year.intValue();
                    interfaceC25604n2.mo31810P(-1738233244);
                    Object objMo31795A6 = interfaceC25604n2.mo31795A();
                    if (objMo31795A6 == c26305a) {
                        objMo31795A6 = new C1329l(alphaState, 15);
                        interfaceC25604n2.mo31830t(objMo31795A6);
                    }
                    InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A6;
                    Object objM3c2 = C0001b.m3c(interfaceC25604n2, -1738230487);
                    if (objM3c2 == c26305a) {
                        objM3c2 = new C1330m(translateYState, 16);
                        interfaceC25604n2.mo31830t(objM3c2);
                    }
                    interfaceC25604n2.mo31804J();
                    C24571J.m30655c(iIntValue, interfaceC21222a, (InterfaceC21222a) objM3c2, interfaceC25604n2, C13449BR.textColorOverride);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(1949543709);
                    int iIntValue2 = year.intValue();
                    interfaceC25604n2.mo31810P(-1738222556);
                    Object objMo31795A7 = interfaceC25604n2.mo31795A();
                    if (objMo31795A7 == c26305a) {
                        objMo31795A7 = new C1331n(alphaState, 11);
                        interfaceC25604n2.mo31830t(objMo31795A7);
                    }
                    InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A7;
                    Object objM3c3 = C0001b.m3c(interfaceC25604n2, -1738219799);
                    if (objM3c3 == c26305a) {
                        objM3c3 = new C1332o(translateYState, 8);
                        interfaceC25604n2.mo31830t(objM3c3);
                    }
                    interfaceC25604n2.mo31804J();
                    C24622n0.m30667b(iIntValue2, interfaceC21222a2, (InterfaceC21222a) objM3c3, interfaceC25604n2, C13449BR.textColorOverride);
                    interfaceC25604n2.mo31804J();
                }
                if ((interfaceC14525r instanceof InterfaceC14525r.c) && (interfaceC14508b instanceof InterfaceC14508b.d)) {
                    if (i10 >= 31) {
                        interfaceC25604n2.mo31810P(1950068849);
                        C24571J.m30653a(year.intValue(), 0, c6509lM8762a, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    } else {
                        interfaceC25604n2.mo31810P(1950317035);
                        C24622n0.m30666a(year.intValue(), 0, c6509lM8762a, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    }
                }
            }
            interfaceC25604n2.mo31804J();
            final C3932d f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
            InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(InterfaceC4280i.a.f14547a, this.f83861d, 0.0f, 6);
            C6157v.f20766a.getClass();
            C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, interfaceC25604n2, C13449BR.showDescription, 3);
            interfaceC25604n2.mo31810P(-1738180114);
            boolean zMo31797C = interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31797C(this.f83862e) | interfaceC25604n2.mo31809O(this.f83863f) | interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(this.f83864g) | interfaceC25604n2.mo31797C(interfaceC14525r) | interfaceC25604n2.mo31797C(interfaceC14508b) | interfaceC25604n2.mo31797C(f27290a) | interfaceC25604n2.mo31797C(this.f83865h) | interfaceC25604n2.mo31809O(this.f83866j) | interfaceC25604n2.mo31809O(this.f83867k) | interfaceC25604n2.mo31809O(this.f83868l) | interfaceC25604n2.mo31809O(this.f83869x) | interfaceC25604n2.mo31809O(this.f83870y) | interfaceC25604n2.mo31809O(this.f83856H);
            Object objMo31795A8 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A8 == c26305a) {
                final InterfaceC21237p<String, String, Unit> interfaceC21237p = this.f83870y;
                final InterfaceC21237p<EnumC14507a, Bundle, Unit> interfaceC21237p2 = this.f83856H;
                final MediaEntity mediaEntity2 = this.f83858a;
                final InterfaceC24556B0 interfaceC24556B0 = this.f83864g;
                final InterfaceC14525r interfaceC14525r2 = this.f83859b;
                final InterfaceC14508b interfaceC14508b2 = this.f83860c;
                final C24562E0 c24562e0 = this.f83865h;
                final InterfaceC21233l<InterfaceC24556B0, Unit> interfaceC21233l2 = this.f83866j;
                final InterfaceC21233l<ReplayRoomData, Unit> interfaceC21233l3 = this.f83867k;
                final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q = this.f83868l;
                final InterfaceC21238q<Integer, List<? extends MediaEntity>, Bundle, Unit> interfaceC21238q2 = this.f83869x;
                final InterfaceC14526s interfaceC14526s = this.f83862e;
                final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l4 = this.f83863f;
                InterfaceC21233l interfaceC21233l5 = new InterfaceC21233l() { // from class: wa.W
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        Attributes attributes3;
                        Map<String, Relationship> relationships;
                        Relationship relationship;
                        Meta meta;
                        Views views;
                        Meta meta2;
                        InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                        C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                        MediaEntity[] entities = null;
                        MediaEntity mediaEntity3 = mediaEntity2;
                        if (mediaEntity3 != null) {
                            InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-1110683537, new C14516i(interfaceC14526s, mediaEntity3, interfaceC21233l4, interfaceC21233l), true), 3);
                        }
                        InterfaceC24556B0 interfaceC24556B1 = interfaceC24556B0;
                        if (interfaceC24556B1 != null) {
                            InterfaceC14525r interfaceC14525r3 = interfaceC14525r2;
                            if (interfaceC14525r3 instanceof InterfaceC14525r.b) {
                                InterfaceC6502E.m8744f(LazyColumn, null, C24599c.f83890a, 3);
                            } else if (interfaceC14525r3 instanceof InterfaceC14525r.a) {
                                InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-984423001, new C14520m(interfaceC14525r3), true), 3);
                            } else {
                                if (!(interfaceC14525r3 instanceof InterfaceC14525r.c)) {
                                    throw new C8537n();
                                }
                                boolean z10 = interfaceC24556B1 instanceof C24595a;
                                if (!z10) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1591853101, new C14521n(interfaceC14525r3, interfaceC24556B1, interfaceC21233l2), true), 3);
                                }
                                InterfaceC14508b interfaceC14508b3 = interfaceC14508b2;
                                boolean z11 = interfaceC14508b3 instanceof InterfaceC14508b.d;
                                C3932d c3932d = f27290a;
                                if (z11 && ((interfaceC24556B1 instanceof C24619m) || z10)) {
                                    Attributes attributes4 = ((InterfaceC14508b.d) interfaceC14508b3).f49860b.getAttributes();
                                    Integer listenTimeInMinutes = attributes4 != null ? attributes4.getListenTimeInMinutes() : null;
                                    if (listenTimeInMinutes != null) {
                                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-729908581, new C24612i0(interfaceC24556B1, listenTimeInMinutes, c3932d), true), 3);
                                    }
                                }
                                if (interfaceC14508b3 instanceof InterfaceC14508b.c) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, C24599c.f83891b, 3);
                                } else if (interfaceC14508b3 instanceof InterfaceC14508b.b) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(977742262, new C14517j(interfaceC14508b3), true), 3);
                                } else if (interfaceC14508b3 instanceof InterfaceC14508b.a) {
                                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(843159573, new C14518k(interfaceC14508b3), true), 3);
                                } else {
                                    if (!z11) {
                                        throw new C8537n();
                                    }
                                    InterfaceC14508b.d dVar = (InterfaceC14508b.d) interfaceC14508b3;
                                    InterfaceC24556B0 interfaceC24556B2 = dVar.f49859a;
                                    ArrayList arrayList = new ArrayList();
                                    boolean z12 = interfaceC24556B2 instanceof C24586Q0;
                                    MediaEntity mediaEntity4 = dVar.f49860b;
                                    if (z12) {
                                        if (((mediaEntity4 == null || (meta2 = mediaEntity4.getMeta()) == null) ? null : meta2.getHighlightReel()) != null && ((C24586Q0) interfaceC24556B2).f83817b >= 2022) {
                                            arrayList.add("highlight_reel");
                                        }
                                    } else {
                                        if (!(interfaceC24556B2 instanceof C24619m) && !(interfaceC24556B2 instanceof C24595a)) {
                                            throw new C8537n();
                                        }
                                        if (((mediaEntity4 == null || (attributes3 = mediaEntity4.getAttributes()) == null) ? null : attributes3.getListenTimeInMinutes()) != null) {
                                            arrayList.add("minutes_listened");
                                        }
                                    }
                                    String[] order = (mediaEntity4 == null || (meta = mediaEntity4.getMeta()) == null || (views = meta.getViews()) == null) ? null : views.getOrder();
                                    if (order != null) {
                                        C10080s.m14401E(arrayList, order);
                                    }
                                    if (mediaEntity4 != null && (relationships = mediaEntity4.getRelationships()) != null && (relationship = relationships.get(Relationship.PLAYLIST_RELATIONSHIP_KEY)) != null) {
                                        entities = relationship.getEntities();
                                    }
                                    if (entities != null && entities.length != 0) {
                                        arrayList.add("playlists");
                                    }
                                    InterfaceC6502E.m8743d(LazyColumn, arrayList.size(), new C10828J1(interfaceC14508b3, 4, arrayList), new C1852h(2133695293, new C14519l(arrayList, interfaceC14508b3, interfaceC21237p, c3932d, interfaceC21238q, interfaceC21238q2, interfaceC24556B2, c24562e0, interfaceC21237p2, interfaceC21233l3), true), 4);
                                }
                            }
                        }
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(interfaceC21233l5);
                objMo31795A8 = interfaceC21233l5;
            }
            interfaceC25604n2.mo31804J();
            C6517c.m8768a(interfaceC4280iM2925k, c6509lM8762a, c5559t0M8445e, null, null, null, false, null, (InterfaceC21233l) objMo31795A8, interfaceC25604n2, 0, 504);
            C0280C c0280c = C0280C.f970a;
            interfaceC25604n2.mo31810P(-880383717);
            InterfaceC25623t0 interfaceC25623t0M1095j = C0558f.m1095j(this.f83857L, interfaceC25604n2);
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(interfaceC25604n2);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            ReplayInAppViewModel replayInAppViewModel = (ReplayInAppViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(ReplayInAppViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, interfaceC25604n2);
            InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(replayInAppViewModel.getTabBarUiStateFlow(), interfaceC25604n2);
            InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(replayInAppViewModel.getMainContentUiState(), interfaceC25604n2);
            Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
            boolean z10 = ((InterfaceC14525r) interfaceC25623t0M28510c.getValue()) instanceof InterfaceC14525r.c;
            boolean z11 = !(((InterfaceC14508b) interfaceC25623t0M28510c2.getValue()) instanceof InterfaceC14508b.a);
            interfaceC25604n2.mo31810P(783216252);
            boolean zMo31813c = interfaceC25604n2.mo31813c(z10) | interfaceC25604n2.mo31813c(z11) | interfaceC25604n2.mo31809O(resources);
            Object objMo31795A9 = interfaceC25604n2.mo31795A();
            if (zMo31813c || objMo31795A9 == c26305a) {
                C8543t c8543tM11031b = C8535l.m11031b(new C1326i(7));
                if ((((InterfaceC14525r) interfaceC25623t0M28510c.getValue()) instanceof InterfaceC14525r.c) && !(((InterfaceC14508b) interfaceC25623t0M28510c2.getValue()) instanceof InterfaceC14508b.a)) {
                    List list = (List) c8543tM11031b.getValue();
                    String string = resources.getString(R.string.share);
                    C19981l.m26524f(string, "getString(...)");
                    list.add(new C0280C.d(string, R.drawable.ic_actionsheet_share, null, null, new C18613s(interfaceC25623t0M1095j, 2), 12));
                }
                List list2 = c8543tM11031b.isInitialized() ? (List) c8543tM11031b.getValue() : null;
                interfaceC25604n2.mo31830t(list2);
                objMo31795A9 = list2;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            c0280c.m527a((List) objMo31795A9, null, null, null, interfaceC25604n2, 24576, 14);
        }
        return Unit.f64582a;
    }
}
