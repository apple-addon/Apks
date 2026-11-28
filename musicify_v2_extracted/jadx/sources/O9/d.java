package O9;

import K.U;
import Nj.G;
import Rb.I;
import V0.C2558y;
import Vb.q0;
import Vb.x0;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends Zb.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f14809a = 0;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabLockupFactory$Lockup$1$1", f = "NewTabLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f14810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f14811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f14812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f14813d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f14814e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f14815f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f14816g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f14817h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ N8.d f14818j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EditorialElement editorialElement, d dVar, MediaEntity mediaEntity, int i10, String str, String str2, String str3, boolean z10, N8.d dVar2, Continuation continuation) {
            super(2, continuation);
            this.f14810a = editorialElement;
            this.f14811b = dVar;
            this.f14812c = mediaEntity;
            this.f14813d = i10;
            this.f14814e = str;
            this.f14815f = str2;
            this.f14816g = str3;
            this.f14817h = z10;
            this.f14818j = dVar2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f14810a, this.f14811b, this.f14812c, this.f14813d, this.f14814e, this.f14815f, this.f14816g, this.f14817h, this.f14818j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            EditorialElement editorialElement = this.f14810a;
            String id2 = editorialElement.getId();
            MediaEntity mediaEntity = this.f14812c;
            this.f14811b.getClass();
            I.c(id2, this.f14813d, Zb.f.c(mediaEntity), editorialElement.getContentType(), editorialElement.getKind(), this.f14814e, this.f14815f, this.f14816g, this.f14817h, null, this.f14818j, null, null, 6656);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.newtab.NewTabLockupFactory$Lockup$2$1", f = "NewTabLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ EditorialElement f14819a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ d f14820b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f14821c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f14822d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f14823e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f14824f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ String f14825g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ boolean f14826h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ N8.d f14827j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EditorialElement editorialElement, d dVar, MediaEntity mediaEntity, int i10, String str, String str2, String str3, boolean z10, N8.d dVar2, Continuation continuation) {
            super(2, continuation);
            this.f14819a = editorialElement;
            this.f14820b = dVar;
            this.f14821c = mediaEntity;
            this.f14822d = i10;
            this.f14823e = str;
            this.f14824f = str2;
            this.f14825g = str3;
            this.f14826h = z10;
            this.f14827j = dVar2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f14819a, this.f14820b, this.f14821c, this.f14822d, this.f14823e, this.f14824f, this.f14825g, this.f14826h, this.f14827j, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            EditorialElement editorialElement = this.f14819a;
            String id2 = editorialElement.getId();
            MediaEntity mediaEntity = this.f14821c;
            this.f14820b.getClass();
            I.c(id2, this.f14822d, Zb.f.c(mediaEntity), editorialElement.getContentType(), editorialElement.getKind(), this.f14823e, this.f14824f, this.f14825g, this.f14826h, null, this.f14827j, null, null, 6656);
            return Unit.f62964a;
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
    @Override // Zb.f, Zb.g
    public final void a(O0.i modifier, int i10, List<? extends MediaEntity> entities, W8.d gridType, boolean z10, String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        boolean z12;
        boolean z13;
        boolean zC;
        Object objA;
        int i12;
        boolean zC2;
        Object objA2;
        O0.i iVarD;
        Attributes attributes;
        Integer numValueOf;
        Attributes attributes2;
        boolean z14;
        N8.d f26924a;
        String shortName;
        InterfaceC6988n interfaceC6988n2;
        boolean z15;
        d dVar;
        int contentType;
        String artworkBGColor;
        C2558y c2558y;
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
        boolean zC3;
        Object objA3;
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
        final d dVar2 = this;
        final int i14 = i10;
        kotlin.jvm.internal.l.g(modifier, "modifier");
        kotlin.jvm.internal.l.g(entities, "entities");
        kotlin.jvm.internal.l.g(gridType, "gridType");
        kotlin.jvm.internal.l.g(onClicked, "onClicked");
        kotlin.jvm.internal.l.g(onLongClicked, "onLongClicked");
        interfaceC6988n.P(-1198759190);
        MediaEntity mediaEntity2 = entities.get(i14);
        if (mediaEntity2 instanceof EditorialElement) {
            interfaceC6988n.P(-791985689);
            List<? extends MediaEntity> list = entities;
            final ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
            for (MediaEntity mediaEntity3 : list) {
                Map<String, Relationship> relationships = mediaEntity3.getRelationships();
                if (relationships != null && (relationship = relationships.get("contents")) != null && (entities2 = relationship.getEntities()) != null && (mediaEntity = (MediaEntity) p042bi.n.S(entities2)) != null) {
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
            C2558y c2558y2 = artworkBGColor2 != null ? new C2558y(F3.m.c(F.o(artworkBGColor2))) : null;
            final p069d1.a aVar = (p069d1.a) interfaceC6988n.y(C5675o0.l);
            O0.i.a aVar2 = O0.i.a.f14365a;
            interfaceC6988n.P(528677884);
            Object objA4 = interfaceC6988n.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA4 == c0912a) {
                objA4 = H4.b.b(interfaceC6988n);
            }
            Q.k kVar = (Q.k) objA4;
            interfaceC6988n.J();
            interfaceC6988n.P(528671045);
            boolean zC4 = interfaceC6988n.C(aVar) | ((((i11 & 29360128) ^ 12582912) > 8388608 && interfaceC6988n.O(onLongClicked)) || (i11 & 12582912) == 8388608);
            int i15 = (i11 & 112) ^ 48;
            if (i15 <= 32 || !interfaceC6988n.e(i14)) {
                z12 = true;
                if ((i11 & 48) != 32) {
                    z13 = false;
                }
                zC = zC4 | z13 | interfaceC6988n.C(arrayList);
                objA = interfaceC6988n.A();
                if (zC || objA == c0912a) {
                    objA = new p308oi.a() { // from class: O9.b
                        @Override // p308oi.a
                        public final Object invoke() {
                            aVar.a(0);
                            onLongClicked.invoke(Integer.valueOf(i14), arrayList);
                            return Unit.f62964a;
                        }
                    };
                    interfaceC6988n.t(objA);
                }
                p308oi.a aVar3 = (p308oi.a) objA;
                interfaceC6988n.J();
                interfaceC6988n.P(528665904);
                boolean zC5 = (((((i11 & 3670016) ^ 1572864) > 1048576 || !interfaceC6988n.O(onClicked)) && (i11 & 1572864) != 1048576) ? false : z12) | (((i15 > 32 || !interfaceC6988n.e(i14)) && (i11 & 48) != 32) ? false : z12) | interfaceC6988n.C(arrayList);
                i12 = (i11 & 1879048192) ^ C.ENCODING_PCM_32BIT;
                zC2 = zC5 | (((i12 > 536870912 || !interfaceC6988n.O(dVar2)) && (i11 & C.ENCODING_PCM_32BIT) != 536870912) ? false : z12) | interfaceC6988n.C(mediaEntity4);
                objA2 = interfaceC6988n.A();
                if (zC2 || objA2 == c0912a) {
                    p308oi.a aVar4 = new p308oi.a() { // from class: O9.c
                        @Override // p308oi.a
                        public final Object invoke() {
                            Integer numValueOf3 = Integer.valueOf(i14);
                            mediaEntity4.getType();
                            dVar2.getClass();
                            ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                            onClicked.invoke(numValueOf3, arrayList, clickTargetType);
                            return Unit.f62964a;
                        }
                    };
                    i14 = i14;
                    dVar2 = dVar2;
                    interfaceC6988n.t(aVar4);
                    objA2 = aVar4;
                }
                interfaceC6988n.J();
                iVarD = U.d(aVar2, kVar, null, false, aVar3, (p308oi.a) objA2, BR.topBody);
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
                    f26924a = ((N8.q) interfaceC6988n.y(Rb.n.f17014i)).getF26924a();
                    if ((numValueOf == null && numValueOf.intValue() == 317) || (numValueOf != null && numValueOf.intValue() == 320)) {
                        z15 = z14;
                        C2558y c2558y3 = c2558y2;
                        String str5 = str4;
                        dVar = dVar2;
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.P(-790318695);
                        contentType = mediaEntity4.getContentType();
                        if (contentType != 3 || contentType == 5 || contentType == 1 || contentType == 42 || contentType == 2 || contentType == 14 || contentType == 27) {
                            String imageUrl2 = mediaEntity4.getImageUrl();
                            artworkBGColor = mediaEntity4.getArtworkBGColor();
                            if (artworkBGColor != null) {
                                c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                            } else {
                                c2558y = null;
                            }
                            pair = new Pair(imageUrl2, c2558y);
                        } else {
                            pair = new Pair(null, null);
                            str5 = str5;
                        }
                        String str6 = (String) pair.component1();
                        C2558y c2558y4 = (C2558y) pair.component2();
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
                                    tagline = (String) p042bi.n.S(genreNames2);
                                }
                            }
                        } else if (contentType2 == 6) {
                            attributes11 = mediaEntity4.getAttributes();
                            if (attributes11 != null || (genreNames = attributes11.getGenreNames()) == null) {
                                tagline = null;
                            } else {
                                tagline = (String) p042bi.n.S(genreNames);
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
                        q0.b(iVarD, designBadge, str2, tagline, str3, str5, c2558y3, str6, c2558y4, null, C4170q0.c(mediaEntity4), interfaceC6988n2, 0);
                        String id2 = mediaEntity2.getId();
                        numValueOf2 = Integer.valueOf(i10);
                        interfaceC6988n2.P(528724609);
                        boolean zC6 = interfaceC6988n2.C(mediaEntity2) | ((i12 <= 536870912 && interfaceC6988n2.O(dVar)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity4);
                        if (i15 > 32) {
                            i13 = i10;
                            if (interfaceC6988n2.e(i13)) {
                                z16 = true;
                            }
                            boolean zO = zC6 | z16 | interfaceC6988n2.O(str2);
                            int i16 = (i11 & 458752) ^ 196608;
                            boolean z19 = zO | ((i16 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                            if ((i16 > 131072 || !interfaceC6988n2.O(str)) && (i11 & 196608) != 131072) {
                            }
                            zC3 = z19 | z18 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                            objA3 = interfaceC6988n2.A();
                            if (!zC3 || objA3 == c0912a) {
                                num = numValueOf2;
                                a aVar5 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                                interfaceC6988n2.t(aVar5);
                                objA3 = aVar5;
                            } else {
                                num = numValueOf2;
                            }
                            interfaceC6988n2.J();
                            V.f(id2, num, (p) objA3, interfaceC6988n2);
                            interfaceC6988n2.J();
                            Unit unit = Unit.f62964a;
                        } else {
                            i13 = i10;
                        }
                        if ((i11 & 48) == 32) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        boolean zO2 = zC6 | z16 | interfaceC6988n2.O(str2);
                        int i17 = (i11 & 458752) ^ 196608;
                        boolean z110 = zO2 | ((i17 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                        z18 = i17 > 131072 ? false : false;
                        zC3 = z110 | z18 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                        objA3 = interfaceC6988n2.A();
                        if (zC3) {
                            num = numValueOf2;
                            a aVar6 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                            interfaceC6988n2.t(aVar6);
                            objA3 = aVar6;
                        } else {
                            num = numValueOf2;
                            a aVar7 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                            interfaceC6988n2.t(aVar7);
                            objA3 = aVar7;
                        }
                        interfaceC6988n2.J();
                        V.f(id2, num, (p) objA3, interfaceC6988n2);
                        interfaceC6988n2.J();
                        Unit unit2 = Unit.f62964a;
                    } else if (numValueOf != null && numValueOf.intValue() == 394) {
                        interfaceC6988n.P(-788644478);
                        Attributes attributes18 = mediaEntity2.getAttributes();
                        if ((attributes18 == null || (shortName = attributes18.getDesignTag()) == null) && (shortName = mediaEntity4.getShortName()) == null) {
                            shortName = mediaEntity4.getTitle();
                        }
                        Attributes attributes19 = mediaEntity2.getAttributes();
                        String str7 = shortName;
                        boolean z20 = z14;
                        x0.a(iVarD, attributes19 != null ? attributes19.getDesignBadge() : null, null, str7, null, null, str4, null, c2558y2, ((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35830p, null, mediaEntity4.isExplicit(), mediaEntity2.isFavorite(), C4170q0.c(mediaEntity4), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509108);
                        interfaceC6988n2 = interfaceC6988n;
                        String id3 = mediaEntity2.getId();
                        Integer numValueOf3 = Integer.valueOf(i14);
                        interfaceC6988n2.P(528774369);
                        boolean zC7 = ((i12 > 536870912 && interfaceC6988n2.O(dVar2)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity2) | interfaceC6988n2.C(mediaEntity4) | ((i15 > 32 && interfaceC6988n2.e(i14)) || (i11 & 48) == 32) | interfaceC6988n2.O(str7);
                        int i18 = (i11 & 458752) ^ 196608;
                        boolean zC8 = zC7 | ((i18 > 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | ((i18 > 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072) | interfaceC6988n2.c(z20) | interfaceC6988n2.C(f26924a);
                        Object objA5 = interfaceC6988n2.A();
                        if (zC8 || objA5 == c0912a) {
                            b bVar = new b((EditorialElement) mediaEntity2, dVar2, mediaEntity4, i14, str7, str, str, z20, f26924a, null);
                            interfaceC6988n2.t(bVar);
                            objA5 = bVar;
                        }
                        interfaceC6988n2.J();
                        V.f(id3, numValueOf3, (p) objA5, interfaceC6988n2);
                        interfaceC6988n2.J();
                        Unit unit3 = Unit.f62964a;
                    } else {
                        interfaceC6988n2 = interfaceC6988n;
                        interfaceC6988n2.P(-787160291);
                        interfaceC6988n2.J();
                    }
                    interfaceC6988n2.J();
                }
                f26924a = ((N8.q) interfaceC6988n.y(Rb.n.f17014i)).getF26924a();
                if (numValueOf == null) {
                    z15 = z14;
                    C2558y c2558y5 = c2558y2;
                    String str8 = str4;
                    dVar = dVar2;
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.P(-790318695);
                    contentType = mediaEntity4.getContentType();
                    if (contentType != 3) {
                        String imageUrl3 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                        } else {
                            c2558y = null;
                        }
                        pair = new Pair(imageUrl3, c2558y);
                    } else {
                        String imageUrl4 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                        } else {
                            c2558y = null;
                        }
                        pair = new Pair(imageUrl4, c2558y);
                    }
                    String str9 = (String) pair.component1();
                    C2558y c2558y6 = (C2558y) pair.component2();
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
                    q0.b(iVarD, designBadge, str2, tagline, str3, str8, c2558y5, str9, c2558y6, null, C4170q0.c(mediaEntity4), interfaceC6988n2, 0);
                    String id4 = mediaEntity2.getId();
                    numValueOf2 = Integer.valueOf(i10);
                    interfaceC6988n2.P(528724609);
                    boolean zC9 = interfaceC6988n2.C(mediaEntity2) | ((i12 <= 536870912 && interfaceC6988n2.O(dVar)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity4);
                    if (i15 > 32) {
                        i13 = i10;
                        if (interfaceC6988n2.e(i13)) {
                            z16 = true;
                        }
                        boolean zO3 = zC9 | z16 | interfaceC6988n2.O(str2);
                        int i19 = (i11 & 458752) ^ 196608;
                        boolean z112 = zO3 | ((i19 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                        if (i19 > 131072) {
                        }
                        zC3 = z112 | z111 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                        objA3 = interfaceC6988n2.A();
                        if (zC3) {
                            num = numValueOf2;
                            a aVar8 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                            interfaceC6988n2.t(aVar8);
                            objA3 = aVar8;
                        } else {
                            num = numValueOf2;
                            a aVar9 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                            interfaceC6988n2.t(aVar9);
                            objA3 = aVar9;
                        }
                        interfaceC6988n2.J();
                        V.f(id4, num, (p) objA3, interfaceC6988n2);
                        interfaceC6988n2.J();
                        Unit unit4 = Unit.f62964a;
                    } else {
                        i13 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zO4 = zC9 | z16 | interfaceC6988n2.O(str2);
                    int i110 = (i11 & 458752) ^ 196608;
                    boolean z113 = zO4 | ((i110 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                    if (i110 > 131072) {
                    }
                    zC3 = z113 | z111 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                    objA3 = interfaceC6988n2.A();
                    if (zC3) {
                        num = numValueOf2;
                        a aVar10 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar10);
                        objA3 = aVar10;
                    } else {
                        num = numValueOf2;
                        a aVar11 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar11);
                        objA3 = aVar11;
                    }
                    interfaceC6988n2.J();
                    V.f(id4, num, (p) objA3, interfaceC6988n2);
                    interfaceC6988n2.J();
                    Unit unit5 = Unit.f62964a;
                } else {
                    z15 = z14;
                    C2558y c2558y7 = c2558y2;
                    String str10 = str4;
                    dVar = dVar2;
                    interfaceC6988n2 = interfaceC6988n;
                    interfaceC6988n2.P(-790318695);
                    contentType = mediaEntity4.getContentType();
                    if (contentType != 3) {
                        String imageUrl5 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                        } else {
                            c2558y = null;
                        }
                        pair = new Pair(imageUrl5, c2558y);
                    } else {
                        String imageUrl6 = mediaEntity4.getImageUrl();
                        artworkBGColor = mediaEntity4.getArtworkBGColor();
                        if (artworkBGColor != null) {
                            c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                        } else {
                            c2558y = null;
                        }
                        pair = new Pair(imageUrl6, c2558y);
                    }
                    String str11 = (String) pair.component1();
                    C2558y c2558y8 = (C2558y) pair.component2();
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
                    q0.b(iVarD, designBadge, str2, tagline, str3, str10, c2558y7, str11, c2558y8, null, C4170q0.c(mediaEntity4), interfaceC6988n2, 0);
                    String id5 = mediaEntity2.getId();
                    numValueOf2 = Integer.valueOf(i10);
                    interfaceC6988n2.P(528724609);
                    boolean zC10 = interfaceC6988n2.C(mediaEntity2) | ((i12 <= 536870912 && interfaceC6988n2.O(dVar)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity4);
                    if (i15 > 32) {
                        i13 = i10;
                        if (interfaceC6988n2.e(i13)) {
                            z16 = true;
                        }
                        boolean zO5 = zC10 | z16 | interfaceC6988n2.O(str2);
                        int i111 = (i11 & 458752) ^ 196608;
                        boolean z115 = zO5 | ((i111 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                        if (i111 > 131072) {
                        }
                        zC3 = z115 | z114 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                        objA3 = interfaceC6988n2.A();
                        if (zC3) {
                            num = numValueOf2;
                            a aVar12 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                            interfaceC6988n2.t(aVar12);
                            objA3 = aVar12;
                        } else {
                            num = numValueOf2;
                            a aVar13 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                            interfaceC6988n2.t(aVar13);
                            objA3 = aVar13;
                        }
                        interfaceC6988n2.J();
                        V.f(id5, num, (p) objA3, interfaceC6988n2);
                        interfaceC6988n2.J();
                        Unit unit6 = Unit.f62964a;
                    } else {
                        i13 = i10;
                    }
                    if ((i11 & 48) == 32) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    boolean zO6 = zC10 | z16 | interfaceC6988n2.O(str2);
                    int i112 = (i11 & 458752) ^ 196608;
                    boolean z116 = zO6 | ((i112 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                    if (i112 > 131072) {
                    }
                    zC3 = z116 | z114 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                    objA3 = interfaceC6988n2.A();
                    if (zC3) {
                        num = numValueOf2;
                        a aVar14 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar14);
                        objA3 = aVar14;
                    } else {
                        num = numValueOf2;
                        a aVar15 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar15);
                        objA3 = aVar15;
                    }
                    interfaceC6988n2.J();
                    V.f(id5, num, (p) objA3, interfaceC6988n2);
                    interfaceC6988n2.J();
                    Unit unit7 = Unit.f62964a;
                }
                interfaceC6988n2.J();
            } else {
                z12 = true;
            }
            z13 = z12;
            zC = zC4 | z13 | interfaceC6988n.C(arrayList);
            objA = interfaceC6988n.A();
            if (zC) {
                objA = new p308oi.a() { // from class: O9.b
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i14), arrayList);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA);
            } else {
                objA = new p308oi.a() { // from class: O9.b
                    @Override // p308oi.a
                    public final Object invoke() {
                        aVar.a(0);
                        onLongClicked.invoke(Integer.valueOf(i14), arrayList);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n.t(objA);
            }
            p308oi.a aVar16 = (p308oi.a) objA;
            interfaceC6988n.J();
            interfaceC6988n.P(528665904);
            boolean zC11 = (((((i11 & 3670016) ^ 1572864) > 1048576 || !interfaceC6988n.O(onClicked)) && (i11 & 1572864) != 1048576) ? false : z12) | (((i15 > 32 || !interfaceC6988n.e(i14)) && (i11 & 48) != 32) ? false : z12) | interfaceC6988n.C(arrayList);
            i12 = (i11 & 1879048192) ^ C.ENCODING_PCM_32BIT;
            zC2 = zC11 | (((i12 > 536870912 || !interfaceC6988n.O(dVar2)) && (i11 & C.ENCODING_PCM_32BIT) != 536870912) ? false : z12) | interfaceC6988n.C(mediaEntity4);
            objA2 = interfaceC6988n.A();
            if (zC2) {
                p308oi.a aVar17 = new p308oi.a() { // from class: O9.c
                    @Override // p308oi.a
                    public final Object invoke() {
                        Integer numValueOf4 = Integer.valueOf(i14);
                        mediaEntity4.getType();
                        dVar2.getClass();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        onClicked.invoke(numValueOf4, arrayList, clickTargetType);
                        return Unit.f62964a;
                    }
                };
                i14 = i14;
                dVar2 = dVar2;
                interfaceC6988n.t(aVar17);
                objA2 = aVar17;
            } else {
                p308oi.a aVar18 = new p308oi.a() { // from class: O9.c
                    @Override // p308oi.a
                    public final Object invoke() {
                        Integer numValueOf4 = Integer.valueOf(i14);
                        mediaEntity4.getType();
                        dVar2.getClass();
                        ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.shelfItem;
                        onClicked.invoke(numValueOf4, arrayList, clickTargetType);
                        return Unit.f62964a;
                    }
                };
                i14 = i14;
                dVar2 = dVar2;
                interfaceC6988n.t(aVar18);
                objA2 = aVar18;
            }
            interfaceC6988n.J();
            iVarD = U.d(aVar2, kVar, null, false, aVar16, (p308oi.a) objA2, BR.topBody);
            attributes = mediaEntity2.getAttributes();
            if (attributes != null) {
                numValueOf = null;
            } else {
                numValueOf = null;
            }
            attributes2 = mediaEntity4.getAttributes();
            if (attributes2 == null) {
            }
            f26924a = ((N8.q) interfaceC6988n.y(Rb.n.f17014i)).getF26924a();
            if (numValueOf == null) {
                z15 = z14;
                C2558y c2558y9 = c2558y2;
                String str12 = str4;
                dVar = dVar2;
                interfaceC6988n2 = interfaceC6988n;
                interfaceC6988n2.P(-790318695);
                contentType = mediaEntity4.getContentType();
                if (contentType != 3) {
                    String imageUrl7 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                    } else {
                        c2558y = null;
                    }
                    pair = new Pair(imageUrl7, c2558y);
                } else {
                    String imageUrl8 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                    } else {
                        c2558y = null;
                    }
                    pair = new Pair(imageUrl8, c2558y);
                }
                String str13 = (String) pair.component1();
                C2558y c2558y10 = (C2558y) pair.component2();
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
                q0.b(iVarD, designBadge, str2, tagline, str3, str12, c2558y9, str13, c2558y10, null, C4170q0.c(mediaEntity4), interfaceC6988n2, 0);
                String id6 = mediaEntity2.getId();
                numValueOf2 = Integer.valueOf(i10);
                interfaceC6988n2.P(528724609);
                boolean zC12 = interfaceC6988n2.C(mediaEntity2) | ((i12 <= 536870912 && interfaceC6988n2.O(dVar)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity4);
                if (i15 > 32) {
                    i13 = i10;
                    if (interfaceC6988n2.e(i13)) {
                        z16 = true;
                    }
                    boolean zO7 = zC12 | z16 | interfaceC6988n2.O(str2);
                    int i113 = (i11 & 458752) ^ 196608;
                    boolean z118 = zO7 | ((i113 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                    if (i113 > 131072) {
                    }
                    zC3 = z118 | z117 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                    objA3 = interfaceC6988n2.A();
                    if (zC3) {
                        num = numValueOf2;
                        a aVar19 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar19);
                        objA3 = aVar19;
                    } else {
                        num = numValueOf2;
                        a aVar110 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar110);
                        objA3 = aVar110;
                    }
                    interfaceC6988n2.J();
                    V.f(id6, num, (p) objA3, interfaceC6988n2);
                    interfaceC6988n2.J();
                    Unit unit8 = Unit.f62964a;
                } else {
                    i13 = i10;
                }
                if ((i11 & 48) == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zO8 = zC12 | z16 | interfaceC6988n2.O(str2);
                int i114 = (i11 & 458752) ^ 196608;
                boolean z119 = zO8 | ((i114 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                if (i114 > 131072) {
                }
                zC3 = z119 | z117 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                objA3 = interfaceC6988n2.A();
                if (zC3) {
                    num = numValueOf2;
                    a aVar111 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                    interfaceC6988n2.t(aVar111);
                    objA3 = aVar111;
                } else {
                    num = numValueOf2;
                    a aVar112 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                    interfaceC6988n2.t(aVar112);
                    objA3 = aVar112;
                }
                interfaceC6988n2.J();
                V.f(id6, num, (p) objA3, interfaceC6988n2);
                interfaceC6988n2.J();
                Unit unit9 = Unit.f62964a;
            } else {
                z15 = z14;
                C2558y c2558y11 = c2558y2;
                String str14 = str4;
                dVar = dVar2;
                interfaceC6988n2 = interfaceC6988n;
                interfaceC6988n2.P(-790318695);
                contentType = mediaEntity4.getContentType();
                if (contentType != 3) {
                    String imageUrl9 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                    } else {
                        c2558y = null;
                    }
                    pair = new Pair(imageUrl9, c2558y);
                } else {
                    String imageUrl10 = mediaEntity4.getImageUrl();
                    artworkBGColor = mediaEntity4.getArtworkBGColor();
                    if (artworkBGColor != null) {
                        c2558y = new C2558y(F3.m.c(F.o(artworkBGColor)));
                    } else {
                        c2558y = null;
                    }
                    pair = new Pair(imageUrl10, c2558y);
                }
                String str15 = (String) pair.component1();
                C2558y c2558y12 = (C2558y) pair.component2();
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
                q0.b(iVarD, designBadge, str2, tagline, str3, str14, c2558y11, str15, c2558y12, null, C4170q0.c(mediaEntity4), interfaceC6988n2, 0);
                String id7 = mediaEntity2.getId();
                numValueOf2 = Integer.valueOf(i10);
                interfaceC6988n2.P(528724609);
                boolean zC13 = interfaceC6988n2.C(mediaEntity2) | ((i12 <= 536870912 && interfaceC6988n2.O(dVar)) || (i11 & C.ENCODING_PCM_32BIT) == 536870912) | interfaceC6988n2.C(mediaEntity4);
                if (i15 > 32) {
                    i13 = i10;
                    if (interfaceC6988n2.e(i13)) {
                        z16 = true;
                    }
                    boolean zO9 = zC13 | z16 | interfaceC6988n2.O(str2);
                    int i115 = (i11 & 458752) ^ 196608;
                    boolean z1111 = zO9 | ((i115 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                    if (i115 > 131072) {
                    }
                    zC3 = z1111 | z1110 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                    objA3 = interfaceC6988n2.A();
                    if (zC3) {
                        num = numValueOf2;
                        a aVar113 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar113);
                        objA3 = aVar113;
                    } else {
                        num = numValueOf2;
                        a aVar114 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                        interfaceC6988n2.t(aVar114);
                        objA3 = aVar114;
                    }
                    interfaceC6988n2.J();
                    V.f(id7, num, (p) objA3, interfaceC6988n2);
                    interfaceC6988n2.J();
                    Unit unit10 = Unit.f62964a;
                } else {
                    i13 = i10;
                }
                if ((i11 & 48) == 32) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                boolean zO10 = zC13 | z16 | interfaceC6988n2.O(str2);
                int i116 = (i11 & 458752) ^ 196608;
                boolean z1112 = zO10 | ((i116 <= 131072 && interfaceC6988n2.O(str)) || (i11 & 196608) == 131072);
                if (i116 > 131072) {
                }
                zC3 = z1112 | z1110 | interfaceC6988n2.c(z15) | interfaceC6988n2.C(f26924a);
                objA3 = interfaceC6988n2.A();
                if (zC3) {
                    num = numValueOf2;
                    a aVar115 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                    interfaceC6988n2.t(aVar115);
                    objA3 = aVar115;
                } else {
                    num = numValueOf2;
                    a aVar116 = new a((EditorialElement) mediaEntity2, dVar, mediaEntity4, i13, str2, str, str, z15, f26924a, null);
                    interfaceC6988n2.t(aVar116);
                    objA3 = aVar116;
                }
                interfaceC6988n2.J();
                V.f(id7, num, (p) objA3, interfaceC6988n2);
                interfaceC6988n2.J();
                Unit unit11 = Unit.f62964a;
            }
            interfaceC6988n2.J();
        } else {
            interfaceC6988n.P(-787018156);
            super.a(modifier, i10, entities, gridType, z10, str, onClicked, onLongClicked, z11, interfaceC6988n, i11 & 2147483646);
            interfaceC6988n.J();
            Unit unit12 = Unit.f62964a;
        }
        interfaceC6988n.J();
    }
}
