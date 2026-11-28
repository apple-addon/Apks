package com.apple.android.music.library3.librarypin;

import C3.C0993k;
import E0.x;
import K.U;
import S.C2062f1;
import S.J0;
import Sb.C2303v4;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3314q1;
import com.apple.android.music.common.C3492t0;
import com.apple.android.music.common.actionsheet.C3413e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.P;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.L0;
import com.apple.android.music.ui.modal.C4091c0;
import com.apple.android.music.ui.modal.C4134y0;
import com.apple.android.music.ui.modal.H;
import com.apple.android.music.ui.modal.K;
import com.apple.android.music.ui.modal.O0;
import com.apple.android.music.ui.modal.X;
import com.apple.android.music.ui.modal.Z;
import com.apple.android.music.ui.modal.b1;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Unit;
import p252m1.InterfaceC5453k;
import p506z0.E1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC6996r0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k {
    public static final boolean a(MediaEntity mediaEntity) {
        int contentType = mediaEntity.getContentType();
        return contentType == 1 || contentType == 2 || contentType == 3 || contentType == 4 || contentType == 5 || contentType == 36;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x096a  */
    /* JADX WARN: Code duplicated, block: B:62:0x03c1  */
    public static final O0 b(MediaEntity mediaEntity, LibraryViewModel libraryViewModel, final C3492t0 c3492t0, final p308oi.a onDismissModalBottomSheet, p308oi.l onUnpinItem, p308oi.l onShowSubMenu, N8.q metricProvider, InterfaceC6988n interfaceC6988n) {
        p003a0.g gVarA;
        int i10;
        final p308oi.a aVar;
        String strS;
        String str;
        Object obj;
        final LibraryViewModel libraryViewModel2;
        final MediaEntity mediaEntity2;
        O0.e.b bVar;
        Context context;
        int i11;
        int i12;
        String strB;
        Object obj2;
        final N8.q qVar;
        Context context2;
        Object obj3;
        kotlin.jvm.internal.l.g(libraryViewModel, "libraryViewModel");
        kotlin.jvm.internal.l.g(onDismissModalBottomSheet, "onDismissModalBottomSheet");
        kotlin.jvm.internal.l.g(onUnpinItem, "onUnpinItem");
        kotlin.jvm.internal.l.g(onShowSubMenu, "onShowSubMenu");
        kotlin.jvm.internal.l.g(metricProvider, "metricProvider");
        interfaceC6988n.P(1969946149);
        interfaceC6988n.P(-766190992);
        Object objA = interfaceC6988n.A();
        Object obj4 = InterfaceC6988n.a.f86081a;
        if (objA == obj4) {
            Method enclosingMethod = j.class.getEnclosingMethod();
            objA = enclosingMethod != null ? enclosingMethod.getName() : null;
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        mediaEntity.getTitle();
        mediaEntity.getId();
        ArrayList arrayList = new ArrayList();
        interfaceC6988n.P(-842297737);
        E1 e10 = AndroidCompositionLocals_androidKt.f29972b;
        Context context3 = (Context) interfaceC6988n.y(e10);
        final View view = (View) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29976f);
        final CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
        boolean zA = a(mediaEntity);
        float f10 = l.f44712b;
        O0.i.a aVar2 = O0.i.a.f14365a;
        O0.i iVarA = J0.a(C2062f1.f(aVar2, f10), mediaEntity.getImageAspectRatio(), false);
        if (mediaEntity.getContentType() == 6) {
            p003a0.g gVar = p003a0.h.f28635a;
            p003a0.e eVar = new p003a0.e(50);
            gVarA = new p003a0.g(eVar, eVar, eVar, eVar);
        } else {
            gVarA = p003a0.h.a(1);
        }
        O0.i iVarF = Kf.f.f(iVarA, gVarA);
        String strA = mediaEntity.getContentType() == 2 ? p199j7.a.BOUNDED_BOX.a() : p199j7.a.SPECIFIC_RECTANGLE.a();
        InterfaceC5453k interfaceC5453k = mediaEntity.getContentType() == 2 ? InterfaceC5453k.a.f64979a : InterfaceC5453k.a.f64980b;
        boolean zA2 = a(mediaEntity);
        interfaceC6988n.P(-264649350);
        boolean zO = interfaceC6988n.O(onDismissModalBottomSheet) | interfaceC6988n.C(c3492t0) | interfaceC6988n.C(collectionItemView$default) | interfaceC6988n.C(view);
        InterfaceC5453k interfaceC5453k2 = interfaceC5453k;
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj4) {
            objA2 = new p308oi.a() { // from class: com.apple.android.music.library3.librarypin.i
                @Override // p308oi.a
                public final Object invoke() {
                    onDismissModalBottomSheet.invoke();
                    C3492t0 c3492t1 = c3492t0;
                    if (c3492t1 != null) {
                        c3492t1.c0(collectionItemView$default, view, null);
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA2);
        }
        interfaceC6988n.J();
        X x10 = new X(null, null, null, iVarF, 0L, 0.0f, f10, strA, null, zA2, U.c(aVar2, false, null, null, (p308oi.a) objA2, 15), interfaceC5453k2, mediaEntity, 163639);
        interfaceC6988n.P(-264640511);
        boolean zO2 = interfaceC6988n.O(onDismissModalBottomSheet) | interfaceC6988n.C(collectionItemView$default) | interfaceC6988n.C(context3) | interfaceC6988n.C(view);
        Object objA3 = interfaceC6988n.A();
        if (zO2 || objA3 == obj4) {
            objA3 = new P(onDismissModalBottomSheet, collectionItemView$default, context3, view);
            interfaceC6988n.t(objA3);
        }
        interfaceC6988n.J();
        O0.i iVarC = U.c(aVar2, zA, null, null, (p308oi.a) objA3, 14);
        String subtitle = mediaEntity.getSubtitle();
        E1 e11 = Rb.n.f17010e;
        p507z1.X xD = ((p036bc.g) interfaceC6988n.y(e11)).f35716t.d(interfaceC6988n);
        if (zA) {
            interfaceC6988n.P(-264626602);
            i10 = R.color.color_primary;
        } else {
            interfaceC6988n.P(-264625230);
            i10 = R.color.system_gray;
        }
        long jA = p411u1.a.a(interfaceC6988n, i10);
        interfaceC6988n.J();
        C4091c0 c4091c0 = new C4091c0(iVarC, subtitle, jA, xD, 1, 80);
        String title = mediaEntity.getTitle();
        E1 e12 = Rb.n.f17009d;
        C4091c0 c4091c1 = new C4091c0(null, title, ((p036bc.a) interfaceC6988n.y(e12)).f35667z, ((p036bc.g) interfaceC6988n.y(e11)).f35709m.d(interfaceC6988n), 2, 81);
        interfaceC6988n.P(-264613877);
        boolean zO3 = interfaceC6988n.O(onDismissModalBottomSheet) | interfaceC6988n.C(c3492t0) | interfaceC6988n.C(collectionItemView$default) | interfaceC6988n.C(view);
        Object objA4 = interfaceC6988n.A();
        if (zO3 || objA4 == obj4) {
            Object c3314q1 = new C3314q1(onDismissModalBottomSheet, c3492t0, collectionItemView$default, view, 1);
            aVar = onDismissModalBottomSheet;
            interfaceC6988n.t(c3314q1);
            objA4 = c3314q1;
        } else {
            aVar = onDismissModalBottomSheet;
        }
        interfaceC6988n.J();
        b1 b1Var = new b1(x10, c4091c1, null, c4091c0, (p308oi.a) objA4, 4);
        interfaceC6988n.J();
        interfaceC6988n.P(-1450990827);
        Object[] objArr = {mediaEntity.getId()};
        interfaceC6988n.P(1633205371);
        boolean zC = interfaceC6988n.C(mediaEntity);
        Object objA5 = interfaceC6988n.A();
        if (zC || objA5 == obj4) {
            objA5 = new E5.a(mediaEntity, 5);
            interfaceC6988n.t(objA5);
        }
        interfaceC6988n.J();
        final InterfaceC6996r0 interfaceC6996r0 = (InterfaceC6996r0) L0.d.d(objArr, (p308oi.a) objA5, interfaceC6988n, 0);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_actionsheet_playnext);
        long j10 = x.m(interfaceC6988n).f35667z;
        float f11 = H.f50686g;
        Z z10 = new Z("actions_title", new X(numValueOf, null, null, null, j10, f11, 0.0f, null, null, false, null, null, null, 1048526), new C4091c0(C2062f1.v(S.O0.h(aVar2, ((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35822g, 0.0f, 2), null, 3), O1.q.s(interfaceC6988n, R.string.library_pin_action_title), x.m(interfaceC6988n).f35642b, x.n(interfaceC6988n).l.d(interfaceC6988n), 0, 112), null, 0);
        ArrayList arrayList2 = new ArrayList();
        X x11 = new X(Integer.valueOf(R.drawable.ic_actionsheet_playnext), null, null, null, x.m(interfaceC6988n).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        O0.i iVarV = C2062f1.v(aVar2, null, 3);
        interfaceC6988n.P(453454389);
        interfaceC6988n.P(2138109191);
        Object objA6 = interfaceC6988n.A();
        if (objA6 == obj4) {
            Method enclosingMethod2 = o.class.getEnclosingMethod();
            objA6 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            interfaceC6988n.t(objA6);
        }
        interfaceC6988n.J();
        mediaEntity.getContentType();
        int contentType = mediaEntity.getContentType();
        if (contentType != 36) {
            switch (contentType) {
                case 1:
                    interfaceC6988n.P(1857518888);
                    strS = O1.q.s(interfaceC6988n, R.string.library_pin_go_to_song_action);
                    interfaceC6988n.J();
                    interfaceC6988n.J();
                    str = strS;
                    break;
                case 2:
                    interfaceC6988n.P(1857634177);
                    strS = O1.q.s(interfaceC6988n, R.string.library_pin_go_to_music_video_action);
                    interfaceC6988n.J();
                    interfaceC6988n.J();
                    str = strS;
                    break;
                case 3:
                case 5:
                    interfaceC6988n.P(1857134023);
                    strS = O1.q.s(interfaceC6988n, R.string.library_pin_go_to_album_action);
                    interfaceC6988n.J();
                    interfaceC6988n.J();
                    str = strS;
                    break;
                case 4:
                    interfaceC6988n.P(1857253156);
                    strS = O1.q.s(interfaceC6988n, R.string.library_pin_go_to_playlist_action);
                    interfaceC6988n.J();
                    interfaceC6988n.J();
                    str = strS;
                    break;
                case 6:
                    interfaceC6988n.P(1857373126);
                    strS = O1.q.s(interfaceC6988n, R.string.library_pin_go_to_artist_action);
                    interfaceC6988n.J();
                    interfaceC6988n.J();
                    str = strS;
                    break;
                default:
                    interfaceC6988n.P(1857745839);
                    interfaceC6988n.J();
                    mediaEntity.getContentType();
                    interfaceC6988n.J();
                    str = null;
                    break;
            }
        } else {
            interfaceC6988n.P(1857518888);
            strS = O1.q.s(interfaceC6988n, R.string.library_pin_go_to_song_action);
            interfaceC6988n.J();
            interfaceC6988n.J();
            str = strS;
        }
        C4091c0 c4091c2 = new C4091c0(iVarV, str, 0L, x.n(interfaceC6988n).l.d(interfaceC6988n), 0, BR.displayTextTitle);
        interfaceC6988n.P(1633256812);
        final N8.q qVar2 = metricProvider;
        boolean zO4 = interfaceC6988n.O(interfaceC6996r0) | interfaceC6988n.C(libraryViewModel) | interfaceC6988n.C(mediaEntity) | interfaceC6988n.O(aVar) | interfaceC6988n.C(qVar2);
        Object objA7 = interfaceC6988n.A();
        if (zO4 || objA7 == obj4) {
            libraryViewModel2 = libraryViewModel;
            mediaEntity2 = mediaEntity;
            bVar = null;
            obj = new p308oi.a() { // from class: com.apple.android.music.library3.librarypin.f
                /* JADX WARN: Code duplicated, block: B:13:0x0036  */
                @Override // p308oi.a
                public final Object invoke() {
                    String str2;
                    interfaceC6996r0.f(3);
                    MediaEntity mediaEntity3 = mediaEntity2;
                    libraryViewModel2.updatePinItemAction(mediaEntity3, 3);
                    aVar.invoke();
                    int contentType2 = mediaEntity3.getContentType();
                    Method enclosingMethod3 = p.class.getEnclosingMethod();
                    if (enclosingMethod3 != null) {
                        enclosingMethod3.getName();
                    }
                    if (contentType2 != 36) {
                        switch (contentType2) {
                            case 1:
                                str2 = "Song";
                                break;
                            case 2:
                                str2 = "MusicVideo";
                                break;
                            case 3:
                            case 5:
                                str2 = "Album";
                                break;
                            case 4:
                                str2 = "Playlist";
                                break;
                            case 6:
                                str2 = "Artist";
                                break;
                            default:
                                str2 = null;
                                break;
                        }
                    } else {
                        str2 = "Song";
                    }
                    com.apple.android.music.metrics.c.h(qVar2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, A.b.e("SetPinActionGoTo", str2), null, null, C3413e.x0(mediaEntity3.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(obj);
        } else {
            obj = objA7;
            libraryViewModel2 = libraryViewModel;
            mediaEntity2 = mediaEntity;
            bVar = null;
        }
        interfaceC6988n.J();
        arrayList2.add(new Z("go_to_entity_page_action", x11, c4091c2, (p308oi.a) obj, 3));
        X x12 = new X(Integer.valueOf(R.drawable.ic_actionsheet_playnext), null, null, null, x.m(interfaceC6988n).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        C4091c0 c4091c3 = new C4091c0(C2062f1.v(aVar2, bVar, 3), O1.q.s(interfaceC6988n, R.string.play_button), 0L, x.n(interfaceC6988n).l.d(interfaceC6988n), 0, BR.displayTextTitle);
        interfaceC6988n.P(1633308408);
        boolean zO5 = interfaceC6988n.O(interfaceC6996r0) | interfaceC6988n.C(libraryViewModel2) | interfaceC6988n.C(mediaEntity2) | interfaceC6988n.O(aVar) | interfaceC6988n.C(qVar2);
        Object objA8 = interfaceC6988n.A();
        if (zO5 || objA8 == obj4) {
            Object obj5 = new p308oi.a() { // from class: com.apple.android.music.library3.librarypin.g
                @Override // p308oi.a
                public final Object invoke() {
                    interfaceC6996r0.f(1);
                    MediaEntity mediaEntity3 = mediaEntity2;
                    libraryViewModel2.updatePinItemAction(mediaEntity3, 1);
                    aVar.invoke();
                    com.apple.android.music.metrics.c.h(qVar2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "SetPinActionPlay", null, null, C3413e.x0(mediaEntity3.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(obj5);
            objA8 = obj5;
        }
        interfaceC6988n.J();
        arrayList2.add(new Z("play_action", x12, c4091c3, (p308oi.a) objA8, 1));
        if (LibraryPinKt.f(mediaEntity2)) {
            X x13 = new X(Integer.valueOf(R.drawable.ic_actionsheet_playnext), null, null, null, x.m(interfaceC6988n).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C4091c0 c4091c4 = new C4091c0(C2062f1.v(aVar2, null, 3), O1.q.s(interfaceC6988n, R.string.shuffle), 0L, x.n(interfaceC6988n).l.d(interfaceC6988n), 0, BR.displayTextTitle);
            interfaceC6988n.P(1633359847);
            boolean zO6 = interfaceC6988n.O(interfaceC6996r0) | interfaceC6988n.C(libraryViewModel2) | interfaceC6988n.C(mediaEntity2) | interfaceC6988n.O(aVar) | interfaceC6988n.C(qVar2);
            Object objA9 = interfaceC6988n.A();
            if (zO6 || objA9 == r1) {
                obj3 = new p308oi.a() { // from class: com.apple.android.music.library3.librarypin.h
                    @Override // p308oi.a
                    public final Object invoke() {
                        interfaceC6996r0.f(2);
                        MediaEntity mediaEntity3 = mediaEntity2;
                        libraryViewModel2.updatePinItemAction(mediaEntity3, 2);
                        aVar.invoke();
                        com.apple.android.music.metrics.c.h(qVar2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "SetPinActionShuffle", null, null, C3413e.x0(mediaEntity3.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(obj3);
            } else {
                obj3 = objA9;
            }
            interfaceC6988n.J();
            arrayList2.add(new Z("shuffle_action", x13, c4091c4, (p308oi.a) obj3, 2));
        } else {
            qVar2 = qVar2;
        }
        Object objV = p042bi.o.v(new K(arrayList2, true, interfaceC6996r0.p(), z10));
        interfaceC6988n.J();
        ArrayList arrayList3 = new ArrayList();
        X x14 = new X(Integer.valueOf(R.drawable.actionsheet_handtap), null, null, null, x.m(interfaceC6988n).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        C4091c0 c4091c5 = new C4091c0(C2062f1.v(aVar2, null, 3), O1.q.s(interfaceC6988n, R.string.library_pin_action_title), 0L, x.n(interfaceC6988n).l.d(interfaceC6988n), 0, BR.displayTextTitle);
        interfaceC6988n.P(-766141314);
        boolean zC2 = interfaceC6988n.C(objV) | interfaceC6988n.C(b1Var) | interfaceC6988n.O(onShowSubMenu);
        Object objA10 = interfaceC6988n.A();
        if (zC2 || objA10 == r1) {
            objA10 = new C2303v4(objV, b1Var, onShowSubMenu, 1);
            interfaceC6988n.t(objA10);
        }
        interfaceC6988n.J();
        arrayList3.add(new Z("pin_actions_main_item", x14, c4091c5, (p308oi.a) objA10, 0));
        final LibraryState currentLibraryState = libraryViewModel.getCurrentLibraryState();
        interfaceC6988n.P(2131191675);
        final Context context4 = (Context) interfaceC6988n.y(e10);
        ArrayList arrayList4 = new ArrayList();
        X x15 = new X(Integer.valueOf(R.drawable.actionsheet_play), null, null, null, ((p036bc.a) interfaceC6988n.y(e12)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        C4091c0 c4091c6 = new C4091c0(C2062f1.v(aVar2, null, 3), O1.q.s(interfaceC6988n, R.string.library_pin_play_action), 0L, ((p036bc.g) interfaceC6988n.y(e11)).l.d(interfaceC6988n), 0, BR.displayTextTitle);
        interfaceC6988n.P(1067575020);
        boolean zO7 = interfaceC6988n.O(aVar) | interfaceC6988n.C(mediaEntity2) | interfaceC6988n.C(context4) | interfaceC6988n.O(currentLibraryState) | interfaceC6988n.C(c3492t0);
        Object objA11 = interfaceC6988n.A();
        if (zO7 || objA11 == r1) {
            Object obj6 = new p308oi.a() { // from class: com.apple.android.music.library3.librarypin.a
                @Override // p308oi.a
                public final Object invoke() {
                    onDismissModalBottomSheet.invoke();
                    MediaEntity mediaEntity3 = mediaEntity2;
                    Context context5 = context4;
                    kotlin.jvm.internal.l.g(context5, "context");
                    if (mediaEntity3.getContentType() == 1 || mediaEntity3.getContentType() == 36 || mediaEntity3.getContentType() == 2) {
                        Bundle bundleD = F9.g.d("playActivityFeatureNameSuffix", "pins");
                        C3492t0 c3492t1 = c3492t0;
                        if (c3492t1 != null) {
                            c3492t1.j(mediaEntity3, new View(context5), 0, bundleD);
                        }
                    } else {
                        CollectionItemView collectionItemView = mediaEntity3.toCollectionItemView(null);
                        int contentType2 = mediaEntity3.getContentType();
                        LibraryState libraryState = currentLibraryState;
                        if (contentType2 == 6) {
                            LibraryPinKt.h(collectionItemView, false, context5, libraryState);
                        } else {
                            F9.a aVarC = LibraryPinKt.c(libraryState);
                            float f12 = l.f44711a;
                            L0.N(collectionItemView, aVarC, context5, false, "library / pins");
                        }
                    }
                    return Unit.f62964a;
                }
            };
            aVar = onDismissModalBottomSheet;
            context = context4;
            interfaceC6988n.t(obj6);
            objA11 = obj6;
        } else {
            context = context4;
        }
        interfaceC6988n.J();
        arrayList4.add(new Z("play_item_id", x15, c4091c6, (p308oi.a) objA11, 0));
        if (LibraryPinKt.f(mediaEntity2)) {
            X x16 = new X(Integer.valueOf(R.drawable.actionsheet_shuffle), null, null, null, ((p036bc.a) interfaceC6988n.y(e12)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C4091c0 c4091c7 = new C4091c0(C2062f1.v(aVar2, null, 3), O1.q.s(interfaceC6988n, R.string.library_pin_shuffle_action), 0L, ((p036bc.g) interfaceC6988n.y(e11)).l.d(interfaceC6988n), 0, BR.displayTextTitle);
            interfaceC6988n.P(1067611868);
            boolean zO8 = interfaceC6988n.O(aVar) | interfaceC6988n.C(mediaEntity2) | interfaceC6988n.C(context) | interfaceC6988n.O(currentLibraryState);
            Object objA12 = interfaceC6988n.A();
            if (zO8 || objA12 == r1) {
                objA12 = new b(aVar, mediaEntity2, context, currentLibraryState);
                interfaceC6988n.t(objA12);
            }
            interfaceC6988n.J();
            arrayList4.add(new Z("shuffle_item_id", x16, c4091c7, (p308oi.a) objA12, 0));
        }
        K k10 = new K(14, arrayList4);
        interfaceC6988n.J();
        LibraryState currentLibraryState2 = libraryViewModel.getCurrentLibraryState();
        interfaceC6988n.P(2039242990);
        final Context context5 = (Context) interfaceC6988n.y(e10);
        ArrayList arrayList5 = new ArrayList();
        if (mediaEntity2.getContentType() != 6) {
            Integer numValueOf2 = Integer.valueOf(R.drawable.ic_actionsheet_playnext);
            long j11 = ((p036bc.a) interfaceC6988n.y(e12)).f35667z;
            float f12 = H.f50680a;
            X x17 = new X(numValueOf2, null, null, null, j11, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C4091c0 c4091c8 = new C4091c0(C2062f1.v(aVar2, null, 3), O1.q.s(interfaceC6988n, R.string.play_next), 0L, ((p036bc.g) interfaceC6988n.y(e11)).l.d(interfaceC6988n), 0, BR.displayTextTitle);
            interfaceC6988n.P(-1132985932);
            final LibraryState libraryState = currentLibraryState2;
            boolean zC3 = interfaceC6988n.C(mediaEntity2) | interfaceC6988n.C(context5) | interfaceC6988n.O(libraryState) | interfaceC6988n.C(qVar2) | interfaceC6988n.O(aVar);
            Object objA13 = interfaceC6988n.A();
            if (zC3 || objA13 == r1) {
                final p308oi.a aVar3 = aVar;
                final MediaEntity mediaEntity3 = mediaEntity2;
                qVar = qVar2;
                obj2 = new p308oi.a() { // from class: com.apple.android.music.library3.librarypin.d
                    @Override // p308oi.a
                    public final Object invoke() {
                        MediaEntity mediaEntity4 = mediaEntity3;
                        L0.C(MediaEntity.toCollectionItemView$default(mediaEntity4, null, 1, null), context5, LibraryPinKt.c(libraryState), 2, null);
                        com.apple.android.music.metrics.c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY_NEXT, mediaEntity4.getId(), null, null, C3413e.x0(mediaEntity4.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                        aVar3.invoke();
                        return Unit.f62964a;
                    }
                };
                mediaEntity2 = mediaEntity3;
                libraryState = libraryState;
                aVar = aVar3;
                context2 = context5;
                interfaceC6988n.t(obj2);
            } else {
                obj2 = objA13;
                context2 = context5;
                qVar = qVar2;
            }
            interfaceC6988n.J();
            arrayList5.add(new Z("play_next", x17, c4091c8, (p308oi.a) obj2, 0));
            X x18 = new X(Integer.valueOf(R.drawable.ic_actionsheet_add_to_queue), null, null, null, ((p036bc.a) interfaceC6988n.y(e12)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C4091c0 c4091c9 = new C4091c0(C2062f1.v(aVar2, null, 3), O1.q.s(interfaceC6988n, R.string.library_pin_play_after_action), 0L, ((p036bc.g) interfaceC6988n.y(e11)).l.d(interfaceC6988n), 0, BR.displayTextTitle);
            interfaceC6988n.P(-1132933563);
            boolean zC4 = interfaceC6988n.C(mediaEntity2) | interfaceC6988n.C(context2) | interfaceC6988n.O(libraryState) | interfaceC6988n.C(qVar) | interfaceC6988n.O(aVar);
            Object objA14 = interfaceC6988n.A();
            if (zC4 || objA14 == r1) {
                final p308oi.a aVar4 = aVar;
                final LibraryState libraryState2 = libraryState;
                final MediaEntity mediaEntity4 = mediaEntity2;
                final Context context6 = context2;
                Object obj7 = new p308oi.a() { // from class: com.apple.android.music.library3.librarypin.e
                    @Override // p308oi.a
                    public final Object invoke() {
                        MediaEntity mediaEntity5 = mediaEntity4;
                        L0.b(LibraryPinKt.c(libraryState2), context6, MediaEntity.toCollectionItemView$default(mediaEntity5, null, 1, null));
                        com.apple.android.music.metrics.c.h(qVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY_AFTER, mediaEntity5.getId(), null, null, C3413e.x0(mediaEntity5.getContentType()), null, com.apple.android.music.metrics.b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                        aVar4.invoke();
                        return Unit.f62964a;
                    }
                };
                mediaEntity2 = mediaEntity4;
                aVar = aVar4;
                interfaceC6988n.t(obj7);
                objA14 = obj7;
            }
            interfaceC6988n.J();
            arrayList5.add(new Z("play_after", x18, c4091c9, (p308oi.a) objA14, 0));
        }
        K k11 = new K(12, arrayList5);
        interfaceC6988n.J();
        interfaceC6988n.P(-1984500767);
        ArrayList arrayList6 = new ArrayList();
        X x19 = new X(Integer.valueOf(R.drawable.actionsheet_pinslash), null, null, null, ((p036bc.a) interfaceC6988n.y(e12)).f35667z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        O0.i iVarV2 = C2062f1.v(aVar2, null, 3);
        interfaceC6988n.P(1452097552);
        int contentType2 = mediaEntity2.getContentType();
        if (contentType2 != 36) {
            switch (contentType2) {
                case 1:
                    i11 = 356478385;
                    i12 = R.string.unpin_song;
                    strB = C0993k.b(interfaceC6988n, i11, i12, interfaceC6988n);
                    break;
                case 2:
                    i11 = 356480498;
                    i12 = R.string.unpin_video;
                    strB = C0993k.b(interfaceC6988n, i11, i12, interfaceC6988n);
                    break;
                case 3:
                case 5:
                    i11 = 356472978;
                    i12 = R.string.unpin_album;
                    strB = C0993k.b(interfaceC6988n, i11, i12, interfaceC6988n);
                    break;
                case 4:
                    i11 = 356475221;
                    i12 = R.string.unpin_playlist;
                    strB = C0993k.b(interfaceC6988n, i11, i12, interfaceC6988n);
                    break;
                case 6:
                    i11 = 356469747;
                    i12 = R.string.unpin_artist;
                    strB = C0993k.b(interfaceC6988n, i11, i12, interfaceC6988n);
                    break;
                default:
                    interfaceC6988n.P(-1833954865);
                    interfaceC6988n.J();
                    strB = null;
                    break;
            }
        } else {
            i11 = 356478385;
            i12 = R.string.unpin_song;
            strB = C0993k.b(interfaceC6988n, i11, i12, interfaceC6988n);
        }
        interfaceC6988n.J();
        C4091c0 c4091c10 = new C4091c0(iVarV2, strB, 0L, ((p036bc.g) interfaceC6988n.y(e11)).l.d(interfaceC6988n), 0, BR.displayTextTitle);
        interfaceC6988n.P(48936114);
        boolean zO9 = interfaceC6988n.O(aVar) | interfaceC6988n.O(onUnpinItem) | interfaceC6988n.C(mediaEntity2);
        Object objA15 = interfaceC6988n.A();
        if (zO9 || objA15 == r1) {
            objA15 = new c(aVar, onUnpinItem, mediaEntity2);
            interfaceC6988n.t(objA15);
        }
        interfaceC6988n.J();
        arrayList6.add(new Z("unpin_item", x19, c4091c10, (p308oi.a) objA15, 0));
        K k12 = new K(14, arrayList6);
        interfaceC6988n.J();
        arrayList.add(k10);
        arrayList.add(k11);
        arrayList.add(new K(12, arrayList3));
        arrayList.add(k12);
        O0 o10 = new O0(p042bi.x.f36258a, new C4134y0(arrayList), (O0.i) null, b1Var, 20);
        interfaceC6988n.J();
        return o10;
    }
}
