package p456wa;

import C3.C0993k;
import C4.f;
import F3.m;
import K.U;
import N8.d;
import Nj.G;
import Oc.c;
import Q.k;
import Rb.I;
import Sb.P1;
import V0.C2558y;
import Vb.C2564b;
import Vb.C2571e0;
import Vb.C2579i0;
import Vb.F0;
import Vb.J0;
import Vb.L;
import Vb.x0;
import Zb.g;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
import com.apple.android.music.playback.BR;
import com.apple.android.music.profiles.g0;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import com.google.android.exoplayer2.C;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.l;
import p003a0.h;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p308oi.q;
import p312p1.C5675o0;
import p338q8.G0;
import p447w1.v;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class s0 implements g {

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.replayinapp.ReplayLockupFactory$Lockup$6", f = "ReplayLockupFactory.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ MediaEntity f82162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f82163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ B f82164c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f82165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f82166e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ d f82167f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(MediaEntity mediaEntity, String str, B b10, int i10, String str2, d dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f82162a = mediaEntity;
            this.f82163b = str;
            this.f82164c = b10;
            this.f82165d = i10;
            this.f82166e = str2;
            this.f82167f = dVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f82162a, this.f82163b, this.f82164c, this.f82165d, this.f82166e, this.f82167f, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            String str;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            MediaEntity mediaEntity = this.f82162a;
            String id2 = mediaEntity.getId();
            String type = Type.ARTIST_PERIOD_SUMMARIES.getType();
            String str2 = this.f82163b;
            if (str2.equals(type) || str2.equals(Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                str = "PosterItem";
            } else {
                str = str2.equals(Type.PLAYLISTS.getType()) ? "SuperHero" : "ShelfItem";
            }
            I.c(id2, this.f82165d, str, mediaEntity.getContentType(), mediaEntity.getKind(), mediaEntity.getTitle(), this.f82166e, null, this.f82164c.f62965a, null, this.f82167f, null, null, 6784);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f82168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f82169b;

        static {
            int[] iArr = new int[W8.d.values().length];
            try {
                iArr[W8.d.Swiping.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[W8.d.Stacked.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f82168a = iArr;
            int[] iArr2 = new int[P1.values().length];
            try {
                iArr2[P1.Start.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[P1.Pause.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f82169b = iArr2;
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
    @Override // Zb.g
    public final void a(O0.i modifier, int i10, List<? extends MediaEntity> list, W8.d gridType, boolean z10, final String str, final q<? super Integer, ? super List<? extends MediaEntity>, ? super ClickEvent.ClickTargetType, Unit> onClicked, final p<? super Integer, ? super List<? extends MediaEntity>, Unit> onLongClicked, boolean z11, InterfaceC6988n interfaceC6988n, int i11) {
        Object g0Var;
        Object obj;
        ?? r10;
        p308oi.a aVar;
        final ?? r11;
        B b10;
        MediaEntity mediaEntity;
        MediaEntity mediaEntity2;
        String str2;
        ?? r14;
        MediaEntity mediaEntity3;
        String str3;
        Attributes attributes;
        String curatorName;
        String str4;
        String strQ;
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
        String strB;
        String strR;
        ?? r18;
        String strB2;
        String dateReached;
        Artwork artwork2;
        ?? r19;
        String strQ2;
        String str8;
        InterfaceC6988n interfaceC6988n2;
        final int i12 = i10;
        ?? entities = list;
        ?? r110 = interfaceC6988n;
        l.g(modifier, "modifier");
        l.g(entities, "entities");
        l.g(gridType, "gridType");
        l.g(onClicked, "onClicked");
        l.g(onLongClicked, "onLongClicked");
        r110.P(1370221908);
        MediaEntity mediaEntity5 = (MediaEntity) entities.get(i12);
        final String type = mediaEntity5.getType();
        if (mediaEntity5 instanceof MusicSummaries) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : (Iterable) entities) {
                if (obj2 instanceof MusicSummaries) {
                    arrayList.add(obj2);
                }
            }
            entities = new ArrayList(p042bi.p.A(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                entities.add(((MusicSummaries) it.next()).unwrapEntity());
            }
        }
        final MediaEntity mediaEntity6 = (MediaEntity) entities.get(i12);
        p069d1.a aVar2 = (p069d1.a) r110.y(C5675o0.l);
        O0.i.a aVar3 = O0.i.a.f14365a;
        Attributes attributes2 = mediaEntity6.getAttributes();
        Object objQ = null;
        String status = attributes2 != null ? attributes2.getStatus() : null;
        MilestoneStatus milestoneStatus = MilestoneStatus.IN_PROGRESS;
        boolean z12 = !l.c(status, milestoneStatus.getKey());
        r110.P(-660116183);
        boolean z13 = mediaEntity5 instanceof MusicSummariesMilestones;
        Object obj3 = InterfaceC6988n.a.f86081a;
        if (z13) {
            r11 = entities;
            obj = obj3;
            aVar = null;
        } else {
            r110.P(-660112361);
            boolean zC = r110.C(aVar2) | ((((i11 & 29360128) ^ 12582912) > 8388608 && r110.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((((i11 & 112) ^ 48) > 32 && r110.e(i12)) || (i11 & 48) == 32) | r110.C(entities);
            Object objA = r110.A();
            if (zC || objA == obj3) {
                ?? r12 = entities;
                obj = obj3;
                g0Var = new g0(aVar2, onLongClicked, i10, r12, 1);
                r10 = r12;
                i12 = i10;
                r110.t(g0Var);
            } else {
                r10 = entities;
                g0Var = objA;
                obj = obj3;
            }
            r110.J();
            aVar = (p308oi.a) g0Var;
            r11 = r10;
        }
        Object objC = A.b.c(r110, -660104480);
        if (objC == obj) {
            objC = H4.b.b(r110);
        }
        k kVar = (k) objC;
        r110.J();
        r110.P(-660123422);
        int i13 = (i11 & 112) ^ 48;
        boolean zO = r110.O(type) | ((((i11 & 3670016) ^ 1572864) > 1048576 && r110.O(onClicked)) || (i11 & 1572864) == 1048576) | ((i13 > 32 && r110.e(i12)) || (i11 & 48) == 32) | r110.C(r11);
        Object objA2 = r110.A();
        if (zO || objA2 == obj) {
            objA2 = new p308oi.a() { // from class: wa.o0
                @Override // p308oi.a
                public final Object invoke() {
                    String str9 = type;
                    if (str9 != null) {
                        onClicked.invoke(Integer.valueOf(i12), r11, (l.c(str9, Type.ARTIST_PERIOD_SUMMARIES.getType()) || l.c(str9, Type.PLAYLISTS.getType()) || l.c(str9, Type.MUSIC_SUMMARIES_MILESTONES.getType())) ? ClickEvent.ClickTargetType.posterItem : ClickEvent.ClickTargetType.shelfItem);
                    }
                    return Unit.f62964a;
                }
            };
            r110.t(objA2);
        }
        r110.J();
        O0.i iVarD = U.d(aVar3, kVar, null, z12, aVar, (p308oi.a) objA2, BR.timeCaption);
        String artworkBGColor = mediaEntity6.getArtworkBGColor();
        C2558y c2558y = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
        B b11 = new B();
        if (l.c(type, Type.SONG_PERIOD_SUMMARIES.getType()) || l.c(type, Type.MONTHLY_SONG_PERIOD_SUMMARIES.getType())) {
            b10 = b11;
            mediaEntity = mediaEntity5;
            mediaEntity2 = mediaEntity6;
            r110.P(1012144690);
            Attributes attributes3 = mediaEntity2.getAttributes();
            String artistName = attributes3 != null ? attributes3.getArtistName() : null;
            Attributes attributes4 = mediaEntity.getAttributes();
            Integer playCount = attributes4 != null ? attributes4.getPlayCount() : null;
            r110.P(-660083716);
            if (playCount != null) {
                int iIntValue = playCount.intValue();
                objQ = O1.q.q(R.plurals.play_count, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, r110);
            }
            ?? r13 = objQ;
            r110.J();
            String id2 = mediaEntity2.getId();
            String title = mediaEntity2.getTitle();
            String imageUrl = mediaEntity2.getImageUrl();
            boolean zIsFavorite = mediaEntity2.isFavorite();
            boolean zIsExplicit = mediaEntity2.isExplicit();
            str2 = type;
            boolean zF = G0.F(mediaEntity2, !((p262mb.b) c.h().f()).h((Context) r110.y(AndroidCompositionLocals_androidKt.f29972b)));
            int iC = C4170q0.c(mediaEntity2);
            Integer numValueOf = Integer.valueOf(i12 + 1);
            r110.P(-660051945);
            boolean zC2 = ((((i11 & 29360128) ^ 12582912) > 8388608 && r110.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i13 > 32 && r110.e(i12)) || (i11 & 48) == 32) | r110.C(r11);
            Object objA3 = r110.A();
            if (zC2 || objA3 == obj) {
                objA3 = new p308oi.a() { // from class: wa.p0
                    @Override // p308oi.a
                    public final Object invoke() {
                        onLongClicked.invoke(Integer.valueOf(i12), r11);
                        return Unit.f62964a;
                    }
                };
                r110.t(objA3);
            }
            r110.J();
            J0.a(iVarD, null, id2, title, artistName, r13, numValueOf, imageUrl, c2558y, 0.0f, null, z10, zIsFavorite, zIsExplicit, zF, iC, (p308oi.a) objA3, null, r110, 0, (i11 >> 9) & 112, 394754);
            ?? r111 = r110;
            r111.J();
            r14 = r111;
        } else {
            if (l.c(type, Type.ARTIST_PERIOD_SUMMARIES.getType())) {
                r110.P(1013559251);
                Attributes attributes5 = mediaEntity5.getAttributes();
                Integer listenTimeInMinutes = attributes5 != null ? attributes5.getListenTimeInMinutes() : null;
                r110.P(-660041371);
                if (listenTimeInMinutes == null) {
                    strQ2 = null;
                } else {
                    int iIntValue2 = listenTimeInMinutes.intValue();
                    strQ2 = O1.q.q(R.plurals.duration_in_minutes, iIntValue2, new Object[]{Integer.valueOf(iIntValue2)}, r110);
                }
                r110.J();
                int i14 = b.f82168a[gridType.ordinal()];
                if (i14 == 1) {
                    mediaEntity3 = mediaEntity5;
                    str8 = type;
                    mediaEntity4 = mediaEntity6;
                    r110.P(1013781583);
                    Attributes attributes6 = mediaEntity4.getAttributes();
                    Artwork hero = attributes6 != null ? attributes6.getHero() : null;
                    Pair pair = (hero != null ? hero.getUrl() : null) != null ? new Pair(hero.getUrl(), p199j7.a.FLIP_BLUR_HERO) : new Pair(mediaEntity4.getImageUrl(), p199j7.a.FLIP_BLUR_NON_HERO);
                    String str9 = (String) pair.component1();
                    p199j7.a aVar4 = (p199j7.a) pair.component2();
                    String title2 = mediaEntity4.getTitle();
                    int i15 = 1 + i12;
                    r110.P(-660009154);
                    long jA = (str9 == null || c2558y == null) ? p411u1.a.a(r110, R.color.artwork_background_color) : c2558y.f23313a;
                    r110.J();
                    C2571e0.a(iVarD, title2, strQ2, null, Integer.valueOf(i15), str9, new C2558y(jA), true, R.drawable.placeholder_artist_no_bg, true, false, aVar4, C6672d.f82053a, interfaceC6988n, 918552576, BR.showDescription, 1032);
                    InterfaceC6988n interfaceC6988n3 = interfaceC6988n;
                    interfaceC6988n3.J();
                    Unit unit = Unit.f62964a;
                    interfaceC6988n2 = interfaceC6988n3;
                } else {
                    if (i14 != 2) {
                        r110.P(-660035077);
                        r110.J();
                        throw new n();
                    }
                    r110.P(-659981899);
                    mediaEntity3 = mediaEntity5;
                    mediaEntity4 = mediaEntity6;
                    str8 = type;
                    L.a(iVarD, mediaEntity6.getTitle(), strQ2, Integer.valueOf(i12 + 1), mediaEntity6.getImageUrl(), c2558y, 0.0f, h.f28635a, null, false, mediaEntity6.isFavorite(), C4170q0.c(mediaEntity6), false, interfaceC6988n, C.ENCODING_PCM_32BIT, 0, 4416);
                    InterfaceC6988n interfaceC6988n4 = interfaceC6988n;
                    interfaceC6988n4.J();
                    Unit unit2 = Unit.f62964a;
                    interfaceC6988n2 = interfaceC6988n4;
                }
                interfaceC6988n2.J();
                b10 = b11;
                str2 = str8;
                r19 = interfaceC6988n2;
            } else {
                mediaEntity3 = mediaEntity5;
                Type type2 = Type.ALBUM_PERIOD_SUMMARIES;
                if (l.c(type, type2.getType()) || l.c(type, Type.PLAYLIST_PERIOD_SUMMARIES.getType()) || l.c(type, Type.STATION_PERIOD_SUMMARIES.getType())) {
                    b10 = b11;
                    mediaEntity = mediaEntity3;
                    str3 = type;
                    mediaEntity2 = mediaEntity6;
                    r110.P(1016272681);
                    if (l.c(str3, type2.getType())) {
                        Attributes attributes7 = mediaEntity2.getAttributes();
                        if (attributes7 != null) {
                            curatorName = attributes7.getArtistName();
                            str4 = curatorName;
                        } else {
                            str4 = null;
                        }
                    } else if (!l.c(str3, Type.PLAYLIST_PERIOD_SUMMARIES.getType()) || (attributes = mediaEntity2.getAttributes()) == null) {
                        str4 = null;
                    } else {
                        curatorName = attributes.getCuratorName();
                        str4 = curatorName;
                    }
                    Attributes attributes8 = mediaEntity.getAttributes();
                    Integer listenTimeInMinutes2 = attributes8 != null ? attributes8.getListenTimeInMinutes() : null;
                    r110.P(-659943195);
                    if (listenTimeInMinutes2 == null) {
                        strQ = null;
                    } else {
                        int iIntValue3 = listenTimeInMinutes2.intValue();
                        strQ = O1.q.q(R.plurals.duration_in_minutes, iIntValue3, new Object[]{Integer.valueOf(iIntValue3)}, r110);
                    }
                    r110.J();
                    if (mediaEntity2.getImageUrl() != null || mediaEntity2.getPersistentId() == null) {
                        r110.P(1016827922);
                        x0.a(iVarD, null, Integer.valueOf(i12 + 1), mediaEntity2.getTitle(), str4, strQ, mediaEntity2.getImageUrl(), null, c2558y, 0.0f, null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C4170q0.c(mediaEntity2), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509570);
                        InterfaceC6988n interfaceC6988n5 = interfaceC6988n;
                        interfaceC6988n5.J();
                        r15 = interfaceC6988n5;
                    } else {
                        r110.P(1017539806);
                        r110.P(-659909745);
                        Object objA4 = r110.A();
                        if (objA4 == obj) {
                            objA4 = f.h(null);
                            r110.t(objA4);
                        }
                        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA4;
                        r110.J();
                        ImageUtilKt.b((Context) r110.y(AndroidCompositionLocals_androidKt.f29972b), mediaEntity2, interfaceC7000t0, r110, 27648);
                        x0.a(iVarD, null, Integer.valueOf(i12 + 1), mediaEntity2.getTitle(), str4, strQ, null, (Bitmap) interfaceC7000t0.getValue(), c2558y, 0.0f, null, mediaEntity2.isExplicit(), mediaEntity2.isFavorite(), C4170q0.c(mediaEntity2), null, null, 0, null, 0, r110, 0, 0, 509506);
                        ?? r112 = r110;
                        r112.J();
                        r15 = r112;
                    }
                    r15.J();
                    r16 = r15;
                } else if (l.c(type, Type.MUSIC_SUMMARIES_MILESTONES.getType())) {
                    r110.P(1018902039);
                    if (B3.h.m(r110)) {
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
                    String strM = (attributes11 == null || (dateReached = attributes11.getDateReached()) == null) ? null : C4153i.m(C4153i.h(dateReached));
                    int i16 = b.f82168a[gridType.ordinal()];
                    if (i16 == 1) {
                        str7 = type;
                        r110.P(1019420545);
                        r110.P(-659851017);
                        Attributes attributes12 = mediaEntity6.getAttributes();
                        String kind = attributes12 != null ? attributes12.getKind() : null;
                        if (l.c(kind, MilestoneType.SONG.getKey())) {
                            strB = C0993k.b(r110, -1710991182, R.string.replay_milestone_title_songs, r110);
                        } else if (l.c(kind, MilestoneType.ARTIST.getKey())) {
                            strB = C0993k.b(r110, -1710987372, R.string.replay_milestone_title_artists, r110);
                        } else if (l.c(kind, MilestoneType.LISTEN_TIME.getKey())) {
                            strB = C0993k.b(r110, -1710983340, R.string.replay_milestone_title_minutes, r110);
                        } else {
                            r110.P(-1500777531);
                            r110.J();
                            strB = null;
                        }
                        r110.J();
                        Attributes attributes13 = mediaEntity6.getAttributes();
                        if (l.c(attributes13 != null ? attributes13.getStatus() : null, milestoneStatus.getKey())) {
                            strR = C0993k.b(r110, 1020090703, R.string.replay_milestone_in_progress, r110);
                        } else {
                            r110.P(1020218144);
                            strR = strM == null ? null : O1.q.r(R.string.replay_milestone_subtitle, new Object[]{strM}, r110);
                            r110.J();
                        }
                        r110.P(-659816388);
                        Object objA5 = r110.A();
                        if (objA5 == obj) {
                            objA5 = new Dc.a(10);
                            r110.t(objA5);
                        }
                        r110.J();
                        O0.i iVarB = v.b(iVarD, true, (p308oi.l) objA5);
                        r110.P(-659814345);
                        boolean zC3 = r110.C(mediaEntity6) | r110.O(strB) | r110.O(strR);
                        Object objA6 = r110.A();
                        if (zC3 || objA6 == obj) {
                            objA6 = new Y9.c(mediaEntity6, strB, strR, 3);
                            r110.t(objA6);
                        }
                        r110.J();
                        O0.i iVarA = v.a(iVarB, (p308oi.l) objA6);
                        p003a0.g gVar = h.f28635a;
                        objQ = lightFlavor != null ? lightFlavor.getUrl() : null;
                        mediaEntity4 = mediaEntity6;
                        C2579i0.a(iVarA, gVar, strB, strR, objQ, c2558y, null, r110, 0);
                        r110.J();
                        Unit unit3 = Unit.f62964a;
                        r18 = r110;
                    } else {
                        if (i16 != 2) {
                            r110.P(-659852530);
                            r110.J();
                            throw new n();
                        }
                        r110.P(1021170929);
                        r110.P(-659794318);
                        Attributes attributes14 = mediaEntity6.getAttributes();
                        String kind2 = attributes14 != null ? attributes14.getKind() : null;
                        if (l.c(kind2, MilestoneType.SONG.getKey())) {
                            strB2 = C0993k.b(r110, -1710934437, R.string.songs, r110);
                        } else if (l.c(kind2, MilestoneType.ARTIST.getKey())) {
                            strB2 = C0993k.b(r110, -1710931363, R.string.artists, r110);
                        } else if (l.c(kind2, MilestoneType.LISTEN_TIME.getKey())) {
                            strB2 = C0993k.b(r110, -1710928067, R.string.minutes, r110);
                        } else {
                            r110.P(-1499086171);
                            r110.J();
                            strB2 = null;
                        }
                        r110.J();
                        r110.P(-659778232);
                        Attributes attributes15 = mediaEntity6.getAttributes();
                        if (l.c(attributes15 != null ? attributes15.getStatus() : null, milestoneStatus.getKey())) {
                            strM = O1.q.s(r110, R.string.replay_milestone_in_progress);
                        }
                        String str10 = strM;
                        r110.J();
                        objQ = lightFlavor != null ? lightFlavor.getUrl() : null;
                        mediaEntity4 = mediaEntity6;
                        String str11 = strB2;
                        str7 = type;
                        C2564b.a(iVarD, str10, str11, objQ, c2558y, false, null, C4170q0.c(mediaEntity6), false, null, null, null, 0, interfaceC6988n, 196608, 8000);
                        InterfaceC6988n interfaceC6988n6 = interfaceC6988n;
                        interfaceC6988n6.J();
                        Unit unit4 = Unit.f62964a;
                        r18 = interfaceC6988n6;
                    }
                    r18.J();
                    b10 = b11;
                    str2 = str7;
                    r19 = r18;
                } else {
                    if (l.c(type, Type.PLAYLISTS.getType())) {
                        r110.P(1022557156);
                        final d f26924a = ((N8.q) r110.y(Rb.n.f17014i)).getF26924a();
                        Attributes attributes16 = mediaEntity6.getAttributes();
                        b11.f62965a = (attributes16 == null || (editorialVideo = attributes16.getEditorialVideo()) == null || !(editorialVideo.isEmpty() ^ true)) ? false : true;
                        Attributes attributes17 = mediaEntity6.getAttributes();
                        Map<String, Artwork> editorialArtwork = attributes17 != null ? attributes17.getEditorialArtwork() : null;
                        Attributes attributes18 = mediaEntity6.getAttributes();
                        ?? editorialVideo2 = attributes18 != null ? attributes18.getEditorialVideo() : null;
                        String id3 = mediaEntity6.getId();
                        String description = mediaEntity6.getDescription();
                        r110.P(-659732378);
                        b10 = b11;
                        boolean zC4 = r110.C(f26924a) | r110.C(mediaEntity6) | ((((i11 & 458752) ^ 196608) > 131072 && r110.O(str)) || (i11 & 196608) == 131072);
                        Object objA7 = r110.A();
                        if (zC4 || objA7 == obj) {
                            objA7 = new p308oi.l() { // from class: wa.q0
                                @Override // p308oi.l
                                public final Object invoke(Object obj4) {
                                    P1 motionState = (P1) obj4;
                                    l.g(motionState, "motionState");
                                    d dVar = f26924a;
                                    N8.c cVarD = dVar != null ? dVar.d(mediaEntity6, str) : null;
                                    int i17 = s0.b.f82169b[motionState.ordinal()];
                                    if (i17 != 1) {
                                        if (i17 != 2) {
                                            throw new n();
                                        }
                                        if (cVarD != null) {
                                            cVarD.f13229s = false;
                                        }
                                    } else if (cVarD != null) {
                                        cVarD.f13229s = true;
                                    }
                                    return Unit.f62964a;
                                }
                            };
                            r110.t(objA7);
                        }
                        r110.J();
                        str3 = type;
                        mediaEntity4 = mediaEntity6;
                        F0.a(iVarD, description, id3, editorialArtwork, editorialVideo2, null, (p308oi.l) objA7, r110, 0);
                        r110.J();
                        r17 = r110;
                    } else {
                        b10 = b11;
                        str3 = type;
                        if (l.c(str3, Type.ARTISTS.getType())) {
                            r110.P(1023693678);
                            Integer associatedMonth = mediaEntity3.getAssociatedMonth();
                            if (associatedMonth != null) {
                                String strN = C4153i.n(associatedMonth.intValue(), TextStyle.FULL_STANDALONE);
                                Locale locale = Locale.getDefault();
                                l.f(locale, "getDefault(...)");
                                String upperCase = strN.toUpperCase(locale);
                                l.f(upperCase, "toUpperCase(...)");
                                str6 = upperCase;
                            } else {
                                str6 = null;
                            }
                            mediaEntity4 = mediaEntity6;
                            C2564b.a(iVarD, str6, mediaEntity6.getTitle(), mediaEntity6.getImageUrl(), c2558y, false, null, C4170q0.c(mediaEntity6), false, null, null, null, 0, interfaceC6988n, 0, 8032);
                            InterfaceC6988n interfaceC6988n7 = interfaceC6988n;
                            interfaceC6988n7.J();
                            r17 = interfaceC6988n7;
                        } else if (l.c(str3, Type.ALBUMS.getType())) {
                            r110.P(1024394836);
                            Integer associatedMonth2 = mediaEntity6.getAssociatedMonth();
                            if (associatedMonth2 != null) {
                                String strN2 = C4153i.n(associatedMonth2.intValue(), TextStyle.FULL_STANDALONE);
                                Locale locale2 = Locale.getDefault();
                                l.f(locale2, "getDefault(...)");
                                String upperCase2 = strN2.toUpperCase(locale2);
                                l.f(upperCase2, "toUpperCase(...)");
                                str5 = upperCase2;
                            } else {
                                str5 = null;
                            }
                            Attributes attributes19 = mediaEntity6.getAttributes();
                            objQ = attributes19 != null ? attributes19.getArtistName() : null;
                            mediaEntity4 = mediaEntity6;
                            x0.a(iVarD, str5, null, mediaEntity6.getTitle(), objQ, null, mediaEntity6.getImageUrl(), null, c2558y, 0.0f, null, mediaEntity6.isExplicit(), mediaEntity6.isFavorite(), C4170q0.c(mediaEntity6), null, null, 0, null, 0, interfaceC6988n, 0, 0, 509604);
                            InterfaceC6988n interfaceC6988n8 = interfaceC6988n;
                            interfaceC6988n8.J();
                            r17 = interfaceC6988n8;
                        } else if (l.c(str3, Type.SONGS.getType())) {
                            r110.P(1025317861);
                            Integer associatedMonth3 = mediaEntity6.getAssociatedMonth();
                            String strN3 = associatedMonth3 != null ? C4153i.n(associatedMonth3.intValue(), TextStyle.FULL_STANDALONE) : null;
                            Attributes attributes20 = mediaEntity6.getAttributes();
                            String artistName2 = attributes20 != null ? attributes20.getArtistName() : null;
                            mediaEntity = mediaEntity3;
                            if (strN3 != null) {
                                Locale locale3 = Locale.getDefault();
                                l.f(locale3, "getDefault(...)");
                                Object upperCase3 = strN3.toUpperCase(locale3);
                                l.f(upperCase3, "toUpperCase(...)");
                                objQ = upperCase3;
                            }
                            String id4 = mediaEntity6.getId();
                            String title3 = mediaEntity6.getTitle();
                            String imageUrl2 = mediaEntity6.getImageUrl();
                            boolean zIsFavorite2 = mediaEntity6.isFavorite();
                            ?? r113 = objQ;
                            int iC2 = C4170q0.c(mediaEntity6);
                            boolean zIsExplicit2 = mediaEntity6.isExplicit();
                            boolean zF2 = G0.F(mediaEntity6, !((p262mb.b) c.h().f()).h((Context) r110.y(AndroidCompositionLocals_androidKt.f29972b)));
                            r110.P(-659625065);
                            boolean zC5 = ((((i11 & 29360128) ^ 12582912) > 8388608 && r110.O(onLongClicked)) || (i11 & 12582912) == 8388608) | ((i13 > 32 && r110.e(i12)) || (i11 & 48) == 32) | r110.C(r11);
                            Object objA8 = r110.A();
                            if (zC5 || objA8 == obj) {
                                objA8 = new p308oi.a() { // from class: wa.r0
                                    @Override // p308oi.a
                                    public final Object invoke() {
                                        onLongClicked.invoke(Integer.valueOf(i12), r11);
                                        return Unit.f62964a;
                                    }
                                };
                                r110.t(objA8);
                            }
                            r110.J();
                            mediaEntity2 = mediaEntity6;
                            J0.a(iVarD, r113, id4, title3, artistName2, null, null, imageUrl2, c2558y, 0.0f, null, z10, zIsFavorite2, zIsExplicit2, zF2, iC2, (p308oi.a) objA8, null, r110, 0, (i11 >> 9) & 112, 394848);
                            ?? r114 = r110;
                            r114.J();
                            r16 = r114;
                        } else {
                            mediaEntity = mediaEntity3;
                            mediaEntity2 = mediaEntity6;
                            r110.P(1026592457);
                            r110.J();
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
            V.f(mediaEntity.getId(), Integer.valueOf(i12), new a(mediaEntity2, str2, b10, i12, str, ((N8.q) r14.y(Rb.n.f17014i)).getF26924a(), null), r14);
        }
        r14.J();
    }
}
