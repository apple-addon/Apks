package p927w7;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.PlaylistEditViewModel;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.p586ui.modal.C15383L;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p100Ec.C1058a;
import p118F9.C1365k;
import p195J3.C2495e;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5625r1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p397T.C6218a;
import p424U5.C6643d;
import p424U5.C6648i;
import p438V0.C7017y;
import p518Z0.AbstractC8041c;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9923h;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p828q7.C21866j;
import p865s3.AbstractC23015a;
import p876t3.C23264a;
import p876t3.C23265b;
import p888u1.C23398c;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p921w1.C24281v;
import p970y7.C25304O;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: w7.o0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C24375o0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m30555a(final C21866j playlistAudioPreviewState, final List dataList, int i10, final boolean z10, InterfaceC25604n interfaceC25604n, final int i11) {
        final int i12;
        Context context;
        InterfaceC4280i.a aVar;
        C4276e.a aVar2;
        C3932d c3932d;
        PlaylistEditViewModel playlistEditViewModel;
        boolean z11;
        String title;
        boolean z12;
        MediaEntity mediaEntity;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.d dVar;
        InterfaceC4280i.a aVar3;
        boolean z13;
        char c10;
        C25613q c25613q;
        boolean z14;
        String subtitle;
        C19981l.m26525g(playlistAudioPreviewState, "playlistAudioPreviewState");
        C19981l.m26525g(dataList, "dataList");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-633747951);
        int iMo31812b = c25613qMo31819i.mo31812b();
        int i13 = (c25613qMo31819i.mo31797C(playlistAudioPreviewState) ? 4 : 2) | i11 | (c25613qMo31819i.mo31797C(dataList) ? 32 : 16) | C13449BR.showDescription | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i13 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            i12 = i10;
        } else {
            C3932d f27290a = ((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i)).getF27290a();
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            PlaylistEditViewModel playlistEditViewModel2 = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            Context context2 = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            InterfaceC4280i.a aVar4 = InterfaceC4280i.a.f14547a;
            int i14 = 6;
            InterfaceC4280i interfaceC4280iM8212w = C5589f1.m8212w(C5589f1.m8194e(aVar4, 1.0f), null, 3);
            float f10 = C15383L.f52095j;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8212w, 0.0f, 0.0f, 0.0f, f10, 7);
            boolean z15 = true;
            C5584e.l lVar = C5584e.f18974c;
            int i15 = i13;
            C4276e.a aVar5 = InterfaceC4274c.a.f14532m;
            Context context3 = context2;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar5, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar6 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar6);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            PlaylistEditViewModel playlistEditViewModel3 = playlistEditViewModel2;
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(769135164);
            if (dataList.isEmpty()) {
                c25613qMo31819i.mo31824n(iMo31812b);
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p(dataList, z10, i11) { // from class: w7.j0

                        /* JADX INFO: renamed from: b */
                        public final /* synthetic */ List f82330b;

                        /* JADX INFO: renamed from: c */
                        public final /* synthetic */ boolean f82331c;

                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(1);
                            boolean z16 = this.f82331c;
                            C24375o0.m30555a(this.f82329a, this.f82330b, 5, z16, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            m30556b(z10, c25613qMo31819i, (i15 >> 9) & 14);
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8212w(C5589f1.m8194e(aVar4, 1.0f), null, 3), C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0.05f), C8365h.m10884a(C15383L.f52094i));
            float f11 = f10 - C15383L.f52089d;
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(interfaceC4280iM4886b, 0.0f, f11, 0.0f, f11, 5);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar5, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar6);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(229683672);
            Iterator it = dataList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C10076o.m14396z();
                    throw null;
                }
                C24377p0 c24377p0 = (C24377p0) next;
                c25613qMo31819i.mo31810P(229685456);
                if (i16 < 5) {
                    StringBuilder sb2 = new StringBuilder();
                    MediaEntity mediaEntity2 = c24377p0.f82365a;
                    if (mediaEntity2 == null || (title = mediaEntity2.getTitle()) == null) {
                        title = "";
                    }
                    sb2.append(title);
                    MediaEntity mediaEntity3 = c24377p0.f82365a;
                    if (mediaEntity3 != null && (subtitle = mediaEntity3.getSubtitle()) != null) {
                        sb2.append(", ");
                        sb2.append(subtitle);
                        Unit unit = Unit.f64582a;
                    }
                    String string = sb2.toString();
                    InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8211v(C5589f1.m8194e(aVar4, 1.0f), null, 3), C15383L.f52095j, C15383L.f52089d);
                    c25613qMo31819i.mo31810P(567533718);
                    boolean zMo31809O = c25613qMo31819i.mo31809O(string);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                    if (zMo31809O || objMo31795A == c26305a) {
                        z12 = z15;
                        objMo31795A = new C6643d(string, z12 ? 1 : 0);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    } else {
                        z12 = z15;
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8149g, z12, (InterfaceC21233l) objMo31795A);
                    C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                    C4276e.a aVar7 = aVar5;
                    int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM30493b, c25613qMo31819i);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar8 = InterfaceC21000g.a.f68441b;
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar8);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar3 = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(c5574a1M8172a, cVar3, c25613qMo31819i);
                    InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar2);
                    InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(c25613qMo31819i, c26255a2);
                    InterfaceC21000g.a.d dVar3 = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c3, dVar3, c25613qMo31819i);
                    c25613qMo31819i.mo31810P(584009197);
                    if (mediaEntity3 == null) {
                        cVar = cVar3;
                        dVar = dVar3;
                        aVar3 = aVar4;
                        z13 = false;
                        mediaEntity = mediaEntity3;
                    } else {
                        mediaEntity = mediaEntity3;
                        cVar = cVar3;
                        dVar = dVar3;
                        aVar3 = aVar4;
                        z13 = false;
                        C25304O.m31370a(new C5625r1(), mediaEntity, playlistAudioPreviewState, null, null, c25613qMo31819i, ((i15 << 6) & 896) | 27648);
                        Unit unit2 = Unit.f64582a;
                    }
                    c25613qMo31819i.m31917Y(z13);
                    InterfaceC4280i.a aVar9 = aVar3;
                    InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar9, 1.0f);
                    final int i18 = i16;
                    if (1.0f <= 0.0d) {
                        C6218a.m8500a("invalid weight; must be greater than zero");
                    }
                    InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8194e.mo6436d1(new C5642x0(1.0f, true));
                    float f12 = 12;
                    InterfaceC4280i interfaceC4280iMo6436d2 = C5550O0.m8152j(interfaceC4280iMo6436d1, f12, 0.0f, f12, 0.0f, 10).mo6436d1(new C5625r1());
                    aVar2 = aVar7;
                    C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18974c, aVar2, c25613qMo31819i, 0);
                    int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iMo6436d2, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar8);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a3, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T4, eVar2, c25613qMo31819i);
                    C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
                    C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
                    String title2 = mediaEntity != null ? mediaEntity.getTitle() : null;
                    c25613qMo31819i.mo31810P(-1137098180);
                    if (title2 == null) {
                        c25613q = c25613qMo31819i;
                        c10 = 2048;
                    } else {
                        C25613q c25613q2 = c25613qMo31819i;
                        c10 = 2048;
                        C23995S5.m30325b(title2, null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36263q.m24823d(c25613qMo31819i), c25613q2, 0, 24960, 110586);
                        c25613q = c25613q2;
                        Unit unit3 = Unit.f64582a;
                    }
                    c25613q.m31917Y(false);
                    String subtitle2 = mediaEntity != null ? mediaEntity.getSubtitle() : null;
                    c25613q.mo31810P(-1137080944);
                    if (subtitle2 != null) {
                        C23995S5.m30325b(subtitle2, null, C9923h.f36347u0, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613q), c25613q, C13449BR.showDescription, 24576, 114682);
                        Unit unit4 = Unit.f64582a;
                    }
                    c25613q.m31917Y(false);
                    c25613q.m31917Y(true);
                    AbstractC8041c abstractC8041cM29691a = C23398c.m29691a(R.drawable.playlist_editing_anthem_suggested_plus, c25613q, i14);
                    InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8212w(aVar9, null, 3).mo6436d1(new C5625r1()), C8365h.f29043a);
                    c25613q.mo31810P(584082646);
                    final PlaylistEditViewModel playlistEditViewModel4 = playlistEditViewModel3;
                    boolean zMo31797C = ((i15 & 7168) == c10) | c25613q.mo31797C(playlistEditViewModel4) | c25613q.mo31815e(i18);
                    Object objMo31795A2 = c25613q.mo31795A();
                    if (zMo31797C || objMo31795A2 == c26305a) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: w7.k0
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                if (z10) {
                                    playlistEditViewModel4.onSuggestedSongClicked(i18);
                                }
                                return Unit.f64582a;
                            }
                        };
                        c25613q.mo31830t(objMo31795A2);
                    }
                    c25613q.m31917Y(false);
                    C3932d c3932d2 = f27290a;
                    aVar = aVar9;
                    context = context3;
                    C25613q c25613q3 = c25613q;
                    playlistEditViewModel = playlistEditViewModel4;
                    i14 = 6;
                    C23984R1.m30321b(abstractC8041cM29691a, C2495e.m3980a(context.getString(R.string.add_to_playlist), " ", string), C2980U.m4801c(interfaceC4280iM5179f, false, null, null, (InterfaceC21222a) objMo31795A2, 15), ((C9916a) c25613q.mo31835y(C5068n.f17225d)).f36202l, c25613q3, 8, 0);
                    c25613qMo31819i = c25613q3;
                    c25613qMo31819i.mo31810P(584098827);
                    if (mediaEntity == null) {
                        c3932d = c3932d2;
                        z14 = false;
                    } else {
                        String id2 = mediaEntity.getId();
                        c25613qMo31819i.mo31810P(-1137036632);
                        c3932d = c3932d2;
                        boolean zMo31797C2 = c25613qMo31819i.mo31797C(mediaEntity) | c25613qMo31819i.mo31797C(c3932d);
                        Object objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2 || objMo31795A3 == c26305a) {
                            objMo31795A3 = new C6648i(mediaEntity, 2, c3932d);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        z14 = false;
                        c25613qMo31819i.m31917Y(false);
                        C25555V.m31750c(id2, (InterfaceC21233l) objMo31795A3, c25613qMo31819i);
                        Unit unit5 = Unit.f64582a;
                    }
                    z11 = true;
                    C1365k.m2303g(c25613qMo31819i, z14, true, z14);
                } else {
                    context = context3;
                    aVar = aVar4;
                    it = it;
                    aVar2 = aVar5;
                    c3932d = f27290a;
                    i15 = i15;
                    playlistEditViewModel = playlistEditViewModel3;
                    z11 = z15;
                    c25613qMo31819i.m31917Y(false);
                }
                context3 = context;
                i15 = i15;
                f27290a = c3932d;
                aVar5 = aVar2;
                z15 = z11;
                i16 = i17;
                aVar4 = aVar;
                it = it;
                playlistEditViewModel3 = playlistEditViewModel;
            }
            boolean z16 = z15;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z16);
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z16);
            i12 = 5;
        }
        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p(dataList, i12, z10, i11) { // from class: w7.l0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ List f82340b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ int f82341c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f82342d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    int i19 = this.f82341c;
                    boolean z17 = this.f82342d;
                    C24375o0.m30555a(this.f82339a, this.f82340b, i19, z17, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m30556b(boolean z10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        final boolean z11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1640651336);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            z11 = z10;
        } else {
            InterfaceC9169g0 interfaceC9169g0M29555a = C23264a.m29555a(c25613qMo31819i);
            if (interfaceC9169g0M29555a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            final PlaylistEditViewModel playlistEditViewModel = (PlaylistEditViewModel) C23265b.m29556a(C19965G.f64588a.mo26494b(PlaylistEditViewModel.class), interfaceC9169g0M29555a, interfaceC9169g0M29555a instanceof InterfaceC9183q ? ((InterfaceC9183q) interfaceC9169g0M29555a).getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b, c25613qMo31819i);
            Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), 0.0f, 0.0f, 16, 10, 3);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C3932d f27290a = ((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i)).getF27290a();
            ArrayList arrayList = new ArrayList();
            int i12 = i11;
            ArrayList arrayList2 = new ArrayList(1);
            if (f27290a != null) {
                C3931c c3931c = new C3931c();
                new ArrayList();
                c3931c.f13379a = "SuggestedSongs";
                c3931c.f13380b = 0;
                c3931c.f13381c = "Shelf";
                c3931c.f13382d = null;
                c3931c.f13383e = 0;
                c3931c.f13384f = arrayList;
                c3931c.f13385g = null;
                c3931c.f13387i = null;
                c3931c.f13388j = null;
                c3931c.f13392n = null;
                c3931c.f13393o = null;
                c3931c.f13389k = arrayList2;
                c3931c.f13394p = null;
                c3931c.f13395q = null;
                c3931c.f13396r = false;
                c3931c.f13397s = false;
                c3931c.f13390l = null;
                c3931c.f13391m = null;
                c3931c.f13386h = null;
                c3931c.f13398t = null;
                f27290a.m6038k(c3931c, null);
            }
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8194e.mo6436d1(new C5642x0(1.0f, true)).mo6436d1(new C5625r1());
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            float f10 = C15383L.f52091f;
            InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(aVar, 0.0f, f10, 0.0f, 0.0f, 13);
            c25613qMo31819i.mo31810P(665556868);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C1058a(4);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8152j2, false, (InterfaceC21233l) objMo31795A);
            String string = context.getString(R.string.suggested_songs_section_title);
            C19981l.m26524f(string, "getString(...)");
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36267u.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(string, interfaceC4280iM30493b, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36164D, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131064);
            InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(aVar, 0.0f, 3, 0.0f, 0.0f, 13);
            String string2 = context.getString(R.string.suggested_songs_section_subtittle);
            C19981l.m26524f(string2, "getString(...)");
            C23995S5.m30325b(string2, interfaceC4280iM8152j3, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36166F, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 131064);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.m31917Y(true);
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5550O0.m8152j(aVar, 0.0f, f10, 0.0f, 0.0f, 13).mo6436d1(new C5625r1()), C8365h.f29043a);
            c25613qMo31819i.mo31810P(-1160912256);
            boolean zMo31797C = ((i12 & 14) == 4) | c25613qMo31819i.mo31797C(playlistEditViewModel);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                z11 = z10;
                objMo31795A2 = new InterfaceC21222a() { // from class: w7.m0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (z11) {
                            playlistEditViewModel.getSuggestedSongs(true);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                z11 = z10;
            }
            c25613qMo31819i.m31917Y(false);
            C23984R1.m30321b(C23398c.m29691a(R.drawable.playlist_editing_anthem_suggested_refresh, c25613qMo31819i, 6), context.getString(R.string.accessibility_refresh_suggestions), C2980U.m4801c(interfaceC4280iM5179f, false, null, null, (InterfaceC21222a) objMo31795A2, 15), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36202l, c25613qMo31819i, 8, 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: w7.n0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C24375o0.m30556b(z11, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
