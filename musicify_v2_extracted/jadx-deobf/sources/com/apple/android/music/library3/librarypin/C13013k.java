package com.apple.android.music.library3.librarypin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C11016q1;
import com.apple.android.music.common.C11950t0;
import com.apple.android.music.common.actionsheet.C11663e;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library.model.LibraryState;
import com.apple.android.music.library2.LibraryViewModel;
import com.apple.android.music.library3.C12944P;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15381K;
import com.apple.android.music.p586ui.modal.C15390O0;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15410Z;
import com.apple.android.music.p586ui.modal.C15417b1;
import com.apple.android.music.p586ui.modal.C15419c0;
import com.apple.android.music.p586ui.modal.C15477y0;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13606L0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p047C3.C0532k;
import p088E0.C0938x;
import p093E5.C0999a;
import p118F9.C1355a;
import p118F9.C1361g;
import p212K.C2980U;
import p228Kf.C3300f;
import p234L0.C3411d;
import p282N8.InterfaceC3945q;
import p294O0.C4276e;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5540J0;
import p377S.C5550O0;
import p377S.C5589f1;
import p389Sb.C6162v4;
import p539a0.C8362e;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20527k;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p888u1.C23396a;
import p984z0.C25519E1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25617r0;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13013k {
    /* JADX INFO: renamed from: a */
    public static final boolean m16725a(MediaEntity mediaEntity) {
        int contentType = mediaEntity.getContentType();
        return contentType == 1 || contentType == 2 || contentType == 3 || contentType == 4 || contentType == 5 || contentType == 36;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x096a  */
    /* JADX WARN: Code duplicated, block: B:62:0x03c1  */
    /* JADX INFO: renamed from: b */
    public static final C15390O0 m16726b(MediaEntity mediaEntity, LibraryViewModel libraryViewModel, final C11950t0 c11950t0, final InterfaceC21222a onDismissModalBottomSheet, InterfaceC21233l onUnpinItem, InterfaceC21233l onShowSubMenu, InterfaceC3945q metricProvider, InterfaceC25604n interfaceC25604n) {
        C8364g c8364gM10884a;
        int i10;
        final InterfaceC21222a interfaceC21222a;
        String strM6520s;
        String str;
        Object obj;
        final LibraryViewModel libraryViewModel2;
        final MediaEntity mediaEntity2;
        C4276e.b bVar;
        Context context;
        int i11;
        int i12;
        String strM1026b;
        Object obj2;
        final InterfaceC3945q interfaceC3945q;
        Context context2;
        Object obj3;
        C19981l.m26525g(libraryViewModel, "libraryViewModel");
        C19981l.m26525g(onDismissModalBottomSheet, "onDismissModalBottomSheet");
        C19981l.m26525g(onUnpinItem, "onUnpinItem");
        C19981l.m26525g(onShowSubMenu, "onShowSubMenu");
        C19981l.m26525g(metricProvider, "metricProvider");
        interfaceC25604n.mo31810P(1969946149);
        interfaceC25604n.mo31810P(-766190992);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj4 = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj4) {
            Method enclosingMethod = C13012j.class.getEnclosingMethod();
            objMo31795A = enclosingMethod != null ? enclosingMethod.getName() : null;
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        mediaEntity.getTitle();
        mediaEntity.getId();
        ArrayList arrayList = new ArrayList();
        interfaceC25604n.mo31810P(-842297737);
        C25519E1 c25519e1 = AndroidCompositionLocals_androidKt.f30409b;
        Context context3 = (Context) interfaceC25604n.mo31835y(c25519e1);
        final View view = (View) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30413f);
        final CollectionItemView collectionItemView$default = MediaEntity.toCollectionItemView$default(mediaEntity, null, 1, null);
        boolean zM16725a = m16725a(mediaEntity);
        float f10 = C13014l.f45943b;
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8195f(aVar, f10), mediaEntity.getImageAspectRatio(), false);
        if (mediaEntity.getContentType() == 6) {
            C8364g c8364g = C8365h.f29043a;
            C8362e c8362e = new C8362e(50);
            c8364gM10884a = new C8364g(c8362e, c8362e, c8362e, c8362e);
        } else {
            c8364gM10884a = C8365h.m10884a(1);
        }
        InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(interfaceC4280iM8136a, c8364gM10884a);
        String strM25649a = mediaEntity.getContentType() == 2 ? EnumC19326a.BOUNDED_BOX.m25649a() : EnumC19326a.SPECIFIC_RECTANGLE.m25649a();
        InterfaceC20527k interfaceC20527k = mediaEntity.getContentType() == 2 ? InterfaceC20527k.a.f66630a : InterfaceC20527k.a.f66631b;
        boolean zM16725a2 = m16725a(mediaEntity);
        interfaceC25604n.mo31810P(-264649350);
        boolean zMo31809O = interfaceC25604n.mo31809O(onDismissModalBottomSheet) | interfaceC25604n.mo31797C(c11950t0) | interfaceC25604n.mo31797C(collectionItemView$default) | interfaceC25604n.mo31797C(view);
        InterfaceC20527k interfaceC20527k2 = interfaceC20527k;
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj4) {
            objMo31795A2 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.librarypin.i
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    onDismissModalBottomSheet.invoke();
                    C11950t0 c11950t1 = c11950t0;
                    if (c11950t1 != null) {
                        c11950t1.m16079c0(collectionItemView$default, view, null);
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        C15406X c15406x = new C15406X(null, null, null, interfaceC4280iM5179f, 0L, 0.0f, f10, strM25649a, null, zM16725a2, C2980U.m4801c(aVar, false, null, null, (InterfaceC21222a) objMo31795A2, 15), interfaceC20527k2, mediaEntity, 163639);
        interfaceC25604n.mo31810P(-264640511);
        boolean zMo31809O2 = interfaceC25604n.mo31809O(onDismissModalBottomSheet) | interfaceC25604n.mo31797C(collectionItemView$default) | interfaceC25604n.mo31797C(context3) | interfaceC25604n.mo31797C(view);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31809O2 || objMo31795A3 == obj4) {
            objMo31795A3 = new C12944P(onDismissModalBottomSheet, collectionItemView$default, context3, view);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(aVar, zM16725a, null, null, (InterfaceC21222a) objMo31795A3, 14);
        String subtitle = mediaEntity.getSubtitle();
        C25519E1 c25519e2 = C5068n.f17226e;
        C25665X c25665xM24823d = ((C9922g) interfaceC25604n.mo31835y(c25519e2)).f36266t.m24823d(interfaceC25604n);
        if (zM16725a) {
            interfaceC25604n.mo31810P(-264626602);
            i10 = R.color.color_primary;
        } else {
            interfaceC25604n.mo31810P(-264625230);
            i10 = R.color.system_gray;
        }
        long jM29690a = C23396a.m29690a(interfaceC25604n, i10);
        interfaceC25604n.mo31804J();
        C15419c0 c15419c0 = new C15419c0(interfaceC4280iM4801c, subtitle, jM29690a, c25665xM24823d, 1, 80);
        String title = mediaEntity.getTitle();
        C25519E1 c25519e3 = C5068n.f17225d;
        C15419c0 c15419c1 = new C15419c0(null, title, ((C9916a) interfaceC25604n.mo31835y(c25519e3)).f36216z, ((C9922g) interfaceC25604n.mo31835y(c25519e2)).f36259m.m24823d(interfaceC25604n), 2, 81);
        interfaceC25604n.mo31810P(-264613877);
        boolean zMo31809O3 = interfaceC25604n.mo31809O(onDismissModalBottomSheet) | interfaceC25604n.mo31797C(c11950t0) | interfaceC25604n.mo31797C(collectionItemView$default) | interfaceC25604n.mo31797C(view);
        Object objMo31795A4 = interfaceC25604n.mo31795A();
        if (zMo31809O3 || objMo31795A4 == obj4) {
            Object c11016q1 = new C11016q1(onDismissModalBottomSheet, c11950t0, collectionItemView$default, view, 1);
            interfaceC21222a = onDismissModalBottomSheet;
            interfaceC25604n.mo31830t(c11016q1);
            objMo31795A4 = c11016q1;
        } else {
            interfaceC21222a = onDismissModalBottomSheet;
        }
        interfaceC25604n.mo31804J();
        C15417b1 c15417b1 = new C15417b1(c15406x, c15419c1, null, c15419c0, (InterfaceC21222a) objMo31795A4, 4);
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1450990827);
        Object[] objArr = {mediaEntity.getId()};
        interfaceC25604n.mo31810P(1633205371);
        boolean zMo31797C = interfaceC25604n.mo31797C(mediaEntity);
        Object objMo31795A5 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A5 == obj4) {
            objMo31795A5 = new C0999a(mediaEntity, 5);
            interfaceC25604n.mo31830t(objMo31795A5);
        }
        interfaceC25604n.mo31804J();
        final InterfaceC25617r0 interfaceC25617r0 = (InterfaceC25617r0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A5, interfaceC25604n, 0);
        Integer numValueOf = Integer.valueOf(R.drawable.ic_actionsheet_playnext);
        long j10 = C0938x.m1639m(interfaceC25604n).f36216z;
        float f11 = C15375H.f52059g;
        C15410Z c15410z = new C15410Z("actions_title", new C15406X(numValueOf, null, null, null, j10, f11, 0.0f, null, null, false, null, null, null, 1048526), new C15419c0(C5589f1.m8211v(C5550O0.m8150h(aVar, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36375g, 0.0f, 2), null, 3), C4303q.m6520s(interfaceC25604n, R.string.library_pin_action_title), C0938x.m1639m(interfaceC25604n).f36189b, C0938x.m1640n(interfaceC25604n).f36258l.m24823d(interfaceC25604n), 0, 112), null, 0);
        ArrayList arrayList2 = new ArrayList();
        C15406X c15406x2 = new C15406X(Integer.valueOf(R.drawable.ic_actionsheet_playnext), null, null, null, C0938x.m1639m(interfaceC25604n).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        InterfaceC4280i interfaceC4280iM8211v = C5589f1.m8211v(aVar, null, 3);
        interfaceC25604n.mo31810P(453454389);
        interfaceC25604n.mo31810P(2138109191);
        Object objMo31795A6 = interfaceC25604n.mo31795A();
        if (objMo31795A6 == obj4) {
            Method enclosingMethod2 = C13017o.class.getEnclosingMethod();
            objMo31795A6 = enclosingMethod2 != null ? enclosingMethod2.getName() : null;
            interfaceC25604n.mo31830t(objMo31795A6);
        }
        interfaceC25604n.mo31804J();
        mediaEntity.getContentType();
        int contentType = mediaEntity.getContentType();
        if (contentType != 36) {
            switch (contentType) {
                case 1:
                    interfaceC25604n.mo31810P(1857518888);
                    strM6520s = C4303q.m6520s(interfaceC25604n, R.string.library_pin_go_to_song_action);
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31804J();
                    str = strM6520s;
                    break;
                case 2:
                    interfaceC25604n.mo31810P(1857634177);
                    strM6520s = C4303q.m6520s(interfaceC25604n, R.string.library_pin_go_to_music_video_action);
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31804J();
                    str = strM6520s;
                    break;
                case 3:
                case 5:
                    interfaceC25604n.mo31810P(1857134023);
                    strM6520s = C4303q.m6520s(interfaceC25604n, R.string.library_pin_go_to_album_action);
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31804J();
                    str = strM6520s;
                    break;
                case 4:
                    interfaceC25604n.mo31810P(1857253156);
                    strM6520s = C4303q.m6520s(interfaceC25604n, R.string.library_pin_go_to_playlist_action);
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31804J();
                    str = strM6520s;
                    break;
                case 6:
                    interfaceC25604n.mo31810P(1857373126);
                    strM6520s = C4303q.m6520s(interfaceC25604n, R.string.library_pin_go_to_artist_action);
                    interfaceC25604n.mo31804J();
                    interfaceC25604n.mo31804J();
                    str = strM6520s;
                    break;
                default:
                    interfaceC25604n.mo31810P(1857745839);
                    interfaceC25604n.mo31804J();
                    mediaEntity.getContentType();
                    interfaceC25604n.mo31804J();
                    str = null;
                    break;
            }
        } else {
            interfaceC25604n.mo31810P(1857518888);
            strM6520s = C4303q.m6520s(interfaceC25604n, R.string.library_pin_go_to_song_action);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            str = strM6520s;
        }
        C15419c0 c15419c2 = new C15419c0(interfaceC4280iM8211v, str, 0L, C0938x.m1640n(interfaceC25604n).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
        interfaceC25604n.mo31810P(1633256812);
        final InterfaceC3945q interfaceC3945q2 = metricProvider;
        boolean zMo31809O4 = interfaceC25604n.mo31809O(interfaceC25617r0) | interfaceC25604n.mo31797C(libraryViewModel) | interfaceC25604n.mo31797C(mediaEntity) | interfaceC25604n.mo31809O(interfaceC21222a) | interfaceC25604n.mo31797C(interfaceC3945q2);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        if (zMo31809O4 || objMo31795A7 == obj4) {
            libraryViewModel2 = libraryViewModel;
            mediaEntity2 = mediaEntity;
            bVar = null;
            obj = new InterfaceC21222a() { // from class: com.apple.android.music.library3.librarypin.f
                /* JADX WARN: Code duplicated, block: B:13:0x0036  */
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    String str2;
                    interfaceC25617r0.mo31949f(3);
                    MediaEntity mediaEntity3 = mediaEntity2;
                    libraryViewModel2.updatePinItemAction(mediaEntity3, 3);
                    interfaceC21222a.invoke();
                    int contentType2 = mediaEntity3.getContentType();
                    Method enclosingMethod3 = C13018p.class.getEnclosingMethod();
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
                    C13332c.m16937h(interfaceC3945q2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, C0001b.m5e("SetPinActionGoTo", str2), null, null, C11663e.m15923x0(mediaEntity3.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(obj);
        } else {
            obj = objMo31795A7;
            libraryViewModel2 = libraryViewModel;
            mediaEntity2 = mediaEntity;
            bVar = null;
        }
        interfaceC25604n.mo31804J();
        arrayList2.add(new C15410Z("go_to_entity_page_action", c15406x2, c15419c2, (InterfaceC21222a) obj, 3));
        C15406X c15406x3 = new C15406X(Integer.valueOf(R.drawable.ic_actionsheet_playnext), null, null, null, C0938x.m1639m(interfaceC25604n).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        C15419c0 c15419c3 = new C15419c0(C5589f1.m8211v(aVar, bVar, 3), C4303q.m6520s(interfaceC25604n, R.string.play_button), 0L, C0938x.m1640n(interfaceC25604n).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
        interfaceC25604n.mo31810P(1633308408);
        boolean zMo31809O5 = interfaceC25604n.mo31809O(interfaceC25617r0) | interfaceC25604n.mo31797C(libraryViewModel2) | interfaceC25604n.mo31797C(mediaEntity2) | interfaceC25604n.mo31809O(interfaceC21222a) | interfaceC25604n.mo31797C(interfaceC3945q2);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31809O5 || objMo31795A8 == obj4) {
            Object obj5 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.librarypin.g
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC25617r0.mo31949f(1);
                    MediaEntity mediaEntity3 = mediaEntity2;
                    libraryViewModel2.updatePinItemAction(mediaEntity3, 1);
                    interfaceC21222a.invoke();
                    C13332c.m16937h(interfaceC3945q2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "SetPinActionPlay", null, null, C11663e.m15923x0(mediaEntity3.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(obj5);
            objMo31795A8 = obj5;
        }
        interfaceC25604n.mo31804J();
        arrayList2.add(new C15410Z("play_action", c15406x3, c15419c3, (InterfaceC21222a) objMo31795A8, 1));
        if (LibraryPinKt.m16716f(mediaEntity2)) {
            C15406X c15406x4 = new C15406X(Integer.valueOf(R.drawable.ic_actionsheet_playnext), null, null, null, C0938x.m1639m(interfaceC25604n).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C15419c0 c15419c4 = new C15419c0(C5589f1.m8211v(aVar, null, 3), C4303q.m6520s(interfaceC25604n, R.string.shuffle), 0L, C0938x.m1640n(interfaceC25604n).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
            interfaceC25604n.mo31810P(1633359847);
            boolean zMo31809O6 = interfaceC25604n.mo31809O(interfaceC25617r0) | interfaceC25604n.mo31797C(libraryViewModel2) | interfaceC25604n.mo31797C(mediaEntity2) | interfaceC25604n.mo31809O(interfaceC21222a) | interfaceC25604n.mo31797C(interfaceC3945q2);
            Object objMo31795A9 = interfaceC25604n.mo31795A();
            if (zMo31809O6 || objMo31795A9 == r1) {
                obj3 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.librarypin.h
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC25617r0.mo31949f(2);
                        MediaEntity mediaEntity3 = mediaEntity2;
                        libraryViewModel2.updatePinItemAction(mediaEntity3, 2);
                        interfaceC21222a.invoke();
                        C13332c.m16937h(interfaceC3945q2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SELECT, "SetPinActionShuffle", null, null, C11663e.m15923x0(mediaEntity3.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(obj3);
            } else {
                obj3 = objMo31795A9;
            }
            interfaceC25604n.mo31804J();
            arrayList2.add(new C15410Z("shuffle_action", c15406x4, c15419c4, (InterfaceC21222a) obj3, 2));
        } else {
            interfaceC3945q2 = interfaceC3945q2;
        }
        Object objM14392v = C10076o.m14392v(new C15381K(arrayList2, true, interfaceC25617r0.mo31950p(), c15410z));
        interfaceC25604n.mo31804J();
        ArrayList arrayList3 = new ArrayList();
        C15406X c15406x5 = new C15406X(Integer.valueOf(R.drawable.actionsheet_handtap), null, null, null, C0938x.m1639m(interfaceC25604n).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        C15419c0 c15419c5 = new C15419c0(C5589f1.m8211v(aVar, null, 3), C4303q.m6520s(interfaceC25604n, R.string.library_pin_action_title), 0L, C0938x.m1640n(interfaceC25604n).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
        interfaceC25604n.mo31810P(-766141314);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(objM14392v) | interfaceC25604n.mo31797C(c15417b1) | interfaceC25604n.mo31809O(onShowSubMenu);
        Object objMo31795A10 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A10 == r1) {
            objMo31795A10 = new C6162v4(objM14392v, c15417b1, onShowSubMenu, 1);
            interfaceC25604n.mo31830t(objMo31795A10);
        }
        interfaceC25604n.mo31804J();
        arrayList3.add(new C15410Z("pin_actions_main_item", c15406x5, c15419c5, (InterfaceC21222a) objMo31795A10, 0));
        final LibraryState currentLibraryState = libraryViewModel.getCurrentLibraryState();
        interfaceC25604n.mo31810P(2131191675);
        final Context context4 = (Context) interfaceC25604n.mo31835y(c25519e1);
        ArrayList arrayList4 = new ArrayList();
        C15406X c15406x6 = new C15406X(Integer.valueOf(R.drawable.actionsheet_play), null, null, null, ((C9916a) interfaceC25604n.mo31835y(c25519e3)).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        C15419c0 c15419c6 = new C15419c0(C5589f1.m8211v(aVar, null, 3), C4303q.m6520s(interfaceC25604n, R.string.library_pin_play_action), 0L, ((C9922g) interfaceC25604n.mo31835y(c25519e2)).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
        interfaceC25604n.mo31810P(1067575020);
        boolean zMo31809O7 = interfaceC25604n.mo31809O(interfaceC21222a) | interfaceC25604n.mo31797C(mediaEntity2) | interfaceC25604n.mo31797C(context4) | interfaceC25604n.mo31809O(currentLibraryState) | interfaceC25604n.mo31797C(c11950t0);
        Object objMo31795A11 = interfaceC25604n.mo31795A();
        if (zMo31809O7 || objMo31795A11 == r1) {
            Object obj6 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.librarypin.a
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    onDismissModalBottomSheet.invoke();
                    MediaEntity mediaEntity3 = mediaEntity2;
                    Context context5 = context4;
                    C19981l.m26525g(context5, "context");
                    if (mediaEntity3.getContentType() == 1 || mediaEntity3.getContentType() == 36 || mediaEntity3.getContentType() == 2) {
                        Bundle bundleM2291d = C1361g.m2291d("playActivityFeatureNameSuffix", "pins");
                        C11950t0 c11950t1 = c11950t0;
                        if (c11950t1 != null) {
                            c11950t1.mo2719j(mediaEntity3, new View(context5), 0, bundleM2291d);
                        }
                    } else {
                        CollectionItemView collectionItemView = mediaEntity3.toCollectionItemView(null);
                        int contentType2 = mediaEntity3.getContentType();
                        LibraryState libraryState = currentLibraryState;
                        if (contentType2 == 6) {
                            LibraryPinKt.m16718h(collectionItemView, false, context5, libraryState);
                        } else {
                            C1355a c1355aM16713c = LibraryPinKt.m16713c(libraryState);
                            float f12 = C13014l.f45942a;
                            C13606L0.m17219N(collectionItemView, c1355aM16713c, context5, false, "library / pins");
                        }
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC21222a = onDismissModalBottomSheet;
            context = context4;
            interfaceC25604n.mo31830t(obj6);
            objMo31795A11 = obj6;
        } else {
            context = context4;
        }
        interfaceC25604n.mo31804J();
        arrayList4.add(new C15410Z("play_item_id", c15406x6, c15419c6, (InterfaceC21222a) objMo31795A11, 0));
        if (LibraryPinKt.m16716f(mediaEntity2)) {
            C15406X c15406x7 = new C15406X(Integer.valueOf(R.drawable.actionsheet_shuffle), null, null, null, ((C9916a) interfaceC25604n.mo31835y(c25519e3)).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C15419c0 c15419c7 = new C15419c0(C5589f1.m8211v(aVar, null, 3), C4303q.m6520s(interfaceC25604n, R.string.library_pin_shuffle_action), 0L, ((C9922g) interfaceC25604n.mo31835y(c25519e2)).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
            interfaceC25604n.mo31810P(1067611868);
            boolean zMo31809O8 = interfaceC25604n.mo31809O(interfaceC21222a) | interfaceC25604n.mo31797C(mediaEntity2) | interfaceC25604n.mo31797C(context) | interfaceC25604n.mo31809O(currentLibraryState);
            Object objMo31795A12 = interfaceC25604n.mo31795A();
            if (zMo31809O8 || objMo31795A12 == r1) {
                objMo31795A12 = new C13004b(interfaceC21222a, mediaEntity2, context, currentLibraryState);
                interfaceC25604n.mo31830t(objMo31795A12);
            }
            interfaceC25604n.mo31804J();
            arrayList4.add(new C15410Z("shuffle_item_id", c15406x7, c15419c7, (InterfaceC21222a) objMo31795A12, 0));
        }
        C15381K c15381k = new C15381K(14, arrayList4);
        interfaceC25604n.mo31804J();
        LibraryState currentLibraryState2 = libraryViewModel.getCurrentLibraryState();
        interfaceC25604n.mo31810P(2039242990);
        final Context context5 = (Context) interfaceC25604n.mo31835y(c25519e1);
        ArrayList arrayList5 = new ArrayList();
        if (mediaEntity2.getContentType() != 6) {
            Integer numValueOf2 = Integer.valueOf(R.drawable.ic_actionsheet_playnext);
            long j11 = ((C9916a) interfaceC25604n.mo31835y(c25519e3)).f36216z;
            float f12 = C15375H.f52053a;
            C15406X c15406x8 = new C15406X(numValueOf2, null, null, null, j11, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C15419c0 c15419c8 = new C15419c0(C5589f1.m8211v(aVar, null, 3), C4303q.m6520s(interfaceC25604n, R.string.play_next), 0L, ((C9922g) interfaceC25604n.mo31835y(c25519e2)).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
            interfaceC25604n.mo31810P(-1132985932);
            final LibraryState libraryState = currentLibraryState2;
            boolean zMo31797C3 = interfaceC25604n.mo31797C(mediaEntity2) | interfaceC25604n.mo31797C(context5) | interfaceC25604n.mo31809O(libraryState) | interfaceC25604n.mo31797C(interfaceC3945q2) | interfaceC25604n.mo31809O(interfaceC21222a);
            Object objMo31795A13 = interfaceC25604n.mo31795A();
            if (zMo31797C3 || objMo31795A13 == r1) {
                final InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                final MediaEntity mediaEntity3 = mediaEntity2;
                interfaceC3945q = interfaceC3945q2;
                obj2 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.librarypin.d
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        MediaEntity mediaEntity4 = mediaEntity3;
                        C13606L0.m17208C(MediaEntity.toCollectionItemView$default(mediaEntity4, null, 1, null), context5, LibraryPinKt.m16713c(libraryState), 2, null);
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY_NEXT, mediaEntity4.getId(), null, null, C11663e.m15923x0(mediaEntity4.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                        interfaceC21222a2.invoke();
                        return Unit.f64582a;
                    }
                };
                mediaEntity2 = mediaEntity3;
                libraryState = libraryState;
                interfaceC21222a = interfaceC21222a2;
                context2 = context5;
                interfaceC25604n.mo31830t(obj2);
            } else {
                obj2 = objMo31795A13;
                context2 = context5;
                interfaceC3945q = interfaceC3945q2;
            }
            interfaceC25604n.mo31804J();
            arrayList5.add(new C15410Z("play_next", c15406x8, c15419c8, (InterfaceC21222a) obj2, 0));
            C15406X c15406x9 = new C15406X(Integer.valueOf(R.drawable.ic_actionsheet_add_to_queue), null, null, null, ((C9916a) interfaceC25604n.mo31835y(c25519e3)).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
            C15419c0 c15419c9 = new C15419c0(C5589f1.m8211v(aVar, null, 3), C4303q.m6520s(interfaceC25604n, R.string.library_pin_play_after_action), 0L, ((C9922g) interfaceC25604n.mo31835y(c25519e2)).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
            interfaceC25604n.mo31810P(-1132933563);
            boolean zMo31797C4 = interfaceC25604n.mo31797C(mediaEntity2) | interfaceC25604n.mo31797C(context2) | interfaceC25604n.mo31809O(libraryState) | interfaceC25604n.mo31797C(interfaceC3945q) | interfaceC25604n.mo31809O(interfaceC21222a);
            Object objMo31795A14 = interfaceC25604n.mo31795A();
            if (zMo31797C4 || objMo31795A14 == r1) {
                final InterfaceC21222a interfaceC21222a3 = interfaceC21222a;
                final LibraryState libraryState2 = libraryState;
                final MediaEntity mediaEntity4 = mediaEntity2;
                final Context context6 = context2;
                Object obj7 = new InterfaceC21222a() { // from class: com.apple.android.music.library3.librarypin.e
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        MediaEntity mediaEntity5 = mediaEntity4;
                        C13606L0.m17227b(LibraryPinKt.m16713c(libraryState2), context6, MediaEntity.toCollectionItemView$default(mediaEntity5, null, 1, null));
                        C13332c.m16937h(interfaceC3945q, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.PLAY_AFTER, mediaEntity5.getId(), null, null, C11663e.m15923x0(mediaEntity5.getContentType()), null, EnumC13331b.ACTION_CONTEXT_CONTEXTUAL_ACTION, null, 640);
                        interfaceC21222a3.invoke();
                        return Unit.f64582a;
                    }
                };
                mediaEntity2 = mediaEntity4;
                interfaceC21222a = interfaceC21222a3;
                interfaceC25604n.mo31830t(obj7);
                objMo31795A14 = obj7;
            }
            interfaceC25604n.mo31804J();
            arrayList5.add(new C15410Z("play_after", c15406x9, c15419c9, (InterfaceC21222a) objMo31795A14, 0));
        }
        C15381K c15381k2 = new C15381K(12, arrayList5);
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(-1984500767);
        ArrayList arrayList6 = new ArrayList();
        C15406X c15406x10 = new C15406X(Integer.valueOf(R.drawable.actionsheet_pinslash), null, null, null, ((C9916a) interfaceC25604n.mo31835y(c25519e3)).f36216z, f11, 0.0f, null, null, false, null, null, null, 1048526);
        InterfaceC4280i interfaceC4280iM8211v2 = C5589f1.m8211v(aVar, null, 3);
        interfaceC25604n.mo31810P(1452097552);
        int contentType2 = mediaEntity2.getContentType();
        if (contentType2 != 36) {
            switch (contentType2) {
                case 1:
                    i11 = 356478385;
                    i12 = R.string.unpin_song;
                    strM1026b = C0532k.m1026b(interfaceC25604n, i11, i12, interfaceC25604n);
                    break;
                case 2:
                    i11 = 356480498;
                    i12 = R.string.unpin_video;
                    strM1026b = C0532k.m1026b(interfaceC25604n, i11, i12, interfaceC25604n);
                    break;
                case 3:
                case 5:
                    i11 = 356472978;
                    i12 = R.string.unpin_album;
                    strM1026b = C0532k.m1026b(interfaceC25604n, i11, i12, interfaceC25604n);
                    break;
                case 4:
                    i11 = 356475221;
                    i12 = R.string.unpin_playlist;
                    strM1026b = C0532k.m1026b(interfaceC25604n, i11, i12, interfaceC25604n);
                    break;
                case 6:
                    i11 = 356469747;
                    i12 = R.string.unpin_artist;
                    strM1026b = C0532k.m1026b(interfaceC25604n, i11, i12, interfaceC25604n);
                    break;
                default:
                    interfaceC25604n.mo31810P(-1833954865);
                    interfaceC25604n.mo31804J();
                    strM1026b = null;
                    break;
            }
        } else {
            i11 = 356478385;
            i12 = R.string.unpin_song;
            strM1026b = C0532k.m1026b(interfaceC25604n, i11, i12, interfaceC25604n);
        }
        interfaceC25604n.mo31804J();
        C15419c0 c15419c10 = new C15419c0(interfaceC4280iM8211v2, strM1026b, 0L, ((C9922g) interfaceC25604n.mo31835y(c25519e2)).f36258l.m24823d(interfaceC25604n), 0, C13449BR.displayTextTitle);
        interfaceC25604n.mo31810P(48936114);
        boolean zMo31809O9 = interfaceC25604n.mo31809O(interfaceC21222a) | interfaceC25604n.mo31809O(onUnpinItem) | interfaceC25604n.mo31797C(mediaEntity2);
        Object objMo31795A15 = interfaceC25604n.mo31795A();
        if (zMo31809O9 || objMo31795A15 == r1) {
            objMo31795A15 = new C13005c(interfaceC21222a, onUnpinItem, mediaEntity2);
            interfaceC25604n.mo31830t(objMo31795A15);
        }
        interfaceC25604n.mo31804J();
        arrayList6.add(new C15410Z("unpin_item", c15406x10, c15419c10, (InterfaceC21222a) objMo31795A15, 0));
        C15381K c15381k3 = new C15381K(14, arrayList6);
        interfaceC25604n.mo31804J();
        arrayList.add(c15381k);
        arrayList.add(c15381k2);
        arrayList.add(new C15381K(12, arrayList3));
        arrayList.add(c15381k3);
        C15390O0 c15390o0 = new C15390O0(C10085x.f36819a, new C15477y0(arrayList), (InterfaceC4280i) null, c15417b1, 20);
        interfaceC25604n.mo31804J();
        return c15390o0;
    }
}
