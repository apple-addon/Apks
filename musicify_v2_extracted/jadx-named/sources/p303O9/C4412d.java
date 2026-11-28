package p303O9;

import ai.C8541r;
import bi.C10075n;
import bi.C10077p;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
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
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p438V0.C7017y;
import p449Vb.C7154q0;
import p449Vb.C7168x0;
import p466W8.EnumC7427d;
import p529Zb.C8259f;
import p568bc.C9927l;
import p592d1.InterfaceC18030a;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: O9.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4412d extends C8259f {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f14998a = 0;

    /* JADX INFO: renamed from: O9.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabLockupFactory$Lockup$1$1", m24904f = "NewTabLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EditorialElement f14999a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4412d f15000b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f15001c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f15002d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15003e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f15004f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f15005g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f15006h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C3932d f15007j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorialElement editorialElement, C4412d c4412d, MediaEntity mediaEntity, int i10, String str, String str2, String str3, boolean z10, C3932d c3932d, Continuation continuation) {
            super(2, continuation);
            this.f14999a = editorialElement;
            this.f15000b = c4412d;
            this.f15001c = mediaEntity;
            this.f15002d = i10;
            this.f15003e = str;
            this.f15004f = str2;
            this.f15005g = str3;
            this.f15006h = z10;
            this.f15007j = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f14999a, this.f15000b, this.f15001c, this.f15002d, this.f15003e, this.f15004f, this.f15005g, this.f15006h, this.f15007j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            EditorialElement editorialElement = this.f14999a;
            String id2 = editorialElement.getId();
            MediaEntity mediaEntity = this.f15001c;
            this.f15000b.getClass();
            C5054I.m7347c(id2, this.f15002d, C8259f.m10804c(mediaEntity), editorialElement.getContentType(), editorialElement.getKind(), this.f15003e, this.f15004f, this.f15005g, this.f15006h, null, this.f15007j, null, null, 6656);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: O9.d$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.newtab.NewTabLockupFactory$Lockup$2$1", m24904f = "NewTabLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EditorialElement f15008a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4412d f15009b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ MediaEntity f15010c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f15011d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15012e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ String f15013f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ String f15014g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ boolean f15015h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C3932d f15016j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorialElement editorialElement, C4412d c4412d, MediaEntity mediaEntity, int i10, String str, String str2, String str3, boolean z10, C3932d c3932d, Continuation continuation) {
            super(2, continuation);
            this.f15008a = editorialElement;
            this.f15009b = c4412d;
            this.f15010c = mediaEntity;
            this.f15011d = i10;
            this.f15012e = str;
            this.f15013f = str2;
            this.f15014g = str3;
            this.f15015h = z10;
            this.f15016j = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f15008a, this.f15009b, this.f15010c, this.f15011d, this.f15012e, this.f15013f, this.f15014g, this.f15015h, this.f15016j, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            EditorialElement editorialElement = this.f15008a;
            String id2 = editorialElement.getId();
            MediaEntity mediaEntity = this.f15010c;
            this.f15009b.getClass();
            C5054I.m7347c(id2, this.f15011d, C8259f.m10804c(mediaEntity), editorialElement.getContentType(), editorialElement.getKind(), this.f15012e, this.f15013f, this.f15014g, this.f15015h, null, this.f15016j, null, null, 6656);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x0387  */
    /* JADX WARN: Code duplicated, block: B:172:0x0398  */
    /* JADX WARN: Code duplicated, block: B:176:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:177:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:181:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:185:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:189:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:192:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:194:0x0401  */
    /* JADX WARN: Code duplicated, block: B:198:0x040d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0413  */
    /* JADX WARN: Code duplicated, block: B:203:0x0421  */
    /* JADX WARN: Code duplicated, block: B:204:0x0424  */
    /* JADX WARN: Code duplicated, block: B:206:0x0427  */
    /* JADX WARN: Code duplicated, block: B:208:0x042d  */
    /* JADX WARN: Code duplicated, block: B:211:0x043b  */
    /* JADX WARN: Code duplicated, block: B:213:0x043f  */
    /* JADX WARN: Code duplicated, block: B:215:0x0445  */
    /* JADX WARN: Code duplicated, block: B:219:0x0451  */
    /* JADX WARN: Code duplicated, block: B:221:0x0457  */
    /* JADX WARN: Code duplicated, block: B:224:0x0463  */
    /* JADX WARN: Code duplicated, block: B:226:0x0467  */
    /* JADX WARN: Code duplicated, block: B:228:0x046d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0479  */
    /* JADX WARN: Code duplicated, block: B:234:0x047f  */
    /* JADX WARN: Code duplicated, block: B:237:0x048b  */
    /* JADX WARN: Code duplicated, block: B:239:0x048f  */
    /* JADX WARN: Code duplicated, block: B:263:0x04cc  */
    /* JADX WARN: Code duplicated, block: B:265:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:269:0x04de  */
    /* JADX WARN: Code duplicated, block: B:271:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:276:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:280:0x0501  */
    /* JADX WARN: Code duplicated, block: B:283:0x053b  */
    /* JADX WARN: Code duplicated, block: B:285:0x0541  */
    /* JADX WARN: Code duplicated, block: B:291:0x0558  */
    /* JADX WARN: Code duplicated, block: B:294:0x0561  */
    /* JADX WARN: Code duplicated, block: B:297:0x0567 A[PHI: r4
      0x0567: PHI (r4v22 int) = (r4v20 int), (r4v23 int) binds: [B:296:0x0565, B:292:0x055e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:298:0x056a  */
    /* JADX WARN: Code duplicated, block: B:301:0x057c  */
    /* JADX WARN: Code duplicated, block: B:303:0x0582  */
    /* JADX WARN: Code duplicated, block: B:309:0x058e  */
    /* JADX WARN: Code duplicated, block: B:311:0x0594  */
    /* JADX WARN: Code duplicated, block: B:317:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:319:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:51:0x012a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0199  */
    /* JADX WARN: Code duplicated, block: B:86:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:95:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:99:0x0203  */
    @Override // p529Zb.C8259f, p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, int i10, List<? extends MediaEntity> entities, EnumC7427d gridType, boolean z10, String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        boolean z12;
        boolean z13;
        boolean zMo31797C;
        Object objMo31795A;
        int i12;
        boolean zMo31797C2;
        Object objMo31795A2;
        InterfaceC4280i interfaceC4280iM4802d;
        Attributes attributes;
        Integer numValueOf;
        Attributes attributes2;
        boolean z14;
        C3932d f27290a;
        String shortName;
        InterfaceC25604n interfaceC25604n2;
        boolean z15;
        C4412d c4412d;
        int contentType;
        String artworkBGColor;
        C7017y c7017y;
        Pair pair;
        Attributes attributes3;
        String title;
        String str2;
        Attributes attributes4;
        String designBadge;
        int contentType2;
        Attributes attributes5;
        Attributes attributes6;
        EditorialNotes editorialNotes;
        String tagline;
        EditorialNotes editorialNotes2;
        Attributes attributes7;
        Attributes attributes8;
        EditorialNotes editorialNotes3;
        EditorialNotes editorialNotes4;
        Attributes attributes9;
        Attributes attributes10;
        EditorialNotes editorialNotes5;
        EditorialNotes editorialNotes6;
        Attributes attributes11;
        String[] genreNames;
        Attributes attributes12;
        String str3;
        Integer numValueOf2;
        int i13;
        boolean z16;
        boolean zMo31813c;
        Object objMo31795A3;
        Integer num;
        EditorialNotes editorialNotes7;
        Attributes attributes13;
        Attributes attributes14;
        String[] genreNames2;
        EditorialNotes editorialNotes8;
        Map<String, EditorialVideo> editorialVideo;
        String editorialElementKind;
        Relationship relationship;
        MediaEntity[] entities2;
        MediaEntity mediaEntity;
        final C4412d c4412d2 = this;
        final int i14 = i10;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        interfaceC25604n.mo31810P(-1198759190);
        MediaEntity mediaEntity2 = entities.get(i14);
        if (mediaEntity2 instanceof EditorialElement) {
            interfaceC25604n.mo31810P(-791985689);
            List<? extends MediaEntity> list = entities;
            final ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
            for (MediaEntity mediaEntity3 : list) {
                Map<String, Relationship> relationships = mediaEntity3.getRelationships();
                if (relationships != null && (relationship = relationships.get("contents")) != null && (entities2 = relationship.getEntities()) != null && (mediaEntity = (MediaEntity) C10075n.m14359S(entities2)) != null) {
                    mediaEntity3 = mediaEntity;
                }
                arrayList.add(mediaEntity3);
            }
            final MediaEntity mediaEntity4 = (MediaEntity) arrayList.get(i14);
            String imageUrl = mediaEntity2.getImageUrl();
            if (imageUrl == null && (imageUrl = MediaEntity.getEditorialArtworkImageUrl$default(mediaEntity4, Artwork.EditorialFlavor.SUBSCRIPTION_HERO, false, 2, null)) == null) {
                imageUrl = mediaEntity4.getEditorialArtworkImageUrl(Artwork.EditorialFlavor.SUBSCRIPTION_COVER, true);
            }
            String str4 = imageUrl;
            String artworkBGColor2 = mediaEntity4.getArtworkBGColor();
            C7017y c7017y2 = artworkBGColor2 != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor2))) : null;
            final InterfaceC18030a interfaceC18030a = (InterfaceC18030a) interfaceC25604n.mo31835y(C21471o0.f69655l);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n.mo31810P(528677884);
            Object objMo31795A4 = interfaceC25604n.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = C1894b.m3197b(interfaceC25604n);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A4;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(528671045);
            boolean zMo31797C3 = interfaceC25604n.mo31797C(interfaceC18030a) | ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC25604n.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608);
            int i15 = (i11 & 112) ^ 48;
            if (i15 <= 32 || !interfaceC25604n.mo31815e(i14)) {
                z12 = true;
                if ((i11 & 48) != 32) {
                    z13 = false;
                }
                zMo31797C = zMo31797C3 | z13 | interfaceC25604n.mo31797C(arrayList);
                objMo31795A = interfaceC25604n.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new InterfaceC21222a() { // from class: O9.b
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            interfaceC18030a.mo24018a(0);
                            onLongClicked.invoke(Integer.valueOf(i14), arrayList);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n.mo31804J();
                interfaceC25604n.mo31810P(528665904);
                boolean zMo31797C4 = (((((i11 & 3670016) ^ 1572864) > 1048576 || !interfaceC25604n.mo31809O(onClicked)) && (i11 & 1572864) != 1048576) ? false : z12) | (((i15 > 32 || !interfaceC25604n.mo31815e(i14)) && (i11 & 48) != 32) ? false : z12) | interfaceC25604n.mo31797C(arrayList);
                i12 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
                zMo31797C2 = zMo31797C4 | (((i12 > 536870912 || !interfaceC25604n.mo31809O(c4412d2)) && (i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) ? false : z12) | interfaceC25604n.mo31797C(mediaEntity4);
                objMo31795A2 = interfaceC25604n.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    InterfaceC21222a interfaceC21222a2 = new InterfaceC21222a() { // from class: O9.c
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            Integer numValueOf3 = Integer.valueOf(i14);
                            mediaEntity4.getType();
                            c4412d2.getClass();
                            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            onClicked.invoke(numValueOf3, arrayList, clickTargetType);
                            return Unit.f64582a;
                        }
                    };
                    i14 = i14;
                    c4412d2 = c4412d2;
                    interfaceC25604n.mo31830t(interfaceC21222a2);
                    objMo31795A2 = interfaceC21222a2;
                }
                interfaceC25604n.mo31804J();
                interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a, (InterfaceC21222a) objMo31795A2, C13449BR.topBody);
                attributes = mediaEntity2.getAttributes();
                if (attributes != null || (editorialElementKind = attributes.getEditorialElementKind()) == null) {
                    numValueOf = null;
                } else {
                    numValueOf = Integer.valueOf(Integer.parseInt(editorialElementKind));
                }
                attributes2 = mediaEntity4.getAttributes();
                if (attributes2 == null && (editorialVideo = attributes2.getEditorialVideo()) != null) {
                    boolean z17 = z12;
                    z14 = (editorialVideo.isEmpty() ^ true) == z17 ? z17 : false;
                    f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                    if ((numValueOf == null && numValueOf.intValue() == 317) || (numValueOf != null && numValueOf.intValue() == 320)) {
                        z15 = z14;
                        C7017y c7017y3 = c7017y2;
                        String str5 = str4;
                        c4412d = c4412d2;
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31810P(-790318695);
                        contentType = mediaEntity4.getContentType();
                        if (contentType != 3 || contentType == 5 || contentType == 1 || contentType == 42 || contentType == 2 || contentType == 14 || contentType == 27) {
                            String imageUrl2 = mediaEntity4.getImageUrl();
                            artworkBGColor = mediaEntity4.getArtworkBGColor();
                            if (artworkBGColor != null) {
                                c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                            } else {
                                c7017y = null;
                            }
                            pair = new Pair(imageUrl2, c7017y);
                        } else {
                            pair = new Pair(null, null);
                            str5 = str5;
                        }
                        String str6 = (String) pair.component1();
                        C7017y c7017y4 = (C7017y) pair.component2();
                        attributes3 = mediaEntity2.getAttributes();
                        if (attributes3 != null || (title = attributes3.getDesignTag()) == null) {
                            title = mediaEntity4.getTitle();
                        }
                        str2 = title;
                        attributes4 = mediaEntity2.getAttributes();
                        if (attributes4 != null) {
                            designBadge = attributes4.getDesignBadge();
                        } else {
                            designBadge = null;
                        }
                        contentType2 = mediaEntity4.getContentType();
                        if (contentType2 == 30) {
                            attributes13 = mediaEntity4.getAttributes();
                            if (attributes13 != null || (editorialNotes8 = attributes13.getEditorialNotes()) == null || (tagline = editorialNotes8.getTagline()) == null) {
                                attributes14 = mediaEntity4.getAttributes();
                                if (attributes14 != null || (genreNames2 = attributes14.getGenreNames()) == null) {
                                    tagline = null;
                                } else {
                                    tagline = (String) C10075n.m14359S(genreNames2);
                                }
                            }
                        } else if (contentType2 == 6) {
                            attributes11 = mediaEntity4.getAttributes();
                            if (attributes11 != null || (genreNames = attributes11.getGenreNames()) == null) {
                                tagline = null;
                            } else {
                                tagline = (String) C10075n.m14359S(genreNames);
                            }
                        } else if (contentType2 == 9) {
                            attributes9 = mediaEntity4.getAttributes();
                            if (attributes9 != null || (editorialNotes6 = attributes9.getEditorialNotes()) == null || (tagline = editorialNotes6.getTagline()) == null) {
                                attributes10 = mediaEntity4.getAttributes();
                                if (attributes10 != null || (editorialNotes5 = attributes10.getEditorialNotes()) == null) {
                                    tagline = null;
                                } else {
                                    tagline = editorialNotes5.getStandard();
                                }
                            }
                        } else if (contentType2 == 33) {
                            attributes7 = mediaEntity4.getAttributes();
                            if (attributes7 != null || (editorialNotes4 = attributes7.getEditorialNotes()) == null || (tagline = editorialNotes4.getTagline()) == null) {
                                attributes8 = mediaEntity4.getAttributes();
                                if (attributes8 != null || (editorialNotes3 = attributes8.getEditorialNotes()) == null) {
                                    tagline = null;
                                } else {
                                    tagline = editorialNotes3.getShort();
                                }
                            }
                        } else if (contentType2 != 11 || contentType2 == 12) {
                            attributes5 = mediaEntity4.getAttributes();
                            if (attributes5 != null || (editorialNotes2 = attributes5.getEditorialNotes()) == null || (tagline = editorialNotes2.getTagline()) == null) {
                                attributes6 = mediaEntity4.getAttributes();
                                if (attributes6 != null || (editorialNotes = attributes6.getEditorialNotes()) == null) {
                                    tagline = null;
                                } else {
                                    tagline = editorialNotes.getShort();
                                }
                            }
                        } else if (contentType2 == 8 || contentType2 == 2 || contentType2 == 14 || contentType2 == 27) {
                            Attributes attributes15 = mediaEntity4.getAttributes();
                            if (attributes15 == null || (tagline = attributes15.getArtistName()) == null) {
                                Attributes attributes16 = mediaEntity4.getAttributes();
                                tagline = attributes16 != null ? attributes16.getUploadingArtistName() : null;
                                if (tagline == null) {
                                    Attributes attributes17 = mediaEntity4.getAttributes();
                                    if (attributes17 != null) {
                                        tagline = attributes17.getUploadingBrandName();
                                    } else {
                                        tagline = null;
                                    }
                                }
                            }
                        } else {
                            tagline = mediaEntity4.getSubtitle();
                        }
                        attributes12 = mediaEntity4.getAttributes();
                        if (attributes12 != null || (editorialNotes7 = attributes12.getEditorialNotes()) == null) {
                            str3 = null;
                        } else {
                            str3 = editorialNotes7.getShort();
                        }
                        boolean z18 = true;
                        C7154q0.m9640b(interfaceC4280iM4802d, designBadge, str2, tagline, str3, str5, c7017y3, str6, c7017y4, null, C15582q0.m19468c(mediaEntity4), interfaceC25604n2, 0);
                        String id2 = mediaEntity2.getId();
                        numValueOf2 = Integer.valueOf(i10);
                        interfaceC25604n2.mo31810P(528724609);
                        boolean zMo31797C5 = interfaceC25604n2.mo31797C(mediaEntity2) | ((i12 <= 536870912 && interfaceC25604n2.mo31809O(c4412d)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity4);
                        if (i15 > 32) {
                            i13 = i10;
                            if (interfaceC25604n2.mo31815e(i13)) {
                                z16 = true;
                            }
                            boolean zMo31809O = zMo31797C5 | z16 | interfaceC25604n2.mo31809O(str2);
                            int i16 = (i11 & 458752) ^ 196608;
                            boolean z19 = zMo31809O | ((i16 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                            if ((i16 > 131072 || !interfaceC25604n2.mo31809O(str)) && (i11 & 196608) != 131072) {
                            }
                            zMo31813c = z19 | z18 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                            objMo31795A3 = interfaceC25604n2.mo31795A();
                            if (!zMo31813c || objMo31795A3 == c26305a) {
                                num = numValueOf2;
                                a aVar2 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                                interfaceC25604n2.mo31830t(aVar2);
                                objMo31795A3 = aVar2;
                            } else {
                                num = numValueOf2;
                            }
                            interfaceC25604n2.mo31804J();
                            C25555V.m31753f(id2, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                            interfaceC25604n2.mo31804J();
                            Unit unit = Unit.f64582a;
                        } else {
                            i13 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean zMo31809O2 = zMo31797C5 | z16 | interfaceC25604n2.mo31809O(str2);
                        int i17 = (i11 & 458752) ^ 196608;
                        boolean z110 = zMo31809O2 | ((i17 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                        z18 = i17 > 131072 ? false : false;
                        zMo31813c = z110 | z18 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (zMo31813c) {
                            num = numValueOf2;
                            a aVar3 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar3);
                            objMo31795A3 = aVar3;
                        } else {
                            num = numValueOf2;
                            a aVar4 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar4);
                            objMo31795A3 = aVar4;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id2, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                        Unit unit2 = Unit.f64582a;
                    } else if (numValueOf != null && numValueOf.intValue() == 394) {
                        interfaceC25604n.mo31810P(-788644478);
                        Attributes attributes18 = mediaEntity2.getAttributes();
                        if ((attributes18 == null || (shortName = attributes18.getDesignTag()) == null) && (shortName = mediaEntity4.getShortName()) == null) {
                            shortName = mediaEntity4.getTitle();
                        }
                        Attributes attributes19 = mediaEntity2.getAttributes();
                        String str7 = shortName;
                        boolean z20 = z14;
                        C7168x0.m9642a(interfaceC4280iM4802d, attributes19 != null ? attributes19.getDesignBadge() : null, null, str7, null, null, str4, null, c7017y2, ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36384p, null, mediaEntity4.isExplicit(), mediaEntity2.isFavorite(), C15582q0.m19468c(mediaEntity4), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509108);
                        interfaceC25604n2 = interfaceC25604n;
                        String id3 = mediaEntity2.getId();
                        Integer numValueOf3 = Integer.valueOf(i14);
                        interfaceC25604n2.mo31810P(528774369);
                        boolean zMo31797C6 = ((i12 > 536870912 && interfaceC25604n2.mo31809O(c4412d2)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity2) | interfaceC25604n2.mo31797C(mediaEntity4) | ((i15 > 32 && interfaceC25604n2.mo31815e(i14)) || (i11 & 48) == 32) | interfaceC25604n2.mo31809O(str7);
                        int i18 = (i11 & 458752) ^ 196608;
                        boolean zMo31813c2 = zMo31797C6 | ((i18 > 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | ((i18 > 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072) | interfaceC25604n2.mo31813c(z20) | interfaceC25604n2.mo31797C(f27290a);
                        Object objMo31795A5 = interfaceC25604n2.mo31795A();
                        if (zMo31813c2 || objMo31795A5 == c26305a) {
                            b bVar = new b((EditorialElement) mediaEntity2, c4412d2, mediaEntity4, i14, str7, str, str, z20, f27290a, null);
                            interfaceC25604n2.mo31830t(bVar);
                            objMo31795A5 = bVar;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id3, numValueOf3, (InterfaceC21237p) objMo31795A5, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                        Unit unit3 = Unit.f64582a;
                    } else {
                        interfaceC25604n2 = interfaceC25604n;
                        interfaceC25604n2.mo31810P(-787160291);
                        interfaceC25604n2.mo31804J();
                    }
                    interfaceC25604n2.mo31804J();
                }
                f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
                if (numValueOf == null) {
                    z15 = z14;
                    C7017y c7017y5 = c7017y2;
                    String str8 = str4;
                    c4412d = c4412d2;
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31810P(-790318695);
                    contentType = mediaEntity4.getContentType();
                    if (contentType != 3) {
                        String imageUrl3 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                        } else {
                            c7017y = null;
                        }
                        pair = new Pair(imageUrl3, c7017y);
                    } else {
                        String imageUrl4 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                        } else {
                            c7017y = null;
                        }
                        pair = new Pair(imageUrl4, c7017y);
                    }
                    String str9 = (String) pair.component1();
                    C7017y c7017y6 = (C7017y) pair.component2();
                    attributes3 = mediaEntity2.getAttributes();
                    if (attributes3 != null) {
                        title = mediaEntity4.getTitle();
                    } else {
                        title = mediaEntity4.getTitle();
                    }
                    str2 = title;
                    attributes4 = mediaEntity2.getAttributes();
                    if (attributes4 != null) {
                        designBadge = attributes4.getDesignBadge();
                    } else {
                        designBadge = null;
                    }
                    contentType2 = mediaEntity4.getContentType();
                    if (contentType2 == 30) {
                        attributes13 = mediaEntity4.getAttributes();
                        if (attributes13 != null) {
                            attributes14 = mediaEntity4.getAttributes();
                            if (attributes14 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes14 = mediaEntity4.getAttributes();
                            if (attributes14 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else if (contentType2 == 6) {
                        attributes11 = mediaEntity4.getAttributes();
                        if (attributes11 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else if (contentType2 == 9) {
                        attributes9 = mediaEntity4.getAttributes();
                        if (attributes9 != null) {
                            attributes10 = mediaEntity4.getAttributes();
                            if (attributes10 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes10 = mediaEntity4.getAttributes();
                            if (attributes10 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else if (contentType2 == 33) {
                        attributes7 = mediaEntity4.getAttributes();
                        if (attributes7 != null) {
                            attributes8 = mediaEntity4.getAttributes();
                            if (attributes8 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes8 = mediaEntity4.getAttributes();
                            if (attributes8 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else if (contentType2 != 11) {
                        attributes5 = mediaEntity4.getAttributes();
                        if (attributes5 != null) {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else {
                        attributes5 = mediaEntity4.getAttributes();
                        if (attributes5 != null) {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    }
                    attributes12 = mediaEntity4.getAttributes();
                    if (attributes12 != null) {
                        str3 = null;
                    } else {
                        str3 = null;
                    }
                    boolean z111 = true;
                    C7154q0.m9640b(interfaceC4280iM4802d, designBadge, str2, tagline, str3, str8, c7017y5, str9, c7017y6, null, C15582q0.m19468c(mediaEntity4), interfaceC25604n2, 0);
                    String id4 = mediaEntity2.getId();
                    numValueOf2 = Integer.valueOf(i10);
                    interfaceC25604n2.mo31810P(528724609);
                    boolean zMo31797C7 = interfaceC25604n2.mo31797C(mediaEntity2) | ((i12 <= 536870912 && interfaceC25604n2.mo31809O(c4412d)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity4);
                    if (i15 > 32) {
                        i13 = i10;
                        if (interfaceC25604n2.mo31815e(i13)) {
                            z16 = true;
                        }
                        boolean zMo31809O3 = zMo31797C7 | z16 | interfaceC25604n2.mo31809O(str2);
                        int i19 = (i11 & 458752) ^ 196608;
                        boolean z112 = zMo31809O3 | ((i19 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                        if (i19 > 131072) {
                        }
                        zMo31813c = z112 | z111 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (zMo31813c) {
                            num = numValueOf2;
                            a aVar5 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar5);
                            objMo31795A3 = aVar5;
                        } else {
                            num = numValueOf2;
                            a aVar6 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar6);
                            objMo31795A3 = aVar6;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id4, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                        Unit unit4 = Unit.f64582a;
                    } else {
                        i13 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zMo31809O4 = zMo31797C7 | z16 | interfaceC25604n2.mo31809O(str2);
                    int i110 = (i11 & 458752) ^ 196608;
                    boolean z113 = zMo31809O4 | ((i110 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                    if (i110 > 131072) {
                    }
                    zMo31813c = z113 | z111 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31813c) {
                        num = numValueOf2;
                        a aVar7 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar7);
                        objMo31795A3 = aVar7;
                    } else {
                        num = numValueOf2;
                        a aVar8 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar8);
                        objMo31795A3 = aVar8;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id4, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                    Unit unit5 = Unit.f64582a;
                } else {
                    z15 = z14;
                    C7017y c7017y7 = c7017y2;
                    String str10 = str4;
                    c4412d = c4412d2;
                    interfaceC25604n2 = interfaceC25604n;
                    interfaceC25604n2.mo31810P(-790318695);
                    contentType = mediaEntity4.getContentType();
                    if (contentType != 3) {
                        String imageUrl5 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                        } else {
                            c7017y = null;
                        }
                        pair = new Pair(imageUrl5, c7017y);
                    } else {
                        String imageUrl6 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                        } else {
                            c7017y = null;
                        }
                        pair = new Pair(imageUrl6, c7017y);
                    }
                    String str11 = (String) pair.component1();
                    C7017y c7017y8 = (C7017y) pair.component2();
                    attributes3 = mediaEntity2.getAttributes();
                    if (attributes3 != null) {
                        title = mediaEntity4.getTitle();
                    } else {
                        title = mediaEntity4.getTitle();
                    }
                    str2 = title;
                    attributes4 = mediaEntity2.getAttributes();
                    if (attributes4 != null) {
                        designBadge = attributes4.getDesignBadge();
                    } else {
                        designBadge = null;
                    }
                    contentType2 = mediaEntity4.getContentType();
                    if (contentType2 == 30) {
                        attributes13 = mediaEntity4.getAttributes();
                        if (attributes13 != null) {
                            attributes14 = mediaEntity4.getAttributes();
                            if (attributes14 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes14 = mediaEntity4.getAttributes();
                            if (attributes14 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else if (contentType2 == 6) {
                        attributes11 = mediaEntity4.getAttributes();
                        if (attributes11 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else if (contentType2 == 9) {
                        attributes9 = mediaEntity4.getAttributes();
                        if (attributes9 != null) {
                            attributes10 = mediaEntity4.getAttributes();
                            if (attributes10 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes10 = mediaEntity4.getAttributes();
                            if (attributes10 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else if (contentType2 == 33) {
                        attributes7 = mediaEntity4.getAttributes();
                        if (attributes7 != null) {
                            attributes8 = mediaEntity4.getAttributes();
                            if (attributes8 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes8 = mediaEntity4.getAttributes();
                            if (attributes8 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else if (contentType2 != 11) {
                        attributes5 = mediaEntity4.getAttributes();
                        if (attributes5 != null) {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    } else {
                        attributes5 = mediaEntity4.getAttributes();
                        if (attributes5 != null) {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        } else {
                            attributes6 = mediaEntity4.getAttributes();
                            if (attributes6 != null) {
                                tagline = null;
                            } else {
                                tagline = null;
                            }
                        }
                    }
                    attributes12 = mediaEntity4.getAttributes();
                    if (attributes12 != null) {
                        str3 = null;
                    } else {
                        str3 = null;
                    }
                    boolean z114 = true;
                    C7154q0.m9640b(interfaceC4280iM4802d, designBadge, str2, tagline, str3, str10, c7017y7, str11, c7017y8, null, C15582q0.m19468c(mediaEntity4), interfaceC25604n2, 0);
                    String id5 = mediaEntity2.getId();
                    numValueOf2 = Integer.valueOf(i10);
                    interfaceC25604n2.mo31810P(528724609);
                    boolean zMo31797C8 = interfaceC25604n2.mo31797C(mediaEntity2) | ((i12 <= 536870912 && interfaceC25604n2.mo31809O(c4412d)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity4);
                    if (i15 > 32) {
                        i13 = i10;
                        if (interfaceC25604n2.mo31815e(i13)) {
                            z16 = true;
                        }
                        boolean zMo31809O5 = zMo31797C8 | z16 | interfaceC25604n2.mo31809O(str2);
                        int i111 = (i11 & 458752) ^ 196608;
                        boolean z115 = zMo31809O5 | ((i111 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                        if (i111 > 131072) {
                        }
                        zMo31813c = z115 | z114 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                        objMo31795A3 = interfaceC25604n2.mo31795A();
                        if (zMo31813c) {
                            num = numValueOf2;
                            a aVar9 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar9);
                            objMo31795A3 = aVar9;
                        } else {
                            num = numValueOf2;
                            a aVar10 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                            interfaceC25604n2.mo31830t(aVar10);
                            objMo31795A3 = aVar10;
                        }
                        interfaceC25604n2.mo31804J();
                        C25555V.m31753f(id5, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                        interfaceC25604n2.mo31804J();
                        Unit unit6 = Unit.f64582a;
                    } else {
                        i13 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zMo31809O6 = zMo31797C8 | z16 | interfaceC25604n2.mo31809O(str2);
                    int i112 = (i11 & 458752) ^ 196608;
                    boolean z116 = zMo31809O6 | ((i112 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                    if (i112 > 131072) {
                    }
                    zMo31813c = z116 | z114 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31813c) {
                        num = numValueOf2;
                        a aVar11 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar11);
                        objMo31795A3 = aVar11;
                    } else {
                        num = numValueOf2;
                        a aVar12 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar12);
                        objMo31795A3 = aVar12;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id5, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                    Unit unit7 = Unit.f64582a;
                }
                interfaceC25604n2.mo31804J();
            } else {
                z12 = true;
            }
            z13 = z12;
            zMo31797C = zMo31797C3 | z13 | interfaceC25604n.mo31797C(arrayList);
            objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C) {
                objMo31795A = new InterfaceC21222a() { // from class: O9.b
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i14), arrayList);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            } else {
                objMo31795A = new InterfaceC21222a() { // from class: O9.b
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC18030a.mo24018a(0);
                        onLongClicked.invoke(Integer.valueOf(i14), arrayList);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(528665904);
            boolean zMo31797C9 = (((((i11 & 3670016) ^ 1572864) > 1048576 || !interfaceC25604n.mo31809O(onClicked)) && (i11 & 1572864) != 1048576) ? false : z12) | (((i15 > 32 || !interfaceC25604n.mo31815e(i14)) && (i11 & 48) != 32) ? false : z12) | interfaceC25604n.mo31797C(arrayList);
            i12 = (i11 & 1879048192) ^ C16311C.ENCODING_PCM_32BIT;
            zMo31797C2 = zMo31797C9 | (((i12 > 536870912 || !interfaceC25604n.mo31809O(c4412d2)) && (i11 & C16311C.ENCODING_PCM_32BIT) != 536870912) ? false : z12) | interfaceC25604n.mo31797C(mediaEntity4);
            objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C2) {
                InterfaceC21222a interfaceC21222a4 = new InterfaceC21222a() { // from class: O9.c
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        Integer numValueOf4 = Integer.valueOf(i14);
                        mediaEntity4.getType();
                        c4412d2.getClass();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        onClicked.invoke(numValueOf4, arrayList, clickTargetType);
                        return Unit.f64582a;
                    }
                };
                i14 = i14;
                c4412d2 = c4412d2;
                interfaceC25604n.mo31830t(interfaceC21222a4);
                objMo31795A2 = interfaceC21222a4;
            } else {
                InterfaceC21222a interfaceC21222a5 = new InterfaceC21222a() { // from class: O9.c
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        Integer numValueOf4 = Integer.valueOf(i14);
                        mediaEntity4.getType();
                        c4412d2.getClass();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        onClicked.invoke(numValueOf4, arrayList, clickTargetType);
                        return Unit.f64582a;
                    }
                };
                i14 = i14;
                c4412d2 = c4412d2;
                interfaceC25604n.mo31830t(interfaceC21222a5);
                objMo31795A2 = interfaceC21222a5;
            }
            interfaceC25604n.mo31804J();
            interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, false, interfaceC21222a3, (InterfaceC21222a) objMo31795A2, C13449BR.topBody);
            attributes = mediaEntity2.getAttributes();
            if (attributes != null) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            attributes2 = mediaEntity4.getAttributes();
            if (attributes2 == null) {
            }
            f27290a = ((InterfaceC3945q) interfaceC25604n.mo31835y(C5068n.f17230i)).getF27290a();
            if (numValueOf == null) {
                z15 = z14;
                C7017y c7017y9 = c7017y2;
                String str12 = str4;
                c4412d = c4412d2;
                interfaceC25604n2 = interfaceC25604n;
                interfaceC25604n2.mo31810P(-790318695);
                contentType = mediaEntity4.getContentType();
                if (contentType != 3) {
                    String imageUrl7 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                    } else {
                        c7017y = null;
                    }
                    pair = new Pair(imageUrl7, c7017y);
                } else {
                    String imageUrl8 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                    } else {
                        c7017y = null;
                    }
                    pair = new Pair(imageUrl8, c7017y);
                }
                String str13 = (String) pair.component1();
                C7017y c7017y10 = (C7017y) pair.component2();
                attributes3 = mediaEntity2.getAttributes();
                if (attributes3 != null) {
                    title = mediaEntity4.getTitle();
                } else {
                    title = mediaEntity4.getTitle();
                }
                str2 = title;
                attributes4 = mediaEntity2.getAttributes();
                if (attributes4 != null) {
                    designBadge = attributes4.getDesignBadge();
                } else {
                    designBadge = null;
                }
                contentType2 = mediaEntity4.getContentType();
                if (contentType2 == 30) {
                    attributes13 = mediaEntity4.getAttributes();
                    if (attributes13 != null) {
                        attributes14 = mediaEntity4.getAttributes();
                        if (attributes14 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes14 = mediaEntity4.getAttributes();
                        if (attributes14 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else if (contentType2 == 6) {
                    attributes11 = mediaEntity4.getAttributes();
                    if (attributes11 != null) {
                        tagline = null;
                    } else {
                        tagline = null;
                    }
                } else if (contentType2 == 9) {
                    attributes9 = mediaEntity4.getAttributes();
                    if (attributes9 != null) {
                        attributes10 = mediaEntity4.getAttributes();
                        if (attributes10 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes10 = mediaEntity4.getAttributes();
                        if (attributes10 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else if (contentType2 == 33) {
                    attributes7 = mediaEntity4.getAttributes();
                    if (attributes7 != null) {
                        attributes8 = mediaEntity4.getAttributes();
                        if (attributes8 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes8 = mediaEntity4.getAttributes();
                        if (attributes8 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else if (contentType2 != 11) {
                    attributes5 = mediaEntity4.getAttributes();
                    if (attributes5 != null) {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else {
                    attributes5 = mediaEntity4.getAttributes();
                    if (attributes5 != null) {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                }
                attributes12 = mediaEntity4.getAttributes();
                if (attributes12 != null) {
                    str3 = null;
                } else {
                    str3 = null;
                }
                boolean z117 = true;
                C7154q0.m9640b(interfaceC4280iM4802d, designBadge, str2, tagline, str3, str12, c7017y9, str13, c7017y10, null, C15582q0.m19468c(mediaEntity4), interfaceC25604n2, 0);
                String id6 = mediaEntity2.getId();
                numValueOf2 = Integer.valueOf(i10);
                interfaceC25604n2.mo31810P(528724609);
                boolean zMo31797C10 = interfaceC25604n2.mo31797C(mediaEntity2) | ((i12 <= 536870912 && interfaceC25604n2.mo31809O(c4412d)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity4);
                if (i15 > 32) {
                    i13 = i10;
                    if (interfaceC25604n2.mo31815e(i13)) {
                        z16 = true;
                    }
                    boolean zMo31809O7 = zMo31797C10 | z16 | interfaceC25604n2.mo31809O(str2);
                    int i113 = (i11 & 458752) ^ 196608;
                    boolean z118 = zMo31809O7 | ((i113 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                    if (i113 > 131072) {
                    }
                    zMo31813c = z118 | z117 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31813c) {
                        num = numValueOf2;
                        a aVar13 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar13);
                        objMo31795A3 = aVar13;
                    } else {
                        num = numValueOf2;
                        a aVar14 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar14);
                        objMo31795A3 = aVar14;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id6, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                    Unit unit8 = Unit.f64582a;
                } else {
                    i13 = i10;
                }
                if ((i11 & 48) == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zMo31809O8 = zMo31797C10 | z16 | interfaceC25604n2.mo31809O(str2);
                int i114 = (i11 & 458752) ^ 196608;
                boolean z119 = zMo31809O8 | ((i114 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                if (i114 > 131072) {
                }
                zMo31813c = z119 | z117 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31813c) {
                    num = numValueOf2;
                    a aVar15 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar15);
                    objMo31795A3 = aVar15;
                } else {
                    num = numValueOf2;
                    a aVar16 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar16);
                    objMo31795A3 = aVar16;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id6, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
                Unit unit9 = Unit.f64582a;
            } else {
                z15 = z14;
                C7017y c7017y11 = c7017y2;
                String str14 = str4;
                c4412d = c4412d2;
                interfaceC25604n2 = interfaceC25604n;
                interfaceC25604n2.mo31810P(-790318695);
                contentType = mediaEntity4.getContentType();
                if (contentType != 3) {
                    String imageUrl9 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                    } else {
                        c7017y = null;
                    }
                    pair = new Pair(imageUrl9, c7017y);
                } else {
                    String imageUrl10 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c7017y = new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor)));
                    } else {
                        c7017y = null;
                    }
                    pair = new Pair(imageUrl10, c7017y);
                }
                String str15 = (String) pair.component1();
                C7017y c7017y12 = (C7017y) pair.component2();
                attributes3 = mediaEntity2.getAttributes();
                if (attributes3 != null) {
                    title = mediaEntity4.getTitle();
                } else {
                    title = mediaEntity4.getTitle();
                }
                str2 = title;
                attributes4 = mediaEntity2.getAttributes();
                if (attributes4 != null) {
                    designBadge = attributes4.getDesignBadge();
                } else {
                    designBadge = null;
                }
                contentType2 = mediaEntity4.getContentType();
                if (contentType2 == 30) {
                    attributes13 = mediaEntity4.getAttributes();
                    if (attributes13 != null) {
                        attributes14 = mediaEntity4.getAttributes();
                        if (attributes14 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes14 = mediaEntity4.getAttributes();
                        if (attributes14 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else if (contentType2 == 6) {
                    attributes11 = mediaEntity4.getAttributes();
                    if (attributes11 != null) {
                        tagline = null;
                    } else {
                        tagline = null;
                    }
                } else if (contentType2 == 9) {
                    attributes9 = mediaEntity4.getAttributes();
                    if (attributes9 != null) {
                        attributes10 = mediaEntity4.getAttributes();
                        if (attributes10 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes10 = mediaEntity4.getAttributes();
                        if (attributes10 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else if (contentType2 == 33) {
                    attributes7 = mediaEntity4.getAttributes();
                    if (attributes7 != null) {
                        attributes8 = mediaEntity4.getAttributes();
                        if (attributes8 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes8 = mediaEntity4.getAttributes();
                        if (attributes8 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else if (contentType2 != 11) {
                    attributes5 = mediaEntity4.getAttributes();
                    if (attributes5 != null) {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                } else {
                    attributes5 = mediaEntity4.getAttributes();
                    if (attributes5 != null) {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    } else {
                        attributes6 = mediaEntity4.getAttributes();
                        if (attributes6 != null) {
                            tagline = null;
                        } else {
                            tagline = null;
                        }
                    }
                }
                attributes12 = mediaEntity4.getAttributes();
                if (attributes12 != null) {
                    str3 = null;
                } else {
                    str3 = null;
                }
                boolean z1110 = true;
                C7154q0.m9640b(interfaceC4280iM4802d, designBadge, str2, tagline, str3, str14, c7017y11, str15, c7017y12, null, C15582q0.m19468c(mediaEntity4), interfaceC25604n2, 0);
                String id7 = mediaEntity2.getId();
                numValueOf2 = Integer.valueOf(i10);
                interfaceC25604n2.mo31810P(528724609);
                boolean zMo31797C11 = interfaceC25604n2.mo31797C(mediaEntity2) | ((i12 <= 536870912 && interfaceC25604n2.mo31809O(c4412d)) || (i11 & C16311C.ENCODING_PCM_32BIT) == 536870912) | interfaceC25604n2.mo31797C(mediaEntity4);
                if (i15 > 32) {
                    i13 = i10;
                    if (interfaceC25604n2.mo31815e(i13)) {
                        z16 = true;
                    }
                    boolean zMo31809O9 = zMo31797C11 | z16 | interfaceC25604n2.mo31809O(str2);
                    int i115 = (i11 & 458752) ^ 196608;
                    boolean z1111 = zMo31809O9 | ((i115 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                    if (i115 > 131072) {
                    }
                    zMo31813c = z1111 | z1110 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                    objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31813c) {
                        num = numValueOf2;
                        a aVar17 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar17);
                        objMo31795A3 = aVar17;
                    } else {
                        num = numValueOf2;
                        a aVar18 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                        interfaceC25604n2.mo31830t(aVar18);
                        objMo31795A3 = aVar18;
                    }
                    interfaceC25604n2.mo31804J();
                    C25555V.m31753f(id7, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                    interfaceC25604n2.mo31804J();
                    Unit unit10 = Unit.f64582a;
                } else {
                    i13 = i10;
                }
                if ((i11 & 48) == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zMo31809O10 = zMo31797C11 | z16 | interfaceC25604n2.mo31809O(str2);
                int i116 = (i11 & 458752) ^ 196608;
                boolean z1112 = zMo31809O10 | ((i116 <= 131072 && interfaceC25604n2.mo31809O(str)) || (i11 & 196608) == 131072);
                if (i116 > 131072) {
                }
                zMo31813c = z1112 | z1110 | interfaceC25604n2.mo31813c(z15) | interfaceC25604n2.mo31797C(f27290a);
                objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31813c) {
                    num = numValueOf2;
                    a aVar19 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar19);
                    objMo31795A3 = aVar19;
                } else {
                    num = numValueOf2;
                    a aVar110 = new a((EditorialElement) mediaEntity2, c4412d, mediaEntity4, i13, str2, str, str, z15, f27290a, null);
                    interfaceC25604n2.mo31830t(aVar110);
                    objMo31795A3 = aVar110;
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31753f(id7, num, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
                Unit unit11 = Unit.f64582a;
            }
            interfaceC25604n2.mo31804J();
        } else {
            interfaceC25604n.mo31810P(-787018156);
            super.mo6746a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC25604n, i11 & 2147483646);
            interfaceC25604n.mo31804J();
            Unit unit12 = Unit.f64582a;
        }
        interfaceC25604n.mo31804J();
    }
}
