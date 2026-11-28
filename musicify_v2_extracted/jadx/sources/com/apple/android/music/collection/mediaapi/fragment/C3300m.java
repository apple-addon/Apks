package com.apple.android.music.collection.mediaapi.fragment;

import Ba.C0966i;
import I.C1273x0;
import O.C1740b0;
import Sb.C2228k5;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import java.util.List;
import kotlin.Unit;
import p202ja.C5107c;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3300m implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumFragment f39219a;

    public C3300m(AlbumFragment albumFragment) {
        this.f39219a = albumFragment;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0186  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:80:0x020e  */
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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        p308oi.a<Unit> aVar;
        Album album;
        String id2;
        List list;
        Attributes attributes;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = AlbumFragment.f38618a0;
            AlbumFragment albumFragment = this.f39219a;
            InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(albumFragment.w1().getObservableAlbum(), interfaceC6988n2);
            interfaceC6988n2.P(-1558028597);
            Album album2 = (Album) interfaceC7000t0G.getValue();
            String id3 = album2 != null ? album2.getId() : null;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (id3 == null || id3.length() == 0) {
                aVar = null;
            } else {
                interfaceC6988n2.P(-1558024686);
                boolean zC = interfaceC6988n2.C(albumFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == c0912a) {
                    objA = new C0966i(albumFragment, 2);
                    interfaceC6988n2.t(objA);
                }
                aVar = (p308oi.a) objA;
                interfaceC6988n2.J();
            }
            interfaceC6988n2.J();
            Ba.C c10 = Ba.C.f988a;
            interfaceC6988n2.P(1409512834);
            InterfaceC7000t0 interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(albumFragment.w1().getObservableAlbum(), interfaceC6988n2);
            Context context = (Context) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29972b);
            Album album3 = (Album) interfaceC7000t0G2.getValue();
            String classicalUrl = (album3 == null || (attributes = album3.getAttributes()) == null) ? null : attributes.getClassicalUrl();
            p220k7.e eVar = albumFragment.f38619H;
            if (eVar == null) {
                kotlin.jvm.internal.l.m("classicalHelper");
                throw null;
            }
            boolean z10 = eVar.a() && classicalUrl != null;
            p202ja.B b10 = p202ja.B.f60375a;
            p202ja.E0 e0B = p202ja.B.b();
            Boolean bool = Boolean.FALSE;
            p333q3.b.b(e0B.c(p202ja.B.f60396x, bool), bool, interfaceC6988n2, 48);
            C5107c.f60731a.getClass();
            InterfaceC7000t0 interfaceC7000t0B = p333q3.b.b(C5107c.f().c(C5107c.f60762z, bool), Boolean.valueOf(C5107c.c()), interfaceC6988n2, 0);
            interfaceC6988n2.P(806369322);
            if (z10) {
                Album album4 = (Album) interfaceC7000t0G2.getValue();
                String id4 = album4 != null ? album4.getId() : null;
                interfaceC6988n2.P(806372536);
                boolean zO = interfaceC6988n2.O(interfaceC7000t0B) | interfaceC6988n2.C(albumFragment);
                Object objA2 = interfaceC6988n2.A();
                if (zO || objA2 == c0912a) {
                    objA2 = new C1740b0(albumFragment, 3, interfaceC7000t0B);
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                p506z0.V.c(id4, (p308oi.l) objA2, interfaceC6988n2);
            }
            interfaceC6988n2.J();
            Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
            Album album5 = (Album) interfaceC7000t0G2.getValue();
            String id5 = album5 != null ? album5.getId() : null;
            boolean z11 = id5 == null || id5.length() == 0;
            boolean zBooleanValue = ((Boolean) interfaceC7000t0B.getValue()).booleanValue();
            interfaceC6988n2.P(806399569);
            boolean zC2 = interfaceC6988n2.c(z11) | interfaceC6988n2.c(z10) | interfaceC6988n2.O(resources) | interfaceC6988n2.c(zBooleanValue) | interfaceC6988n2.O(classicalUrl);
            Object objA3 = interfaceC6988n2.A();
            if (zC2 || objA3 == c0912a) {
                p020ai.t tVarB = p020ai.l.b(new N5.U(2));
                if (!z10) {
                    album = (Album) interfaceC7000t0G2.getValue();
                    if (album != null) {
                        id2 = album.getId();
                    } else {
                        id2 = null;
                    }
                    if (id2 != null && id2.length() != 0) {
                        List list2 = (List) tVarB.getValue();
                        String string = resources.getString(R.string.share);
                        kotlin.jvm.internal.l.f(string, "getString(...)");
                        list2.add(new Ba.C.d(string, R.drawable.ic_actionsheet_share, null, null, new C1273x0(albumFragment, 4), 12));
                    }
                    if (tVarB.isInitialized()) {
                        list = (List) tVarB.getValue();
                    } else {
                        list = null;
                    }
                } else if (classicalUrl == null) {
                    list = null;
                } else {
                    List list3 = (List) tVarB.getValue();
                    String string2 = resources.getString(R.string.open_in_apple_classical);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    list3.add(new Ba.C.d(string2, R.drawable.ic_navbar_classical, null, !((Boolean) interfaceC7000t0B.getValue()).booleanValue() ? new C3282g(albumFragment, 0) : null, new C2228k5(albumFragment, context, classicalUrl, 1), 4));
                    album = (Album) interfaceC7000t0G2.getValue();
                    if (album != null) {
                        id2 = album.getId();
                    } else {
                        id2 = null;
                    }
                    if (id2 != null) {
                        List list4 = (List) tVarB.getValue();
                        String string3 = resources.getString(R.string.share);
                        kotlin.jvm.internal.l.f(string3, "getString(...)");
                        list4.add(new Ba.C.d(string3, R.drawable.ic_actionsheet_share, null, null, new C1273x0(albumFragment, 4), 12));
                    }
                    if (tVarB.isInitialized()) {
                        list = (List) tVarB.getValue();
                    } else {
                        list = null;
                    }
                }
                interfaceC6988n2.t(list);
                objA3 = list;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            c10.a((List) objA3, aVar, null, null, interfaceC6988n2, 24576, 12);
        }
        return Unit.f62964a;
    }
}
