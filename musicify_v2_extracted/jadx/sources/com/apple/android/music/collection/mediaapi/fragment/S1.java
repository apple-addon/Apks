package com.apple.android.music.collection.mediaapi.fragment;

import F7.C1132k;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistViewModel;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.utils.C4153i;
import java.util.List;
import kotlin.Unit;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S1 implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PlaylistFragment f38997a;

    public S1(PlaylistFragment playlistFragment) {
        this.f38997a = playlistFragment;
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
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        p308oi.a<Unit> aVar;
        boolean z10;
        int i10;
        Playlist playlist;
        boolean zC;
        Object obj;
        boolean z11 = false;
        int i11 = 3;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            PlaylistFragment.a aVar2 = PlaylistFragment.f38916g0;
            PlaylistFragment playlistFragment = this.f38997a;
            InterfaceC7000t0 interfaceC7000t0G = com.apple.android.music.library3.librarypin.j.g(playlistFragment.B1().getObservablePlaylist(), interfaceC6988n2);
            interfaceC6988n2.P(1748485991);
            Playlist playlist2 = (Playlist) interfaceC7000t0G.getValue();
            String id2 = playlist2 != null ? playlist2.getId() : null;
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (id2 == null || id2.length() == 0) {
                Playlist playlist3 = (Playlist) interfaceC7000t0G.getValue();
                if ((playlist3 != null ? playlist3.getPersistentId() : null) == null) {
                    aVar = null;
                } else {
                    interfaceC6988n2.P(1748491572);
                    zC = interfaceC6988n2.C(playlistFragment);
                    Object objA = interfaceC6988n2.A();
                    obj = objA;
                    if (zC || objA == c0912a) {
                        G5.f fVar = new G5.f(playlistFragment, 6);
                        interfaceC6988n2.t(fVar);
                        obj = fVar;
                    }
                    aVar = (p308oi.a) obj;
                    interfaceC6988n2.J();
                }
            } else {
                interfaceC6988n2.P(1748491572);
                zC = interfaceC6988n2.C(playlistFragment);
                Object objA2 = interfaceC6988n2.A();
                obj = objA2;
                if (zC) {
                    G5.f fVar2 = new G5.f(playlistFragment, 6);
                    interfaceC6988n2.t(fVar2);
                    obj = fVar2;
                } else {
                    G5.f fVar3 = new G5.f(playlistFragment, 6);
                    interfaceC6988n2.t(fVar3);
                    obj = fVar3;
                }
                aVar = (p308oi.a) obj;
                interfaceC6988n2.J();
            }
            interfaceC6988n2.J();
            Ba.C c10 = Ba.C.f988a;
            interfaceC6988n2.P(-1246975622);
            InterfaceC7000t0 interfaceC7000t0G2 = com.apple.android.music.library3.librarypin.j.g(playlistFragment.B1().getObservablePlaylist(), interfaceC6988n2);
            Playlist playlist4 = (Playlist) interfaceC7000t0G2.getValue();
            LibraryAttributes libraryAttributes = playlist4 != null ? playlist4.getLibraryAttributes() : null;
            PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
            Playlist playlist5 = (Playlist) interfaceC7000t0G2.getValue();
            if (playlist5 != null) {
                playlist5.getTitle();
            }
            if (playlistLibraryAttributes != null) {
                playlistLibraryAttributes.getIsOwner();
            }
            Playlist playlist6 = (Playlist) interfaceC7000t0G2.getValue();
            if (playlist6 != null) {
                playlist6.isCollaborated();
            }
            if (C4153i.t()) {
                Context contextRequireContext = playlistFragment.requireContext();
                kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
                if (C4153i.y(contextRequireContext) || ((playlistLibraryAttributes == null || !playlistLibraryAttributes.getIsOwner() || playlistLibraryAttributes.getIsSmart() || playlistLibraryAttributes.getIsSmartGenius()) && ((playlist = (Playlist) interfaceC7000t0G2.getValue()) == null || !playlist.hasValidCollaboration()))) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else {
                z10 = false;
            }
            interfaceC6988n2.P(1408620353);
            if (z10) {
                Playlist playlist7 = (Playlist) interfaceC7000t0G2.getValue();
                String id3 = playlist7 != null ? playlist7.getId() : null;
                interfaceC6988n2.P(1408622389);
                boolean zC2 = interfaceC6988n2.C(playlistFragment) | interfaceC6988n2.O(interfaceC7000t0G2);
                Object objA3 = interfaceC6988n2.A();
                Object obj2 = objA3;
                if (zC2 || objA3 == c0912a) {
                    J1 j10 = new J1(playlistFragment, z11 ? 1 : 0, interfaceC7000t0G2);
                    interfaceC6988n2.t(j10);
                    obj2 = j10;
                }
                interfaceC6988n2.J();
                p506z0.V.c(id3, (p308oi.l) obj2, interfaceC6988n2);
            }
            interfaceC6988n2.J();
            Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
            Playlist playlist8 = (Playlist) interfaceC7000t0G2.getValue();
            String id4 = playlist8 != null ? playlist8.getId() : null;
            boolean z12 = id4 == null || id4.length() == 0;
            interfaceC6988n2.P(1408638796);
            boolean zC3 = interfaceC6988n2.c(z12) | interfaceC6988n2.c(z10) | interfaceC6988n2.O(resources);
            Object objA4 = interfaceC6988n2.A();
            if (zC3 || objA4 == c0912a) {
                p020ai.t tVarB = p020ai.l.b(new C1132k(3));
                if (z10) {
                    List list = (List) tVarB.getValue();
                    String string = resources.getString(R.string.collab_menuitem);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    PlaylistViewModel playlistViewModelB1 = playlistFragment.B1();
                    if (playlistViewModelB1.getHasPendingInvitees()) {
                        i10 = R.drawable.collab_pending;
                    } else {
                        Playlist data = playlistViewModelB1.getData();
                        i10 = (data == null || data.isCollaborated()) ? R.drawable.collab_manage : R.drawable.collab_start;
                    }
                    list.add(new Ba.C.d(string, i10, null, playlistFragment.O1() ? new U5.G(playlistFragment, 1) : null, new F7.m(playlistFragment, 5), 4));
                }
                Playlist playlist9 = (Playlist) interfaceC7000t0G2.getValue();
                String id5 = playlist9 != null ? playlist9.getId() : null;
                if (id5 != null && id5.length() != 0) {
                    List list2 = (List) tVarB.getValue();
                    String string2 = resources.getString(R.string.share);
                    kotlin.jvm.internal.l.f(string2, "getString(...)");
                    list2.add(new Ba.C.d(string2, R.drawable.ic_actionsheet_share, null, null, new F7.n(playlistFragment, i11), 12));
                }
                List list3 = tVarB.isInitialized() ? (List) tVarB.getValue() : null;
                interfaceC6988n2.t(list3);
                objA4 = list3;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.J();
            c10.a((List) objA4, aVar, null, null, interfaceC6988n2, 24576, 12);
        }
        return Unit.f62964a;
    }
}
