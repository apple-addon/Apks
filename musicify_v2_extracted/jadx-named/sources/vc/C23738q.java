package vc;

import ai.C8541r;
import ai.C8543t;
import android.content.Context;
import bi.C10083v;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.listennow.RecommendationHelper;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.RecommendationType;
import com.apple.android.music.mediaapi.repository.cmd.MediaApiQueryCmd;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.utils.C15501J;
import com.apple.android.music.utils.C15564i;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20633h;
import mc.C20612I;
import mc.C20629d;
import p129G.C1477b;
import p149Gj.C1708A;
import p195J3.C2535y;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p355Qj.InterfaceC4864g;
import p520Z2.AbstractC8116f0;
import p679hi.InterfaceC18961a;
import p712ja.C19439h1;

/* JADX INFO: renamed from: vc.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C23738q extends AbstractC20633h {

    /* JADX INFO: renamed from: c */
    public static final C23738q f79413c = new C23738q();

    /* JADX INFO: renamed from: d */
    public static final AbstractC4310e.a<String> f79414d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC4310e.a<String> f79415e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC4310e.a<String> f79416f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC4310e.a<String> f79417g;

    /* JADX INFO: renamed from: h */
    public static final ArrayList f79418h;

    static {
        AbstractC4310e.a<String> aVarM6545d = C4313h.m6545d("recommendations-widget-recommendation");
        f79414d = aVarM6545d;
        AbstractC4310e.a<String> aVarM6545d2 = C4313h.m6545d("recommendations-widget-recommendation-id");
        f79415e = aVarM6545d2;
        f79416f = aVarM6545d;
        f79417g = aVarM6545d2;
        InterfaceC18961a<RecommendationType> entries = RecommendationType.getEntries();
        ArrayList arrayList = new ArrayList();
        for (RecommendationType recommendationType : entries) {
            RecommendationType recommendationType2 = recommendationType;
            if (recommendationType2 != RecommendationType.RECENTLY_PLAYED && recommendationType2 != RecommendationType.APPWIDGET_RECOMMENDATIONS) {
                arrayList.add(recommendationType);
            }
        }
        f79418h = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX INFO: renamed from: j */
    public static ArrayList m30084j(Recommendation recommendation) {
        ArrayList<MediaEntity> arrayList;
        RecommendationType next;
        C20612I c20612i;
        String subtitle;
        String str;
        Date dateFrom;
        String lastModifiedDate;
        String str2;
        Reason reason;
        String stringForDisplay;
        String quantityString;
        Date releaseDate;
        Relationship relationship;
        MediaEntity[] entities;
        Map<String, Relationship> relationships = recommendation.getRelationships();
        if (relationships == null || (relationship = relationships.get("contents")) == null || (entities = relationship.getEntities()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (MediaEntity mediaEntity : entities) {
                if ((mediaEntity instanceof Album) || (mediaEntity instanceof Playlist) || (mediaEntity instanceof RadioStation)) {
                    arrayList.add(mediaEntity);
                }
            }
        }
        Attributes attributes = recommendation.getAttributes();
        String canonicalKind = attributes != null ? attributes.getCanonicalKind() : null;
        Iterator<RecommendationType> it = RecommendationType.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!C19981l.m26521c(next.getModuleName(), canonicalKind));
        RecommendationType recommendationType = next;
        if (recommendationType == null) {
            recommendationType = RecommendationType.TOP_PICKS;
        }
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        for (MediaEntity mediaEntity2 : arrayList) {
            String id2 = mediaEntity2.getId();
            if (id2 == null) {
                c20612i = null;
            } else {
                String title = mediaEntity2.getTitle();
                if (title == null) {
                    c20612i = null;
                } else {
                    String str3 = !C1708A.m2860Q(title) ? title : null;
                    if (str3 == null) {
                        c20612i = null;
                    } else {
                        f79413c.getClass();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                        Context contextM15193a = AppleMusicApplication.C10541a.m15193a();
                        if (mediaEntity2 instanceof RadioStation) {
                            str = null;
                        } else {
                            if (mediaEntity2 instanceof Playlist) {
                                Attributes attributes2 = mediaEntity2.getAttributes();
                                if (attributes2 == null || (lastModifiedDate = attributes2.getLastModifiedDate()) == null) {
                                    dateFrom = null;
                                } else {
                                    int i10 = C15501J.f52517b;
                                    dateFrom = Date.from(Instant.parse(lastModifiedDate));
                                    C19981l.m26522d(dateFrom);
                                }
                                subtitle = C15564i.m19428k(contextM15193a, dateFrom);
                                if (subtitle == null || C1708A.m2860Q(subtitle)) {
                                    subtitle = ((Playlist) mediaEntity2).getSubtitle();
                                }
                            } else {
                                subtitle = mediaEntity2.getSubtitle();
                            }
                            str = subtitle;
                        }
                        if (recommendationType == RecommendationType.NEW_RELEASES) {
                            Context contextM15193a2 = AppleMusicApplication.C10541a.m15193a();
                            Attributes attributes3 = mediaEntity2.getAttributes();
                            if (attributes3 == null || (releaseDate = attributes3.getReleaseDate()) == null) {
                                str2 = null;
                            } else {
                                double time = (new Date().getTime() - releaseDate.getTime()) / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                                if (time < 0.0d) {
                                    time = 0.0d;
                                }
                                if (time < 86400.0d) {
                                    int iFloor = (int) Math.floor(time / 3600.0d);
                                    if (iFloor < 1) {
                                        iFloor = 1;
                                    }
                                    quantityString = contextM15193a2.getResources().getQuantityString(R.plurals.appwidget_released_hours_ago, iFloor, Integer.valueOf(iFloor));
                                } else {
                                    int iFloor2 = (int) Math.floor(time / 86400.0d);
                                    str2 = null;
                                    if (time >= 604800.0d) {
                                        int iFloor3 = (int) Math.floor(time / 604800.0d);
                                        if (time < 2626559.9670410156d) {
                                            stringForDisplay = iFloor3 != 1 ? iFloor3 != 2 ? contextM15193a2.getResources().getQuantityString(R.plurals.appwidget_released_weeks_ago, iFloor3, Integer.valueOf(iFloor3)) : contextM15193a2.getResources().getString(R.string.appwidget_released_weeks_ago_two) : contextM15193a2.getResources().getString(R.string.appwidget_released_weeks_ago_one);
                                        }
                                    } else if (iFloor2 != 1) {
                                        stringForDisplay = iFloor2 != 2 ? contextM15193a2.getResources().getQuantityString(R.plurals.appwidget_released_days_ago, iFloor2, Integer.valueOf(iFloor2)) : contextM15193a2.getResources().getString(R.string.appwidget_released_days_ago_two);
                                    } else {
                                        stringForDisplay = contextM15193a2.getResources().getString(R.string.appwidget_released_days_ago_one);
                                    }
                                    quantityString = stringForDisplay;
                                }
                            }
                            quantityString = str2;
                        } else {
                            str2 = null;
                            Meta meta = mediaEntity2.getMeta();
                            if (meta == null || (reason = meta.getReason()) == null) {
                                quantityString = str2;
                            } else {
                                stringForDisplay = reason.getStringForDisplay();
                                quantityString = stringForDisplay;
                            }
                        }
                        c20612i = new C20612I(id2, str3, mediaEntity2.getImageUrl(), mediaEntity2, false, mediaEntity2.isExplicit(), str, quantityString, null);
                    }
                }
            }
            if (c20612i != null) {
                arrayList2.add(c20612i);
            }
        }
        return arrayList2;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: c */
    public final AbstractC4310e.a<String> mo27192c() {
        return f79416f;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: d */
    public final AbstractC4310e.a<String> mo27193d() {
        return f79417g;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: e */
    public final AbstractC8116f0 mo27194e() {
        return C23728g.f79380c;
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: f */
    public final Object mo27195f(String str, C20629d c20629d) {
        return m30085k(str, c20629d);
    }

    @Override // mc.AbstractC20633h
    /* JADX INFO: renamed from: h */
    public final String mo27196h(int i10) {
        String moduleName;
        RecommendationType recommendationType = (RecommendationType) C10083v.m14449e0(((Number) C19439h1.m25787c().m25679d(C4313h.m6543b(C19439h1.f62411c.f14605a + i10), 0)).intValue(), RecommendationType.getEntries());
        return (recommendationType == null || (moduleName = recommendationType.getModuleName()) == null) ? RecommendationType.TOP_PICKS.getModuleName() : moduleName;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final Object m30085k(String str, AbstractC18775c abstractC18775c) {
        C23734m c23734m;
        C19964F c19964f;
        String str2;
        MediaApiQueryCmd.Builder builder;
        C19964F c19964f2;
        if (abstractC18775c instanceof C23734m) {
            c23734m = (C23734m) abstractC18775c;
            int i10 = c23734m.f79402f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23734m.f79402f = i10 - Integer.MIN_VALUE;
            } else {
                c23734m = new C23734m(this, abstractC18775c);
            }
        } else {
            c23734m = new C23734m(this, abstractC18775c);
        }
        Object obj = c23734m.f79400d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23734m.f79402f;
        String str3 = null;
        Object[] objArr = 0;
        int i12 = 1;
        if (i11 != 0) {
            if (i11 == 1) {
                builder = c23734m.f79399c;
                c19964f = c23734m.f79398b;
                str2 = (String) c23734m.f79397a;
                C8541r.m11034b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c19964f2 = (C19964F) c23734m.f79397a;
                C8541r.m11034b(obj);
            }
            return c19964f2.f64587a;
        }
        C8541r.m11034b(obj);
        if (str == null) {
            str = RecommendationType.TOP_PICKS.getModuleName();
        }
        C19964F c19964f3 = new C19964F();
        MediaApiQueryCmd.Builder builderWithSources = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(str3, "listen-now", i12, objArr == true ? 1 : 0)).withSources(C1477b.m2539m(new Integer(1)));
        C8543t c8543t = RecommendationHelper.f46428c;
        RecommendationHelper recommendationHelperM16859a = RecommendationHelper.C13173b.m16859a();
        c23734m.f79397a = str;
        c23734m.f79398b = c19964f3;
        c23734m.f79399c = builderWithSources;
        c23734m.f79402f = 1;
        Serializable serializableM16857b = recommendationHelperM16859a.m16857b(c23734m);
        if (serializableM16857b != enumC18475a) {
            c19964f = c19964f3;
            obj = serializableM16857b;
            str2 = str;
            builder = builderWithSources;
        }
        return enumC18475a;
        InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(builder.withUrlQueryParams((Map) obj).build());
        C23735n c23735n = new C23735n(str2, c19964f);
        c23734m.f79397a = c19964f;
        c23734m.f79398b = null;
        c23734m.f79399c = null;
        c23734m.f79402f = 2;
        if (interfaceC4864gQueryEntityWithFlow.collect(c23735n, c23734m) != enumC18475a) {
            c19964f2 = c19964f;
            return c19964f2.f64587a;
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l */
    public final Object m30086l(ArrayList arrayList, AbstractC18775c abstractC18775c) {
        C23736o c23736o;
        C19964F c19964f;
        List list;
        MediaApiQueryCmd.Builder builder;
        C19964F c19964f2;
        List<Recommendation> list2;
        Attributes attributes;
        if (abstractC18775c instanceof C23736o) {
            c23736o = (C23736o) abstractC18775c;
            int i10 = c23736o.f79410f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c23736o.f79410f = i10 - Integer.MIN_VALUE;
            } else {
                c23736o = new C23736o(this, abstractC18775c);
            }
        } else {
            c23736o = new C23736o(this, abstractC18775c);
        }
        Object obj = c23736o.f79408d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c23736o.f79410f;
        String str = null;
        Object[] objArr = 0;
        int i12 = 1;
        if (i11 == 0) {
            C19964F c19964fM4050a = C2535y.m4050a(obj);
            MediaApiQueryCmd.Builder builderWithSources = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(str, "listen-now", i12, objArr == true ? 1 : 0)).withSources(C1477b.m2539m(new Integer(1)));
            C8543t c8543t = RecommendationHelper.f46428c;
            RecommendationHelper recommendationHelperM16859a = RecommendationHelper.C13173b.m16859a();
            c23736o.f79405a = arrayList;
            c23736o.f79406b = c19964fM4050a;
            c23736o.f79407c = builderWithSources;
            c23736o.f79410f = 1;
            Serializable serializableM16857b = recommendationHelperM16859a.m16857b(c23736o);
            if (serializableM16857b != enumC18475a) {
                c19964f = c19964fM4050a;
                obj = serializableM16857b;
                list = arrayList;
                builder = builderWithSources;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            builder = c23736o.f79407c;
            c19964f = c23736o.f79406b;
            list = (List) c23736o.f79405a;
            C8541r.m11034b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c19964f2 = (C19964F) c23736o.f79405a;
            C8541r.m11034b(obj);
        }
        list2 = (List) c19964f2.f64587a;
        if (list2 != null) {
            for (Recommendation recommendation : list2) {
                f79413c.getClass();
                attributes = recommendation.getAttributes();
                if (attributes != null) {
                    attributes.getCanonicalKind();
                }
            }
        }
        return c19964f2.f64587a;
        InterfaceC4864g<MediaApiResponse> interfaceC4864gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(builder.withUrlQueryParams((Map) obj).build());
        C23737p c23737p = new C23737p(list, c19964f);
        c23736o.f79405a = c19964f;
        c23736o.f79406b = null;
        c23736o.f79407c = null;
        c23736o.f79410f = 2;
        if (interfaceC4864gQueryEntityWithFlow.collect(c23737p, c23736o) != enumC18475a) {
            c19964f2 = c19964f;
            list2 = (List) c19964f2.f64587a;
            if (list2 != null) {
                while (r7.hasNext()) {
                    f79413c.getClass();
                    attributes = recommendation.getAttributes();
                    if (attributes != null) {
                        attributes.getCanonicalKind();
                    }
                }
            }
            return c19964f2.f64587a;
        }
        return enumC18475a;
    }
}
