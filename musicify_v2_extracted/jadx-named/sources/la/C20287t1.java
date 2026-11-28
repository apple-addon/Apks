package la;

import ai.C8543t;
import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10083v;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p112F3.C1255m;
import p129G.C1477b;
import p155H4.C1894b;
import p212K.C2980U;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p294O0.InterfaceC4280i;
import p335Q.InterfaceC4709k;
import p368Rb.C5046A;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p389Sb.C5980W4;
import p429Ua.C6680E;
import p438V0.C7017y;
import p449Vb.C7090C0;
import p449Vb.C7103J;
import p449Vb.C7104J0;
import p449Vb.C7116V;
import p449Vb.C7168x0;
import p449Vb.C7169y;
import p466W8.EnumC7427d;
import p529Zb.C8257d;
import p529Zb.C8258e;
import p529Zb.C8259f;
import p568bc.C9922g;
import p592d1.InterfaceC18030a;
import p658gc.C18715d;
import p709j7.EnumC19326a;
import p733ka.C19876d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p829q8.C21972G0;
import p899ue.C23512a;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.t1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C20287t1 extends C8259f {

    /* JADX INFO: renamed from: a */
    public final boolean f65818a;

    public C20287t1(boolean z10) {
        this.f65818a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:104:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:191:0x054c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0105  */
    /* JADX WARN: Code duplicated, block: B:73:0x017d  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:98:0x0271  */
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, int i10, final List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        C20287t1 c20287t1;
        MediaEntity mediaEntity;
        boolean z12;
        boolean zMo31797C;
        Object obj;
        boolean zMo31809O;
        Object obj2;
        final String str2;
        List<? extends MediaEntity> list;
        InterfaceC4280i interfaceC4280iM4802d;
        InterfaceC25604n interfaceC25604n2;
        C7017y c7017y;
        EditorialNotes editorialNotes;
        EditorialNotes editorialNotes2;
        EditorialNotes editorialNotes3;
        InterfaceC25604n interfaceC25604n3;
        EditorialNotes editorialNotes4;
        Context context;
        boolean zMo31809O2;
        Object obj3;
        boolean zMo31797C2;
        Object obj4;
        final int i12 = i10;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n.mo31810P(994151879);
        MediaEntity mediaEntity2 = entities.get(i12);
        InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n.mo31835y(C21471o0.f69655l);
        String type = mediaEntity2.getType();
        boolean z13 = !C19981l.m26521c(type, Type.CONCERTS.getType()) || ((mediaEntity2 instanceof Concert) && ((Concert) mediaEntity2).getStartLocalDateTime() != null);
        interfaceC25604n.mo31810P(1657161583);
        if (z13) {
            c20287t1 = this;
            c20287t1.m26773f(mediaEntity2, i12, str, interfaceC25604n, (i11 & 112) | ((i11 >> 9) & 896) | ((i11 >> 18) & 7168));
        } else {
            c20287t1 = this;
        }
        interfaceC25604n.mo31804J();
        String artworkBGColor = mediaEntity2.getArtworkBGColor();
        str = null;
        String str3 = null;
        str = null;
        String str4 = null;
        subtitle = null;
        subtitle = null;
        subtitle = null;
        String subtitle = null;
        C7017y c7017y2 = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
        interfaceC25604n.mo31810P(1657186093);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        Object objM3197b = objMo31795A;
        if (objMo31795A == c26305a) {
            objM3197b = C1894b.m3197b(interfaceC25604n);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objM3197b;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1657179971);
        int i13 = (i11 & 29360128) ^ 12582912;
        int i14 = 1;
        boolean zMo31797C3 = interfaceC25604n.mo31797C(interfaceC18030a) | ((i13 > 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608);
        int i15 = (i11 & 112) ^ 48;
        if (i15 <= 32 || !interfaceC25604n.mo31815e(i12)) {
            mediaEntity = mediaEntity2;
            if ((i11 & 48) != 32) {
                z12 = false;
            }
            zMo31797C = z12 | zMo31797C3 | interfaceC25604n.mo31797C(entities);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            obj = objMo31795A2;
            if (zMo31797C || objMo31795A2 == c26305a) {
                C6680E c6680e = new C6680E(interfaceC18030a, onLongClicked, i12, entities);
                interfaceC25604n.mo31830t(c6680e);
                obj = c6680e;
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) obj;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(1657173830);
            zMo31809O = interfaceC25604n.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i15 <= 32 && interfaceC25604n.mo31815e(i12)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities) | ((((i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC25604n.mo31809O(c20287t1)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (!zMo31809O || objMo31795A3 == c26305a) {
                str2 = type;
                obj2 = new InterfaceC21222a() { // from class: la.o1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (str2 != null) {
                            Integer numValueOf = Integer.valueOf(i12);
                            this.getClass();
                            onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                        }
                        return Unit.f64582a;
                    }
                };
                i12 = i12;
                list = entities;
                interfaceC25604n.mo31830t(obj2);
            } else {
                obj2 = objMo31795A3;
                list = entities;
                str2 = type;
            }
            interfaceC25604n.mo31804J();
            interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) obj2, C13449BR.topBody);
            if (C19981l.m26521c(str2, Type.SONGS.getType())) {
                interfaceC25604n.mo31810P(-166654341);
                context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                String id2 = mediaEntity.getId();
                Long persistentId = mediaEntity.getPersistentId();
                interfaceC25604n.mo31810P(1657193715);
                zMo31809O2 = interfaceC25604n.mo31809O(id2) | interfaceC25604n.mo31809O(persistentId);
                Object objMo31795A4 = interfaceC25604n.mo31795A();
                obj3 = objMo31795A4;
                if (zMo31809O2 || objMo31795A4 == c26305a) {
                    C18715d.m24829d().getClass();
                    Boolean boolValueOf = Boolean.valueOf(C21972G0.m28608F(mediaEntity, !C18715d.m24828c(context)));
                    interfaceC25604n.mo31830t(boolValueOf);
                    obj3 = boolValueOf;
                }
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                interfaceC25604n.mo31804J();
                String title = mediaEntity.getTitle();
                C8543t c8543t = C19876d.f64268a;
                String strM26343k = C19876d.a.m26343k(mediaEntity);
                String imageUrl = mediaEntity.getImageUrl();
                boolean zIsFavorite = mediaEntity.isFavorite();
                boolean zIsExplicit = mediaEntity.isExplicit();
                String id3 = mediaEntity.getId();
                int iM19468c = C15582q0.m19468c(mediaEntity);
                C5980W4 c5980w4 = new C5980W4(C23512a.m29832l(mediaEntity, 0, interfaceC25604n, 0, 6), mediaEntity.getContentType());
                interfaceC25604n.mo31810P(1657221339);
                zMo31797C2 = ((i13 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i15 <= 32 && interfaceC25604n.mo31815e(i12)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(list);
                Object objMo31795A5 = interfaceC25604n.mo31795A();
                obj4 = objMo31795A5;
                if (zMo31797C2 || objMo31795A5 == c26305a) {
                    C8257d c8257d = new C8257d(onLongClicked, i12, list, i14);
                    interfaceC25604n.mo31830t(c8257d);
                    obj4 = c8257d;
                }
                interfaceC25604n.mo31804J();
                C7104J0.m9621a(interfaceC4280iM4802d, null, id3, title, strM26343k, null, null, imageUrl, c7017y2, 0.0f, null, z10, zIsFavorite, zIsExplicit, zBooleanValue, iM19468c, (InterfaceC21222a) obj4, c5980w4, interfaceC25604n, 0, (i11 >> 9) & 112, 263778);
                interfaceC25604n.mo31804J();
            } else {
                interfaceC25604n2 = interfaceC25604n;
                c7017y = c7017y2;
                if (!C19981l.m26521c(str2, Type.MOVIES.getType()) || C19981l.m26521c(str2, Type.UPLOADED_VIDEOS.getType())) {
                    MediaEntity mediaEntity3 = mediaEntity;
                    interfaceC25604n2.mo31810P(-165239842);
                    String title2 = mediaEntity3.getTitle();
                    Attributes attributes = mediaEntity3.getAttributes();
                    C20182O1.m26696a(interfaceC4280iM4802d, title2, C20143B1.m26674f(attributes != null ? attributes.getDurationInMilliseconds() : null), mediaEntity3.getImageUrl(), c7017y, 0.0f, EnumC19326a.SPECIFIC_RECTANGLE, 0, mediaEntity3.isExplicit(), mediaEntity3.isFavorite(), C15582q0.m19468c(mediaEntity3), interfaceC25604n2, 12582912, 336);
                    interfaceC25604n.mo31804J();
                } else {
                    if (C19981l.m26521c(str2, Type.MUSIC_VIDEOS.getType())) {
                        interfaceC25604n2.mo31810P(-164593213);
                        C8543t c8543t2 = C19876d.f64268a;
                        Attributes attributes2 = mediaEntity.getAttributes();
                        String strM26338f = C19876d.a.m26338f(attributes2 != null ? attributes2.getReleaseDate() : null);
                        String title3 = mediaEntity.getTitle();
                        String imageUrl2 = mediaEntity.getImageUrl();
                        float imageAspectRatio = mediaEntity.getImageAspectRatio();
                        int iM19468c2 = C15582q0.m19468c(mediaEntity);
                        MediaEntity mediaEntity4 = mediaEntity;
                        C20182O1.m26696a(interfaceC4280iM4802d, title3, strM26338f, imageUrl2, c7017y, imageAspectRatio, EnumC19326a.SPECIFIC_RECTANGLE, strM26338f == null ? 2 : 1, mediaEntity4.isExplicit(), mediaEntity4.isFavorite(), iM19468c2, interfaceC25604n2, 12582912, 16);
                        interfaceC25604n2.mo31804J();
                    } else {
                        MediaEntity mediaEntity5 = mediaEntity;
                        if (C19981l.m26521c(str2, Type.STATIONS.getType())) {
                            interfaceC25604n2.mo31810P(-163741581);
                            if (C10083v.m14436T(C20290u1.f65825a, ((C5046A) interfaceC25604n2.mo31835y(C5068n.f17236o)).f17179a)) {
                                interfaceC25604n2.mo31810P(-163687641);
                                String subtitle2 = mediaEntity5.getSubtitle();
                                String title4 = mediaEntity5.getTitle();
                                Attributes attributes3 = mediaEntity5.getAttributes();
                                if (attributes3 != null && (editorialNotes4 = attributes3.getEditorialNotes()) != null) {
                                    str3 = editorialNotes4.getShort();
                                }
                                boolean z14 = false;
                                String imageUrl3 = mediaEntity5.getImageUrl();
                                float imageAspectRatio2 = mediaEntity5.getImageAspectRatio();
                                int iM19468c3 = C15582q0.m19468c(mediaEntity5);
                                EnumC19326a enumC19326a = EnumC19326a.SPECIFIC_RECTANGLE;
                                boolean zIsExplicit2 = mediaEntity5.isExplicit();
                                interfaceC25604n2.mo31810P(1657317923);
                                boolean z15 = (i13 > 8388608 && interfaceC25604n2.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608;
                                if ((i15 > 32 && interfaceC25604n2.mo31815e(i12)) || (i11 & 48) == 32) {
                                    z14 = true;
                                }
                                boolean zMo31797C4 = z15 | z14 | interfaceC25604n2.mo31797C(list);
                                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                                if (zMo31797C4 || objMo31795A6 == c26305a) {
                                    objMo31795A6 = new C8258e(onLongClicked, i12, list, 1);
                                    interfaceC25604n2.mo31830t(objMo31795A6);
                                }
                                interfaceC25604n2.mo31804J();
                                C7090C0.m9616a(interfaceC4280iM4802d, subtitle2, title4, str3, imageUrl3, c7017y, imageAspectRatio2, enumC19326a, z10, zIsExplicit2, iM19468c3, (InterfaceC21222a) objMo31795A6, interfaceC25604n2, ((i11 << 12) & 234881024) | 12582912);
                                interfaceC25604n3 = interfaceC25604n2;
                                interfaceC25604n3.mo31804J();
                            } else {
                                interfaceC25604n2.mo31810P(-162599386);
                                super.mo6746a(modifier, i12, list, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n, i11 & 2147483646);
                                interfaceC25604n3 = interfaceC25604n;
                                interfaceC25604n3.mo31804J();
                            }
                            interfaceC25604n3.mo31804J();
                        } else if (C19981l.m26521c(str2, Type.ALBUMS.getType())) {
                            interfaceC25604n2.mo31810P(-161975945);
                            String title5 = mediaEntity5.getTitle();
                            String imageUrl4 = mediaEntity5.getImageUrl();
                            float imageAspectRatio3 = mediaEntity5.getImageAspectRatio();
                            int iM19468c4 = C15582q0.m19468c(mediaEntity5);
                            boolean zIsExplicit3 = mediaEntity5.isExplicit();
                            boolean zIsFavorite2 = mediaEntity5.isFavorite();
                            C5046A c5046a = (C5046A) interfaceC25604n2.mo31835y(C5068n.f17236o);
                            boolean z16 = this.f65818a;
                            if (!z16 || gridType == EnumC7427d.Swiping) {
                                interfaceC25604n2.mo31810P(-160860658);
                                if (!z16 && C19981l.m26521c(c5046a.f17179a, "ESSENTIALS")) {
                                    Attributes attributes4 = mediaEntity5.getAttributes();
                                    if (attributes4 != null && (editorialNotes2 = attributes4.getEditorialNotes()) != null) {
                                        subtitle = editorialNotes2.getShort();
                                    }
                                } else if (C19981l.m26521c(c5046a.f17179a, "MORE_TO_HEAR")) {
                                    Attributes attributes5 = mediaEntity5.getAttributes();
                                    if (attributes5 != null && (editorialNotes = attributes5.getEditorialNotes()) != null) {
                                        subtitle = editorialNotes.getStandard();
                                    }
                                } else if (C20290u1.m26774a(c5046a)) {
                                    C8543t c8543t3 = C19876d.f64268a;
                                    Attributes attributes6 = mediaEntity5.getAttributes();
                                    subtitle = C19876d.a.m26338f(attributes6 != null ? attributes6.getReleaseDate() : null);
                                } else {
                                    subtitle = mediaEntity5.getSubtitle();
                                }
                                C7168x0.m9642a(interfaceC4280iM4802d, null, null, title5, subtitle, null, imageUrl4, null, c7017y, imageAspectRatio3, null, zIsExplicit3, zIsFavorite2, iM19468c4, null, C7103J.m9620a(interfaceC25604n2), 0, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36243G.m24823d(interfaceC25604n2), (z16 || !C19981l.m26521c(c5046a.f17179a, "ESSENTIALS")) ? 1 : 2, interfaceC25604n, 0, 0, 83110);
                                interfaceC25604n2 = interfaceC25604n;
                                interfaceC25604n2.mo31804J();
                            } else {
                                interfaceC25604n2.mo31810P(-161546316);
                                Attributes attributes7 = mediaEntity5.getAttributes();
                                if (attributes7 != null && (editorialNotes3 = attributes7.getEditorialNotes()) != null) {
                                    str4 = editorialNotes3.getShort();
                                }
                                C7169y.m9643a(interfaceC4280iM4802d, title5, str4, imageUrl4, c7017y, imageAspectRatio3, EnumC19326a.SPECIFIC_RECTANGLE, z10, zIsExplicit3, iM19468c4, zIsFavorite2, interfaceC25604n2, ((i11 << 9) & 29360128) | 1572864);
                                interfaceC25604n2.mo31804J();
                            }
                            interfaceC25604n2.mo31804J();
                        } else {
                            interfaceC25604n2.mo31810P(-159996874);
                            super.mo6746a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n2, i11 & 2147483646);
                            interfaceC25604n2.mo31804J();
                        }
                    }
                }
            }
            interfaceC25604n.mo31804J();
        }
        mediaEntity = mediaEntity2;
        z12 = true;
        zMo31797C = z12 | zMo31797C3 | interfaceC25604n.mo31797C(entities);
        Object objMo31795A7 = interfaceC25604n.mo31795A();
        obj = objMo31795A7;
        if (zMo31797C) {
            C6680E c6680e2 = new C6680E(interfaceC18030a, onLongClicked, i12, entities);
            interfaceC25604n.mo31830t(c6680e2);
            obj = c6680e2;
        } else {
            C6680E c6680e3 = new C6680E(interfaceC18030a, onLongClicked, i12, entities);
            interfaceC25604n.mo31830t(c6680e3);
            obj = c6680e3;
        }
        InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) obj;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31810P(1657173830);
        zMo31809O = interfaceC25604n.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) <= 1048576 && interfaceC25604n.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i15 <= 32 && interfaceC25604n.mo31815e(i12)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(entities) | ((((i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT) <= 536870912 && interfaceC25604n.mo31809O(c20287t1)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912);
        Object objMo31795A8 = interfaceC25604n.mo31795A();
        if (zMo31809O) {
            str2 = type;
            obj2 = new InterfaceC21222a() { // from class: la.o1
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (str2 != null) {
                        Integer numValueOf = Integer.valueOf(i12);
                        this.getClass();
                        onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i12 = i12;
            list = entities;
            interfaceC25604n.mo31830t(obj2);
        } else {
            str2 = type;
            obj2 = new InterfaceC21222a() { // from class: la.o1
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    if (str2 != null) {
                        Integer numValueOf = Integer.valueOf(i12);
                        this.getClass();
                        onClicked.invoke(numValueOf, entities, ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            i12 = i12;
            list = entities;
            interfaceC25604n.mo31830t(obj2);
        }
        interfaceC25604n.mo31804J();
        interfaceC4280iM4802d = C2980U.m4802d(modifier, interfaceC4709k, null, false, interfaceC21222a2, (InterfaceC21222a) obj2, C13449BR.topBody);
        if (C19981l.m26521c(str2, Type.SONGS.getType())) {
            interfaceC25604n.mo31810P(-166654341);
            context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            String id4 = mediaEntity.getId();
            Long persistentId2 = mediaEntity.getPersistentId();
            interfaceC25604n.mo31810P(1657193715);
            zMo31809O2 = interfaceC25604n.mo31809O(id4) | interfaceC25604n.mo31809O(persistentId2);
            Object objMo31795A9 = interfaceC25604n.mo31795A();
            obj3 = objMo31795A9;
            if (zMo31809O2) {
                C18715d.m24829d().getClass();
                Boolean boolValueOf2 = Boolean.valueOf(C21972G0.m28608F(mediaEntity, !C18715d.m24828c(context)));
                interfaceC25604n.mo31830t(boolValueOf2);
                obj3 = boolValueOf2;
            } else {
                C18715d.m24829d().getClass();
                Boolean boolValueOf3 = Boolean.valueOf(C21972G0.m28608F(mediaEntity, !C18715d.m24828c(context)));
                interfaceC25604n.mo31830t(boolValueOf3);
                obj3 = boolValueOf3;
            }
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            interfaceC25604n.mo31804J();
            String title6 = mediaEntity.getTitle();
            C8543t c8543t4 = C19876d.f64268a;
            String strM26343k2 = C19876d.a.m26343k(mediaEntity);
            String imageUrl5 = mediaEntity.getImageUrl();
            boolean zIsFavorite3 = mediaEntity.isFavorite();
            boolean zIsExplicit4 = mediaEntity.isExplicit();
            String id5 = mediaEntity.getId();
            int iM19468c5 = C15582q0.m19468c(mediaEntity);
            C5980W4 c5980w5 = new C5980W4(C23512a.m29832l(mediaEntity, 0, interfaceC25604n, 0, 6), mediaEntity.getContentType());
            interfaceC25604n.mo31810P(1657221339);
            zMo31797C2 = ((i13 <= 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i15 <= 32 && interfaceC25604n.mo31815e(i12)) || (i11 & 48) == 32) | interfaceC25604n.mo31797C(list);
            Object objMo31795A10 = interfaceC25604n.mo31795A();
            obj4 = objMo31795A10;
            if (zMo31797C2) {
                C8257d c8257d2 = new C8257d(onLongClicked, i12, list, i14);
                interfaceC25604n.mo31830t(c8257d2);
                obj4 = c8257d2;
            } else {
                C8257d c8257d3 = new C8257d(onLongClicked, i12, list, i14);
                interfaceC25604n.mo31830t(c8257d3);
                obj4 = c8257d3;
            }
            interfaceC25604n.mo31804J();
            C7104J0.m9621a(interfaceC4280iM4802d, null, id5, title6, strM26343k2, null, null, imageUrl5, c7017y2, 0.0f, null, z10, zIsFavorite3, zIsExplicit4, zBooleanValue2, iM19468c5, (InterfaceC21222a) obj4, c5980w5, interfaceC25604n, 0, (i11 >> 9) & 112, 263778);
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n2 = interfaceC25604n;
            c7017y = c7017y2;
            if (C19981l.m26521c(str2, Type.MOVIES.getType())) {
                MediaEntity mediaEntity6 = mediaEntity;
                interfaceC25604n2.mo31810P(-165239842);
                String title7 = mediaEntity6.getTitle();
                Attributes attributes8 = mediaEntity6.getAttributes();
                C20182O1.m26696a(interfaceC4280iM4802d, title7, C20143B1.m26674f(attributes8 != null ? attributes8.getDurationInMilliseconds() : null), mediaEntity6.getImageUrl(), c7017y, 0.0f, EnumC19326a.SPECIFIC_RECTANGLE, 0, mediaEntity6.isExplicit(), mediaEntity6.isFavorite(), C15582q0.m19468c(mediaEntity6), interfaceC25604n2, 12582912, 336);
                interfaceC25604n.mo31804J();
            } else {
                MediaEntity mediaEntity7 = mediaEntity;
                interfaceC25604n2.mo31810P(-165239842);
                String title8 = mediaEntity7.getTitle();
                Attributes attributes9 = mediaEntity7.getAttributes();
                C20182O1.m26696a(interfaceC4280iM4802d, title8, C20143B1.m26674f(attributes9 != null ? attributes9.getDurationInMilliseconds() : null), mediaEntity7.getImageUrl(), c7017y, 0.0f, EnumC19326a.SPECIFIC_RECTANGLE, 0, mediaEntity7.isExplicit(), mediaEntity7.isFavorite(), C15582q0.m19468c(mediaEntity7), interfaceC25604n2, 12582912, 336);
                interfaceC25604n.mo31804J();
            }
        }
        interfaceC25604n.mo31804J();
    }

    @Override // p529Zb.C8259f
    /* JADX INFO: renamed from: b */
    public final boolean mo10805b() {
        return true;
    }

    @Override // p529Zb.C8259f
    /* JADX INFO: renamed from: e */
    public final boolean mo10806e() {
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final void m26773f(final MediaEntity mediaEntity, final int i10, final String str, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-470116552);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31797C(mediaEntity) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31815e(i10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(this) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            final C3932d metricImpressionLogger = ((InterfaceC3945q) c25613qMo31819i.mo31835y(C5068n.f17230i)).getMetricImpressionLogger();
            final String id2 = mediaEntity.getId();
            if (id2 == null) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.p1
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            this.f65764a.m26773f(mediaEntity, i10, str, (InterfaceC25604n) obj, C13017o.m16738m(i11 | 1));
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            final int contentType = mediaEntity.getContentType();
            final String kind = mediaEntity.getKind();
            final String title = mediaEntity.getTitle();
            final String strM10804c = C8259f.m10804c(mediaEntity);
            String strConcat = str != null ? id2.concat(str) : id2;
            Pair pair = new Pair(Integer.valueOf(i10), str);
            c25613qMo31819i.mo31810P(-180070670);
            int i13 = i12 & 112;
            boolean z10 = i13 == 32;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z10 || objMo31795A == c26305a) {
                objMo31795A = new InterfaceC21222a() { // from class: la.q1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        return "item index=" + i10;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-180068234);
            boolean zMo31809O = c25613qMo31819i.mo31809O(id2) | (i13 == 32) | c25613qMo31819i.mo31809O(strM10804c) | c25613qMo31819i.mo31815e(contentType) | c25613qMo31819i.mo31809O(kind) | c25613qMo31819i.mo31809O(title) | ((i12 & 896) == 256) | c25613qMo31819i.mo31797C(metricImpressionLogger);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                InterfaceC21222a interfaceC21222a2 = new InterfaceC21222a() { // from class: la.r1
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        String str2 = id2;
                        String str3 = strM10804c;
                        int i14 = i10;
                        int i15 = contentType;
                        String str4 = kind;
                        String str5 = title;
                        String str6 = str;
                        C5054I.m7347c(str2, i14, str3, i15, str4, str5, str6, str6, false, null, metricImpressionLogger, null, null, 6656);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21222a2);
                objMo31795A2 = interfaceC21222a2;
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-180050094);
            boolean zMo31797C = c25613qMo31819i.mo31797C(metricImpressionLogger) | c25613qMo31819i.mo31809O(strConcat);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C7116V(metricImpressionLogger, strConcat);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            c25613q = c25613qMo31819i;
            C1477b.m2528b(metricImpressionLogger, id2, pair, interfaceC21222a, interfaceC21222a3, (InterfaceC21222a) objMo31795A3, c25613q, 0, 0);
        }
        C25550S0 c25550s0M31919a1 = c25613q.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: la.s1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    this.f65809a.m26773f(mediaEntity, i10, str, (InterfaceC25604n) obj, C13017o.m16738m(i11 | 1));
                    return Unit.f64582a;
                }
            };
        }
    }
}
