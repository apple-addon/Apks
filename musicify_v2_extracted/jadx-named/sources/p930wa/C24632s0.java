package p930wa;

import ai.C8537n;
import ai.C8541r;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10077p;
import com.apple.android.music.R;
import com.apple.android.music.common.coil.ImageUtilKt;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.MilestoneStatus;
import com.apple.android.music.mediaapi.models.MilestoneType;
import com.apple.android.music.mediaapi.models.MusicSummaries;
import com.apple.android.music.mediaapi.models.MusicSummariesMilestones;
import com.apple.android.music.mediaapi.models.Type;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.C14091g0;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.C15582q0;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19960B;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p025B3.C0236h;
import p047C3.C0532k;
import p048C4.C0558f;
import p078Dc.C0844a;
import p112F3.C1255m;
import p155H4.C1894b;
import p212K.C2980U;
import p282N8.C3931c;
import p282N8.C3932d;
import p282N8.InterfaceC3945q;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p306Oc.C4446c;
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p389Sb.EnumC5929P1;
import p438V0.C7017y;
import p449Vb.C7096F0;
import p449Vb.C7104J0;
import p449Vb.C7107L;
import p449Vb.C7123b;
import p449Vb.C7130e0;
import p449Vb.C7138i0;
import p449Vb.C7168x0;
import p466W8.EnumC7427d;
import p507Y9.C7952c;
import p529Zb.InterfaceC8260g;
import p539a0.C8364g;
import p539a0.C8365h;
import p592d1.InterfaceC18030a;
import p709j7.EnumC19326a;
import p766mb.C20602b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p808p1.C21471o0;
import p829q8.C21972G0;
import p888u1.C23396a;
import p921w1.C24281v;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: wa.s0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C24632s0 implements InterfaceC8260g {

    /* JADX INFO: renamed from: wa.s0$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.replayinapp.ReplayLockupFactory$Lockup$6", m24904f = "ReplayLockupFactory.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ MediaEntity f84006a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f84007b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C19960B f84008c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ int f84009d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f84010e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ C3932d f84011f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, String str, C19960B c19960b, int i10, String str2, C3932d c3932d, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f84006a = mediaEntity;
            this.f84007b = str;
            this.f84008c = c19960b;
            this.f84009d = i10;
            this.f84010e = str2;
            this.f84011f = c3932d;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f84006a, this.f84007b, this.f84008c, this.f84009d, this.f84010e, this.f84011f, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            String str;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            MediaEntity mediaEntity = this.f84006a;
            String id2 = mediaEntity.getId();
            String type = Type.ARTIST_PERIOD_SUMMARIES.getType();
            String str2 = this.f84007b;
            if (str2.equals(type) || str2.equals(Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                str = "PosterItem";
            } else {
                str = str2.equals(Type.PLAYLISTS.getType()) ? "SuperHero" : "ShelfItem";
            }
            C5054I.m7347c(id2, this.f84009d, str, mediaEntity.getContentType(), mediaEntity.getKind(), mediaEntity.getTitle(), this.f84010e, null, this.f84008c.f64583a, null, this.f84011f, null, null, 6784);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: wa.s0$b */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f84012a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f84013b;

        static {
            int[] iArr = new int[EnumC7427d.values().length];
            try {
                iArr[EnumC7427d.Swiping.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC7427d.Stacked.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f84012a = iArr;
            int[] iArr2 = new int[EnumC5929P1.values().length];
            try {
                iArr2[EnumC5929P1.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC5929P1.Pause.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f84013b = iArr2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:125:0x035f  */
    /* JADX WARN: Code duplicated, block: B:293:0x0828  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v50, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v23, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v43, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v0, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r14v11, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r14v2, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v29 */
    /* JADX WARN: Type inference failed for: r14v3, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v34 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r14v37 */
    /* JADX WARN: Type inference failed for: r14v38 */
    /* JADX WARN: Type inference failed for: r14v39 */
    /* JADX WARN: Type inference failed for: r14v40 */
    /* JADX WARN: Type inference failed for: r14v41 */
    /* JADX WARN: Type inference failed for: r14v42 */
    /* JADX WARN: Type inference failed for: r14v43 */
    /* JADX WARN: Type inference failed for: r14v6, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r14v8, types: [z0.n] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v101 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v98 */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    @Override // p529Zb.InterfaceC8260g
    /* JADX INFO: renamed from: a */
    public final void mo6746a(InterfaceC4280i modifier, int i10, List<? extends MediaEntity> list, EnumC7427d gridType, boolean z10, final String str, final InterfaceC21238q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final InterfaceC21237p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC25604n interfaceC25604n, int i11) {
        Object c14091g0;
        Object obj;
        ?? r10;
        InterfaceC21222a interfaceC21222a;
        final ?? r11;
        C19960B c19960b;
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        String str2;
        ?? r14;
        MediaEntity mediaEntity3;
        String str3;
        Attributes attributes;
        String curatorName;
        String str4;
        String strM6518q;
        ?? r15;
        ?? r16;
        String str5;
        MediaEntity mediaEntity4;
        String str6;
        ?? r17;
        Map<String, EditorialVideo> editorialVideo;
        Artwork artwork;
        Artwork lightFlavor;
        String str7;
        String strM1026b;
        String strM6519r;
        ?? r18;
        String strM1026b2;
        String dateReached;
        Artwork artwork2;
        ?? r19;
        String strM6518q2;
        String str8;
        InterfaceC25604n interfaceC25604n2;
        final int i12 = i10;
        ?? entities = list;
        ?? r110 = interfaceC25604n;
        C19981l.m26525g(modifier, "modifier");
        C19981l.m26525g(entities, "entities");
        C19981l.m26525g(gridType, "gridType");
        C19981l.m26525g(onClicked, "onClicked");
        C19981l.m26525g(onLongClicked, "onLongClicked");
        r110.mo31810P(1370221908);
        MediaEntity mediaEntity5 = (MediaEntity) entities.get(i12);
        final String type = mediaEntity5.getType();
        if (mediaEntity5 instanceof MusicSummaries) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) entities) {
                if (obj2 instanceof MusicSummaries) {
                    arrayList.add(obj2);
                }
            }
            entities = new ArrayList(C10077p.m14397A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                entities.add(((MusicSummaries) it.next()).unwrapEntity());
            }
        }
        final MediaEntity mediaEntity6 = (MediaEntity) entities.get(i12);
        InterfaceC18030a interfaceC18030a = (InterfaceC18030a) r110.mo31835y(C21471o0.f69655l);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        Attributes attributes2 = mediaEntity6.getAttributes();
        Object objM6518q = null;
        String status = attributes2 != null ? attributes2.getStatus() : null;
        MilestoneStatus milestoneStatus = MilestoneStatus.IN_PROGRESS;
        boolean z12 = !C19981l.m26521c(status, milestoneStatus.getKey());
        r110.mo31810P(-660116183);
        boolean z13 = mediaEntity5 instanceof MusicSummariesMilestones;
        Object obj3 = InterfaceC25604n.a.f87992a;
        if (z13) {
            r11 = entities;
            obj = obj3;
            interfaceC21222a = null;
        } else {
            r110.mo31810P(-660112361);
            boolean zMo31797C = r110.mo31797C(interfaceC18030a) | ((((i11 & 29360128) ^ 12582912) > 8388608 && r110.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((((i11 & 112) ^ 48) > 32 && r110.mo31815e(i12)) || (i11 & 48) == 32) | r110.mo31797C(entities);
            Object objMo31795A = r110.mo31795A();
            if (zMo31797C || objMo31795A == obj3) {
                ?? r12 = entities;
                obj = obj3;
                c14091g0 = new C14091g0(interfaceC18030a, onLongClicked, i10, r12, 1);
                r10 = r12;
                i12 = i10;
                r110.mo31830t(c14091g0);
            } else {
                r10 = entities;
                c14091g0 = objMo31795A;
                obj = obj3;
            }
            r110.mo31804J();
            interfaceC21222a = (InterfaceC21222a) c14091g0;
            r11 = r10;
        }
        Object objM3c = C0001b.m3c(r110, -660104480);
        if (objM3c == obj) {
            objM3c = C1894b.m3197b(r110);
        }
        InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objM3c;
        r110.mo31804J();
        r110.mo31810P(-660123422);
        int i13 = (i11 & 112) ^ 48;
        boolean zMo31809O = r110.mo31809O(type) | ((((i11 & 3670016) ^ 1572864) > 1048576 && r110.mo31809O(onClicked)) || (i11 & 1572864) == 1048576) | ((i13 > 32 && r110.mo31815e(i12)) || (i11 & 48) == 32) | r110.mo31797C(r11);
        Object objMo31795A2 = r110.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new InterfaceC21222a() { // from class: wa.o0
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    String str9 = type;
                    if (str9 != null) {
                        onClicked.invoke(Integer.valueOf(i12), r11, (C19981l.m26521c(str9, Type.ARTIST_PERIOD_SUMMARIES.getType()) || C19981l.m26521c(str9, Type.PLAYLISTS.getType()) || C19981l.m26521c(str9, Type.MUSIC_SUMMARIES_MILESTONES.getType())) ? ClickEvent.ClickTargetType.posterItem : ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f64582a;
                }
            };
            r110.mo31830t(objMo31795A2);
        }
        r110.mo31804J();
        InterfaceC4280i interfaceC4280iM4802d = C2980U.m4802d(aVar, interfaceC4709k, null, z12, interfaceC21222a, (InterfaceC21222a) objMo31795A2, C13449BR.timeCaption);
        String artworkBGColor = mediaEntity6.getArtworkBGColor();
        C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
        C19960B c19960b2 = new C19960B();
        if (C19981l.m26521c(type, Type.SONG_PERIOD_SUMMARIES.getType()) || C19981l.m26521c(type, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
            c19960b = c19960b2;
            mediaEntity = mediaEntity5;
            mediaEntity2 = mediaEntity6;
            r110.mo31810P(1012144690);
            Attributes attributes3 = mediaEntity2.getAttributes();
            String artistName = attributes3 != null ? attributes3.getArtistName() : null;
            Attributes attributes4 = mediaEntity.getAttributes();
            Integer playCount = attributes4 != null ? attributes4.getPlayCount() : null;
            r110.mo31810P(-660083716);
            if (playCount != null) {
                int iIntValue = playCount.intValue();
                objM6518q = C4303q.m6518q(R.plurals.play_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, r110);
            }
            ?? r13 = objM6518q;
            r110.mo31804J();
            String id2 = mediaEntity2.getId();
            String title = mediaEntity2.getTitle();
            String imageUrl = mediaEntity2.getImageUrl();
            boolean zIsFavorite = mediaEntity2.isFavorite();
            boolean zIsExplicit = mediaEntity2.isExplicit();
            str2 = type;
            boolean zM28608F = C21972G0.m28608F(mediaEntity2, !((C20602b) C4446c.m6770h().m26781f()).mo27165h((Context) r110.mo31835y(AndroidCompositionLocals_androidKt.f30409b)));
            int iM19468c = C15582q0.m19468c(mediaEntity2);
            Integer numValueOf = Integer.valueOf(i12 + 1);
            r110.mo31810P(-660051945);
            boolean zMo31797C2 = ((((i11 & 29360128) ^ 12582912) > 8388608 && r110.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i13 > 32 && r110.mo31815e(i12)) || (i11 & 48) == 32) | r110.mo31797C(r11);
            Object objMo31795A3 = r110.mo31795A();
            if (zMo31797C2 || objMo31795A3 == obj) {
                objMo31795A3 = new InterfaceC21222a() { // from class: wa.p0
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i12), r11);
                        return Unit.f64582a;
                    }
                };
                r110.mo31830t(objMo31795A3);
            }
            r110.mo31804J();
            C7104J0.m9621a(interfaceC4280iM4802d, null, id2, title, artistName, r13, numValueOf, imageUrl, c7017y, 0.0f, null, z10, zIsFavorite, zIsExplicit, zM28608F, iM19468c, (InterfaceC21222a) objMo31795A3, null, r110, 0, (i11 >> 9) & 112, 394754);
            ?? r111 = r110;
            r111.mo31804J();
            r14 = r111;
        } else {
            if (C19981l.m26521c(type, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                r110.mo31810P(1013559251);
                Attributes attributes5 = mediaEntity5.getAttributes();
                Integer listenTimeInMinutes = attributes5 != null ? attributes5.getListenTimeInMinutes() : null;
                r110.mo31810P(-660041371);
                if (listenTimeInMinutes == null) {
                    strM6518q2 = null;
                } else {
                    int iIntValue2 = listenTimeInMinutes.intValue();
                    strM6518q2 = C4303q.m6518q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, r110);
                }
                r110.mo31804J();
                int i14 = b.f84012a[gridType.ordinal()];
                if (i14 == 1) {
                    mediaEntity3 = mediaEntity5;
                    str8 = type;
                    mediaEntity4 = mediaEntity6;
                    r110.mo31810P(1013781583);
                    Attributes attributes6 = mediaEntity4.getAttributes();
                    Artwork hero = attributes6 != null ? attributes6.getHero() : null;
                    Pair pair = (hero != null ? hero.getUrl() : null) != null ? new Pair(hero.getUrl(), EnumC19326a.FLIP_BLUR_HERO) : new Pair(mediaEntity4.getImageUrl(), EnumC19326a.FLIP_BLUR_NON_HERO);
                    String str9 = (String) pair.component1();
                    EnumC19326a enumC19326a = (EnumC19326a) pair.component2();
                    String title2 = mediaEntity4.getTitle();
                    int i15 = 1 + i12;
                    r110.mo31810P(-660009154);
                    long jM29690a = (str9 == null || c7017y == null) ? C23396a.m29690a(r110, R.color.artwork_background_color) : c7017y.f23614a;
                    r110.mo31804J();
                    C7130e0.m9631a(interfaceC4280iM4802d, title2, strM6518q2, null, Integer.valueOf(i15), str9, new C7017y(jM29690a), true, R.drawable.placeholder_artist_no_bg, true, false, enumC19326a, C24601d.f83897a, interfaceC25604n, 918552576, C13449BR.showDescription, 1032);
                    InterfaceC25604n interfaceC25604n3 = interfaceC25604n;
                    interfaceC25604n3.mo31804J();
                    Unit unit = Unit.f64582a;
                    interfaceC25604n2 = interfaceC25604n3;
                } else {
                    if (i14 != 2) {
                        r110.mo31810P(-660035077);
                        r110.mo31804J();
                        throw new C8537n();
                    }
                    r110.mo31810P(-659981899);
                    mediaEntity3 = mediaEntity5;
                    mediaEntity4 = mediaEntity6;
                    str8 = type;
                    C7107L.m9623a(interfaceC4280iM4802d, mediaEntity6.getTitle(), strM6518q2, Integer.valueOf(i12 + 1), mediaEntity6.getImageUrl(), c7017y, 0.0f, C8365h.f29043a, null, false, mediaEntity6.isFavorite(), C15582q0.m19468c(mediaEntity6), false, interfaceC25604n, C16311C.ENCODING_PCM_32BIT, 0, 4416);
                    InterfaceC25604n interfaceC25604n4 = interfaceC25604n;
                    interfaceC25604n4.mo31804J();
                    Unit unit2 = Unit.f64582a;
                    interfaceC25604n2 = interfaceC25604n4;
                }
                interfaceC25604n2.mo31804J();
                c19960b = c19960b2;
                str2 = str8;
                r19 = interfaceC25604n2;
            } else {
                mediaEntity3 = mediaEntity5;
                Type type2 = Type.ALBUM_PERIOD_SUMMARIES;
                if (C19981l.m26521c(type, type2.getType()) || C19981l.m26521c(type, Type.PLAYLIST_PERIOD_SUMMARIES.getType()) || C19981l.m26521c(type, Type.STATION_PERIOD_SUMMARIES.getType())) {
                    c19960b = c19960b2;
                    mediaEntity = mediaEntity3;
                    str3 = type;
                    mediaEntity2 = mediaEntity6;
                    r110.mo31810P(1016272681);
                    if (C19981l.m26521c(str3, type2.getType())) {
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        if (attributes7 != null) {
                            curatorName = attributes7.getArtistName();
                            str4 = curatorName;
                        } else {
                            str4 = null;
                        }
                    } else if (!C19981l.m26521c(str3, Type.PLAYLIST_PERIOD_SUMMARIES.getType()) || (attributes = mediaEntity2.getAttributes()) == null) {
                        str4 = null;
                    } else {
                        curatorName = attributes.getCuratorName();
                        str4 = curatorName;
                    }
                    Attributes attributes8 = mediaEntity.getAttributes();
                    Integer listenTimeInMinutes2 = attributes8 != null ? attributes8.getListenTimeInMinutes() : null;
                    r110.mo31810P(-659943195);
                    if (listenTimeInMinutes2 == null) {
                        strM6518q = null;
                    } else {
                        int iIntValue3 = listenTimeInMinutes2.intValue();
                        strM6518q = C4303q.m6518q(R.plurals.duration_in_minutes, iIntValue3, new Object[]{Integer.valueOf(iIntValue3)}, r110);
                    }
                    r110.mo31804J();
                    if (mediaEntity2.getImageUrl() != null || mediaEntity2.getPersistentId() == null) {
                        r110.mo31810P(1016827922);
                        C7168x0.m9642a(interfaceC4280iM4802d, null, Integer.valueOf(i12 + 1), mediaEntity2.getTitle(), str4, strM6518q, mediaEntity2.getImageUrl(), null, c7017y, 0.0f, null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C15582q0.m19468c(mediaEntity2), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509570);
                        InterfaceC25604n interfaceC25604n5 = interfaceC25604n;
                        interfaceC25604n5.mo31804J();
                        r15 = interfaceC25604n5;
                    } else {
                        r110.mo31810P(1017539806);
                        r110.mo31810P(-659909745);
                        Object objMo31795A4 = r110.mo31795A();
                        if (objMo31795A4 == obj) {
                            objMo31795A4 = C0558f.m1093h(null);
                            r110.mo31830t(objMo31795A4);
                        }
                        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A4;
                        r110.mo31804J();
                        ImageUtilKt.m16009b((Context) r110.mo31835y(AndroidCompositionLocals_androidKt.f30409b), mediaEntity2, interfaceC25623t0, r110, 27648);
                        C7168x0.m9642a(interfaceC4280iM4802d, null, Integer.valueOf(i12 + 1), mediaEntity2.getTitle(), str4, strM6518q, null, (Bitmap) interfaceC25623t0.getValue(), c7017y, 0.0f, null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C15582q0.m19468c(mediaEntity2), null, null, 0, null, 0, r110, 0, 0, 509506);
                        ?? r112 = r110;
                        r112.mo31804J();
                        r15 = r112;
                    }
                    r15.mo31804J();
                    r16 = r15;
                } else if (C19981l.m26521c(type, Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                    r110.mo31810P(1018902039);
                    if (C0236h.m492m(r110)) {
                        Attributes attributes9 = mediaEntity6.getAttributes();
                        if (attributes9 == null || (artwork2 = attributes9.getArtwork()) == null) {
                            lightFlavor = null;
                        } else {
                            lightFlavor = artwork2.getDarkFlavor();
                        }
                    } else {
                        Attributes attributes10 = mediaEntity6.getAttributes();
                        if (attributes10 == null || (artwork = attributes10.getArtwork()) == null) {
                            lightFlavor = null;
                        } else {
                            lightFlavor = artwork.getLightFlavor();
                        }
                    }
                    Attributes attributes11 = mediaEntity6.getAttributes();
                    String strM19430m = (attributes11 == null || (dateReached = attributes11.getDateReached()) == null) ? null : C15564i.m19430m(C15564i.m19425h(dateReached));
                    int i16 = b.f84012a[gridType.ordinal()];
                    if (i16 == 1) {
                        str7 = type;
                        r110.mo31810P(1019420545);
                        r110.mo31810P(-659851017);
                        Attributes attributes12 = mediaEntity6.getAttributes();
                        String kind = attributes12 != null ? attributes12.getKind() : null;
                        if (C19981l.m26521c(kind, MilestoneType.SONG.getKey())) {
                            strM1026b = C0532k.m1026b(r110, -1710991182, R.string.replay_milestone_title_songs, r110);
                        } else if (C19981l.m26521c(kind, MilestoneType.ARTIST.getKey())) {
                            strM1026b = C0532k.m1026b(r110, -1710987372, R.string.replay_milestone_title_artists, r110);
                        } else if (C19981l.m26521c(kind, MilestoneType.LISTEN_TIME.getKey())) {
                            strM1026b = C0532k.m1026b(r110, -1710983340, R.string.replay_milestone_title_minutes, r110);
                        } else {
                            r110.mo31810P(-1500777531);
                            r110.mo31804J();
                            strM1026b = null;
                        }
                        r110.mo31804J();
                        Attributes attributes13 = mediaEntity6.getAttributes();
                        if (C19981l.m26521c(attributes13 != null ? attributes13.getStatus() : null, milestoneStatus.getKey())) {
                            strM6519r = C0532k.m1026b(r110, 1020090703, R.string.replay_milestone_in_progress, r110);
                        } else {
                            r110.mo31810P(1020218144);
                            strM6519r = strM19430m == null ? null : C4303q.m6519r(R.string.replay_milestone_subtitle, new Object[]{strM19430m}, r110);
                            r110.mo31804J();
                        }
                        r110.mo31810P(-659816388);
                        Object objMo31795A5 = r110.mo31795A();
                        if (objMo31795A5 == obj) {
                            objMo31795A5 = new C0844a(10);
                            r110.mo31830t(objMo31795A5);
                        }
                        r110.mo31804J();
                        InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM4802d, true, (InterfaceC21233l) objMo31795A5);
                        r110.mo31810P(-659814345);
                        boolean zMo31797C3 = r110.mo31797C(mediaEntity6) | r110.mo31809O(strM1026b) | r110.mo31809O(strM6519r);
                        Object objMo31795A6 = r110.mo31795A();
                        if (zMo31797C3 || objMo31795A6 == obj) {
                            objMo31795A6 = new C7952c(mediaEntity6, strM1026b, strM6519r, 3);
                            r110.mo31830t(objMo31795A6);
                        }
                        r110.mo31804J();
                        InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(interfaceC4280iM30493b, (InterfaceC21233l) objMo31795A6);
                        C8364g c8364g = C8365h.f29043a;
                        objM6518q = lightFlavor != null ? lightFlavor.getUrl() : null;
                        mediaEntity4 = mediaEntity6;
                        C7138i0.m9633a(interfaceC4280iM30492a, c8364g, strM1026b, strM6519r, objM6518q, c7017y, null, r110, 0);
                        r110.mo31804J();
                        Unit unit3 = Unit.f64582a;
                        r18 = r110;
                    } else {
                        if (i16 != 2) {
                            r110.mo31810P(-659852530);
                            r110.mo31804J();
                            throw new C8537n();
                        }
                        r110.mo31810P(1021170929);
                        r110.mo31810P(-659794318);
                        Attributes attributes14 = mediaEntity6.getAttributes();
                        String kind2 = attributes14 != null ? attributes14.getKind() : null;
                        if (C19981l.m26521c(kind2, MilestoneType.SONG.getKey())) {
                            strM1026b2 = C0532k.m1026b(r110, -1710934437, R.string.songs, r110);
                        } else if (C19981l.m26521c(kind2, MilestoneType.ARTIST.getKey())) {
                            strM1026b2 = C0532k.m1026b(r110, -1710931363, R.string.artists, r110);
                        } else if (C19981l.m26521c(kind2, MilestoneType.LISTEN_TIME.getKey())) {
                            strM1026b2 = C0532k.m1026b(r110, -1710928067, R.string.minutes, r110);
                        } else {
                            r110.mo31810P(-1499086171);
                            r110.mo31804J();
                            strM1026b2 = null;
                        }
                        r110.mo31804J();
                        r110.mo31810P(-659778232);
                        Attributes attributes15 = mediaEntity6.getAttributes();
                        if (C19981l.m26521c(attributes15 != null ? attributes15.getStatus() : null, milestoneStatus.getKey())) {
                            strM19430m = C4303q.m6520s(r110, R.string.replay_milestone_in_progress);
                        }
                        String str10 = strM19430m;
                        r110.mo31804J();
                        objM6518q = lightFlavor != null ? lightFlavor.getUrl() : null;
                        mediaEntity4 = mediaEntity6;
                        String str11 = strM1026b2;
                        str7 = type;
                        C7123b.m9630a(interfaceC4280iM4802d, str10, str11, objM6518q, c7017y, false, null, C15582q0.m19468c(mediaEntity6), false, null, null, null, 0, interfaceC25604n, 196608, 8000);
                        InterfaceC25604n interfaceC25604n6 = interfaceC25604n;
                        interfaceC25604n6.mo31804J();
                        Unit unit4 = Unit.f64582a;
                        r18 = interfaceC25604n6;
                    }
                    r18.mo31804J();
                    c19960b = c19960b2;
                    str2 = str7;
                    r19 = r18;
                } else {
                    if (C19981l.m26521c(type, Type.PLAYLISTS.getType())) {
                        r110.mo31810P(1022557156);
                        final C3932d f27290a = ((InterfaceC3945q) r110.mo31835y(C5068n.f17230i)).getF27290a();
                        Attributes attributes16 = mediaEntity6.getAttributes();
                        c19960b2.f64583a = (attributes16 == null || (editorialVideo = attributes16.getEditorialVideo()) == null || !(editorialVideo.isEmpty() ^ true)) ? false : true;
                        Attributes attributes17 = mediaEntity6.getAttributes();
                        Map<String, Artwork> editorialArtwork = attributes17 != null ? attributes17.getEditorialArtwork() : null;
                        Attributes attributes18 = mediaEntity6.getAttributes();
                        ?? editorialVideo2 = attributes18 != null ? attributes18.getEditorialVideo() : null;
                        String id3 = mediaEntity6.getId();
                        String description = mediaEntity6.getDescription();
                        r110.mo31810P(-659732378);
                        c19960b = c19960b2;
                        boolean zMo31797C4 = r110.mo31797C(f27290a) | r110.mo31797C(mediaEntity6) | ((((i11 & 458752) ^ 196608) > 131072 && r110.mo31809O(str)) || (i11 & 196608) == 131072);
                        Object objMo31795A7 = r110.mo31795A();
                        if (zMo31797C4 || objMo31795A7 == obj) {
                            objMo31795A7 = new InterfaceC21233l() { // from class: wa.q0
                                @Override // p803oi.InterfaceC21233l
                                public final Object invoke(Object obj4) {
                                    EnumC5929P1 motionState = (EnumC5929P1) obj4;
                                    C19981l.m26525g(motionState, "motionState");
                                    C3932d c3932d = f27290a;
                                    C3931c c3931cM6031d = c3932d != null ? c3932d.m6031d(mediaEntity6, str) : null;
                                    int i17 = C24632s0.b.f84013b[motionState.ordinal()];
                                    if (i17 != 1) {
                                        if (i17 != 2) {
                                            throw new C8537n();
                                        }
                                        if (c3931cM6031d != null) {
                                            c3931cM6031d.f13397s = false;
                                        }
                                    } else if (c3931cM6031d != null) {
                                        c3931cM6031d.f13397s = true;
                                    }
                                    return Unit.f64582a;
                                }
                            };
                            r110.mo31830t(objMo31795A7);
                        }
                        r110.mo31804J();
                        str3 = type;
                        mediaEntity4 = mediaEntity6;
                        C7096F0.m9618a(interfaceC4280iM4802d, description, id3, editorialArtwork, editorialVideo2, null, (InterfaceC21233l) objMo31795A7, r110, 0);
                        r110.mo31804J();
                        r17 = r110;
                    } else {
                        c19960b = c19960b2;
                        str3 = type;
                        if (C19981l.m26521c(str3, Type.ARTISTS.getType())) {
                            r110.mo31810P(1023693678);
                            Integer associatedMonth = mediaEntity3.getAssociatedMonth();
                            if (associatedMonth != null) {
                                String strM19431n = C15564i.m19431n(associatedMonth.intValue(), TextStyle.FULL_STANDALONE);
                                Locale locale = Locale.getDefault();
                                C19981l.m26524f(locale, "getDefault(...)");
                                String upperCase = strM19431n.toUpperCase(locale);
                                C19981l.m26524f(upperCase, "toUpperCase(...)");
                                str6 = upperCase;
                            } else {
                                str6 = null;
                            }
                            mediaEntity4 = mediaEntity6;
                            C7123b.m9630a(interfaceC4280iM4802d, str6, mediaEntity6.getTitle(), mediaEntity6.getImageUrl(), c7017y, false, null, C15582q0.m19468c(mediaEntity6), false, null, null, null, 0, interfaceC25604n, 0, 8032);
                            InterfaceC25604n interfaceC25604n7 = interfaceC25604n;
                            interfaceC25604n7.mo31804J();
                            r17 = interfaceC25604n7;
                        } else if (C19981l.m26521c(str3, Type.ALBUMS.getType())) {
                            r110.mo31810P(1024394836);
                            Integer associatedMonth2 = mediaEntity6.getAssociatedMonth();
                            if (associatedMonth2 != null) {
                                String strM19431n2 = C15564i.m19431n(associatedMonth2.intValue(), TextStyle.FULL_STANDALONE);
                                Locale locale2 = Locale.getDefault();
                                C19981l.m26524f(locale2, "getDefault(...)");
                                String upperCase2 = strM19431n2.toUpperCase(locale2);
                                C19981l.m26524f(upperCase2, "toUpperCase(...)");
                                str5 = upperCase2;
                            } else {
                                str5 = null;
                            }
                            Attributes attributes19 = mediaEntity6.getAttributes();
                            objM6518q = attributes19 != null ? attributes19.getArtistName() : null;
                            mediaEntity4 = mediaEntity6;
                            C7168x0.m9642a(interfaceC4280iM4802d, str5, null, mediaEntity6.getTitle(), objM6518q, null, mediaEntity6.getImageUrl(), null, c7017y, 0.0f, null, mediaEntity6.isExplicit(), mediaEntity6.isFavorite(), C15582q0.m19468c(mediaEntity6), null, null, 0, null, 0, interfaceC25604n, 0, 0, 509604);
                            InterfaceC25604n interfaceC25604n8 = interfaceC25604n;
                            interfaceC25604n8.mo31804J();
                            r17 = interfaceC25604n8;
                        } else if (C19981l.m26521c(str3, Type.SONGS.getType())) {
                            r110.mo31810P(1025317861);
                            Integer associatedMonth3 = mediaEntity6.getAssociatedMonth();
                            String strM19431n3 = associatedMonth3 != null ? C15564i.m19431n(associatedMonth3.intValue(), TextStyle.FULL_STANDALONE) : null;
                            Attributes attributes20 = mediaEntity6.getAttributes();
                            String artistName2 = attributes20 != null ? attributes20.getArtistName() : null;
                            mediaEntity = mediaEntity3;
                            if (strM19431n3 != null) {
                                Locale locale3 = Locale.getDefault();
                                C19981l.m26524f(locale3, "getDefault(...)");
                                Object upperCase3 = strM19431n3.toUpperCase(locale3);
                                C19981l.m26524f(upperCase3, "toUpperCase(...)");
                                objM6518q = upperCase3;
                            }
                            String id4 = mediaEntity6.getId();
                            String title3 = mediaEntity6.getTitle();
                            String imageUrl2 = mediaEntity6.getImageUrl();
                            boolean zIsFavorite2 = mediaEntity6.isFavorite();
                            ?? r113 = objM6518q;
                            int iM19468c2 = C15582q0.m19468c(mediaEntity6);
                            boolean zIsExplicit2 = mediaEntity6.isExplicit();
                            boolean zM28608F2 = C21972G0.m28608F(mediaEntity6, !((C20602b) C4446c.m6770h().m26781f()).mo27165h((Context) r110.mo31835y(AndroidCompositionLocals_androidKt.f30409b)));
                            r110.mo31810P(-659625065);
                            boolean zMo31797C5 = ((((i11 & 29360128) ^ 12582912) > 8388608 && r110.mo31809O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i13 > 32 && r110.mo31815e(i12)) || (i11 & 48) == 32) | r110.mo31797C(r11);
                            Object objMo31795A8 = r110.mo31795A();
                            if (zMo31797C5 || objMo31795A8 == obj) {
                                objMo31795A8 = new InterfaceC21222a() { // from class: wa.r0
                                    @Override // p803oi.InterfaceC21222a
                                    public final Object invoke() {
                                        onLongClicked.invoke(Integer.valueOf(i12), r11);
                                        return Unit.f64582a;
                                    }
                                };
                                r110.mo31830t(objMo31795A8);
                            }
                            r110.mo31804J();
                            mediaEntity2 = mediaEntity6;
                            C7104J0.m9621a(interfaceC4280iM4802d, r113, id4, title3, artistName2, null, null, imageUrl2, c7017y, 0.0f, null, z10, zIsFavorite2, zIsExplicit2, zM28608F2, iM19468c2, (InterfaceC21222a) objMo31795A8, null, r110, 0, (i11 >> 9) & 112, 394848);
                            ?? r114 = r110;
                            r114.mo31804J();
                            r16 = r114;
                        } else {
                            mediaEntity = mediaEntity3;
                            mediaEntity2 = mediaEntity6;
                            r110.mo31810P(1026592457);
                            r110.mo31804J();
                            r16 = r110;
                        }
                    }
                    str2 = str3;
                    r19 = r17;
                }
                str2 = str3;
                r14 = r16;
            }
            mediaEntity = mediaEntity3;
            mediaEntity2 = mediaEntity4;
            r14 = r19;
        }
        if (str2 != null) {
            C25555V.m31753f(mediaEntity.getId(), Integer.valueOf(i12), new a(mediaEntity2, str2, c19960b, i12, str, ((InterfaceC3945q) r14.mo31835y(C5068n.f17230i)).getF27290a(), null), r14);
        }
        r14.mo31804J();
    }
}
