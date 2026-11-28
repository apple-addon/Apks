package p242la;

import F3.m;
import H4.b;
import K.U;
import O0.i;
import Q.k;
import Rb.A;
import Rb.I;
import Rb.n;
import Sb.W4;
import Ua.E;
import V0.C2558y;
import Vb.C0;
import Vb.C2596y;
import Vb.J;
import Vb.J0;
import Vb.V;
import Vb.x0;
import W8.d;
import Zb.e;
import Zb.f;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.google.android.exoplayer2.C;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p020ai.t;
import p036bc.g;
import p042bi.v;
import p069d1.a;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p338q8.G0;
import p506z0.C6994q;
import p506z0.InterfaceC6988n;
import p506z0.S0;

/* JADX INFO: renamed from: la.t1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C5377t1 extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f64180a;

    public C5377t1(boolean z10) {
        this.f64180a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:191:0x054c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x017d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:98:0x0271  */
    @Override // Zb.f, Zb.g
    public final void a(i modifier, int i10, final List<? extends MediaEntity> entities, d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        C5377t1 c5377t1;
        MediaEntity mediaEntity;
        boolean z12;
        boolean zC;
        Object obj;
        boolean zO;
        Object obj2;
        final String str2;
        List<? extends MediaEntity> list;
        i iVarD;
        InterfaceC6988n interfaceC6988n2;
        C2558y c2558y;
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        InterfaceC6988n interfaceC6988n3;
        EditorialNotes editorialNotes4;
        Context context;
        boolean zO2;
        Object obj3;
        boolean zC2;
        Object obj4;
        final int i12 = i10;
        l.g(modifier, "modifier");
        l.g(entities, "entities");
        l.g(gridType, "gridType");
        l.g(onClicked, "onClicked");
        l.g(onLongClicked, "onLongClicked");
        interfaceC6988n.P(994151879);
        MediaEntity mediaEntity2 = entities.get(i12);
        a aVar = (a) interfaceC6988n.y(C5675o0.l);
        String type = mediaEntity2.getType();
        boolean z13 = !l.c(type, Type.CONCERTS.getType()) || ((mediaEntity2 instanceof Concert) && ((Concert) mediaEntity2).getStartLocalDateTime() != null);
        interfaceC6988n.P(1657161583);
        if (z13) {
            c5377t1 = this;
            c5377t1.f(mediaEntity2, i12, str, interfaceC6988n, (i11 & 112) | ((i11 >> 9) & 896) | ((i11 >> 18) & 7168));
        } else {
            c5377t1 = this;
        }
        interfaceC6988n.J();
        String artworkBGColor = mediaEntity2.getArtworkBGColor();
        str = null;
        String str3 = null;
        str = null;
        String str4 = null;
        subtitle = null;
        subtitle = null;
        subtitle = null;
        String subtitle = null;
        C2558y c2558y2 = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
        interfaceC6988n.P(1657186093);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        Object objB = objA;
        if (objA == c0912a) {
            objB = b.b(interfaceC6988n);
        }
        k kVar = (k) objB;
        interfaceC6988n.J();
        interfaceC6988n.P(1657179971);
        int i13 = (i11 & 29360128) ^ 12582912;
        int i14 = 1;
        boolean zC3 = interfaceC6988n.C(aVar) | ((i13 > 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608);
        int i15 = (i11 & 112) ^ 48;
        if (i15 <= 32 || !interfaceC6988n.e(i12)) {
            mediaEntity = mediaEntity2;
            if ((i11 & 48) != 32) {
                z12 = false;
            }
            zC = z12 | zC3 | interfaceC6988n.C(entities);
            Object objA2 = interfaceC6988n.A();
            obj = objA2;
            if (zC || objA2 == c0912a) {
                E e10 = new E(aVar, onLongClicked, i12, entities);
                interfaceC6988n.t(e10);
                obj = e10;
            }
            p308oi.a aVar2 = (p308oi.a) obj;
            interfaceC6988n.J();
            interfaceC6988n.P(1657173830);
            zO = interfaceC6988n.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i15 <= 32 && interfaceC6988n.e(i12)) || (i11 & 48) == 32) | interfaceC6988n.C(entities) | ((((i11 & 1879048192) ^ C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC6988n.O(c5377t1)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912);
            Object objA3 = interfaceC6988n.A();
            if (!zO || objA3 == c0912a) {
                str2 = type;
                obj2 = new p308oi.a() { // from class: la.o1
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (str2 != null) {
                            Integer numValueOf = Integer.valueOf(i12);
                            this.getClass();
                            onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f62964a;
                    }
                };
                i12 = i12;
                list = entities;
                interfaceC6988n.t(obj2);
            } else {
                obj2 = objA3;
                list = entities;
                str2 = type;
            }
            interfaceC6988n.J();
            iVarD = U.d(modifier, kVar, null, false, aVar2, (p308oi.a) obj2, BR.topBody);
            if (l.c(str2, Type.SONGS.getType())) {
                interfaceC6988n.P(-166654341);
                context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
                String id2 = mediaEntity.getId();
                Long persistentId = mediaEntity.getPersistentId();
                interfaceC6988n.P(1657193715);
                zO2 = interfaceC6988n.O(id2) | interfaceC6988n.O(persistentId);
                Object objA4 = interfaceC6988n.A();
                obj3 = objA4;
                if (zO2 || objA4 == c0912a) {
                    p144gc.d.d().getClass();
                    Boolean boolValueOf = Boolean.valueOf(G0.F(mediaEntity, !p144gc.d.c(context)));
                    interfaceC6988n.t(boolValueOf);
                    obj3 = boolValueOf;
                }
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                interfaceC6988n.J();
                String title = mediaEntity.getTitle();
                t tVar = p223ka.d.f62653a;
                String strK = ka.d.a.k(mediaEntity);
                String imageUrl = mediaEntity.getImageUrl();
                boolean zIsFavorite = mediaEntity.isFavorite();
                boolean zIsExplicit = mediaEntity.isExplicit();
                String id3 = mediaEntity.getId();
                int iC = C4170q0.c(mediaEntity);
                W4 w10 = new W4(p423ue.a.l(mediaEntity, 0, interfaceC6988n, 0, 6), mediaEntity.getContentType());
                interfaceC6988n.P(1657221339);
                zC2 = ((i13 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i15 <= 32 && interfaceC6988n.e(i12)) || (i11 & 48) == 32) | interfaceC6988n.C(list);
                Object objA5 = interfaceC6988n.A();
                obj4 = objA5;
                if (zC2 || objA5 == c0912a) {
                    Zb.d dVar = new Zb.d(onLongClicked, i12, list, i14);
                    interfaceC6988n.t(dVar);
                    obj4 = dVar;
                }
                interfaceC6988n.J();
                J0.a(iVarD, null, id3, title, strK, null, null, imageUrl, c2558y2, 0.0f, null, z10, zIsFavorite, zIsExplicit, zBooleanValue, iC, (p308oi.a) obj4, w10, interfaceC6988n, 0, (i11 >> 9) & 112, 263778);
                interfaceC6988n.J();
            } else {
                interfaceC6988n2 = interfaceC6988n;
                c2558y = c2558y2;
                if (!l.c(str2, Type.MOVIES.getType()) || l.c(str2, Type.UPLOADED_VIDEOS.getType())) {
                    MediaEntity mediaEntity3 = mediaEntity;
                    interfaceC6988n2.P(-165239842);
                    String title2 = mediaEntity3.getTitle();
                    Attributes attributes = mediaEntity3.getAttributes();
                    O1.a(iVarD, title2, B1.f(attributes != null ? attributes.getDurationInMilliseconds() : null), mediaEntity3.getImageUrl(), c2558y, 0.0f, p199j7.a.SPECIFIC_RECTANGLE, 0, mediaEntity3.isExplicit(), mediaEntity3.isFavorite(), C4170q0.c(mediaEntity3), interfaceC6988n2, 12582912, 336);
                    interfaceC6988n.J();
                } else {
                    if (l.c(str2, Type.MUSIC_VIDEOS.getType())) {
                        interfaceC6988n2.P(-164593213);
                        t tVar2 = p223ka.d.f62653a;
                        Attributes attributes2 = mediaEntity.getAttributes();
                        String strF = ka.d.a.f(attributes2 != null ? attributes2.getReleaseDate() : null);
                        String title3 = mediaEntity.getTitle();
                        String imageUrl2 = mediaEntity.getImageUrl();
                        float imageAspectRatio = mediaEntity.getImageAspectRatio();
                        int iC2 = C4170q0.c(mediaEntity);
                        MediaEntity mediaEntity4 = mediaEntity;
                        O1.a(iVarD, title3, strF, imageUrl2, c2558y, imageAspectRatio, p199j7.a.SPECIFIC_RECTANGLE, strF == null ? 2 : 1, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), iC2, interfaceC6988n2, 12582912, 16);
                        interfaceC6988n2.J();
                    } else {
                        MediaEntity mediaEntity5 = mediaEntity;
                        if (l.c(str2, Type.STATIONS.getType())) {
                            interfaceC6988n2.P(-163741581);
                            if (v.T(C5380u1.f64187a, ((A) interfaceC6988n2.y(n.f17019o)).f16963a)) {
                                interfaceC6988n2.P(-163687641);
                                String subtitle2 = mediaEntity5.getSubtitle();
                                String title4 = mediaEntity5.getTitle();
                                Attributes attributes3 = mediaEntity5.getAttributes();
                                if (attributes3 != null && (editorialNotes4 = attributes3.getEditorialNotes()) != null) {
                                    str3 = editorialNotes4.getShort();
                                }
                                boolean z14 = false;
                                String imageUrl3 = mediaEntity5.getImageUrl();
                                float imageAspectRatio2 = mediaEntity5.getImageAspectRatio();
                                int iC3 = C4170q0.c(mediaEntity5);
                                p199j7.a aVar3 = p199j7.a.SPECIFIC_RECTANGLE;
                                boolean zIsExplicit2 = mediaEntity5.isExplicit();
                                interfaceC6988n2.P(1657317923);
                                boolean z15 = (i13 > 8388608 && interfaceC6988n2.O(onLongClicked)) || (i11 & 12582912) == 8388608;
                                if ((i15 > 32 && interfaceC6988n2.e(i12)) || (i11 & 48) == 32) {
                                    z14 = true;
                                }
                                boolean zC4 = z15 | z14 | interfaceC6988n2.C(list);
                                Object objA6 = interfaceC6988n2.A();
                                if (zC4 || objA6 == c0912a) {
                                    objA6 = new e(onLongClicked, i12, list, 1);
                                    interfaceC6988n2.t(objA6);
                                }
                                interfaceC6988n2.J();
                                C0.a(iVarD, subtitle2, title4, str3, imageUrl3, c2558y, imageAspectRatio2, aVar3, z10, zIsExplicit2, iC3, (p308oi.a) objA6, interfaceC6988n2, ((i11 << 12) & 234881024) | 12582912);
                                interfaceC6988n3 = interfaceC6988n2;
                                interfaceC6988n3.J();
                            } else {
                                interfaceC6988n2.P(-162599386);
                                super.a(modifier, i12, list, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n, i11 & 2147483646);
                                interfaceC6988n3 = interfaceC6988n;
                                interfaceC6988n3.J();
                            }
                            interfaceC6988n3.J();
                        } else if (l.c(str2, Type.ALBUMS.getType())) {
                            interfaceC6988n2.P(-161975945);
                            String title5 = mediaEntity5.getTitle();
                            String imageUrl4 = mediaEntity5.getImageUrl();
                            float imageAspectRatio3 = mediaEntity5.getImageAspectRatio();
                            int iC4 = C4170q0.c(mediaEntity5);
                            boolean zIsExplicit3 = mediaEntity5.isExplicit();
                            boolean zIsFavorite2 = mediaEntity5.isFavorite();
                            A a10 = (A) interfaceC6988n2.y(n.f17019o);
                            boolean z16 = this.f64180a;
                            if (!z16 || gridType == d.Swiping) {
                                interfaceC6988n2.P(-160860658);
                                if (!z16 && l.c(a10.f16963a, "ESSENTIALS")) {
                                    Attributes attributes4 = mediaEntity5.getAttributes();
                                    if (attributes4 != null && (editorialNotes2 = attributes4.getEditorialNotes()) != null) {
                                        subtitle = editorialNotes2.getShort();
                                    }
                                } else if (l.c(a10.f16963a, "MORE_TO_HEAR")) {
                                    Attributes attributes5 = mediaEntity5.getAttributes();
                                    if (attributes5 != null && (editorialNotes = attributes5.getEditorialNotes()) != null) {
                                        subtitle = editorialNotes.getStandard();
                                    }
                                } else if (C5380u1.a(a10)) {
                                    t tVar3 = p223ka.d.f62653a;
                                    Attributes attributes6 = mediaEntity5.getAttributes();
                                    subtitle = ka.d.a.f(attributes6 != null ? attributes6.getReleaseDate() : null);
                                } else {
                                    subtitle = mediaEntity5.getSubtitle();
                                }
                                x0.a(iVarD, null, null, title5, subtitle, null, imageUrl4, null, c2558y, imageAspectRatio3, null, zIsExplicit3, zIsFavorite2, iC4, null, J.a(interfaceC6988n2), 0, ((g) interfaceC6988n2.y(n.f17010e)).f35694G.d(interfaceC6988n2), (z16 || !l.c(a10.f16963a, "ESSENTIALS")) ? 1 : 2, interfaceC6988n, 0, 0, 83110);
                                interfaceC6988n2 = interfaceC6988n;
                                interfaceC6988n2.J();
                            } else {
                                interfaceC6988n2.P(-161546316);
                                Attributes attributes7 = mediaEntity5.getAttributes();
                                if (attributes7 != null && (editorialNotes3 = attributes7.getEditorialNotes()) != null) {
                                    str4 = editorialNotes3.getShort();
                                }
                                C2596y.a(iVarD, title5, str4, imageUrl4, c2558y, imageAspectRatio3, p199j7.a.SPECIFIC_RECTANGLE, z10, zIsExplicit3, iC4, zIsFavorite2, interfaceC6988n2, ((i11 << 9) & 29360128) | 1572864);
                                interfaceC6988n2.J();
                            }
                            interfaceC6988n2.J();
                        } else {
                            interfaceC6988n2.P(-159996874);
                            super.a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n2, i11 & 2147483646);
                            interfaceC6988n2.J();
                        }
                    }
                }
            }
            interfaceC6988n.J();
        }
        mediaEntity = mediaEntity2;
        z12 = true;
        zC = z12 | zC3 | interfaceC6988n.C(entities);
        Object objA7 = interfaceC6988n.A();
        obj = objA7;
        if (zC) {
            E e11 = new E(aVar, onLongClicked, i12, entities);
            interfaceC6988n.t(e11);
            obj = e11;
        } else {
            E e12 = new E(aVar, onLongClicked, i12, entities);
            interfaceC6988n.t(e12);
            obj = e12;
        }
        p308oi.a aVar4 = (p308oi.a) obj;
        interfaceC6988n.J();
        interfaceC6988n.P(1657173830);
        zO = interfaceC6988n.O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC6988n.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i15 <= 32 && interfaceC6988n.e(i12)) || (i11 & 48) == 32) | interfaceC6988n.C(entities) | ((((i11 & 1879048192) ^ C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC6988n.O(c5377t1)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912);
        Object objA8 = interfaceC6988n.A();
        if (zO) {
            str2 = type;
            obj2 = new p308oi.a() { // from class: la.o1
                @Override // p308oi.a
                public final Object invoke() {
                    if (str2 != null) {
                        Integer numValueOf = Integer.valueOf(i12);
                        this.getClass();
                        onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i12 = i12;
            list = entities;
            interfaceC6988n.t(obj2);
        } else {
            str2 = type;
            obj2 = new p308oi.a() { // from class: la.o1
                @Override // p308oi.a
                public final Object invoke() {
                    if (str2 != null) {
                        Integer numValueOf = Integer.valueOf(i12);
                        this.getClass();
                        onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            i12 = i12;
            list = entities;
            interfaceC6988n.t(obj2);
        }
        interfaceC6988n.J();
        iVarD = U.d(modifier, kVar, null, false, aVar4, (p308oi.a) obj2, BR.topBody);
        if (l.c(str2, Type.SONGS.getType())) {
            interfaceC6988n.P(-166654341);
            context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
            String id4 = mediaEntity.getId();
            Long persistentId2 = mediaEntity.getPersistentId();
            interfaceC6988n.P(1657193715);
            zO2 = interfaceC6988n.O(id4) | interfaceC6988n.O(persistentId2);
            Object objA9 = interfaceC6988n.A();
            obj3 = objA9;
            if (zO2) {
                p144gc.d.d().getClass();
                Boolean boolValueOf2 = Boolean.valueOf(G0.F(mediaEntity, !p144gc.d.c(context)));
                interfaceC6988n.t(boolValueOf2);
                obj3 = boolValueOf2;
            } else {
                p144gc.d.d().getClass();
                Boolean boolValueOf3 = Boolean.valueOf(G0.F(mediaEntity, !p144gc.d.c(context)));
                interfaceC6988n.t(boolValueOf3);
                obj3 = boolValueOf3;
            }
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            interfaceC6988n.J();
            String title6 = mediaEntity.getTitle();
            t tVar4 = p223ka.d.f62653a;
            String strK2 = ka.d.a.k(mediaEntity);
            String imageUrl5 = mediaEntity.getImageUrl();
            boolean zIsFavorite3 = mediaEntity.isFavorite();
            boolean zIsExplicit4 = mediaEntity.isExplicit();
            String id5 = mediaEntity.getId();
            int iC5 = C4170q0.c(mediaEntity);
            W4 w11 = new W4(p423ue.a.l(mediaEntity, 0, interfaceC6988n, 0, 6), mediaEntity.getContentType());
            interfaceC6988n.P(1657221339);
            zC2 = ((i13 <= 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i15 <= 32 && interfaceC6988n.e(i12)) || (i11 & 48) == 32) | interfaceC6988n.C(list);
            Object objA10 = interfaceC6988n.A();
            obj4 = objA10;
            if (zC2) {
                Zb.d dVar2 = new Zb.d(onLongClicked, i12, list, i14);
                interfaceC6988n.t(dVar2);
                obj4 = dVar2;
            } else {
                Zb.d dVar3 = new Zb.d(onLongClicked, i12, list, i14);
                interfaceC6988n.t(dVar3);
                obj4 = dVar3;
            }
            interfaceC6988n.J();
            J0.a(iVarD, null, id5, title6, strK2, null, null, imageUrl5, c2558y2, 0.0f, null, z10, zIsFavorite3, zIsExplicit4, zBooleanValue2, iC5, (p308oi.a) obj4, w11, interfaceC6988n, 0, (i11 >> 9) & 112, 263778);
            interfaceC6988n.J();
        } else {
            interfaceC6988n2 = interfaceC6988n;
            c2558y = c2558y2;
            if (l.c(str2, Type.MOVIES.getType())) {
                MediaEntity mediaEntity6 = mediaEntity;
                interfaceC6988n2.P(-165239842);
                String title7 = mediaEntity6.getTitle();
                Attributes attributes8 = mediaEntity6.getAttributes();
                O1.a(iVarD, title7, B1.f(attributes8 != null ? attributes8.getDurationInMilliseconds() : null), mediaEntity6.getImageUrl(), c2558y, 0.0f, p199j7.a.SPECIFIC_RECTANGLE, 0, mediaEntity6.isExplicit(), mediaEntity6.isFavorite(), C4170q0.c(mediaEntity6), interfaceC6988n2, 12582912, 336);
                interfaceC6988n.J();
            } else {
                MediaEntity mediaEntity7 = mediaEntity;
                interfaceC6988n2.P(-165239842);
                String title8 = mediaEntity7.getTitle();
                Attributes attributes9 = mediaEntity7.getAttributes();
                O1.a(iVarD, title8, B1.f(attributes9 != null ? attributes9.getDurationInMilliseconds() : null), mediaEntity7.getImageUrl(), c2558y, 0.0f, p199j7.a.SPECIFIC_RECTANGLE, 0, mediaEntity7.isExplicit(), mediaEntity7.isFavorite(), C4170q0.c(mediaEntity7), interfaceC6988n2, 12582912, 336);
                interfaceC6988n.J();
            }
        }
        interfaceC6988n.J();
    }

    @Override // Zb.f
    public final boolean b() {
        return true;
    }

    @Override // Zb.f
    public final boolean e() {
        return false;
    }

    public final void f(final MediaEntity mediaEntity, final int i10, final String str, InterfaceC6988n interfaceC6988n, final int i11) {
        int i12;
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-470116552);
        if ((i11 & 6) == 0) {
            i12 = (c6994qI.C(mediaEntity) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c6994qI.e(i10) ? 32 : 16;
        }
        if ((i11 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c6994qI.O(this) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            final N8.d metricImpressionLogger = ((N8.q) c6994qI.y(n.f17014i)).getMetricImpressionLogger();
            final String id2 = mediaEntity.getId();
            if (id2 == null) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: la.p1
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            this.f64126a.f(mediaEntity, i10, str, (InterfaceC6988n) obj, o.m(i11 | 1));
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            final int contentType = mediaEntity.getContentType();
            final String kind = mediaEntity.getKind();
            final String title = mediaEntity.getTitle();
            final String strC = f.c(mediaEntity);
            String strConcat = str != null ? id2.concat(str) : id2;
            Pair pair = new Pair(Integer.valueOf(i10), str);
            c6994qI.P(-180070670);
            int i13 = i12 & 112;
            boolean z10 = i13 == 32;
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (z10 || objA == c0912a) {
                objA = new p308oi.a() { // from class: la.q1
                    @Override // p308oi.a
                    public final Object invoke() {
                        return "item index=" + i10;
                    }
                };
                c6994qI.t(objA);
            }
            p308oi.a aVar = (p308oi.a) objA;
            c6994qI.Y(false);
            c6994qI.P(-180068234);
            boolean zO = c6994qI.O(id2) | (i13 == 32) | c6994qI.O(strC) | c6994qI.e(contentType) | c6994qI.O(kind) | c6994qI.O(title) | ((i12 & 896) == 256) | c6994qI.C(metricImpressionLogger);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                p308oi.a aVar2 = new p308oi.a() { // from class: la.r1
                    @Override // p308oi.a
                    public final Object invoke() {
                        String str2 = id2;
                        String str3 = strC;
                        int i14 = i10;
                        int i15 = contentType;
                        String str4 = kind;
                        String str5 = title;
                        String str6 = str;
                        I.c(str2, i14, str3, i15, str4, str5, str6, str6, false, null, metricImpressionLogger, null, null, 6656);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(aVar2);
                objA2 = aVar2;
            }
            p308oi.a aVar3 = (p308oi.a) objA2;
            c6994qI.Y(false);
            c6994qI.P(-180050094);
            boolean zC = c6994qI.C(metricImpressionLogger) | c6994qI.O(strConcat);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new V(metricImpressionLogger, strConcat);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            c6994q = c6994qI;
            G.b.b(metricImpressionLogger, id2, pair, aVar, aVar3, (p308oi.a) objA3, c6994q, 0, 0);
        }
        S0 s0A1 = c6994q.a0();
        if (s0A1 != null) {
            s0A1.f85921d = new p() { // from class: la.s1
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    this.f64171a.f(mediaEntity, i10, str, (InterfaceC6988n) obj, o.m(i11 | 1));
                    return Unit.f62964a;
                }
            };
        }
    }
}
