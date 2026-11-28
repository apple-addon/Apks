package p031b7;

import A.b;
import C3.J;
import D1.v;
import Gj.A;
import Gj.n;
import Gj.w;
import android.content.Context;
import android.content.res.Resources;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.model.RadioStation;
import com.apple.android.music.playback.queue.LibraryItemPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.PlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.RadioPlaybackQueueItemProvider;
import com.apple.android.music.playback.queue.StorePlaybackQueueItemProvider;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.P0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p042bi.o;
import p129fi.a;
import p150gi.c;
import p455w9.InterfaceC6589a;
import p455w9.Q;
import p509z3.C7059w;
import p522zh.m;

/* JADX INFO: renamed from: b7.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3071i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f35286f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f35287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC6589a f35288b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f35289c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f35290d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f35291e;

    public C3071i(MediaPlaybackService mediaPlaybackService, H mediaItemGenerator, InterfaceC6589a mMediaApi, LinkedHashMap homeRecommendationIdsMap, LinkedHashMap homePlaylistVersionHashMap) {
        l.g(mediaItemGenerator, "mediaItemGenerator");
        l.g(mMediaApi, "mMediaApi");
        l.g(homeRecommendationIdsMap, "homeRecommendationIdsMap");
        l.g(homePlaylistVersionHashMap, "homePlaylistVersionHashMap");
        this.f35287a = mediaItemGenerator;
        this.f35288b = mMediaApi;
        this.f35289c = homeRecommendationIdsMap;
        this.f35290d = homePlaylistVersionHashMap;
        this.f35291e = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(List list, c cVar) {
        C3065c c3065c;
        ArrayList arrayList;
        List list2;
        Context context;
        MediaEntity[] data;
        if (cVar instanceof C3065c) {
            c3065c = (C3065c) cVar;
            int i10 = c3065c.f35260g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3065c.f35260g = i10 - Integer.MIN_VALUE;
            } else {
                c3065c = new C3065c(this, cVar);
            }
        } else {
            c3065c = new C3065c(this, cVar);
        }
        Object obj = c3065c.f35258e;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3065c.f35260g;
        if (i11 == 0) {
            r.b(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            Context contextA = AppleMusicApplication.a.a();
            arrayList = new ArrayList();
            C4153i.f51285a.getClass();
            BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
            String countryCode = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getCountryCode() : null;
            Resources resources = contextA.getResources();
            if (countryCode == null) {
                countryCode = "us";
            }
            String string = resources.getString(R.string.personal_station_media_api_url, countryCode);
            l.f(string, "getString(...)");
            InterfaceC6589a interfaceC6589aH = E.a.h();
            c3065c.f35254a = this;
            c3065c.f35255b = list;
            c3065c.f35256c = contextA;
            c3065c.f35257d = arrayList;
            c3065c.f35260g = 1;
            Object objT0 = ((Q) interfaceC6589aH).t0(string, c3065c);
            if (objT0 == aVar) {
                return aVar;
            }
            list2 = list;
            context = contextA;
            obj = objT0;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = c3065c.f35257d;
            context = c3065c.f35256c;
            List list3 = c3065c.f35255b;
            C3071i c3071i = c3065c.f35254a;
            r.b(obj);
            arrayList = arrayList2;
            this = c3071i;
            list2 = list3;
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) obj;
        if (mediaApiResponse != null && (data = mediaApiResponse.getData()) != null && data.length != 0) {
            MediaEntity[] data2 = mediaApiResponse.getData();
            MediaEntity mediaEntity = data2 != null ? data2[0] : null;
            if (mediaEntity != null) {
                RadioStation radioStation = new RadioStation();
                radioStation.setId(mediaEntity.getId());
                Attributes attributes = mediaEntity.getAttributes();
                radioStation.setUrl(attributes != null ? attributes.getUrl() : null);
                Attributes attributes2 = mediaEntity.getAttributes();
                radioStation.setTitle(attributes2 != null ? attributes2.getName() : null);
                H h3 = this.f35287a;
                String strE = b.e("personalized_radio_station-", radioStation.getId());
                String string2 = context.getString(R.string.personal_station, v.e().a().userFirstName());
                l.f(string2, "getString(...)");
                arrayList.add(0, H.f(h3, list2, strE, string2, null, 224));
                return arrayList;
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable b(String str, String str2, String str3, String str4, Continuation continuation) throws Exception {
        C3066d c3066d;
        if (continuation instanceof C3066d) {
            c3066d = (C3066d) continuation;
            int i10 = c3066d.f35264d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3066d.f35264d = i10 - Integer.MIN_VALUE;
            } else {
                c3066d = new C3066d(this, continuation);
            }
        } else {
            c3066d = new C3066d(this, continuation);
        }
        Object objA = c3066d.f35262b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3066d.f35264d;
        PlaybackQueueItemProvider playbackQueueItemProviderBuild = null;
        if (i11 == 0) {
            r.b(objA);
            String[] strArr = (String[]) new n("-").h(2, str).toArray(new String[0]);
            if (strArr.length >= 2) {
                String str5 = (String) p042bi.n.Q(strArr);
                String str6 = (String) p042bi.n.c0(strArr);
                if (l.c(str5, "personalized_radio_station")) {
                    RadioStation radioStation = new RadioStation();
                    radioStation.setId(str6);
                    return new RadioPlaybackQueueItemProvider.Builder().sourceItem(radioStation).playActivityFeatureName(str3).recommendationId(str2).build();
                }
                this.f35287a.getClass();
                if (H.j(str5)) {
                    MediaLibrary mediaLibraryD0 = com.apple.android.medialibrary.library.a.d0();
                    if (mediaLibraryD0 != null) {
                        LinkedHashMap linkedHashMap = C3064b.f35243g;
                        m<com.apple.android.medialibrary.results.l> mVarC = ((com.apple.android.medialibrary.library.a) mediaLibraryD0).C(C3064b.a.b(str6, str5), null);
                        c3066d.f35261a = str3;
                        c3066d.f35264d = 1;
                        objA = P0.a(mVarC, c3066d);
                        if (objA == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    try {
                        if (Integer.parseInt(str5) != 9) {
                            return new StorePlaybackQueueItemProvider.Builder(strArr[1]).playActivityFeatureName(str3).recommendationId(str2).playlistVersionHash(str4).build();
                        }
                        RadioStation radioStation2 = new RadioStation();
                        radioStation2.setId(str6);
                        return new RadioPlaybackQueueItemProvider.Builder().sourceItem(radioStation2).playActivityFeatureName(str3).recommendationId(str2).build();
                    } catch (NumberFormatException unused) {
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        str3 = c3066d.f35261a;
        r.b(objA);
        l.f(objA, "toSuspendable(...)");
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) objA;
        try {
            if (lVar.getItemCount() > 0 && lVar.getItemAtIndex(0) != null) {
                playbackQueueItemProviderBuild = new LibraryItemPlaybackQueueItemProvider.Builder(lVar.getItemAtIndex(0)).playActivityFeatureName(str3).build();
            }
            return playbackQueueItemProviderBuild;
        } finally {
            lVar.release();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006e  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ec A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0102 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0068 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00ed -> B:56:0x00f1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable c(p150gi.c r10, java.lang.String r11, java.util.List r12) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p031b7.C3071i.c(gi.c, java.lang.String, java.util.List):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable d(c cVar) {
        C3068f c3068f;
        ArrayList<Recommendation> arrayListZ;
        ArrayList arrayList;
        String strB;
        Collection<Relationship> collectionValues;
        String recommendationKind;
        if (cVar instanceof C3068f) {
            c3068f = (C3068f) cVar;
            int i10 = c3068f.f35276d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3068f.f35276d = i10 - Integer.MIN_VALUE;
            } else {
                c3068f = new C3068f(this, cVar);
            }
        } else {
            c3068f = new C3068f(this, cVar);
        }
        Object objE = c3068f.f35274b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3068f.f35276d;
        if (i11 == 0) {
            r.b(objE);
            Objects.toString(v.e().d());
            long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
            String strB2 = jConvert >= 0 ? J.b(jConvert, "+") : String.valueOf(jConvert);
            String strStoreFrontLanguageOrDefault = v.e().d().storeFrontLanguageOrDefault();
            c3068f.f35273a = this;
            c3068f.f35276d = 1;
            objE = e(strStoreFrontLanguageOrDefault, strB2, c3068f);
            if (objE == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c3068f.f35273a;
            r.b(objE);
        }
        List list = (List) objE;
        if (list != null) {
            new Integer(list.size());
        }
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                Recommendation recommendation = (Recommendation) obj;
                if (!w.y(recommendation != null ? recommendation.getRecommendationKind() : null, Recommendation.AttributeKind.RECOMMENDED_FRIENDS, false)) {
                    if (!w.y(recommendation != null ? recommendation.getRecommendationKind() : null, "your-favorites", false)) {
                        if (!w.y(recommendation != null ? recommendation.getRecommendationKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU, false) && (recommendation == null || (recommendationKind = recommendation.getRecommendationKind()) == null || !A.F(recommendationKind, "concerts", false))) {
                            arrayList2.add(obj);
                        }
                    }
                }
            }
            arrayListZ = p042bi.v.Z(arrayList2);
        } else {
            arrayListZ = null;
        }
        this.f35291e.clear();
        if (arrayListZ != null) {
            for (Recommendation recommendation2 : arrayListZ) {
                Map<String, Relationship> relationships = recommendation2.getRelationships();
                Relationship relationship = (relationships == null || (collectionValues = relationships.values()) == null) ? null : (Relationship) p042bi.v.Y(collectionValues, 0);
                MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
                if (entities != null) {
                    String title = recommendation2.getTitle();
                    if (title != null) {
                        String lowerCase = title.toLowerCase(Locale.ROOT);
                        l.f(lowerCase, "toLowerCase(...)");
                        strB = w.B(lowerCase, " ", "_");
                    } else {
                        strB = null;
                    }
                    this.f35291e.put(strB, entities);
                }
            }
        }
        if (arrayListZ != null) {
            arrayList = new ArrayList();
            p042bi.v.J0(arrayListZ, arrayList);
        } else {
            arrayList = new ArrayList();
        }
        arrayList.size();
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Serializable e(String str, String str2, c cVar) {
        C3069g c3069g;
        MediaEntity[] data;
        if (cVar instanceof C3069g) {
            c3069g = (C3069g) cVar;
            int i10 = c3069g.f35279c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3069g.f35279c = i10 - Integer.MIN_VALUE;
            } else {
                c3069g = new C3069g(this, cVar);
            }
        } else {
            c3069g = new C3069g(this, cVar);
        }
        Object objB = c3069g.f35277a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = c3069g.f35279c;
        if (i11 == 0) {
            r.b(objB);
            LinkedHashMap linkedHashMapT = H.t(new Pair("name", "listen-now"), new Pair("l", str), new Pair("platform", "android"), new Pair("timezone", str2), new Pair("relate[editorial-items]", "contents"), new Pair("include", Relationship.CATALOG_RELATIONSHIP_KEY), new Pair("with", "library,friendsMix,social"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork,editorialCard,editorialVideo"), new Pair("extend[playlists]", "artistNames"));
            c3069g.f35279c = 1;
            objB = this.f35288b.b(linkedHashMapT, c3069g);
            if (objB == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objB);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objB;
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(data.length);
        for (MediaEntity mediaEntity : data) {
            arrayList.add(mediaEntity instanceof Recommendation ? (Recommendation) mediaEntity : null);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object f(int i10, c cVar, List list) {
        C3070h c3070h;
        List list2;
        C3071i c3071i;
        ArrayList<Recommendation> arrayList;
        String title;
        C3071i c3071i2 = this;
        List list3 = list;
        if (cVar instanceof C3070h) {
            c3070h = (C3070h) cVar;
            int i11 = c3070h.f35285f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c3070h.f35285f = i11 - Integer.MIN_VALUE;
            } else {
                c3070h = new C3070h(c3071i2, cVar);
            }
        } else {
            c3070h = new C3070h(c3071i2, cVar);
        }
        Object objD = c3070h.f35283d;
        Object obj = a.COROUTINE_SUSPENDED;
        int i12 = c3070h.f35285f;
        if (i12 == 0) {
            r.b(objD);
            list3.size();
            if (i10 >= list3.size()) {
                c3070h.f35280a = c3071i2;
                c3070h.f35281b = list3;
                c3070h.f35285f = 1;
                objD = c3071i2.d(c3070h);
                if (objD != obj) {
                }
            } else {
                String string = (String) list3.get(i10);
                if (i10 != o.s(list3)) {
                    StringBuilder sb2 = new StringBuilder(string);
                    for (String str : p042bi.v.V(list3, i10 + 1)) {
                        sb2.append("/");
                        sb2.append(str);
                    }
                    Pattern patternCompile = Pattern.compile("_");
                    l.f(patternCompile, "compile(...)");
                    l.f(patternCompile.matcher(sb2).replaceAll(" "), "replaceAll(...)");
                    string = sb2.toString();
                    l.d(string);
                }
                c3070h.f35285f = 3;
                Object objC = c3071i2.c(c3070h, string, list3);
                if (objC != obj) {
                    return objC;
                }
            }
            return obj;
        }
        if (i12 == 1) {
            List list4 = c3070h.f35281b;
            C3071i c3071i3 = c3070h.f35280a;
            r.b(objD);
            list3 = list4;
            c3071i2 = c3071i3;
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(objD);
                return objD;
            }
            arrayList = c3070h.f35282c;
            List list5 = c3070h.f35281b;
            c3071i = c3070h.f35280a;
            r.b(objD);
            list2 = list5;
        }
        ArrayList arrayList2 = new ArrayList();
        ((ArrayList) objD).size();
        for (Recommendation recommendation : arrayList) {
            title = recommendation.getTitle();
            if (title == null && !A.Q(title)) {
                String lowerCase = title.toLowerCase(Locale.ROOT);
                l.f(lowerCase, "toLowerCase(...)");
                String strB = w.B(lowerCase, " ", "_");
                c3071i.f35287a.getClass();
                C7059w c7059wE = H.e(null, list2, strB, title, 2, 2, 0, null);
                String recommendationId = recommendation.getRecommendationId();
                if (recommendationId != null) {
                    c3071i.f35289c.put(strB, recommendationId);
                }
                arrayList2.add(c7059wE);
            }
        }
        return arrayList2;
        ArrayList arrayList3 = (ArrayList) objD;
        c3070h.f35280a = c3071i2;
        c3070h.f35281b = list3;
        c3070h.f35282c = arrayList3;
        c3070h.f35285f = 2;
        objD = c3071i2.a(list3, c3070h);
        if (objD != obj) {
            list2 = list3;
            c3071i = c3071i2;
            arrayList = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            ((ArrayList) objD).size();
            while (r0.hasNext()) {
                title = recommendation.getTitle();
                if (title == null) {
                }
            }
            return arrayList4;
        }
        return obj;
    }
}
