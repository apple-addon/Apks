package p565b7;

import ai.C8541r;
import android.content.Context;
import android.content.res.Resources;
import bi.C10056H;
import bi.C10075n;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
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
import com.apple.android.music.utils.C15515P0;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18775c;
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
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p047C3.C0496J;
import p067D1.C0767v;
import p087E.C0911a;
import p1000zh.AbstractC25927m;
import p149Gj.C1708A;
import p149Gj.C1723n;
import p149Gj.C1732w;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p987z3.C25744w;

/* JADX INFO: renamed from: b7.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C9828i {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f35833f = 0;

    /* JADX INFO: renamed from: a */
    public final C9803H f35834a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC24474a f35835b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f35836c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f35837d;

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f35838e;

    public C9828i(MediaPlaybackService mediaPlaybackService, C9803H mediaItemGenerator, InterfaceC24474a mMediaApi, LinkedHashMap homeRecommendationIdsMap, LinkedHashMap homePlaylistVersionHashMap) {
        C19981l.m26525g(mediaItemGenerator, "mediaItemGenerator");
        C19981l.m26525g(mMediaApi, "mMediaApi");
        C19981l.m26525g(homeRecommendationIdsMap, "homeRecommendationIdsMap");
        C19981l.m26525g(homePlaylistVersionHashMap, "homePlaylistVersionHashMap");
        this.f35834a = mediaItemGenerator;
        this.f35835b = mMediaApi;
        this.f35836c = homeRecommendationIdsMap;
        this.f35837d = homePlaylistVersionHashMap;
        this.f35838e = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Serializable m14159a(List list, AbstractC18775c abstractC18775c) {
        C9822c c9822c;
        ArrayList arrayList;
        List list2;
        Context context;
        MediaEntity[] data;
        if (abstractC18775c instanceof C9822c) {
            c9822c = (C9822c) abstractC18775c;
            int i10 = c9822c.f35807g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9822c.f35807g = i10 - Integer.MIN_VALUE;
            } else {
                c9822c = new C9822c(this, abstractC18775c);
            }
        } else {
            c9822c = new C9822c(this, abstractC18775c);
        }
        Object obj = c9822c.f35805e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9822c.f35807g;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
            arrayList = new ArrayList();
            C15564i.f52666a.getClass();
            BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
            String countryCode = bagConfigLastBagConfig != null ? bagConfigLastBagConfig.getCountryCode() : null;
            Resources resources = contextM15193a.getResources();
            if (countryCode == null) {
                countryCode = "us";
            }
            String string = resources.getString(R.string.personal_station_media_api_url, countryCode);
            C19981l.m26524f(string, "getString(...)");
            InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
            c9822c.f35801a = this;
            c9822c.f35802b = list;
            c9822c.f35803c = contextM15193a;
            c9822c.f35804d = arrayList;
            c9822c.f35807g = 1;
            Object objM30636t0 = ((C24445Q) interfaceC24474aM1576h).m30636t0(string, c9822c);
            if (objM30636t0 == enumC18475a) {
                return enumC18475a;
            }
            list2 = list;
            context = contextM15193a;
            obj = objM30636t0;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ArrayList arrayList2 = c9822c.f35804d;
            context = c9822c.f35803c;
            List list3 = c9822c.f35802b;
            C9828i c9828i = c9822c.f35801a;
            C8541r.m11034b(obj);
            arrayList = arrayList2;
            this = c9828i;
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
                C9803H c9803h = this.f35834a;
                String strM5e = C0001b.m5e("personalized_radio_station-", radioStation.getId());
                String string2 = context.getString(R.string.personal_station, C0767v.m1394e().m26791a().userFirstName());
                C19981l.m26524f(string2, "getString(...)");
                arrayList.add(0, C9803H.m14132f(c9803h, list2, strM5e, string2, null, 224));
                return arrayList;
            }
        }
        return new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Serializable m14160b(String str, String str2, String str3, String str4, Continuation continuation) throws Exception {
        C9823d c9823d;
        if (continuation instanceof C9823d) {
            c9823d = (C9823d) continuation;
            int i10 = c9823d.f35811d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9823d.f35811d = i10 - Integer.MIN_VALUE;
            } else {
                c9823d = new C9823d(this, continuation);
            }
        } else {
            c9823d = new C9823d(this, continuation);
        }
        Object objM19376a = c9823d.f35809b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9823d.f35811d;
        PlaybackQueueItemProvider playbackQueueItemProviderBuild = null;
        if (i11 == 0) {
            C8541r.m11034b(objM19376a);
            String[] strArr = (String[]) new C1723n("-").m2941h(2, str).toArray(new String[0]);
            if (strArr.length >= 2) {
                String str5 = (String) C10075n.m14357Q(strArr);
                String str6 = (String) C10075n.m14369c0(strArr);
                if (C19981l.m26521c(str5, "personalized_radio_station")) {
                    RadioStation radioStation = new RadioStation();
                    radioStation.setId(str6);
                    return new RadioPlaybackQueueItemProvider.Builder().sourceItem(radioStation).playActivityFeatureName(str3).recommendationId(str2).build();
                }
                this.f35834a.getClass();
                if (C9803H.m14134j(str5)) {
                    MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
                    if (mediaLibraryM15114d0 != null) {
                        LinkedHashMap linkedHashMap = C9821b.f35790g;
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15063C = ((C10503a) mediaLibraryM15114d0).mo15063C(C9821b.a.m14157b(str6, str5), null);
                        c9823d.f35808a = str3;
                        c9823d.f35811d = 1;
                        objM19376a = C15515P0.m19376a(abstractC25927mMo15063C, c9823d);
                        if (objM19376a == enumC18475a) {
                            return enumC18475a;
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
        str3 = c9823d.f35808a;
        C8541r.m11034b(objM19376a);
        C19981l.m26524f(objM19376a, "toSuspendable(...)");
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM19376a;
        try {
            if (abstractC10525l.getItemCount() > 0 && abstractC10525l.getItemAtIndex(0) != null) {
                playbackQueueItemProviderBuild = new LibraryItemPlaybackQueueItemProvider.Builder(abstractC10525l.getItemAtIndex(0)).playActivityFeatureName(str3).build();
            }
            return playbackQueueItemProviderBuild;
        } finally {
            abstractC10525l.release();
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
    /* JADX INFO: renamed from: c */
    public final java.io.Serializable m14161c(gi.AbstractC18775c r10, java.lang.String r11, java.util.List r12) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p565b7.C9828i.m14161c(gi.c, java.lang.String, java.util.List):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Serializable m14162d(AbstractC18775c abstractC18775c) {
        C9825f c9825f;
        ArrayList<Recommendation> arrayListM14444Z;
        ArrayList arrayList;
        String strM2970B;
        Collection<Relationship> collectionValues;
        String recommendationKind;
        if (abstractC18775c instanceof C9825f) {
            c9825f = (C9825f) abstractC18775c;
            int i10 = c9825f.f35823d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9825f.f35823d = i10 - Integer.MIN_VALUE;
            } else {
                c9825f = new C9825f(this, abstractC18775c);
            }
        } else {
            c9825f = new C9825f(this, abstractC18775c);
        }
        Object objM14163e = c9825f.f35821b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9825f.f35823d;
        if (i11 == 0) {
            C8541r.m11034b(objM14163e);
            Objects.toString(C0767v.m1394e().m26792d());
            long jConvert = TimeUnit.HOURS.convert(Calendar.getInstance().getTimeZone().getRawOffset(), TimeUnit.MILLISECONDS);
            String strM865b = jConvert >= 0 ? C0496J.m865b(jConvert, "+") : String.valueOf(jConvert);
            String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
            c9825f.f35820a = this;
            c9825f.f35823d = 1;
            objM14163e = m14163e(strStoreFrontLanguageOrDefault, strM865b, c9825f);
            if (objM14163e == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c9825f.f35820a;
            C8541r.m11034b(objM14163e);
        }
        List list = (List) objM14163e;
        if (list != null) {
            new Integer(list.size());
        }
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                Recommendation recommendation = (Recommendation) obj;
                if (!C1732w.m2980y(recommendation != null ? recommendation.getRecommendationKind() : null, Recommendation.AttributeKind.RECOMMENDED_FRIENDS, false)) {
                    if (!C1732w.m2980y(recommendation != null ? recommendation.getRecommendationKind() : null, "your-favorites", false)) {
                        if (!C1732w.m2980y(recommendation != null ? recommendation.getRecommendationKind() : null, Recommendation.AttributeKind.CONCERTS_FOR_YOU, false) && (recommendation == null || (recommendationKind = recommendation.getRecommendationKind()) == null || !C1708A.m2849F(recommendationKind, "concerts", false))) {
                            arrayList2.add(obj);
                        }
                    }
                }
            }
            arrayListM14444Z = C10083v.m14444Z(arrayList2);
        } else {
            arrayListM14444Z = null;
        }
        this.f35838e.clear();
        if (arrayListM14444Z != null) {
            for (Recommendation recommendation2 : arrayListM14444Z) {
                Map<String, Relationship> relationships = recommendation2.getRelationships();
                Relationship relationship = (relationships == null || (collectionValues = relationships.values()) == null) ? null : (Relationship) C10083v.m14443Y(collectionValues, 0);
                MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
                if (entities != null) {
                    String title = recommendation2.getTitle();
                    if (title != null) {
                        String lowerCase = title.toLowerCase(Locale.ROOT);
                        C19981l.m26524f(lowerCase, "toLowerCase(...)");
                        strM2970B = C1732w.m2970B(lowerCase, " ", "_");
                    } else {
                        strM2970B = null;
                    }
                    this.f35838e.put(strM2970B, entities);
                }
            }
        }
        if (arrayListM14444Z != null) {
            arrayList = new ArrayList();
            C10083v.m14423J0(arrayListM14444Z, arrayList);
        } else {
            arrayList = new ArrayList();
        }
        arrayList.size();
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: e */
    public final Serializable m14163e(String str, String str2, AbstractC18775c abstractC18775c) {
        C9826g c9826g;
        MediaEntity[] data;
        if (abstractC18775c instanceof C9826g) {
            c9826g = (C9826g) abstractC18775c;
            int i10 = c9826g.f35826c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9826g.f35826c = i10 - Integer.MIN_VALUE;
            } else {
                c9826g = new C9826g(this, abstractC18775c);
            }
        } else {
            c9826g = new C9826g(this, abstractC18775c);
        }
        Object objMo30600b = c9826g.f35824a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c9826g.f35826c;
        if (i11 == 0) {
            C8541r.m11034b(objMo30600b);
            LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("name", "listen-now"), new Pair("l", str), new Pair("platform", "android"), new Pair("timezone", str2), new Pair("relate[editorial-items]", "contents"), new Pair("include", Relationship.CATALOG_RELATIONSHIP_KEY), new Pair("with", "library,friendsMix,social"), new Pair(SocialProfileRoomViewModel.QUERY_PARAM_EXTEND, "editorialArtwork,editorialCard,editorialVideo"), new Pair("extend[playlists]", "artistNames"));
            c9826g.f35826c = 1;
            objMo30600b = this.f35835b.mo30600b(linkedHashMapM14325t, c9826g);
            if (objMo30600b == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objMo30600b);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30600b;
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
    /* JADX INFO: renamed from: f */
    public final Object m14164f(int i10, AbstractC18775c abstractC18775c, List list) {
        C9827h c9827h;
        List list2;
        C9828i c9828i;
        ArrayList<Recommendation> arrayList;
        String title;
        C9828i c9828i2 = this;
        List list3 = list;
        if (abstractC18775c instanceof C9827h) {
            c9827h = (C9827h) abstractC18775c;
            int i11 = c9827h.f35832f;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9827h.f35832f = i11 - Integer.MIN_VALUE;
            } else {
                c9827h = new C9827h(c9828i2, abstractC18775c);
            }
        } else {
            c9827h = new C9827h(c9828i2, abstractC18775c);
        }
        Object objM14162d = c9827h.f35830d;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i12 = c9827h.f35832f;
        if (i12 == 0) {
            C8541r.m11034b(objM14162d);
            list3.size();
            if (i10 >= list3.size()) {
                c9827h.f35827a = c9828i2;
                c9827h.f35828b = list3;
                c9827h.f35832f = 1;
                objM14162d = c9828i2.m14162d(c9827h);
                if (objM14162d != obj) {
                }
            } else {
                String string = (String) list3.get(i10);
                if (i10 != C10076o.m14389s(list3)) {
                    StringBuilder sb2 = new StringBuilder(string);
                    for (String str : C10083v.m14440V(list3, i10 + 1)) {
                        sb2.append("/");
                        sb2.append(str);
                    }
                    Pattern patternCompile = Pattern.compile("_");
                    C19981l.m26524f(patternCompile, "compile(...)");
                    C19981l.m26524f(patternCompile.matcher(sb2).replaceAll(" "), "replaceAll(...)");
                    string = sb2.toString();
                    C19981l.m26522d(string);
                }
                c9827h.f35832f = 3;
                Object objM14161c = c9828i2.m14161c(c9827h, string, list3);
                if (objM14161c != obj) {
                    return objM14161c;
                }
            }
            return obj;
        }
        if (i12 == 1) {
            List list4 = c9827h.f35828b;
            C9828i c9828i3 = c9827h.f35827a;
            C8541r.m11034b(objM14162d);
            list3 = list4;
            c9828i2 = c9828i3;
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(objM14162d);
                return objM14162d;
            }
            arrayList = c9827h.f35829c;
            List list5 = c9827h.f35828b;
            c9828i = c9827h.f35827a;
            C8541r.m11034b(objM14162d);
            list2 = list5;
        }
        ArrayList arrayList2 = new ArrayList();
        ((ArrayList) objM14162d).size();
        for (Recommendation recommendation : arrayList) {
            title = recommendation.getTitle();
            if (title == null && !C1708A.m2860Q(title)) {
                String lowerCase = title.toLowerCase(Locale.ROOT);
                C19981l.m26524f(lowerCase, "toLowerCase(...)");
                String strM2970B = C1732w.m2970B(lowerCase, " ", "_");
                c9828i.f35834a.getClass();
                C25744w c25744wM14131e = C9803H.m14131e(null, list2, strM2970B, title, 2, 2, 0, null);
                String recommendationId = recommendation.getRecommendationId();
                if (recommendationId != null) {
                    c9828i.f35836c.put(strM2970B, recommendationId);
                }
                arrayList2.add(c25744wM14131e);
            }
        }
        return arrayList2;
        ArrayList arrayList3 = (ArrayList) objM14162d;
        c9827h.f35827a = c9828i2;
        c9827h.f35828b = list3;
        c9827h.f35829c = arrayList3;
        c9827h.f35832f = 2;
        objM14162d = c9828i2.m14159a(list3, c9827h);
        if (objM14162d != obj) {
            list2 = list3;
            c9828i = c9828i2;
            arrayList = arrayList3;
            ArrayList arrayList4 = new ArrayList();
            ((ArrayList) objM14162d).size();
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
