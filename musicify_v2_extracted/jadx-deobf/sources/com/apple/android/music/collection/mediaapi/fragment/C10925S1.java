package com.apple.android.music.collection.mediaapi.fragment;

import ai.C8535l;
import ai.C8543t;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.utils.C15564i;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p116F7.C1328k;
import p116F7.C1330m;
import p116F7.C1331n;
import p135G5.C1550f;
import p424U5.C6623G;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.S1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10925S1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PlaylistFragment f40172a;

    public C10925S1(PlaylistFragment playlistFragment) {
        this.f40172a = playlistFragment;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:59:0x0103  */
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
        boolean z10;
        int i10;
        Playlist playlist;
        boolean zMo31797C;
        Object obj;
        boolean z11 = false;
        int i11 = 3;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
            PlaylistFragment playlistFragment = this.f40172a;
            InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(playlistFragment.m15531B1().getObservablePlaylist(), interfaceC25604n2);
            interfaceC25604n2.mo31810P(1748485991);
            Playlist playlist2 = (Playlist) interfaceC25623t0M16722g.getValue();
            String id2 = playlist2 != null ? playlist2.getId() : null;
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (id2 == null || id2.length() == 0) {
                Playlist playlist3 = (Playlist) interfaceC25623t0M16722g.getValue();
                if ((playlist3 != null ? playlist3.getPersistentId() : null) == null) {
                    interfaceC21222a = null;
                } else {
                    interfaceC25604n2.mo31810P(1748491572);
                    zMo31797C = interfaceC25604n2.mo31797C(playlistFragment);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    obj = objMo31795A;
                    if (zMo31797C || objMo31795A == c26305a) {
                        C1550f c1550f = new C1550f(playlistFragment, 6);
                        interfaceC25604n2.mo31830t(c1550f);
                        obj = c1550f;
                    }
                    interfaceC21222a = (InterfaceC21222a) obj;
                    interfaceC25604n2.mo31804J();
                }
            } else {
                interfaceC25604n2.mo31810P(1748491572);
                zMo31797C = interfaceC25604n2.mo31797C(playlistFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                obj = objMo31795A2;
                if (zMo31797C) {
                    C1550f c1550f2 = new C1550f(playlistFragment, 6);
                    interfaceC25604n2.mo31830t(c1550f2);
                    obj = c1550f2;
                } else {
                    C1550f c1550f3 = new C1550f(playlistFragment, 6);
                    interfaceC25604n2.mo31830t(c1550f3);
                    obj = c1550f3;
                }
                interfaceC21222a = (InterfaceC21222a) obj;
                interfaceC25604n2.mo31804J();
            }
            interfaceC25604n2.mo31804J();
            C0280C c0280c = C0280C.f970a;
            interfaceC25604n2.mo31810P(-1246975622);
            InterfaceC25623t0 interfaceC25623t0M16722g2 = C13012j.m16722g(playlistFragment.m15531B1().getObservablePlaylist(), interfaceC25604n2);
            Playlist playlist4 = (Playlist) interfaceC25623t0M16722g2.getValue();
            LibraryAttributes libraryAttributes = playlist4 != null ? playlist4.getLibraryAttributes() : null;
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            Playlist playlist5 = (Playlist) interfaceC25623t0M16722g2.getValue();
            if (playlist5 != null) {
                playlist5.getTitle();
            }
            if (playlistLibraryAttributes != null) {
                playlistLibraryAttributes.getIsOwner();
            }
            Playlist playlist6 = (Playlist) interfaceC25623t0M16722g2.getValue();
            if (playlist6 != null) {
                playlist6.isCollaborated();
            }
            if (C15564i.m19437t()) {
                Context contextRequireContext = playlistFragment.requireContext();
                C19981l.m26524f(contextRequireContext, "requireContext(...)");
                if (C15564i.m19442y(contextRequireContext) || ((playlistLibraryAttributes == null || !playlistLibraryAttributes.getIsOwner() || playlistLibraryAttributes.getIsSmart() || playlistLibraryAttributes.getIsSmartGenius()) && ((playlist = (Playlist) interfaceC25623t0M16722g2.getValue()) == null || !playlist.hasValidCollaboration()))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            interfaceC25604n2.mo31810P(1408620353);
            if (z10) {
                Playlist playlist7 = (Playlist) interfaceC25623t0M16722g2.getValue();
                String id3 = playlist7 != null ? playlist7.getId() : null;
                interfaceC25604n2.mo31810P(1408622389);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(playlistFragment) | interfaceC25604n2.mo31809O(interfaceC25623t0M16722g2);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                Object obj2 = objMo31795A3;
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    C10828J1 c10828j1 = new C10828J1(playlistFragment, z11 ? 1 : 0, interfaceC25623t0M16722g2);
                    interfaceC25604n2.mo31830t(c10828j1);
                    obj2 = c10828j1;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31750c(id3, (InterfaceC21233l) obj2, interfaceC25604n2);
            }
            interfaceC25604n2.mo31804J();
            Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
            Playlist playlist8 = (Playlist) interfaceC25623t0M16722g2.getValue();
            String id4 = playlist8 != null ? playlist8.getId() : null;
            boolean z12 = id4 == null || id4.length() == 0;
            interfaceC25604n2.mo31810P(1408638796);
            boolean zMo31813c = interfaceC25604n2.mo31813c(z12) | interfaceC25604n2.mo31813c(z10) | interfaceC25604n2.mo31809O(resources);
            Object objMo31795A4 = interfaceC25604n2.mo31795A();
            if (zMo31813c || objMo31795A4 == c26305a) {
                C8543t c8543tM11031b = C8535l.m11031b(new C1328k(3));
                if (z10) {
                    List list = (List) c8543tM11031b.getValue();
                    String string = resources.getString(R.string.collab_menuitem);
                    C19981l.m26524f(string, "getString(...)");
                    PlaylistViewModel playlistViewModelM15531B1 = playlistFragment.m15531B1();
                    if (playlistViewModelM15531B1.getHasPendingInvitees()) {
                        i10 = R.drawable.collab_pending;
                    } else {
                        Playlist data = playlistViewModelM15531B1.getData();
                        i10 = (data == null || data.isCollaborated()) ? R.drawable.collab_manage : R.drawable.collab_start;
                    }
                    list.add(new C0280C.d(string, i10, null, playlistFragment.m15543O1() ? new C6623G(playlistFragment, 1) : null, new C1330m(playlistFragment, 5), 4));
                }
                Playlist playlist9 = (Playlist) interfaceC25623t0M16722g2.getValue();
                String id5 = playlist9 != null ? playlist9.getId() : null;
                if (id5 != null && id5.length() != 0) {
                    List list2 = (List) c8543tM11031b.getValue();
                    String string2 = resources.getString(R.string.share);
                    C19981l.m26524f(string2, "getString(...)");
                    list2.add(new C0280C.d(string2, R.drawable.ic_actionsheet_share, null, null, new C1331n(playlistFragment, i11), 12));
                }
                List list3 = c8543tM11031b.isInitialized() ? (List) c8543tM11031b.getValue() : null;
                interfaceC25604n2.mo31830t(list3);
                objMo31795A4 = list3;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31804J();
            c0280c.m527a((List) objMo31795A4, interfaceC21222a, null, null, interfaceC25604n2, 24576, 12);
        }
        return Unit.f64582a;
    }
}
