package Zb;

import K.U;
import Nj.G;
import Rb.I;
import V0.C2558y;
import Vb.C2564b;
import Vb.D;
import Vb.J0;
import Vb.L;
import Vb.x0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.LinkMediaEntity;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p338q8.G0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements g {

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.ui.lockupfactory.MixedContentLockupFactory$Lockup$2$1", f = "MixedContentLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f28310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f28311b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ n f28312c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f28313d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ N8.d f28314e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, MediaEntity mediaEntity, n nVar, int i10, N8.d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f28310a = str;
            this.f28311b = mediaEntity;
            this.f28312c = nVar;
            this.f28313d = i10;
            this.f28314e = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f28310a, this.f28311b, this.f28312c, this.f28313d, this.f28314e, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f28311b;
            String id2 = mediaEntity.getId();
            this.f28312c.getClass();
            String str = mediaEntity instanceof LinkMediaEntity ? OfferKt.LINK_OFFER : "ShelfItem";
            int contentType = mediaEntity.getContentType();
            String kind = mediaEntity.getKind();
            String title = mediaEntity.getTitle();
            int i10 = this.f28313d;
            String str2 = this.f28310a;
            I.c(id2, i10, str, contentType, kind, title, str2, str2, false, null, this.f28314e, null, null, 6656);
            return Unit.f62964a;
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
    @Override // Zb.g
    public final void a(O0.i modifier, final int i10, final List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        int i12;
        boolean z12;
        int i13;
        boolean zC;
        Object objA;
        boolean zO;
        boolean z13;
        boolean z14;
        boolean zC2;
        int i14;
        boolean z15;
        boolean z16;
        boolean z17;
        Object obj;
        final int i15;
        O0.i iVarD;
        ArrayList arrayList;
        Iterator<T> it;
        Set setR0;
        Type type;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean zC3;
        String title;
        String subtitle;
        String subtitle2;
        String str2;
        boolean z23;
        boolean zC4;
        Object objA2;
        int i16;
        int i17;
        InterfaceC6988n.a.C0912a c0912a;
        Attributes attributes;
        boolean zC5;
        Attributes attributes2;
        EditorialNotes editorialNotes;
        Attributes attributes3;
        String streamingRadioSubType;
        Attributes attributes4;
        EditorialNotes editorialNotes2;
        MediaEntity mediaEntity;
        N8.d f26924a;
        boolean z24;
        MediaEntity mediaEntity2;
        n nVar;
        boolean z25;
        boolean zC6;
        Object objA3;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(gridType, "gridType");
        kotlin.jvm.internal.l.g(onClicked, "onClicked");
        kotlin.jvm.internal.l.g(onLongClicked, "onLongClicked");
        interfaceC6988n2.P(-444150287);
        MediaEntity mediaEntity3 = entities.get(i10);
        final p069d1.a aVar = (p069d1.a) interfaceC6988n2.y(C5675o0.l);
        final String type2 = mediaEntity3.getType();
        String artworkBGColor = mediaEntity3.getArtworkBGColor();
        C2558y c2558y = artworkBGColor != null ? new C2558y(F3.m.c(F.o(artworkBGColor))) : null;
        interfaceC6988n2.P(-1931897904);
        Object objA4 = interfaceC6988n2.A();
        InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
        if (objA4 == c0912a2) {
            objA4 = H4.b.b(interfaceC6988n2);
        }
        Q.k kVar = (Q.k) objA4;
        interfaceC6988n2.J();
        interfaceC6988n2.P(-1931904026);
        boolean zC7 = interfaceC6988n2.C(aVar);
        int i18 = (i11 & 29360128) ^ 12582912;
        boolean z26 = true;
        if (i18 <= 8388608 || !interfaceC6988n2.O(onLongClicked)) {
            i12 = 29360128;
            if ((i11 & 12582912) != 8388608) {
                z12 = false;
            }
            boolean z27 = zC7 | z12;
            i13 = (i11 & 112) ^ 48;
            zC = z27 | ((i13 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities);
            objA = interfaceC6988n2.A();
            if (zC || objA == c0912a2) {
                objA = new p308oi.a() { // from class: Zb.h
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i10), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            p308oi.a aVar2 = (p308oi.a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1931910167);
            zO = interfaceC6988n2.O(type2) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576);
            if (i13 > 32 || !interfaceC6988n2.e(i10)) {
                z13 = zO;
                if ((i11 & 48) != 32) {
                    z14 = false;
                }
                zC2 = z13 | z14 | interfaceC6988n2.C(entities);
                int i19 = i11 & 1879048192;
                i14 = i19 ^ C.ENCODING_PCM_32BIT;
                if (i14 > 536870912 || !interfaceC6988n2.O(this)) {
                    z15 = zC2;
                    if ((i11 & C.ENCODING_PCM_32BIT) != 536870912) {
                        z16 = false;
                    }
                    z17 = z15 | z16;
                    Object objA5 = interfaceC6988n2.A();
                    if (!z17 || objA5 == c0912a2) {
                        obj = new p308oi.a() { // from class: Zb.i
                            @Override // p308oi.a
                            public final Object invoke() {
                                if (type2 != null) {
                                    Integer numValueOf = Integer.valueOf(i10);
                                    this.getClass();
                                    onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                                }
                                return Unit.f62964a;
                            }
                        };
                        i15 = i10;
                        interfaceC6988n2.t(obj);
                    } else {
                        obj = objA5;
                        i15 = i10;
                    }
                    interfaceC6988n2.J();
                    iVarD = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) obj, BR.topBody);
                    List<? extends MediaEntity> list = entities;
                    arrayList = new ArrayList(p042bi.p.A(list, 10));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MediaEntity) it.next()).getType());
                    }
                    setR0 = v.R0(arrayList);
                    type = Type.STATIONS;
                    if (setR0.contains(type.getType()) || !setR0.contains(Type.ALBUMS.getType())) {
                        z18 = false;
                    } else {
                        z18 = true;
                    }
                    if (setR0.contains(type.getType()) || !setR0.contains(Type.PLAYLISTS.getType())) {
                        z19 = false;
                    } else {
                        z19 = true;
                    }
                    if (setR0.contains(Type.CURATORS.getType()) || !setR0.contains(Type.APPLE_CURATORS.getType())) {
                        z20 = false;
                    } else {
                        z20 = true;
                    }
                    if (setR0.contains(Type.ARTISTS.getType()) || !setR0.contains(Type.APPLE_CURATORS.getType())) {
                        z21 = false;
                    } else {
                        z21 = true;
                    }
                    if (setR0.contains(Type.UPLOADED_VIDEOS.getType()) || !setR0.contains(Type.PLAYLISTS.getType())) {
                        z22 = false;
                    } else {
                        z22 = true;
                    }
                    if ((z18 && !z19) || !z11) {
                        i16 = i14;
                        C2558y c2558y2 = c2558y;
                        c0912a = c0912a2;
                        i17 = i13;
                        if (z20 && !z11) {
                            interfaceC6988n2.P(242606895);
                            C2564b.a(iVarD, null, mediaEntity3.getTitle(), mediaEntity3.getImageUrl(), c2558y2, false, null, C4170q0.c(mediaEntity3), mediaEntity3.isFavorite(), null, null, null, 0, interfaceC6988n, 0, 7778);
                            interfaceC6988n2 = interfaceC6988n;
                            interfaceC6988n2.J();
                        } else if (z21 || z22) {
                            interfaceC6988n2.P(243078033);
                            mediaEntity = mediaEntity3;
                            x0.a(iVarD, null, null, mediaEntity3.getTitle(), mediaEntity3.getSubtitle(), null, mediaEntity3.getImageUrl(), null, c2558y2, 1.0f, null, mediaEntity3.isExplicit(), mediaEntity3.isFavorite(), C4170q0.c(mediaEntity3), null, null, 0, null, 0, interfaceC6988n, C.ENCODING_PCM_32BIT, 0, 509094);
                            interfaceC6988n2 = interfaceC6988n;
                            interfaceC6988n2.J();
                        } else {
                            interfaceC6988n2.P(243647410);
                            MediaEntity mediaEntity4 = (MediaEntity) v.d0(entities);
                            b(iVarD, i10, entities, c2558y2, mediaEntity3, mediaEntity4 == null ? mediaEntity3 : mediaEntity4, z11, z10, onLongClicked, interfaceC6988n2, (i11 & 1008) | ((i11 >> 6) & 3670016) | ((i11 << 9) & i12) | ((i11 << 3) & 234881024) | i19);
                            interfaceC6988n2.J();
                            mediaEntity = mediaEntity3;
                        }
                        f26924a = ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a();
                        String id2 = mediaEntity.getId();
                        Integer numValueOf = Integer.valueOf(i10);
                        Boolean boolValueOf = Boolean.valueOf(z11);
                        interfaceC6988n2.P(-1931778860);
                        if (((i11 & 458752) ^ 196608) <= 131072 && interfaceC6988n2.O(str)) {
                            z24 = true;
                        } else if ((i11 & 196608) == 131072) {
                            z24 = true;
                        } else {
                            z24 = false;
                        }
                        mediaEntity2 = mediaEntity;
                        boolean zC8 = z24 | interfaceC6988n2.C(mediaEntity2);
                        if (i16 > 536870912) {
                            nVar = this;
                            if (interfaceC6988n2.O(nVar)) {
                                z25 = true;
                            }
                            boolean z28 = zC8 | z25;
                            if ((i17 > 32 || !interfaceC6988n2.e(i10)) && (i11 & 48) != 32) {
                            }
                            zC6 = z28 | z26 | interfaceC6988n2.C(f26924a);
                            objA3 = interfaceC6988n2.A();
                            if (zC6 || objA3 == c0912a) {
                                a aVar3 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                                interfaceC6988n2.t(aVar3);
                                objA3 = aVar3;
                            }
                            interfaceC6988n2.J();
                            V.e(id2, numValueOf, boolValueOf, (p) objA3, interfaceC6988n2);
                            interfaceC6988n2.J();
                        }
                        nVar = this;
                        if ((i11 & C.ENCODING_PCM_32BIT) == 536870912) {
                            z25 = true;
                        } else {
                            z25 = false;
                        }
                        boolean z29 = zC8 | z25;
                        z26 = i17 > 32 ? false : false;
                        zC6 = z29 | z26 | interfaceC6988n2.C(f26924a);
                        objA3 = interfaceC6988n2.A();
                        if (zC6) {
                            a aVar4 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                            interfaceC6988n2.t(aVar4);
                            objA3 = aVar4;
                        } else {
                            a aVar5 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                            interfaceC6988n2.t(aVar5);
                            objA3 = aVar5;
                        }
                        interfaceC6988n2.J();
                        V.e(id2, numValueOf, boolValueOf, (p) objA3, interfaceC6988n2);
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.P(241569015);
                    zC3 = kotlin.jvm.internal.l.c(mediaEntity3.getType(), type.getType());
                    if (zC3) {
                        attributes3 = mediaEntity3.getAttributes();
                        if (attributes3 != null) {
                            streamingRadioSubType = attributes3.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE) || (attributes4 = mediaEntity3.getAttributes()) == null || (editorialNotes2 = attributes4.getEditorialNotes()) == null || (title = editorialNotes2.getName()) == null) {
                            title = mediaEntity3.getTitle();
                        }
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                    if (zC3) {
                        attributes = mediaEntity3.getAttributes();
                        if (attributes != null) {
                            zC5 = kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE);
                        } else {
                            zC5 = false;
                        }
                        if (zC5) {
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
                    if (zC3 || (subtitle2 = mediaEntity3.getSubtitle()) == null || subtitle2.equals(p300oa.g.b(mediaEntity3))) {
                        subtitle2 = null;
                    }
                    String imageUrl = mediaEntity3.getImageUrl();
                    int iC = C4170q0.c(mediaEntity3);
                    boolean zIsExplicit = mediaEntity3.isExplicit();
                    interfaceC6988n2.P(-1931842978);
                    boolean z30 = (i18 <= 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608;
                    if (i13 > 32 || !interfaceC6988n2.e(i15)) {
                        str2 = subtitle2;
                        if ((i11 & 48) != 32) {
                            z23 = false;
                        }
                        zC4 = z23 | z30 | interfaceC6988n2.C(entities);
                        objA2 = interfaceC6988n2.A();
                        if (zC4 || objA2 == c0912a2) {
                            objA2 = new p308oi.a() { // from class: Zb.j
                                @Override // p308oi.a
                                public final Object invoke() {
                                    onLongClicked.invoke(Integer.valueOf(i15), entities);
                                    return Unit.f62964a;
                                }
                            };
                            interfaceC6988n2.t(objA2);
                        }
                        interfaceC6988n2.J();
                        i16 = i14;
                        i17 = i13;
                        c0912a = c0912a2;
                        D.a(iVarD, title, subtitle, null, imageUrl, c2558y, 0.0f, null, null, z10, iC, (p308oi.a) objA2, str2, false, zIsExplicit, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                        interfaceC6988n2 = interfaceC6988n2;
                        interfaceC6988n2.J();
                    } else {
                        str2 = subtitle2;
                    }
                    z23 = true;
                    zC4 = z23 | z30 | interfaceC6988n2.C(entities);
                    objA2 = interfaceC6988n2.A();
                    if (zC4) {
                        objA2 = new p308oi.a() { // from class: Zb.j
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA2);
                    } else {
                        objA2 = new p308oi.a() { // from class: Zb.j
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    i16 = i14;
                    i17 = i13;
                    c0912a = c0912a2;
                    D.a(iVarD, title, subtitle, null, imageUrl, c2558y, 0.0f, null, null, z10, iC, (p308oi.a) objA2, str2, false, zIsExplicit, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                    interfaceC6988n2 = interfaceC6988n2;
                    interfaceC6988n2.J();
                    mediaEntity = mediaEntity3;
                    f26924a = ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a();
                    String id3 = mediaEntity.getId();
                    Integer numValueOf2 = Integer.valueOf(i10);
                    Boolean boolValueOf2 = Boolean.valueOf(z11);
                    interfaceC6988n2.P(-1931778860);
                    if (((i11 & 458752) ^ 196608) <= 131072) {
                    }
                    if ((i11 & 196608) == 131072) {
                        z24 = true;
                    } else {
                        z24 = false;
                    }
                    mediaEntity2 = mediaEntity;
                    boolean zC9 = z24 | interfaceC6988n2.C(mediaEntity2);
                    if (i16 > 536870912) {
                        nVar = this;
                        if (interfaceC6988n2.O(nVar)) {
                            z25 = true;
                        }
                        boolean z210 = zC9 | z25;
                        if (i17 > 32) {
                        }
                        zC6 = z210 | z26 | interfaceC6988n2.C(f26924a);
                        objA3 = interfaceC6988n2.A();
                        if (zC6) {
                            a aVar6 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                            interfaceC6988n2.t(aVar6);
                            objA3 = aVar6;
                        } else {
                            a aVar7 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                            interfaceC6988n2.t(aVar7);
                            objA3 = aVar7;
                        }
                        interfaceC6988n2.J();
                        V.e(id3, numValueOf2, boolValueOf2, (p) objA3, interfaceC6988n2);
                        interfaceC6988n2.J();
                    }
                    nVar = this;
                    if ((i11 & C.ENCODING_PCM_32BIT) == 536870912) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    boolean z211 = zC9 | z25;
                    if (i17 > 32) {
                    }
                    zC6 = z211 | z26 | interfaceC6988n2.C(f26924a);
                    objA3 = interfaceC6988n2.A();
                    if (zC6) {
                        a aVar8 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                        interfaceC6988n2.t(aVar8);
                        objA3 = aVar8;
                    } else {
                        a aVar9 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                        interfaceC6988n2.t(aVar9);
                        objA3 = aVar9;
                    }
                    interfaceC6988n2.J();
                    V.e(id3, numValueOf2, boolValueOf2, (p) objA3, interfaceC6988n2);
                    interfaceC6988n2.J();
                }
                z15 = zC2;
                z16 = true;
                z17 = z15 | z16;
                Object objA6 = interfaceC6988n2.A();
                if (z17) {
                    obj = new p308oi.a() { // from class: Zb.i
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (type2 != null) {
                                Integer numValueOf3 = Integer.valueOf(i10);
                                this.getClass();
                                onClicked.invoke(numValueOf3, entities, ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f62964a;
                        }
                    };
                    i15 = i10;
                    interfaceC6988n2.t(obj);
                } else {
                    obj = new p308oi.a() { // from class: Zb.i
                        @Override // p308oi.a
                        public final Object invoke() {
                            if (type2 != null) {
                                Integer numValueOf3 = Integer.valueOf(i10);
                                this.getClass();
                                onClicked.invoke(numValueOf3, entities, ClickEvent.ClickTargetType.shelfItem);
                            }
                            return Unit.f62964a;
                        }
                    };
                    i15 = i10;
                    interfaceC6988n2.t(obj);
                }
                interfaceC6988n2.J();
                iVarD = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) obj, BR.topBody);
                List<? extends MediaEntity> list2 = entities;
                arrayList = new ArrayList(p042bi.p.A(list2, 10));
                it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((MediaEntity) it.next()).getType());
                }
                setR0 = v.R0(arrayList);
                type = Type.STATIONS;
                if (setR0.contains(type.getType())) {
                    z18 = false;
                } else {
                    z18 = false;
                }
                if (setR0.contains(type.getType())) {
                    z19 = false;
                } else {
                    z19 = false;
                }
                if (setR0.contains(Type.CURATORS.getType())) {
                    z20 = false;
                } else {
                    z20 = false;
                }
                if (setR0.contains(Type.ARTISTS.getType())) {
                    z21 = false;
                } else {
                    z21 = false;
                }
                if (setR0.contains(Type.UPLOADED_VIDEOS.getType())) {
                    z22 = false;
                } else {
                    z22 = false;
                }
                if (z18) {
                    interfaceC6988n2.P(241569015);
                    zC3 = kotlin.jvm.internal.l.c(mediaEntity3.getType(), type.getType());
                    if (zC3) {
                        attributes3 = mediaEntity3.getAttributes();
                        if (attributes3 != null) {
                            streamingRadioSubType = attributes3.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                            title = mediaEntity3.getTitle();
                        } else {
                            title = mediaEntity3.getTitle();
                        }
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                    if (zC3) {
                        attributes = mediaEntity3.getAttributes();
                        if (attributes != null) {
                            zC5 = kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE);
                        } else {
                            zC5 = false;
                        }
                        if (zC5) {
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
                    if (zC3) {
                        subtitle2 = null;
                    } else {
                        subtitle2 = null;
                    }
                    String imageUrl2 = mediaEntity3.getImageUrl();
                    int iC2 = C4170q0.c(mediaEntity3);
                    boolean zIsExplicit2 = mediaEntity3.isExplicit();
                    interfaceC6988n2.P(-1931842978);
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
                    zC4 = z23 | z30 | interfaceC6988n2.C(entities);
                    objA2 = interfaceC6988n2.A();
                    if (zC4) {
                        objA2 = new p308oi.a() { // from class: Zb.j
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA2);
                    } else {
                        objA2 = new p308oi.a() { // from class: Zb.j
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    i16 = i14;
                    i17 = i13;
                    c0912a = c0912a2;
                    D.a(iVarD, title, subtitle, null, imageUrl2, c2558y, 0.0f, null, null, z10, iC2, (p308oi.a) objA2, str2, false, zIsExplicit2, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                    interfaceC6988n2 = interfaceC6988n2;
                    interfaceC6988n2.J();
                } else {
                    interfaceC6988n2.P(241569015);
                    zC3 = kotlin.jvm.internal.l.c(mediaEntity3.getType(), type.getType());
                    if (zC3) {
                        attributes3 = mediaEntity3.getAttributes();
                        if (attributes3 != null) {
                            streamingRadioSubType = attributes3.getStreamingRadioSubType();
                        } else {
                            streamingRadioSubType = null;
                        }
                        if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                            title = mediaEntity3.getTitle();
                        } else {
                            title = mediaEntity3.getTitle();
                        }
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                    if (zC3) {
                        attributes = mediaEntity3.getAttributes();
                        if (attributes != null) {
                            zC5 = kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE);
                        } else {
                            zC5 = false;
                        }
                        if (zC5) {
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
                    if (zC3) {
                        subtitle2 = null;
                    } else {
                        subtitle2 = null;
                    }
                    String imageUrl3 = mediaEntity3.getImageUrl();
                    int iC3 = C4170q0.c(mediaEntity3);
                    boolean zIsExplicit3 = mediaEntity3.isExplicit();
                    interfaceC6988n2.P(-1931842978);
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
                    zC4 = z23 | z30 | interfaceC6988n2.C(entities);
                    objA2 = interfaceC6988n2.A();
                    if (zC4) {
                        objA2 = new p308oi.a() { // from class: Zb.j
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA2);
                    } else {
                        objA2 = new p308oi.a() { // from class: Zb.j
                            @Override // p308oi.a
                            public final Object invoke() {
                                onLongClicked.invoke(Integer.valueOf(i15), entities);
                                return Unit.f62964a;
                            }
                        };
                        interfaceC6988n2.t(objA2);
                    }
                    interfaceC6988n2.J();
                    i16 = i14;
                    i17 = i13;
                    c0912a = c0912a2;
                    D.a(iVarD, title, subtitle, null, imageUrl3, c2558y, 0.0f, null, null, z10, iC3, (p308oi.a) objA2, str2, false, zIsExplicit3, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                    interfaceC6988n2 = interfaceC6988n2;
                    interfaceC6988n2.J();
                }
                mediaEntity = mediaEntity3;
                f26924a = ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a();
                String id4 = mediaEntity.getId();
                Integer numValueOf3 = Integer.valueOf(i10);
                Boolean boolValueOf3 = Boolean.valueOf(z11);
                interfaceC6988n2.P(-1931778860);
                if (((i11 & 458752) ^ 196608) <= 131072) {
                }
                if ((i11 & 196608) == 131072) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                mediaEntity2 = mediaEntity;
                boolean zC10 = z24 | interfaceC6988n2.C(mediaEntity2);
                if (i16 > 536870912) {
                    nVar = this;
                    if (interfaceC6988n2.O(nVar)) {
                        z25 = true;
                    }
                    boolean z212 = zC10 | z25;
                    if (i17 > 32) {
                    }
                    zC6 = z212 | z26 | interfaceC6988n2.C(f26924a);
                    objA3 = interfaceC6988n2.A();
                    if (zC6) {
                        a aVar10 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                        interfaceC6988n2.t(aVar10);
                        objA3 = aVar10;
                    } else {
                        a aVar11 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                        interfaceC6988n2.t(aVar11);
                        objA3 = aVar11;
                    }
                    interfaceC6988n2.J();
                    V.e(id4, numValueOf3, boolValueOf3, (p) objA3, interfaceC6988n2);
                    interfaceC6988n2.J();
                }
                nVar = this;
                if ((i11 & C.ENCODING_PCM_32BIT) == 536870912) {
                    z25 = true;
                } else {
                    z25 = false;
                }
                boolean z213 = zC10 | z25;
                if (i17 > 32) {
                }
                zC6 = z213 | z26 | interfaceC6988n2.C(f26924a);
                objA3 = interfaceC6988n2.A();
                if (zC6) {
                    a aVar12 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                    interfaceC6988n2.t(aVar12);
                    objA3 = aVar12;
                } else {
                    a aVar13 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                    interfaceC6988n2.t(aVar13);
                    objA3 = aVar13;
                }
                interfaceC6988n2.J();
                V.e(id4, numValueOf3, boolValueOf3, (p) objA3, interfaceC6988n2);
                interfaceC6988n2.J();
            }
            z13 = zO;
            z14 = true;
            zC2 = z13 | z14 | interfaceC6988n2.C(entities);
            int i110 = i11 & 1879048192;
            i14 = i110 ^ C.ENCODING_PCM_32BIT;
            if (i14 > 536870912) {
                z15 = zC2;
                if ((i11 & C.ENCODING_PCM_32BIT) != 536870912) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            } else {
                z15 = zC2;
                if ((i11 & C.ENCODING_PCM_32BIT) != 536870912) {
                    z16 = true;
                } else {
                    z16 = false;
                }
            }
            z17 = z15 | z16;
            Object objA7 = interfaceC6988n2.A();
            if (z17) {
                obj = new p308oi.a() { // from class: Zb.i
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (type2 != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                i15 = i10;
                interfaceC6988n2.t(obj);
            } else {
                obj = new p308oi.a() { // from class: Zb.i
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (type2 != null) {
                            Integer numValueOf4 = Integer.valueOf(i10);
                            this.getClass();
                            onClicked.invoke(numValueOf4, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                i15 = i10;
                interfaceC6988n2.t(obj);
            }
            interfaceC6988n2.J();
            iVarD = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) obj, BR.topBody);
            List<? extends MediaEntity> list3 = entities;
            arrayList = new ArrayList(p042bi.p.A(list3, 10));
            it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(((MediaEntity) it.next()).getType());
            }
            setR0 = v.R0(arrayList);
            type = Type.STATIONS;
            if (setR0.contains(type.getType())) {
                z18 = false;
            } else {
                z18 = false;
            }
            if (setR0.contains(type.getType())) {
                z19 = false;
            } else {
                z19 = false;
            }
            if (setR0.contains(Type.CURATORS.getType())) {
                z20 = false;
            } else {
                z20 = false;
            }
            if (setR0.contains(Type.ARTISTS.getType())) {
                z21 = false;
            } else {
                z21 = false;
            }
            if (setR0.contains(Type.UPLOADED_VIDEOS.getType())) {
                z22 = false;
            } else {
                z22 = false;
            }
            if (z18) {
                interfaceC6988n2.P(241569015);
                zC3 = kotlin.jvm.internal.l.c(mediaEntity3.getType(), type.getType());
                if (zC3) {
                    attributes3 = mediaEntity3.getAttributes();
                    if (attributes3 != null) {
                        streamingRadioSubType = attributes3.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                        title = mediaEntity3.getTitle();
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                } else {
                    title = mediaEntity3.getTitle();
                }
                if (zC3) {
                    attributes = mediaEntity3.getAttributes();
                    if (attributes != null) {
                        zC5 = kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE);
                    } else {
                        zC5 = false;
                    }
                    if (zC5) {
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
                if (zC3) {
                    subtitle2 = null;
                } else {
                    subtitle2 = null;
                }
                String imageUrl4 = mediaEntity3.getImageUrl();
                int iC4 = C4170q0.c(mediaEntity3);
                boolean zIsExplicit4 = mediaEntity3.isExplicit();
                interfaceC6988n2.P(-1931842978);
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
                zC4 = z23 | z30 | interfaceC6988n2.C(entities);
                objA2 = interfaceC6988n2.A();
                if (zC4) {
                    objA2 = new p308oi.a() { // from class: Zb.j
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                } else {
                    objA2 = new p308oi.a() { // from class: Zb.j
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                i16 = i14;
                i17 = i13;
                c0912a = c0912a2;
                D.a(iVarD, title, subtitle, null, imageUrl4, c2558y, 0.0f, null, null, z10, iC4, (p308oi.a) objA2, str2, false, zIsExplicit4, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                interfaceC6988n2 = interfaceC6988n2;
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(241569015);
                zC3 = kotlin.jvm.internal.l.c(mediaEntity3.getType(), type.getType());
                if (zC3) {
                    attributes3 = mediaEntity3.getAttributes();
                    if (attributes3 != null) {
                        streamingRadioSubType = attributes3.getStreamingRadioSubType();
                    } else {
                        streamingRadioSubType = null;
                    }
                    if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                        title = mediaEntity3.getTitle();
                    } else {
                        title = mediaEntity3.getTitle();
                    }
                } else {
                    title = mediaEntity3.getTitle();
                }
                if (zC3) {
                    attributes = mediaEntity3.getAttributes();
                    if (attributes != null) {
                        zC5 = kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE);
                    } else {
                        zC5 = false;
                    }
                    if (zC5) {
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
                if (zC3) {
                    subtitle2 = null;
                } else {
                    subtitle2 = null;
                }
                String imageUrl5 = mediaEntity3.getImageUrl();
                int iC5 = C4170q0.c(mediaEntity3);
                boolean zIsExplicit5 = mediaEntity3.isExplicit();
                interfaceC6988n2.P(-1931842978);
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
                zC4 = z23 | z30 | interfaceC6988n2.C(entities);
                objA2 = interfaceC6988n2.A();
                if (zC4) {
                    objA2 = new p308oi.a() { // from class: Zb.j
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                } else {
                    objA2 = new p308oi.a() { // from class: Zb.j
                        @Override // p308oi.a
                        public final Object invoke() {
                            onLongClicked.invoke(Integer.valueOf(i15), entities);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n2.t(objA2);
                }
                interfaceC6988n2.J();
                i16 = i14;
                i17 = i13;
                c0912a = c0912a2;
                D.a(iVarD, title, subtitle, null, imageUrl5, c2558y, 0.0f, null, null, z10, iC5, (p308oi.a) objA2, str2, false, zIsExplicit5, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
                interfaceC6988n2 = interfaceC6988n2;
                interfaceC6988n2.J();
            }
            mediaEntity = mediaEntity3;
            f26924a = ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a();
            String id5 = mediaEntity.getId();
            Integer numValueOf4 = Integer.valueOf(i10);
            Boolean boolValueOf4 = Boolean.valueOf(z11);
            interfaceC6988n2.P(-1931778860);
            if (((i11 & 458752) ^ 196608) <= 131072) {
            }
            if ((i11 & 196608) == 131072) {
                z24 = true;
            } else {
                z24 = false;
            }
            mediaEntity2 = mediaEntity;
            boolean zC11 = z24 | interfaceC6988n2.C(mediaEntity2);
            if (i16 > 536870912) {
                nVar = this;
                if (interfaceC6988n2.O(nVar)) {
                    z25 = true;
                }
                boolean z214 = zC11 | z25;
                if (i17 > 32) {
                }
                zC6 = z214 | z26 | interfaceC6988n2.C(f26924a);
                objA3 = interfaceC6988n2.A();
                if (zC6) {
                    a aVar14 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                    interfaceC6988n2.t(aVar14);
                    objA3 = aVar14;
                } else {
                    a aVar15 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                    interfaceC6988n2.t(aVar15);
                    objA3 = aVar15;
                }
                interfaceC6988n2.J();
                V.e(id5, numValueOf4, boolValueOf4, (p) objA3, interfaceC6988n2);
                interfaceC6988n2.J();
            }
            nVar = this;
            if ((i11 & C.ENCODING_PCM_32BIT) == 536870912) {
                z25 = true;
            } else {
                z25 = false;
            }
            boolean z215 = zC11 | z25;
            if (i17 > 32) {
            }
            zC6 = z215 | z26 | interfaceC6988n2.C(f26924a);
            objA3 = interfaceC6988n2.A();
            if (zC6) {
                a aVar16 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                interfaceC6988n2.t(aVar16);
                objA3 = aVar16;
            } else {
                a aVar17 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                interfaceC6988n2.t(aVar17);
                objA3 = aVar17;
            }
            interfaceC6988n2.J();
            V.e(id5, numValueOf4, boolValueOf4, (p) objA3, interfaceC6988n2);
            interfaceC6988n2.J();
        }
        i12 = 29360128;
        z12 = true;
        boolean z216 = zC7 | z12;
        i13 = (i11 & 112) ^ 48;
        zC = z216 | ((i13 <= 32 && interfaceC6988n2.e(i10)) || (i11 & 48) == 32) | interfaceC6988n2.C(entities);
        objA = interfaceC6988n2.A();
        if (zC) {
            objA = new p308oi.a() { // from class: Zb.h
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n2.t(objA);
        } else {
            objA = new p308oi.a() { // from class: Zb.h
                @Override // p308oi.a
                public final Object invoke() {
                    aVar.a(0);
                    onLongClicked.invoke(Integer.valueOf(i10), entities);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n2.t(objA);
        }
        p308oi.a aVar18 = (p308oi.a) objA;
        interfaceC6988n2.J();
        interfaceC6988n2.P(-1931910167);
        zO = interfaceC6988n2.O(type2) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n2.O(onClicked)) || (i11 & 1572864) == 1048576);
        if (i13 > 32) {
            z13 = zO;
            if ((i11 & 48) != 32) {
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z13 = zO;
            if ((i11 & 48) != 32) {
                z14 = true;
            } else {
                z14 = false;
            }
        }
        zC2 = z13 | z14 | interfaceC6988n2.C(entities);
        int i111 = i11 & 1879048192;
        i14 = i111 ^ C.ENCODING_PCM_32BIT;
        if (i14 > 536870912) {
            z15 = zC2;
            if ((i11 & C.ENCODING_PCM_32BIT) != 536870912) {
                z16 = true;
            } else {
                z16 = false;
            }
        } else {
            z15 = zC2;
            if ((i11 & C.ENCODING_PCM_32BIT) != 536870912) {
                z16 = true;
            } else {
                z16 = false;
            }
        }
        z17 = z15 | z16;
        Object objA8 = interfaceC6988n2.A();
        if (z17) {
            obj = new p308oi.a() { // from class: Zb.i
                @Override // p308oi.a
                public final Object invoke() {
                    if (type2 != null) {
                        Integer numValueOf5 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf5, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i15 = i10;
            interfaceC6988n2.t(obj);
        } else {
            obj = new p308oi.a() { // from class: Zb.i
                @Override // p308oi.a
                public final Object invoke() {
                    if (type2 != null) {
                        Integer numValueOf5 = Integer.valueOf(i10);
                        this.getClass();
                        onClicked.invoke(numValueOf5, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i15 = i10;
            interfaceC6988n2.t(obj);
        }
        interfaceC6988n2.J();
        iVarD = U.d(modifier, kVar, null, false, aVar18, (p308oi.a) obj, BR.topBody);
        List<? extends MediaEntity> list4 = entities;
        arrayList = new ArrayList(p042bi.p.A(list4, 10));
        it = list4.iterator();
        while (it.hasNext()) {
            arrayList.add(((MediaEntity) it.next()).getType());
        }
        setR0 = v.R0(arrayList);
        type = Type.STATIONS;
        if (setR0.contains(type.getType())) {
            z18 = false;
        } else {
            z18 = false;
        }
        if (setR0.contains(type.getType())) {
            z19 = false;
        } else {
            z19 = false;
        }
        if (setR0.contains(Type.CURATORS.getType())) {
            z20 = false;
        } else {
            z20 = false;
        }
        if (setR0.contains(Type.ARTISTS.getType())) {
            z21 = false;
        } else {
            z21 = false;
        }
        if (setR0.contains(Type.UPLOADED_VIDEOS.getType())) {
            z22 = false;
        } else {
            z22 = false;
        }
        if (z18) {
            interfaceC6988n2.P(241569015);
            zC3 = kotlin.jvm.internal.l.c(mediaEntity3.getType(), type.getType());
            if (zC3) {
                attributes3 = mediaEntity3.getAttributes();
                if (attributes3 != null) {
                    streamingRadioSubType = attributes3.getStreamingRadioSubType();
                } else {
                    streamingRadioSubType = null;
                }
                if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                    title = mediaEntity3.getTitle();
                } else {
                    title = mediaEntity3.getTitle();
                }
            } else {
                title = mediaEntity3.getTitle();
            }
            if (zC3) {
                attributes = mediaEntity3.getAttributes();
                if (attributes != null) {
                    zC5 = kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE);
                } else {
                    zC5 = false;
                }
                if (zC5) {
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
            if (zC3) {
                subtitle2 = null;
            } else {
                subtitle2 = null;
            }
            String imageUrl6 = mediaEntity3.getImageUrl();
            int iC6 = C4170q0.c(mediaEntity3);
            boolean zIsExplicit6 = mediaEntity3.isExplicit();
            interfaceC6988n2.P(-1931842978);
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
            zC4 = z23 | z30 | interfaceC6988n2.C(entities);
            objA2 = interfaceC6988n2.A();
            if (zC4) {
                objA2 = new p308oi.a() { // from class: Zb.j
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            } else {
                objA2 = new p308oi.a() { // from class: Zb.j
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            i16 = i14;
            i17 = i13;
            c0912a = c0912a2;
            D.a(iVarD, title, subtitle, null, imageUrl6, c2558y, 0.0f, null, null, z10, iC6, (p308oi.a) objA2, str2, false, zIsExplicit6, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
            interfaceC6988n2 = interfaceC6988n2;
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(241569015);
            zC3 = kotlin.jvm.internal.l.c(mediaEntity3.getType(), type.getType());
            if (zC3) {
                attributes3 = mediaEntity3.getAttributes();
                if (attributes3 != null) {
                    streamingRadioSubType = attributes3.getStreamingRadioSubType();
                } else {
                    streamingRadioSubType = null;
                }
                if (kotlin.jvm.internal.l.c(streamingRadioSubType, RadioStation.EPISODE)) {
                    title = mediaEntity3.getTitle();
                } else {
                    title = mediaEntity3.getTitle();
                }
            } else {
                title = mediaEntity3.getTitle();
            }
            if (zC3) {
                attributes = mediaEntity3.getAttributes();
                if (attributes != null) {
                    zC5 = kotlin.jvm.internal.l.c(attributes.getIsLive(), Boolean.TRUE);
                } else {
                    zC5 = false;
                }
                if (zC5) {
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
            if (zC3) {
                subtitle2 = null;
            } else {
                subtitle2 = null;
            }
            String imageUrl7 = mediaEntity3.getImageUrl();
            int iC7 = C4170q0.c(mediaEntity3);
            boolean zIsExplicit7 = mediaEntity3.isExplicit();
            interfaceC6988n2.P(-1931842978);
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
            zC4 = z23 | z30 | interfaceC6988n2.C(entities);
            objA2 = interfaceC6988n2.A();
            if (zC4) {
                objA2 = new p308oi.a() { // from class: Zb.j
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            } else {
                objA2 = new p308oi.a() { // from class: Zb.j
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i15), entities);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            i16 = i14;
            i17 = i13;
            c0912a = c0912a2;
            D.a(iVarD, title, subtitle, null, imageUrl7, c2558y, 0.0f, null, null, z10, iC7, (p308oi.a) objA2, str2, false, zIsExplicit7, interfaceC6988n2, (i11 << 15) & 1879048192, 3072, BR.useBigFont);
            interfaceC6988n2 = interfaceC6988n2;
            interfaceC6988n2.J();
        }
        mediaEntity = mediaEntity3;
        f26924a = ((N8.q) interfaceC6988n2.y(Rb.n.f17014i)).getF26924a();
        String id6 = mediaEntity.getId();
        Integer numValueOf5 = Integer.valueOf(i10);
        Boolean boolValueOf5 = Boolean.valueOf(z11);
        interfaceC6988n2.P(-1931778860);
        if (((i11 & 458752) ^ 196608) <= 131072) {
        }
        if ((i11 & 196608) == 131072) {
            z24 = true;
        } else {
            z24 = false;
        }
        mediaEntity2 = mediaEntity;
        boolean zC12 = z24 | interfaceC6988n2.C(mediaEntity2);
        if (i16 > 536870912) {
            nVar = this;
            if (interfaceC6988n2.O(nVar)) {
                z25 = true;
            }
            boolean z217 = zC12 | z25;
            if (i17 > 32) {
            }
            zC6 = z217 | z26 | interfaceC6988n2.C(f26924a);
            objA3 = interfaceC6988n2.A();
            if (zC6) {
                a aVar19 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                interfaceC6988n2.t(aVar19);
                objA3 = aVar19;
            } else {
                a aVar110 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
                interfaceC6988n2.t(aVar110);
                objA3 = aVar110;
            }
            interfaceC6988n2.J();
            V.e(id6, numValueOf5, boolValueOf5, (p) objA3, interfaceC6988n2);
            interfaceC6988n2.J();
        }
        nVar = this;
        if ((i11 & C.ENCODING_PCM_32BIT) == 536870912) {
            z25 = true;
        } else {
            z25 = false;
        }
        boolean z218 = zC12 | z25;
        if (i17 > 32) {
        }
        zC6 = z218 | z26 | interfaceC6988n2.C(f26924a);
        objA3 = interfaceC6988n2.A();
        if (zC6) {
            a aVar111 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
            interfaceC6988n2.t(aVar111);
            objA3 = aVar111;
        } else {
            a aVar112 = new a(str, mediaEntity2, nVar, i10, f26924a, null);
            interfaceC6988n2.t(aVar112);
            objA3 = aVar112;
        }
        interfaceC6988n2.J();
        V.e(id6, numValueOf5, boolValueOf5, (p) objA3, interfaceC6988n2);
        interfaceC6988n2.J();
    }

    public final void b(final O0.i iVar, final int i10, final List list, final C2558y c2558y, final MediaEntity mediaEntity, MediaEntity mediaEntity2, final boolean z10, final boolean z11, final p pVar, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C2558y c2558y2;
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
        C6994q c6994qI = interfaceC6988n.i(560933474);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.O(iVar) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.C(list) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            c2558y2 = c2558y;
            i12 |= c6994qI.O(c2558y2) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            c2558y2 = c2558y;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c6994qI.C(mediaEntity) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            mediaEntity3 = mediaEntity2;
            i12 |= c6994qI.C(mediaEntity3) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE;
        } else {
            mediaEntity3 = mediaEntity2;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c6994qI.c(z10) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            z12 = z11;
            i12 |= c6994qI.c(z12) ? 8388608 : 4194304;
        } else {
            z12 = z11;
        }
        if ((100663296 & i11) == 0) {
            i12 |= c6994qI.C(pVar) ? 67108864 : 33554432;
        }
        if ((38347923 & i12) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else {
            String type = mediaEntity3.getType();
            if (kotlin.jvm.internal.l.c(type, Type.ARTISTS.getType())) {
                c6994qI.P(-1298991441);
                if (z10) {
                    c6994qI.P(-1298960906);
                    int i13 = i12 & 14;
                    int i14 = i12 << 6;
                    L.a(iVar, mediaEntity.getTitle(), null, null, mediaEntity.getImageUrl(), c2558y2, 0.0f, p003a0.h.f28635a, null, z12, mediaEntity.isFavorite(), C4170q0.c(mediaEntity), true, c6994qI, i13 | (i14 & 458752) | (i14 & 1879048192), BR.showDescription, 332);
                    c6994qI.Y(false);
                } else {
                    c6994qI.P(-1298397016);
                    C2564b.a(iVar, null, mediaEntity.getTitle(), mediaEntity.getImageUrl(), c2558y, false, null, C4170q0.c(mediaEntity), mediaEntity.isFavorite(), null, null, null, 0, c6994qI, (i12 & 14) | ((i12 << 3) & 57344), 7778);
                    c6994qI.Y(false);
                }
                c6994qI.Y(false);
            } else {
                int i15 = 1879048192;
                boolean zC = kotlin.jvm.internal.l.c(type, Type.SONGS.getType());
                InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
                if (zC) {
                    c6994qI.P(-1297917725);
                    String title2 = mediaEntity.getTitle();
                    String subtitle2 = mediaEntity.getSubtitle();
                    String imageUrl = mediaEntity.getImageUrl();
                    boolean zIsFavorite = mediaEntity.isFavorite();
                    boolean zIsExplicit = mediaEntity.isExplicit();
                    String id2 = mediaEntity.getId();
                    p144gc.d dVarD = p144gc.d.d();
                    boolean z13 = true;
                    Context context = (Context) c6994qI.y(AndroidCompositionLocals_androidKt.f29972b);
                    dVarD.getClass();
                    boolean zF = G0.F(mediaEntity, !p144gc.d.c(context));
                    int iC = C4170q0.c(mediaEntity);
                    c6994qI.P(789438826);
                    boolean z14 = (i12 & 234881024) == 67108864;
                    if ((i12 & 112) != 32) {
                        z13 = false;
                    }
                    boolean zC2 = z14 | z13 | c6994qI.C(list);
                    Object objA = c6994qI.A();
                    if (zC2 || objA == c0912a) {
                        objA = new k(i10, list, pVar);
                        c6994qI.t(objA);
                    }
                    c6994qI.Y(false);
                    J0.a(iVar, null, id2, title2, subtitle2, null, null, imageUrl, c2558y, 0.0f, null, z11, zIsFavorite, zIsExplicit, zF, iC, (p308oi.a) objA, null, c6994qI, (i12 & 14) | ((i12 << 15) & 234881024), (i12 >> 18) & 112, 394850);
                    c6994qI.Y(false);
                } else {
                    boolean z15 = true;
                    Type type2 = Type.STATIONS;
                    if (kotlin.jvm.internal.l.c(type, type2.getType())) {
                        c6994qI.P(-1296926779);
                        if (z10) {
                            c6994qI.P(-1296903374);
                            boolean zC3 = kotlin.jvm.internal.l.c(mediaEntity.getType(), type2.getType());
                            if (zC3) {
                                Attributes attributes3 = mediaEntity.getAttributes();
                                if (!kotlin.jvm.internal.l.c(attributes3 != null ? attributes3.getStreamingRadioSubType() : null, RadioStation.EPISODE) || (attributes2 = mediaEntity.getAttributes()) == null || (editorialNotes2 = attributes2.getEditorialNotes()) == null || (title = editorialNotes2.getName()) == null) {
                                    title = mediaEntity.getTitle();
                                }
                            } else {
                                title = mediaEntity.getTitle();
                            }
                            String str3 = title;
                            if (zC3) {
                                Attributes attributes4 = mediaEntity.getAttributes();
                                if (attributes4 != null ? kotlin.jvm.internal.l.c(attributes4.getIsLive(), Boolean.TRUE) : false) {
                                    subtitle = mediaEntity.getSubtitle();
                                } else {
                                    Attributes attributes5 = mediaEntity.getAttributes();
                                    subtitle = (attributes5 == null || (editorialNotes = attributes5.getEditorialNotes()) == null) ? null : editorialNotes.getShort();
                                }
                            } else {
                                i15 = 1879048192;
                                subtitle = mediaEntity.getSubtitle();
                            }
                            if (zC3) {
                                String subtitle3 = mediaEntity.getSubtitle();
                                str2 = (subtitle3 == null || subtitle3.equals(p300oa.g.b(mediaEntity))) ? null : subtitle3;
                            } else {
                                str2 = null;
                            }
                            String imageUrl2 = mediaEntity.getImageUrl();
                            int iC2 = C4170q0.c(mediaEntity);
                            boolean zIsExplicit2 = mediaEntity.isExplicit();
                            c6994qI.P(789476786);
                            boolean z16 = (i12 & 234881024) == 67108864;
                            if ((i12 & 112) != 32) {
                                z15 = false;
                            }
                            boolean zC4 = z16 | z15 | c6994qI.C(list);
                            Object objA2 = c6994qI.A();
                            if (zC4 || objA2 == c0912a) {
                                objA2 = new p308oi.a() { // from class: Zb.l
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        pVar.invoke(Integer.valueOf(i10), list);
                                        return Unit.f62964a;
                                    }
                                };
                                c6994qI.t(objA2);
                            }
                            c6994qI.Y(false);
                            int i16 = i12 & 14;
                            int i17 = i12 << 6;
                            D.a(iVar, str3, subtitle, null, imageUrl2, c2558y, 0.0f, null, null, z11, iC2, (p308oi.a) objA2, str2, false, zIsExplicit2, c6994qI, i16 | (i17 & 458752) | (i17 & i15), 3072, BR.useBigFont);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(-1295867230);
                            String title3 = mediaEntity.getTitle();
                            c6994qI.P(-233105471);
                            String subtitle4 = mediaEntity.getSubtitle();
                            if (subtitle4 == null) {
                                c6994qI.P(1922064422);
                                com.apple.android.music.mediaapi.models.RadioStation radioStation = mediaEntity instanceof com.apple.android.music.mediaapi.models.RadioStation ? (com.apple.android.music.mediaapi.models.RadioStation) mediaEntity : null;
                                String streamingRadioSubType = (radioStation == null || (attributes = radioStation.getAttributes()) == null) ? null : attributes.getStreamingRadioSubType();
                                String strS = (streamingRadioSubType == null || streamingRadioSubType.length() == 0) ? O1.q.s(c6994qI, R.string.radio_station) : null;
                                c6994qI.Y(false);
                                str = strS;
                            } else {
                                str = subtitle4;
                            }
                            c6994qI.Y(false);
                            x0.a(iVar, null, null, title3, str, null, mediaEntity.getImageUrl(), null, c2558y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C4170q0.c(mediaEntity), null, null, 0, null, 0, c6994qI, (i12 & 14) | ((i12 << 15) & 234881024), 0, 509094);
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(false);
                    } else if (kotlin.jvm.internal.l.c(type, Type.APPLE_CURATORS.getType()) || kotlin.jvm.internal.l.c(type, Type.CURATORS.getType())) {
                        c6994qI.P(-1295116565);
                        if (z10) {
                            c6994qI.P(-1295092106);
                            int i18 = i12 & 14;
                            int i19 = i12 << 6;
                            L.a(iVar, mediaEntity.getTitle(), null, null, mediaEntity.getImageUrl(), c2558y, 0.0f, p003a0.h.f28635a, null, z11, mediaEntity.isFavorite(), C4170q0.c(mediaEntity), true, c6994qI, i18 | (i19 & 458752) | (i19 & 1879048192), BR.showDescription, 332);
                            c6994qI.Y(false);
                        } else {
                            c6994qI.P(-1294522140);
                            x0.a(iVar, null, null, mediaEntity.getTitle(), mediaEntity.getSubtitle(), null, mediaEntity.getImageUrl(), null, c2558y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C4170q0.c(mediaEntity), null, null, 0, null, 0, c6994qI, (i12 & 14) | ((i12 << 15) & 234881024), 0, 509094);
                            c6994qI.Y(false);
                        }
                        c6994qI.Y(false);
                    } else {
                        c6994qI.P(-1293876844);
                        x0.a(iVar, null, null, mediaEntity.getTitle(), mediaEntity.getSubtitle(), null, mediaEntity.getImageUrl(), null, c2558y, mediaEntity.getImageAspectRatio(), null, mediaEntity.isExplicit(), mediaEntity.isFavorite(), C4170q0.c(mediaEntity), null, null, 0, null, 0, c6994qI, (i12 & 14) | ((i12 << 15) & 234881024), 0, 509094);
                        c6994qI.Y(false);
                    }
                }
            }
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: Zb.m
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i11 | 1);
                    MediaEntity mediaEntity4 = mediaEntity;
                    MediaEntity mediaEntity5 = mediaEntity3;
                    boolean z17 = z11;
                    p pVar2 = pVar;
                    this.f28300a.b(iVar, i10, list, c2558y, mediaEntity4, mediaEntity5, z10, z17, pVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
