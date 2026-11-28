package p529Zb;

import ai.C8541r;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10077p;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.LinkMediaEntity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p155H4.C1894b;
import p212K.C2980U;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p438V0.C7017y;
import p449Vb.C7091D;
import p449Vb.C7104J0;
import p449Vb.C7107L;
import p449Vb.C7123b;
import p449Vb.C7168x0;
import p466W8.EnumC7427d;
import p539a0.C8365h;
import p592d1.InterfaceC18030a;
import p658gc.C18715d;
import p795oa.C21151g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p829q8.C21972G0;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Zb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C8267n implements InterfaceC8260g {

    /* JADX INFO: renamed from: Zb.n$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.ui.lockupfactory.MixedContentLockupFactory$Lockup$2$1", m24904f = "MixedContentLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f28713a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ MediaEntity f28714b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C8267n f28715c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f28716d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C3932d f28717e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, C8267n c8267n, int i10, C3932d c3932d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28713a = str;
            this.f28714b = mediaEntity;
            this.f28715c = c8267n;
            this.f28716d = i10;
            this.f28717e = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f28713a, this.f28714b, this.f28715c, this.f28716d, this.f28717e, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f28714b;
            String id2 = mediaEntity.getId();
            this.f28715c.getClass();
            String str = mediaEntity instanceof LinkMediaEntity ? OfferKt.LINK_OFFER : "ShelfItem";
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            int i10 = this.f28716d;
            String str2 = this.f28713a;
            C5054I.m7347c(id2, i10, str, contentType, kind, title, str2, str2, false, null, this.f28717e, null, null, 6656);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0233 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:103:0x0241 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0257  */
    /* JADX WARN: Code duplicated, block: B:108:0x025d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0262  */
    /* JADX WARN: Code duplicated, block: B:112:0x026b  */
    /* JADX WARN: Code duplicated, block: B:119:0x0282 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:120:0x0287  */
    /* JADX WARN: Code duplicated, block: B:122:0x028d  */
    /* JADX WARN: Code duplicated, block: B:124:0x0293  */
    /* JADX WARN: Code duplicated, block: B:125:0x029e  */
    /* JADX WARN: Code duplicated, block: B:127:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:141:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:144:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:146:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:152:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:156:0x0306  */
    /* JADX WARN: Code duplicated, block: B:158:0x030c A[PHI: r37
      0x030c: PHI (r37v3 java.lang.String) = (r37v1 java.lang.String), (r37v4 java.lang.String) binds: [B:157:0x030a, B:155:0x0303] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:159:0x030f  */
    /* JADX WARN: Code duplicated, block: B:162:0x031d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:163:0x031f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0449  */
    /* JADX WARN: Code duplicated, block: B:183:0x0452 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0458  */
    /* JADX WARN: Code duplicated, block: B:188:0x045d  */
    /* JADX WARN: Code duplicated, block: B:191:0x046b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0474  */
    /* JADX WARN: Code duplicated, block: B:197:0x047a A[PHI: r2
      0x047a: PHI (r2v27 Zb.n) = (r2v24 Zb.n), (r2v28 Zb.n) binds: [B:196:0x0478, B:192:0x0471] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:198:0x047d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0488  */
    /* JADX WARN: Code duplicated, block: B:203:0x048e  */
    /* JADX WARN: Code duplicated, block: B:209:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:211:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x010f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0115 A[PHI: r21
      0x0115: PHI (r21v6 boolean) = (r21v2 boolean), (r21v7 boolean) binds: [B:46:0x0113, B:44:0x010c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:53:0x0137  */
    /* JADX WARN: Code duplicated, block: B:57:0x0141 A[PHI: r28
      0x0141: PHI (r28v2 boolean) = (r28v0 boolean), (r28v4 boolean) binds: [B:56:0x013f, B:54:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0144  */
    /* JADX WARN: Code duplicated, block: B:61:0x014e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:68:0x018e A[LOOP:0: B:66:0x0188->B:68:0x018e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:71:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:74:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x0201  */
    /* JADX WARN: Code duplicated, block: B:92:0x0210  */
    /* JADX WARN: Code duplicated, block: B:95:0x0220  */
    /* JADX WARN: Code duplicated, block: B:98:0x022f  */
    @Override // p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, final int i10, final List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        int i12;
        boolean z12;
        int i13;
        boolean zMo31797C;
        Object objMo31795A;
        boolean zMo31809O;
        boolean z13;
        boolean z14;
        boolean zMo31797C2;
        int i14;
        boolean z15;
        boolean z16;
        boolean z17;
        Object obj;
        final int i15;
        InterfaceC4280i interfaceC4280iM4802d;
        ArrayList arrayList;
        Iterator<T> it;
        Set setM14433R0;
        Type type;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean zM26521c;
        String title;
        String subtitle;
        String subtitle2;
        String str2;
        boolean z23;
        boolean zMo31797C3;
        Object objMo31795A2;
        int i16;
        int i17;
        InterfaceC25604n.a.C26305a c26305a;
        Attributes attributes;
        boolean zM26521c2;
        Attributes attributes2;
        EditorialNotes editorialNotes;
        Attributes attributes3;
        String streamingRadioSubType;
        Attributes attributes4;
        EditorialNotes editorialNotes2;
        MediaEntity mediaEntity;
        C3932d f27290a;
        boolean z24;
        MediaEntity mediaEntity2;
        C8267n c8267n;
        boolean z25;
        boolean zMo31797C4;
        Object objMo31795A3;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n2.mo31810P(-444150287);
        MediaEntity mediaEntity3 = entities.get(i10);
        final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n2.mo31835y(C21471o0.f69655l);
        final String type2 = mediaEntity3.getType();
        String artworkBGColor = mediaEntity3.getArtworkBGColor();
        C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
        interfaceC25604n2.mo31810P(-1931897904);
        Object objMo31795A4 = interfaceC25604n2.mo31795A();
        InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
        if (objMo31795A4 == c26305a2) {
            objMo31795A4 = C1894b.m3197b(interfaceC25604n2);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A4;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-1931904026);
        boolean zMo31797C5 = interfaceC25604n2.mo31797C(interfaceC18030a);
        int i18 = (i11 & 29360128) ^ 12582912;
        boolean z26 = true;
        if (i18 <= 8388608 || !interfaceC25604n2.mo31809O(onLongClicked)) {
            i12 = 29360128;
            if ((i11 & 12582912) != 8388608) {
                z12 = false;
            }
            boolean z27 = zMo31797C5 | z12;
            i13 = (i11 & 112) ^ 48;
            zMo31797C = z27 | ((i13 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities);
            objMo31795A = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A == c26305a2) {
                objMo31795A = new InterfaceC21222a() { // from class: Zb.h
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1931910167);
            zMo31809O = interfaceC25604n2.mo31809O(type2) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576);
            if (i13 > 32 || !interfaceC25604n2.mo31815e(i10)) {
                z13 = zMo31809O;
                if ((i11 & 48) != 32) {
                    z14 = false;
                }
                zMo31797C2 = z13 | z14 | interfaceC25604n2.mo31797C(entities);
                int i19 = i11 & 1879048192;
                i14 = i19 ^ C16311C.ENCODING_PCM_32BIT;
                if (i14 > 536870912 || !interfaceC25604n2.mo31809O(this)) {
                    z15 = zMo31797C2;
                    if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                        z16 = false;
                    }
                    z17 = z15 | z16;
                    Object objMo31795A5 = interfaceC25604n2.mo31795A();
                    if (!z17 || objMo31795A5 == c26305a2) {
                        obj = new InterfaceC21222a() { // from class: Zb.i
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                if (type2 != null) {
                                    Integer numValueOf = Integer.valueOf(i10);
                                    this.getClass();
                                    onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                                }
                                return Unit.f64582a;
                            }
                        };
                        i15 = i10;
                        interfaceC25604n2.mo31830t(obj);
                    } else {
                        obj = objMo31795A5;
                        i15 = i10;
                    }
                    interfaceC25604n2.mo31804J();
                    interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj, C13449BR.topBody);
                    List<? extends MediaEntity> list = entities;
                    arrayList = new ArrayList(C10077p.m14397A(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MediaEntity) it.next()).getType());
                    }
                    setM14433R0 = C10083v.m14433R0(arrayList);
                    type = Type.STATIONS;
                    if (setM14433R0.contains(type.getType()) || !setM14433R0.contains(Type.ALBUMS.getType())) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    if (setM14433R0.contains(type.getType()) || !setM14433R0.contains(Type.PLAYLISTS.getType())) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    if (setM14433R0.contains(Type.CURATORS.getType()) || !setM14433R0.contains(Type.APPLE_CURATORS.getType())) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    if (setM14433R0.contains(Type.ARTISTS.getType()) || !setM14433R0.contains(Type.APPLE_CURATORS.getType())) {
                        z21 = false;
                    } else {
                        z21 = true;
                    }
                    if (setM14433R0.contains(Type.UPLOADED_VIDEOS.getType()) || !setM14433R0.contains(Type.PLAYLISTS.getType())) {
                        z22 = false;
                    } else {
                        z22 = true;
                    }
                    if ((z18 && !z19) || !z11) {
                        i16 = i14;
                        C7017y c7017y2 = c7017y;
                        c26305a = c26305a2;
                        i17 = i13;
                        if (z20 && !z11) {
                            interfaceC25604n2.mo31810P(242606895);
                            C7123b.m9630a(interfaceC4280iM4802d, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c7017y2, false, null, C15582q0.m19468c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC25604n, 0, 7778);
                            interfaceC25604n2 = interfaceC25604n;
                            interfaceC25604n2.mo31804J();
                        } else if (z21 || z22) {
                            interfaceC25604n2.mo31810P(243078033);
                            mediaEntity = mediaEntity3;
                            C7168x0.m9642a(interfaceC4280iM4802d, null, null, mediaEntity3.getTitle(), mediaEntity3.getSubtitle(), null, mediaEntity3.getImageUrl(), null, c7017y2, 1.0f, null, mediaEntity3.isExplicit(), mediaEntity3.isFavorite(), C15582q0.m19468c(mediaEntity3), null, null, 0, null, 0, interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 0, 509094);
                            interfaceC25604n2 = interfaceC25604n;
                            interfaceC25604n2.mo31804J();
                        } else {
                            interfaceC25604n2.mo31810P(243647410);
                            MediaEntity mediaEntity4 = (MediaEntity) C10083v.m14448d0(entities);
                            m10807b(interfaceC4280iM4802d, i10, entities, c7017y2, mediaEntity3, mediaEntity4 == null ? mediaEntity3 : mediaEntity4, z11, z10, onLongClicked, interfaceC25604n2, (i11 & 1008) | ((i11 >> 6) & 3670016) | ((i11 << 9) & i12) | ((i11 << 3) & 234881024) | i19);
                            interfaceC25604n2.mo31804J();
                            mediaEntity = mediaEntity3;
                        }
                        f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
                        String id2 = mediaEntity.getId();
                        Integer numValueOf = Integer.valueOf(i10);
                        Boolean boolValueOf = Boolean.valueOf(z11);
                        interfaceC25604n2.mo31810P(-1931778860);
                        if (((i11 & 458752) ^ 196608) <= 131072 && interfaceC25604n2.mo31809O(str)) {
                            z24 = true;
                        } else if ((i11 & 196608) == 131072) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        mediaEntity2 = mediaEntity;
                        boolean zMo31797C6 = z24 | interfaceC25604n2.mo31797C(mediaEntity2);
                        if (i16 > 536870912) {
                            c8267n = this;
                            if (interfaceC25604n2.mo31809O(c8267n)) {
                                z25 = true;
                            }
                            boolean z28 = zMo31797C6 | z25;
                            if ((i17 > 32 || !interfaceC25604n2.mo31815e(i10)) && (i11 & 48) != 32) {
                            }
                            zMo31797C4 = z28 | z26 | interfaceC25604n2.mo31797C(f27290a);
                            objMo31795A3 = interfaceC25604n2.mo31795A();
                            if (zMo31797C4 || objMo31795A3 == c26305a) {
                                a aVar = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                                interfaceC25604n2.mo31830t(aVar);
                                objMo31795A3 = aVar;
                            }
                            interfaceC25604n2.mo31804J();
                            C25555V.m31752e(id2, numValueOf, boolValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                            interfaceC25604n2.mo31804J();
                        }
                        c8267n = this;
                        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        boolean z29 = zMo31797C6 | z25;
                        z26 = i17 > 32 ? false : false;
                        zMo31797C4 = z29 | z26 | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (zMo31797C4) {
                            a aVar2 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar2);
                            objMo31795A3 = aVar2;
                        } else {
                            a aVar3 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar3);
                            objMo31795A3 = aVar3;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31752e(id2, numValueOf, boolValueOf, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31810P(241569015);
                    zM26521c = C19981l.m26521c(mediaEntity3.getType(), type.getType());
                    if (zM26521c) {
                        attributes3 = mediaEntity3.getAttributes();
                        if (attributes3 != null) {
                            streamingRadioSubType = attributes3.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE) || (attributes4 = mediaEntity3.getAttributes()) == null || (editorialNotes2 = attributes4.getEditorialNotes()) == null || (title = editorialNotes2.getName()) == null) {
                            title = mediaEntity3.getTitle();
                        }
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                    if (zM26521c) {
                        attributes = mediaEntity3.getAttributes();
                        if (attributes != null) {
                            zM26521c2 = C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE);
                        } else {
                            zM26521c2 = false;
                        }
                        if (zM26521c2) {
                            subtitle = mediaEntity3.getSubtitle();
                        } else {
                            attributes2 = mediaEntity3.getAttributes();
                            if (attributes2 != null || (editorialNotes = attributes2.getEditorialNotes()) == null) {
                                subtitle = null;
                            } else {
                                subtitle = editorialNotes.getShort();
                            }
                        }
                    } else {
                        subtitle = mediaEntity3.getSubtitle();
                    }
                    if (zM26521c || (subtitle2 = mediaEntity3.getSubtitle()) == null || subtitle2.equals(C21151g.m27858b(mediaEntity3))) {
                        subtitle2 = null;
                    }
                    String imageUrl = mediaEntity3.getImageUrl();
                    int iM19468c = C15582q0.m19468c(mediaEntity3);
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    interfaceC25604n2.mo31810P(-1931842978);
                    boolean z30 = (i18 <= 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608;
                    if (i13 > 32 || !interfaceC25604n2.mo31815e(i15)) {
                        str2 = subtitle2;
                        if ((i11 & 48) != 32) {
                            z23 = false;
                        }
                        zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
                        objMo31795A2 = interfaceC25604n2.mo31795A();
                        if (zMo31797C3 || objMo31795A2 == c26305a2) {
                            objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                                @Override // p803oi.InterfaceC21222a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i15), entities);
                                    return Unit.f64582a;
                                }
                            };
                            interfaceC25604n2.mo31830t(objMo31795A2);
                        }
                        interfaceC25604n2.mo31804J();
                        i16 = i14;
                        i17 = i13;
                        c26305a = c26305a2;
                        C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl, c7017y, 0.0f, null, null, z10, iM19468c, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                        interfaceC25604n2 = interfaceC25604n2;
                        interfaceC25604n2.mo31804J();
                    } else {
                        str2 = subtitle2;
                    }
                    z23 = true;
                    zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
                    objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C3) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n2.mo31804J();
                    i16 = i14;
                    i17 = i13;
                    c26305a = c26305a2;
                    C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl, c7017y, 0.0f, null, null, z10, iM19468c, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                    interfaceC25604n2 = interfaceC25604n2;
                    interfaceC25604n2.mo31804J();
                    mediaEntity = mediaEntity3;
                    f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
                    String id3 = mediaEntity.getId();
                    Integer numValueOf2 = Integer.valueOf(i10);
                    Boolean boolValueOf2 = Boolean.valueOf(z11);
                    interfaceC25604n2.mo31810P(-1931778860);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    mediaEntity2 = mediaEntity;
                    boolean zMo31797C7 = z24 | interfaceC25604n2.mo31797C(mediaEntity2);
                    if (i16 > 536870912) {
                        c8267n = this;
                        if (interfaceC25604n2.mo31809O(c8267n)) {
                            z25 = true;
                        }
                        boolean z210 = zMo31797C7 | z25;
                        if (i17 > 32) {
                        }
                        zMo31797C4 = z210 | z26 | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (zMo31797C4) {
                            a aVar4 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar4);
                            objMo31795A3 = aVar4;
                        } else {
                            a aVar5 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar5);
                            objMo31795A3 = aVar5;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31752e(id3, numValueOf2, boolValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                    }
                    c8267n = this;
                    if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    boolean z211 = zMo31797C7 | z25;
                    if (i17 > 32) {
                    }
                    zMo31797C4 = z211 | z26 | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31797C4) {
                        a aVar6 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar6);
                        objMo31795A3 = aVar6;
                    } else {
                        a aVar7 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar7);
                        objMo31795A3 = aVar7;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31752e(id3, numValueOf2, boolValueOf2, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                }
                z15 = zMo31797C2;
                z16 = true;
                z17 = z15 | z16;
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (z17) {
                    obj = new InterfaceC21222a() { // from class: Zb.i
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            if (type2 != null) {
                                Integer numValueOf3 = Integer.valueOf(i10);
                                this.getClass();
                                onClicked.invoke(numValueOf3, entities, ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f64582a;
                        }
                    };
                    i15 = i10;
                    interfaceC25604n2.mo31830t(obj);
                } else {
                    obj = new InterfaceC21222a() { // from class: Zb.i
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            if (type2 != null) {
                                Integer numValueOf3 = Integer.valueOf(i10);
                                this.getClass();
                                onClicked.invoke(numValueOf3, entities, ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f64582a;
                        }
                    };
                    i15 = i10;
                    interfaceC25604n2.mo31830t(obj);
                }
                interfaceC25604n2.mo31804J();
                interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj, C13449BR.topBody);
                List<? extends MediaEntity> list2 = entities;
                arrayList = new ArrayList(C10077p.m14397A(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MediaEntity) it.next()).getType());
                }
                setM14433R0 = C10083v.m14433R0(arrayList);
                type = Type.STATIONS;
                if (setM14433R0.contains(type.getType())) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (setM14433R0.contains(type.getType())) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                if (setM14433R0.contains(Type.CURATORS.getType())) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                if (setM14433R0.contains(Type.ARTISTS.getType())) {
                    z21 = false;
                } else {
                    z21 = false;
                }
                if (setM14433R0.contains(Type.UPLOADED_VIDEOS.getType())) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                if (z18) {
                    interfaceC25604n2.mo31810P(241569015);
                    zM26521c = C19981l.m26521c(mediaEntity3.getType(), type.getType());
                    if (zM26521c) {
                        attributes3 = mediaEntity3.getAttributes();
                        if (attributes3 != null) {
                            streamingRadioSubType = attributes3.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                            title = mediaEntity3.getTitle();
                        } else {
                            title = mediaEntity3.getTitle();
                        }
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                    if (zM26521c) {
                        attributes = mediaEntity3.getAttributes();
                        if (attributes != null) {
                            zM26521c2 = C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE);
                        } else {
                            zM26521c2 = false;
                        }
                        if (zM26521c2) {
                            subtitle = mediaEntity3.getSubtitle();
                        } else {
                            attributes2 = mediaEntity3.getAttributes();
                            if (attributes2 != null) {
                                subtitle = null;
                            } else {
                                subtitle = null;
                            }
                        }
                    } else {
                        subtitle = mediaEntity3.getSubtitle();
                    }
                    if (zM26521c) {
                        subtitle2 = null;
                    } else {
                        subtitle2 = null;
                    }
                    String imageUrl2 = mediaEntity3.getImageUrl();
                    int iM19468c2 = C15582q0.m19468c(mediaEntity3);
                    boolean zIsExplicit2 = mediaEntity3.isExplicit();
                    interfaceC25604n2.mo31810P(-1931842978);
                    if (i18 <= 8388608) {
                    }
                    if (i13 > 32) {
                        str2 = subtitle2;
                        if ((i11 & 48) != 32) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                    } else {
                        str2 = subtitle2;
                        if ((i11 & 48) != 32) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                    }
                    zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
                    objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C3) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n2.mo31804J();
                    i16 = i14;
                    i17 = i13;
                    c26305a = c26305a2;
                    C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl2, c7017y, 0.0f, null, null, z10, iM19468c2, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit2, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                    interfaceC25604n2 = interfaceC25604n2;
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(241569015);
                    zM26521c = C19981l.m26521c(mediaEntity3.getType(), type.getType());
                    if (zM26521c) {
                        attributes3 = mediaEntity3.getAttributes();
                        if (attributes3 != null) {
                            streamingRadioSubType = attributes3.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                            title = mediaEntity3.getTitle();
                        } else {
                            title = mediaEntity3.getTitle();
                        }
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                    if (zM26521c) {
                        attributes = mediaEntity3.getAttributes();
                        if (attributes != null) {
                            zM26521c2 = C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE);
                        } else {
                            zM26521c2 = false;
                        }
                        if (zM26521c2) {
                            subtitle = mediaEntity3.getSubtitle();
                        } else {
                            attributes2 = mediaEntity3.getAttributes();
                            if (attributes2 != null) {
                                subtitle = null;
                            } else {
                                subtitle = null;
                            }
                        }
                    } else {
                        subtitle = mediaEntity3.getSubtitle();
                    }
                    if (zM26521c) {
                        subtitle2 = null;
                    } else {
                        subtitle2 = null;
                    }
                    String imageUrl3 = mediaEntity3.getImageUrl();
                    int iM19468c3 = C15582q0.m19468c(mediaEntity3);
                    boolean zIsExplicit3 = mediaEntity3.isExplicit();
                    interfaceC25604n2.mo31810P(-1931842978);
                    if (i18 <= 8388608) {
                    }
                    if (i13 > 32) {
                        str2 = subtitle2;
                        if ((i11 & 48) != 32) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                    } else {
                        str2 = subtitle2;
                        if ((i11 & 48) != 32) {
                            z23 = true;
                        } else {
                            z23 = false;
                        }
                    }
                    zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
                    objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31797C3) {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                            @Override // p803oi.InterfaceC21222a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f64582a;
                            }
                        };
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    interfaceC25604n2.mo31804J();
                    i16 = i14;
                    i17 = i13;
                    c26305a = c26305a2;
                    C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl3, c7017y, 0.0f, null, null, z10, iM19468c3, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit3, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                    interfaceC25604n2 = interfaceC25604n2;
                    interfaceC25604n2.mo31804J();
                }
                mediaEntity = mediaEntity3;
                f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
                String id4 = mediaEntity.getId();
                Integer numValueOf3 = Integer.valueOf(i10);
                Boolean boolValueOf3 = Boolean.valueOf(z11);
                interfaceC25604n2.mo31810P(-1931778860);
                if (((i11 & 458752) ^ 196608) <= 131072) {
                }
                if ((i11 & 196608) == 131072) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                mediaEntity2 = mediaEntity;
                boolean zMo31797C8 = z24 | interfaceC25604n2.mo31797C(mediaEntity2);
                if (i16 > 536870912) {
                    c8267n = this;
                    if (interfaceC25604n2.mo31809O(c8267n)) {
                        z25 = true;
                    }
                    boolean z212 = zMo31797C8 | z25;
                    if (i17 > 32) {
                    }
                    zMo31797C4 = z212 | z26 | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31797C4) {
                        a aVar8 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar8);
                        objMo31795A3 = aVar8;
                    } else {
                        a aVar9 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar9);
                        objMo31795A3 = aVar9;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31752e(id4, numValueOf3, boolValueOf3, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                }
                c8267n = this;
                if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                boolean z213 = zMo31797C8 | z25;
                if (i17 > 32) {
                }
                zMo31797C4 = z213 | z26 | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C4) {
                    a aVar10 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar10);
                    objMo31795A3 = aVar10;
                } else {
                    a aVar11 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar11);
                    objMo31795A3 = aVar11;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31752e(id4, numValueOf3, boolValueOf3, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            }
            z13 = zMo31809O;
            z14 = true;
            zMo31797C2 = z13 | z14 | interfaceC25604n2.mo31797C(entities);
            int i110 = i11 & 1879048192;
            i14 = i110 ^ C16311C.ENCODING_PCM_32BIT;
            if (i14 > 536870912) {
                z15 = zMo31797C2;
                if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            } else {
                z15 = zMo31797C2;
                if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            }
            z17 = z15 | z16;
            Object objMo31795A7 = interfaceC25604n2.mo31795A();
            if (z17) {
                obj = new InterfaceC21222a() { // from class: Zb.i
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (type2 != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                i15 = i10;
                interfaceC25604n2.mo31830t(obj);
            } else {
                obj = new InterfaceC21222a() { // from class: Zb.i
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (type2 != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                i15 = i10;
                interfaceC25604n2.mo31830t(obj);
            }
            interfaceC25604n2.mo31804J();
            interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj, C13449BR.topBody);
            List<? extends MediaEntity> list3 = entities;
            arrayList = new ArrayList(C10077p.m14397A(list3, 10));
            it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((MediaEntity) it.next()).getType());
            }
            setM14433R0 = C10083v.m14433R0(arrayList);
            type = Type.STATIONS;
            if (setM14433R0.contains(type.getType())) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (setM14433R0.contains(type.getType())) {
                z19 = false;
            } else {
                z19 = false;
            }
            if (setM14433R0.contains(Type.CURATORS.getType())) {
                z20 = false;
            } else {
                z20 = false;
            }
            if (setM14433R0.contains(Type.ARTISTS.getType())) {
                z21 = false;
            } else {
                z21 = false;
            }
            if (setM14433R0.contains(Type.UPLOADED_VIDEOS.getType())) {
                z22 = false;
            } else {
                z22 = false;
            }
            if (z18) {
                interfaceC25604n2.mo31810P(241569015);
                zM26521c = C19981l.m26521c(mediaEntity3.getType(), type.getType());
                if (zM26521c) {
                    attributes3 = mediaEntity3.getAttributes();
                    if (attributes3 != null) {
                        streamingRadioSubType = attributes3.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                        title = mediaEntity3.getTitle();
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                } else {
                    title = mediaEntity3.getTitle();
                }
                if (zM26521c) {
                    attributes = mediaEntity3.getAttributes();
                    if (attributes != null) {
                        zM26521c2 = C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE);
                    } else {
                        zM26521c2 = false;
                    }
                    if (zM26521c2) {
                        subtitle = mediaEntity3.getSubtitle();
                    } else {
                        attributes2 = mediaEntity3.getAttributes();
                        if (attributes2 != null) {
                            subtitle = null;
                        } else {
                            subtitle = null;
                        }
                    }
                } else {
                    subtitle = mediaEntity3.getSubtitle();
                }
                if (zM26521c) {
                    subtitle2 = null;
                } else {
                    subtitle2 = null;
                }
                String imageUrl4 = mediaEntity3.getImageUrl();
                int iM19468c4 = C15582q0.m19468c(mediaEntity3);
                boolean zIsExplicit4 = mediaEntity3.isExplicit();
                interfaceC25604n2.mo31810P(-1931842978);
                if (i18 <= 8388608) {
                }
                if (i13 > 32) {
                    str2 = subtitle2;
                    if ((i11 & 48) != 32) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                } else {
                    str2 = subtitle2;
                    if ((i11 & 48) != 32) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                }
                zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C3) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                i16 = i14;
                i17 = i13;
                c26305a = c26305a2;
                C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl4, c7017y, 0.0f, null, null, z10, iM19468c4, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit4, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                interfaceC25604n2 = interfaceC25604n2;
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(241569015);
                zM26521c = C19981l.m26521c(mediaEntity3.getType(), type.getType());
                if (zM26521c) {
                    attributes3 = mediaEntity3.getAttributes();
                    if (attributes3 != null) {
                        streamingRadioSubType = attributes3.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                        title = mediaEntity3.getTitle();
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                } else {
                    title = mediaEntity3.getTitle();
                }
                if (zM26521c) {
                    attributes = mediaEntity3.getAttributes();
                    if (attributes != null) {
                        zM26521c2 = C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE);
                    } else {
                        zM26521c2 = false;
                    }
                    if (zM26521c2) {
                        subtitle = mediaEntity3.getSubtitle();
                    } else {
                        attributes2 = mediaEntity3.getAttributes();
                        if (attributes2 != null) {
                            subtitle = null;
                        } else {
                            subtitle = null;
                        }
                    }
                } else {
                    subtitle = mediaEntity3.getSubtitle();
                }
                if (zM26521c) {
                    subtitle2 = null;
                } else {
                    subtitle2 = null;
                }
                String imageUrl5 = mediaEntity3.getImageUrl();
                int iM19468c5 = C15582q0.m19468c(mediaEntity3);
                boolean zIsExplicit5 = mediaEntity3.isExplicit();
                interfaceC25604n2.mo31810P(-1931842978);
                if (i18 <= 8388608) {
                }
                if (i13 > 32) {
                    str2 = subtitle2;
                    if ((i11 & 48) != 32) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                } else {
                    str2 = subtitle2;
                    if ((i11 & 48) != 32) {
                        z23 = true;
                    } else {
                        z23 = false;
                    }
                }
                zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
                objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C3) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                i16 = i14;
                i17 = i13;
                c26305a = c26305a2;
                C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl5, c7017y, 0.0f, null, null, z10, iM19468c5, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit5, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
                interfaceC25604n2 = interfaceC25604n2;
                interfaceC25604n2.mo31804J();
            }
            mediaEntity = mediaEntity3;
            f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
            String id5 = mediaEntity.getId();
            Integer numValueOf4 = Integer.valueOf(i10);
            Boolean boolValueOf4 = Boolean.valueOf(z11);
            interfaceC25604n2.mo31810P(-1931778860);
            if (((i11 & 458752) ^ 196608) <= 131072) {
            }
            if ((i11 & 196608) == 131072) {
                z24 = true;
            } else {
                z24 = false;
            }
            mediaEntity2 = mediaEntity;
            boolean zMo31797C9 = z24 | interfaceC25604n2.mo31797C(mediaEntity2);
            if (i16 > 536870912) {
                c8267n = this;
                if (interfaceC25604n2.mo31809O(c8267n)) {
                    z25 = true;
                }
                boolean z214 = zMo31797C9 | z25;
                if (i17 > 32) {
                }
                zMo31797C4 = z214 | z26 | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C4) {
                    a aVar12 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar12);
                    objMo31795A3 = aVar12;
                } else {
                    a aVar13 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar13);
                    objMo31795A3 = aVar13;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31752e(id5, numValueOf4, boolValueOf4, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            }
            c8267n = this;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
                z25 = true;
            } else {
                z25 = false;
            }
            boolean z215 = zMo31797C9 | z25;
            if (i17 > 32) {
            }
            zMo31797C4 = z215 | z26 | interfaceC25604n2.mo31797C(f27290a);
            objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C4) {
                a aVar14 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                interfaceC25604n2.mo31830t(aVar14);
                objMo31795A3 = aVar14;
            } else {
                a aVar15 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                interfaceC25604n2.mo31830t(aVar15);
                objMo31795A3 = aVar15;
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31752e(id5, numValueOf4, boolValueOf4, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
            interfaceC25604n2.mo31804J();
        }
        i12 = 29360128;
        z12 = true;
        boolean z216 = zMo31797C5 | z12;
        i13 = (i11 & 112) ^ 48;
        zMo31797C = z216 | ((i13 <= 32 && interfaceC25604n2.mo31815e(i10)) || (i11 & 48) == 32) | interfaceC25604n2.mo31797C(entities);
        objMo31795A = interfaceC25604n2.mo31795A();
        if (zMo31797C) {
            objMo31795A = new InterfaceC21222a() { // from class: Zb.h
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n2.mo31830t(objMo31795A);
        } else {
            objMo31795A = new InterfaceC21222a() { // from class: Zb.h
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    interfaceC18030a.mo24018a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(-1931910167);
        zMo31809O = interfaceC25604n2.mo31809O(type2) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n2.mo31809O(onClicked)) || (i11 & 1572864) == 1048576);
        if (i13 > 32) {
            z13 = zMo31809O;
            if ((i11 & 48) != 32) {
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z13 = zMo31809O;
            if ((i11 & 48) != 32) {
                z14 = true;
            } else {
                z14 = false;
            }
        }
        zMo31797C2 = z13 | z14 | interfaceC25604n2.mo31797C(entities);
        int i111 = i11 & 1879048192;
        i14 = i111 ^ C16311C.ENCODING_PCM_32BIT;
        if (i14 > 536870912) {
            z15 = zMo31797C2;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                z16 = true;
            } else {
                z16 = false;
            }
        } else {
            z15 = zMo31797C2;
            if ((i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) {
                z16 = true;
            } else {
                z16 = false;
            }
        }
        z17 = z15 | z16;
        Object objMo31795A8 = interfaceC25604n2.mo31795A();
        if (z17) {
            obj = new InterfaceC21222a() { // from class: Zb.i
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type2 != null) {
                        Integer numValueOf5 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf5, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i15 = i10;
            interfaceC25604n2.mo31830t(obj);
        } else {
            obj = new InterfaceC21222a() { // from class: Zb.i
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (type2 != null) {
                        Integer numValueOf5 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf5, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i15 = i10;
            interfaceC25604n2.mo31830t(obj);
        }
        interfaceC25604n2.mo31804J();
        interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a2, (InterfaceC21222a) obj, C13449BR.topBody);
        List<? extends MediaEntity> list4 = entities;
        arrayList = new ArrayList(C10077p.m14397A(list4, 10));
        it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaEntity) it.next()).getType());
        }
        setM14433R0 = C10083v.m14433R0(arrayList);
        type = Type.STATIONS;
        if (setM14433R0.contains(type.getType())) {
            z18 = false;
        } else {
            z18 = false;
        }
        if (setM14433R0.contains(type.getType())) {
            z19 = false;
        } else {
            z19 = false;
        }
        if (setM14433R0.contains(Type.CURATORS.getType())) {
            z20 = false;
        } else {
            z20 = false;
        }
        if (setM14433R0.contains(Type.ARTISTS.getType())) {
            z21 = false;
        } else {
            z21 = false;
        }
        if (setM14433R0.contains(Type.UPLOADED_VIDEOS.getType())) {
            z22 = false;
        } else {
            z22 = false;
        }
        if (z18) {
            interfaceC25604n2.mo31810P(241569015);
            zM26521c = C19981l.m26521c(mediaEntity3.getType(), type.getType());
            if (zM26521c) {
                attributes3 = mediaEntity3.getAttributes();
                if (attributes3 != null) {
                    streamingRadioSubType = attributes3.getStreamingRadioSubType();
                } else {
                    streamingRadioSubType = null;
                }
                if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                    title = mediaEntity3.getTitle();
                } else {
                    title = mediaEntity3.getTitle();
                }
            } else {
                title = mediaEntity3.getTitle();
            }
            if (zM26521c) {
                attributes = mediaEntity3.getAttributes();
                if (attributes != null) {
                    zM26521c2 = C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE);
                } else {
                    zM26521c2 = false;
                }
                if (zM26521c2) {
                    subtitle = mediaEntity3.getSubtitle();
                } else {
                    attributes2 = mediaEntity3.getAttributes();
                    if (attributes2 != null) {
                        subtitle = null;
                    } else {
                        subtitle = null;
                    }
                }
            } else {
                subtitle = mediaEntity3.getSubtitle();
            }
            if (zM26521c) {
                subtitle2 = null;
            } else {
                subtitle2 = null;
            }
            String imageUrl6 = mediaEntity3.getImageUrl();
            int iM19468c6 = C15582q0.m19468c(mediaEntity3);
            boolean zIsExplicit6 = mediaEntity3.isExplicit();
            interfaceC25604n2.mo31810P(-1931842978);
            if (i18 <= 8388608) {
            }
            if (i13 > 32) {
                str2 = subtitle2;
                if ((i11 & 48) != 32) {
                    z23 = true;
                } else {
                    z23 = false;
                }
            } else {
                str2 = subtitle2;
                if ((i11 & 48) != 32) {
                    z23 = true;
                } else {
                    z23 = false;
                }
            }
            zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
            objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C3) {
                objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            i16 = i14;
            i17 = i13;
            c26305a = c26305a2;
            C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl6, c7017y, 0.0f, null, null, z10, iM19468c6, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit6, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
            interfaceC25604n2 = interfaceC25604n2;
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n2.mo31810P(241569015);
            zM26521c = C19981l.m26521c(mediaEntity3.getType(), type.getType());
            if (zM26521c) {
                attributes3 = mediaEntity3.getAttributes();
                if (attributes3 != null) {
                    streamingRadioSubType = attributes3.getStreamingRadioSubType();
                } else {
                    streamingRadioSubType = null;
                }
                if (C19981l.m26521c(streamingRadioSubType, RadioStation.EPISODE)) {
                    title = mediaEntity3.getTitle();
                } else {
                    title = mediaEntity3.getTitle();
                }
            } else {
                title = mediaEntity3.getTitle();
            }
            if (zM26521c) {
                attributes = mediaEntity3.getAttributes();
                if (attributes != null) {
                    zM26521c2 = C19981l.m26521c(attributes.getIsLive(), Boolean.TRUE);
                } else {
                    zM26521c2 = false;
                }
                if (zM26521c2) {
                    subtitle = mediaEntity3.getSubtitle();
                } else {
                    attributes2 = mediaEntity3.getAttributes();
                    if (attributes2 != null) {
                        subtitle = null;
                    } else {
                        subtitle = null;
                    }
                }
            } else {
                subtitle = mediaEntity3.getSubtitle();
            }
            if (zM26521c) {
                subtitle2 = null;
            } else {
                subtitle2 = null;
            }
            String imageUrl7 = mediaEntity3.getImageUrl();
            int iM19468c7 = C15582q0.m19468c(mediaEntity3);
            boolean zIsExplicit7 = mediaEntity3.isExplicit();
            interfaceC25604n2.mo31810P(-1931842978);
            if (i18 <= 8388608) {
            }
            if (i13 > 32) {
                str2 = subtitle2;
                if ((i11 & 48) != 32) {
                    z23 = true;
                } else {
                    z23 = false;
                }
            } else {
                str2 = subtitle2;
                if ((i11 & 48) != 32) {
                    z23 = true;
                } else {
                    z23 = false;
                }
            }
            zMo31797C3 = z23 | z30 | interfaceC25604n2.mo31797C(entities);
            objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C3) {
                objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = new InterfaceC21222a() { // from class: Zb.j
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            i16 = i14;
            i17 = i13;
            c26305a = c26305a2;
            C7091D.m9617a(interfaceC4280iM4802d, title, subtitle, null, imageUrl7, c7017y, 0.0f, null, null, z10, iM19468c7, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit7, interfaceC25604n2, (i11 << 15) & 1879048192, 3072, C13449BR.useBigFont);
            interfaceC25604n2 = interfaceC25604n2;
            interfaceC25604n2.mo31804J();
        }
        mediaEntity = mediaEntity3;
        f27290a = ((InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i)).getF27290a();
        String id6 = mediaEntity.getId();
        Integer numValueOf5 = Integer.valueOf(i10);
        Boolean boolValueOf5 = Boolean.valueOf(z11);
        interfaceC25604n2.mo31810P(-1931778860);
        if (((i11 & 458752) ^ 196608) <= 131072) {
        }
        if ((i11 & 196608) == 131072) {
            z24 = true;
        } else {
            z24 = false;
        }
        mediaEntity2 = mediaEntity;
        boolean zMo31797C10 = z24 | interfaceC25604n2.mo31797C(mediaEntity2);
        if (i16 > 536870912) {
            c8267n = this;
            if (interfaceC25604n2.mo31809O(c8267n)) {
                z25 = true;
            }
            boolean z217 = zMo31797C10 | z25;
            if (i17 > 32) {
            }
            zMo31797C4 = z217 | z26 | interfaceC25604n2.mo31797C(f27290a);
            objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31797C4) {
                a aVar16 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                interfaceC25604n2.mo31830t(aVar16);
                objMo31795A3 = aVar16;
            } else {
                a aVar17 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
                interfaceC25604n2.mo31830t(aVar17);
                objMo31795A3 = aVar17;
            }
            interfaceC25604n2.mo31804J();
            C25555V.m31752e(id6, numValueOf5, boolValueOf5, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
            interfaceC25604n2.mo31804J();
        }
        c8267n = this;
        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) {
            z25 = true;
        } else {
            z25 = false;
        }
        boolean z218 = zMo31797C10 | z25;
        if (i17 > 32) {
        }
        zMo31797C4 = z218 | z26 | interfaceC25604n2.mo31797C(f27290a);
        objMo31795A3 = interfaceC25604n2.mo31795A();
        if (zMo31797C4) {
            a aVar18 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
            interfaceC25604n2.mo31830t(aVar18);
            objMo31795A3 = aVar18;
        } else {
            a aVar19 = new a(str, mediaEntity2, c8267n, i10, f27290a, null);
            interfaceC25604n2.mo31830t(aVar19);
            objMo31795A3 = aVar19;
        }
        interfaceC25604n2.mo31804J();
        C25555V.m31752e(id6, numValueOf5, boolValueOf5, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
        interfaceC25604n2.mo31804J();
    }

    /* JADX INFO: renamed from: b */
    public final void m10807b(final InterfaceC4280i interfaceC4280i, final int i10, final List list, final C7017y c7017y, final MediaEntity mediaEntity, MediaEntity mediaEntity2, final boolean z10, final boolean z11, final InterfaceC21237p interfaceC21237p, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C7017y c7017y2;
        final MediaEntity mediaEntity3;
        boolean z12;
        String str;
        Attributes attributes;
        String title;
        String subtitle;
        String str2;
        EditorialNotes editorialNotes;
        Attributes attributes2;
        EditorialNotes editorialNotes2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(560933474);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(list) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            c7017y2 = c7017y;
            i12 |= c25613qMo31819i.mo31809O(c7017y2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c7017y2 = c7017y;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(mediaEntity) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            mediaEntity3 = mediaEntity2;
            i12 |= c25613qMo31819i.mo31797C(mediaEntity3) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            mediaEntity3 = mediaEntity2;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            z12 = z11;
            i12 |= c25613qMo31819i.mo31813c(z12) ? 8388608 : 4194304;
        } else {
            z12 = z11;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21237p) ? 67108864 : 33554432;
        }
        if ((38347923 & i12) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            String type = mediaEntity3.getType();
            if (C19981l.m26521c(type, Type.ARTISTS.getType())) {
                c25613qMo31819i.mo31810P(-1298991441);
                if (z10) {
                    c25613qMo31819i.mo31810P(-1298960906);
                    int i13 = i12 & 14;
                    int i14 = i12 << 6;
                    C7107L.m9623a(interfaceC4280i, mediaEntity.getTitle(), null, null, mediaEntity.getImageUrl(), c7017y2, 0.0f, C8365h.f29043a, null, z12, mediaEntity.isFavorite(), C15582q0.m19468c(mediaEntity), true, c25613qMo31819i, i13 | (i14 & 458752) | (i14 & 1879048192), C13449BR.showDescription, 332);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(-1298397016);
                    C7123b.m9630a(interfaceC4280i, null, mediaEntity.getTitle(), mediaEntity.getImageUrl(), c7017y, false, null, C15582q0.m19468c(mediaEntity), mediaEntity.isFavorite(), null, null, null, 0, c25613qMo31819i, (i12 & 14) | ((i12 << 3) & 57344), 7778);
                    c25613qMo31819i.m31917Y(false);
                }
                c25613qMo31819i.m31917Y(false);
            } else {
                int i15 = 1879048192;
                boolean zM26521c = C19981l.m26521c(type, Type.SONGS.getType());
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zM26521c) {
                    c25613qMo31819i.mo31810P(-1297917725);
                    String title2 = mediaEntity.getTitle();
                    String subtitle2 = mediaEntity.getSubtitle();
                    String imageUrl = mediaEntity.getImageUrl();
                    boolean zIsFavorite = mediaEntity.isFavorite();
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    String id2 = mediaEntity.getId();
                    C18715d c18715dM24829d = C18715d.m24829d();
                    boolean z13 = true;
                    Context context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                    c18715dM24829d.getClass();
                    boolean zM28608F = C21972G0.m28608F(mediaEntity, !C18715d.m24828c(context));
                    int iM19468c = C15582q0.m19468c(mediaEntity);
                    c25613qMo31819i.mo31810P(789438826);
                    boolean z14 = (i12 & 234881024) == 67108864;
                    if ((i12 & 112) != 32) {
                        z13 = false;
                    }
                    boolean zMo31797C = z14 | z13 | c25613qMo31819i.mo31797C(list);
                    Object objMo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31797C || objMo31795A == c26305a) {
                        objMo31795A = new C8264k(i10, list, interfaceC21237p);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c25613qMo31819i.m31917Y(false);
                    C7104J0.m9621a(interfaceC4280i, null, id2, title2, subtitle2, null, null, imageUrl, c7017y, 0.0f, null, z11, zIsFavorite, zIsExplicit, zM28608F, iM19468c, (InterfaceC21222a) objMo31795A, null, c25613qMo31819i, (i12 & 14) | ((i12 << 15) & 234881024), (i12 >> 18) & 112, 394850);
                    c25613qMo31819i.m31917Y(false);
                } else {
                    boolean z15 = true;
                    Type type2 = Type.STATIONS;
                    if (C19981l.m26521c(type, type2.getType())) {
                        c25613qMo31819i.mo31810P(-1296926779);
                        if (z10) {
                            c25613qMo31819i.mo31810P(-1296903374);
                            boolean zM26521c2 = C19981l.m26521c(mediaEntity.getType(), type2.getType());
                            if (zM26521c2) {
                                Attributes attributes3 = mediaEntity.getAttributes();
                                if (!C19981l.m26521c(attributes3 != null ? attributes3.getStreamingRadioSubType() : null, RadioStation.EPISODE) || (attributes2 = mediaEntity.getAttributes()) == null || (editorialNotes2 = attributes2.getEditorialNotes()) == null || (title = editorialNotes2.getName()) == null) {
                                    title = mediaEntity.getTitle();
                                }
                            } else {
                                title = mediaEntity.getTitle();
                            }
                            String str3 = title;
                            if (zM26521c2) {
                                Attributes attributes4 = mediaEntity.getAttributes();
                                if (attributes4 != null ? C19981l.m26521c(attributes4.getIsLive(), Boolean.TRUE) : false) {
                                    subtitle = mediaEntity.getSubtitle();
                                } else {
                                    Attributes attributes5 = mediaEntity.getAttributes();
                                    subtitle = (attributes5 == null || (editorialNotes = attributes5.getEditorialNotes()) == null) ? null : editorialNotes.getShort();
                                }
                            } else {
                                i15 = 1879048192;
                                subtitle = mediaEntity.getSubtitle();
                            }
                            if (zM26521c2) {
                                String subtitle3 = mediaEntity.getSubtitle();
                                str2 = (subtitle3 == null || subtitle3.equals(C21151g.m27858b(mediaEntity))) ? null : subtitle3;
                            } else {
                                str2 = null;
                            }
                            String imageUrl2 = mediaEntity.getImageUrl();
                            int iM19468c2 = C15582q0.m19468c(mediaEntity);
                            boolean zIsExplicit2 = mediaEntity.isExplicit();
                            c25613qMo31819i.mo31810P(789476786);
                            boolean z16 = (i12 & 234881024) == 67108864;
                            if ((i12 & 112) != 32) {
                                z15 = false;
                            }
                            boolean zMo31797C2 = z16 | z15 | c25613qMo31819i.mo31797C(list);
                            Object objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (zMo31797C2 || objMo31795A2 == c26305a) {
                                objMo31795A2 = new InterfaceC21222a() { // from class: Zb.l
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        interfaceC21237p.invoke(Integer.valueOf(i10), list);
                                        return Unit.f64582a;
                                    }
                                };
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            c25613qMo31819i.m31917Y(false);
                            int i16 = i12 & 14;
                            int i17 = i12 << 6;
                            C7091D.m9617a(interfaceC4280i, str3, subtitle, null, imageUrl2, c7017y, 0.0f, null, null, z11, iM19468c2, (InterfaceC21222a) objMo31795A2, str2, false, zIsExplicit2, c25613qMo31819i, i16 | (i17 & 458752) | (i17 & i15), 3072, C13449BR.useBigFont);
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            c25613qMo31819i.mo31810P(-1295867230);
                            String title3 = mediaEntity.getTitle();
                            c25613qMo31819i.mo31810P(-233105471);
                            String subtitle4 = mediaEntity.getSubtitle();
                            if (subtitle4 == null) {
                                c25613qMo31819i.mo31810P(1922064422);
                                com.apple.android.music.mediaapi.models.RadioStation radioStation = mediaEntity instanceof com.apple.android.music.mediaapi.models.RadioStation ? (com.apple.android.music.mediaapi.models.RadioStation) mediaEntity : null;
                                String streamingRadioSubType = (radioStation == null || (attributes = radioStation.getAttributes()) == null) ? null : attributes.getStreamingRadioSubType();
                                String strM6520s = (streamingRadioSubType == null || streamingRadioSubType.length() == 0) ? C4303q.m6520s(c25613qMo31819i, R.string.radio_station) : null;
                                c25613qMo31819i.m31917Y(false);
                                str = strM6520s;
                            } else {
                                str = subtitle4;
                            }
                            c25613qMo31819i.m31917Y(false);
                            C7168x0.m9642a(interfaceC4280i, null, null, title3, str, null, mediaEntity.getImageUrl(), null, c7017y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C15582q0.m19468c(mediaEntity), null, null, 0, null, 0, c25613qMo31819i, (i12 & 14) | ((i12 << 15) & 234881024), 0, 509094);
                            c25613qMo31819i.m31917Y(false);
                        }
                        c25613qMo31819i.m31917Y(false);
                    } else if (C19981l.m26521c(type, Type.APPLE_CURATORS.getType()) || C19981l.m26521c(type, Type.CURATORS.getType())) {
                        c25613qMo31819i.mo31810P(-1295116565);
                        if (z10) {
                            c25613qMo31819i.mo31810P(-1295092106);
                            int i18 = i12 & 14;
                            int i19 = i12 << 6;
                            C7107L.m9623a(interfaceC4280i, mediaEntity.getTitle(), null, null, mediaEntity.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, z11, mediaEntity.isFavorite(), C15582q0.m19468c(mediaEntity), true, c25613qMo31819i, i18 | (i19 & 458752) | (i19 & 1879048192), C13449BR.showDescription, 332);
                            c25613qMo31819i.m31917Y(false);
                        } else {
                            c25613qMo31819i.mo31810P(-1294522140);
                            C7168x0.m9642a(interfaceC4280i, null, null, mediaEntity.getTitle(), mediaEntity.getSubtitle(), null, mediaEntity.getImageUrl(), null, c7017y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C15582q0.m19468c(mediaEntity), null, null, 0, null, 0, c25613qMo31819i, (i12 & 14) | ((i12 << 15) & 234881024), 0, 509094);
                            c25613qMo31819i.m31917Y(false);
                        }
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(-1293876844);
                        C7168x0.m9642a(interfaceC4280i, null, null, mediaEntity.getTitle(), mediaEntity.getSubtitle(), null, mediaEntity.getImageUrl(), null, c7017y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C15582q0.m19468c(mediaEntity), null, null, 0, null, 0, c25613qMo31819i, (i12 & 14) | ((i12 << 15) & 234881024), 0, 509094);
                        c25613qMo31819i.m31917Y(false);
                    }
                }
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Zb.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    MediaEntity mediaEntity4 = mediaEntity;
                    MediaEntity mediaEntity5 = mediaEntity3;
                    boolean z17 = z11;
                    InterfaceC21237p interfaceC21237p2 = interfaceC21237p;
                    this.f28702a.m10807b(interfaceC4280i, i10, list, c7017y, mediaEntity4, mediaEntity5, z10, z17, interfaceC21237p2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
