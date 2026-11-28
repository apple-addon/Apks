package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p032Ba.C0319i;
import p170I.C2162x0;
import p279N5.C3865U;
import p293O.C4198b0;
import p389Sb.C6086k5;
import p712ja.C19367B;
import p712ja.C19374E0;
import p712ja.C19422c;
import p730k7.C19687e;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11002m implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AlbumFragment f40397a;

    public C11002m(AlbumFragment albumFragment) {
        this.f40397a = albumFragment;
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
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC21222a<Unit> interfaceC21222a;
        Album album;
        String id2;
        List list;
        Attributes attributes;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            int i10 = AlbumFragment.f39787a0;
            AlbumFragment albumFragment = this.f40397a;
            InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(albumFragment.m15451w1().getObservableAlbum(), interfaceC25604n2);
            interfaceC25604n2.mo31810P(-1558028597);
            Album album2 = (Album) interfaceC25623t0M16722g.getValue();
            String id3 = album2 != null ? album2.getId() : null;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (id3 == null || id3.length() == 0) {
                interfaceC21222a = null;
            } else {
                interfaceC25604n2.mo31810P(-1558024686);
                boolean zMo31797C = interfaceC25604n2.mo31797C(albumFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C0319i(albumFragment, 2);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31804J();
            C0280C c0280c = C0280C.f970a;
            interfaceC25604n2.mo31810P(1409512834);
            InterfaceC25623t0 interfaceC25623t0M16722g2 = C13012j.m16722g(albumFragment.m15451w1().getObservableAlbum(), interfaceC25604n2);
            Context context = (Context) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            Album album3 = (Album) interfaceC25623t0M16722g2.getValue();
            String classicalUrl = (album3 == null || (attributes = album3.getAttributes()) == null) ? null : attributes.getClassicalUrl();
            C19687e c19687e = albumFragment.f39788H;
            if (c19687e == null) {
                C19981l.m26531m("classicalHelper");
                throw null;
            }
            boolean z10 = c19687e.mo26268a() && classicalUrl != null;
            C19367B c19367b = C19367B.f61946a;
            C19374E0 c19374e0M25674b = C19367B.m25674b();
            Boolean bool = Boolean.FALSE;
            C21844b.m28509b(c19374e0M25674b.m25678c(C19367B.f61969x, bool), bool, interfaceC25604n2, 48);
            C19422c.f62311a.getClass();
            InterfaceC25623t0 interfaceC25623t0M28509b = C21844b.m28509b(C19422c.m25780f().m25678c(C19422c.f62344z, bool), Boolean.valueOf(C19422c.m25777c()), interfaceC25604n2, 0);
            interfaceC25604n2.mo31810P(806369322);
            if (z10) {
                Album album4 = (Album) interfaceC25623t0M16722g2.getValue();
                String id4 = album4 != null ? album4.getId() : null;
                interfaceC25604n2.mo31810P(806372536);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0M28509b) | interfaceC25604n2.mo31797C(albumFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C4198b0(albumFragment, 3, interfaceC25623t0M28509b);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31750c(id4, (InterfaceC21233l) objMo31795A2, interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
            Album album5 = (Album) interfaceC25623t0M16722g2.getValue();
            String id5 = album5 != null ? album5.getId() : null;
            boolean z11 = id5 == null || id5.length() == 0;
            boolean zBooleanValue = ((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue();
            interfaceC25604n2.mo31810P(806399569);
            boolean zMo31813c = interfaceC25604n2.mo31813c(z11) | interfaceC25604n2.mo31813c(z10) | interfaceC25604n2.mo31809O(resources) | interfaceC25604n2.mo31813c(zBooleanValue) | interfaceC25604n2.mo31809O(classicalUrl);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31813c || objMo31795A3 == c26305a) {
                C8543t c8543tM11031b = C8535l.m11031b(new C3865U(2));
                if (!z10) {
                    album = (Album) interfaceC25623t0M16722g2.getValue();
                    if (album != null) {
                        id2 = album.getId();
                    } else {
                        id2 = null;
                    }
                    if (id2 != null && id2.length() != 0) {
                        List list2 = (List) c8543tM11031b.getValue();
                        String string = resources.getString(R.string.share);
                        C19981l.m26524f(string, "getString(...)");
                        list2.add(new C0280C.d(string, R.drawable.ic_actionsheet_share, null, null, new C2162x0(albumFragment, 4), 12));
                    }
                    if (c8543tM11031b.isInitialized()) {
                        list = (List) c8543tM11031b.getValue();
                    } else {
                        list = null;
                    }
                } else if (classicalUrl == null) {
                    list = null;
                } else {
                    List list3 = (List) c8543tM11031b.getValue();
                    String string2 = resources.getString(R.string.open_in_apple_classical);
                    C19981l.m26524f(string2, "getString(...)");
                    list3.add(new C0280C.d(string2, R.drawable.ic_navbar_classical, null, !((Boolean) interfaceC25623t0M28509b.getValue()).booleanValue() ? new C10979g(albumFragment, 0) : null, new C6086k5(albumFragment, context, classicalUrl, 1), 4));
                    album = (Album) interfaceC25623t0M16722g2.getValue();
                    if (album != null) {
                        id2 = album.getId();
                    } else {
                        id2 = null;
                    }
                    if (id2 != null) {
                        List list4 = (List) c8543tM11031b.getValue();
                        String string3 = resources.getString(R.string.share);
                        C19981l.m26524f(string3, "getString(...)");
                        list4.add(new C0280C.d(string3, R.drawable.ic_actionsheet_share, null, null, new C2162x0(albumFragment, 4), 12));
                    }
                    if (c8543tM11031b.isInitialized()) {
                        list = (List) c8543tM11031b.getValue();
                    } else {
                        list = null;
                    }
                }
                interfaceC25604n2.mo31830t(list);
                objMo31795A3 = list;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            c0280c.m527a((List) objMo31795A3, interfaceC21222a, null, null, interfaceC25604n2, 24576, 12);
        }
        return Unit.f64582a;
    }
}
