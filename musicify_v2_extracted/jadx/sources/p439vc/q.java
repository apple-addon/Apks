package p439vc;

import G.b;
import Gj.A;
import J3.C1367y;
import O2.e;
import O2.h;
import Qj.InterfaceC1832g;
import Z2.AbstractC2753f0;
import android.content.Context;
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
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.J;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.F;
import kotlin.jvm.internal.l;
import p020ai.r;
import p020ai.t;
import p042bi.v;
import p150gi.c;
import p169hi.a;
import p202ja.h1;
import p263mc.AbstractC5489h;
import p263mc.C5485d;
import p263mc.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q extends AbstractC5489h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f77654c = new q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e.a<String> f77655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<String> f77656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f77657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e.a<String> f77658g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayList f77659h;

    static {
        e.a<String> aVarD = h.d("recommendations-widget-recommendation");
        f77655d = aVarD;
        e.a<String> aVarD2 = h.d("recommendations-widget-recommendation-id");
        f77656e = aVarD2;
        f77657f = aVarD;
        f77658g = aVarD2;
        a<RecommendationType> entries = RecommendationType.getEntries();
        ArrayList arrayList = new ArrayList();
        for (RecommendationType recommendationType : entries) {
            RecommendationType recommendationType2 = recommendationType;
            if (recommendationType2 != RecommendationType.RECENTLY_PLAYED && recommendationType2 != RecommendationType.APPWIDGET_RECOMMENDATIONS) {
                arrayList.add(recommendationType);
            }
        }
        f77659h = arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    public static ArrayList j(Recommendation recommendation) {
        ArrayList<MediaEntity> arrayList;
        RecommendationType next;
        I i10;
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
        } while (!l.c(next.getModuleName(), canonicalKind));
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
                i10 = null;
            } else {
                String title = mediaEntity2.getTitle();
                if (title == null) {
                    i10 = null;
                } else {
                    String str3 = !A.Q(title) ? title : null;
                    if (str3 == null) {
                        i10 = null;
                    } else {
                        f77654c.getClass();
                        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                        Context contextA = AppleMusicApplication.a.a();
                        if (mediaEntity2 instanceof RadioStation) {
                            str = null;
                        } else {
                            if (mediaEntity2 instanceof Playlist) {
                                Attributes attributes2 = mediaEntity2.getAttributes();
                                if (attributes2 == null || (lastModifiedDate = attributes2.getLastModifiedDate()) == null) {
                                    dateFrom = null;
                                } else {
                                    int i11 = J.f51137b;
                                    dateFrom = Date.from(Instant.parse(lastModifiedDate));
                                    l.d(dateFrom);
                                }
                                subtitle = C4153i.k(contextA, dateFrom);
                                if (subtitle == null || A.Q(subtitle)) {
                                    subtitle = ((Playlist) mediaEntity2).getSubtitle();
                                }
                            } else {
                                subtitle = mediaEntity2.getSubtitle();
                            }
                            str = subtitle;
                        }
                        if (recommendationType == RecommendationType.NEW_RELEASES) {
                            Context contextA2 = AppleMusicApplication.a.a();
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
                                    quantityString = contextA2.getResources().getQuantityString(R.plurals.appwidget_released_hours_ago, iFloor, Integer.valueOf(iFloor));
                                } else {
                                    int iFloor2 = (int) Math.floor(time / 86400.0d);
                                    str2 = null;
                                    if (time >= 604800.0d) {
                                        int iFloor3 = (int) Math.floor(time / 604800.0d);
                                        if (time < 2626559.9670410156d) {
                                            stringForDisplay = iFloor3 != 1 ? iFloor3 != 2 ? contextA2.getResources().getQuantityString(R.plurals.appwidget_released_weeks_ago, iFloor3, Integer.valueOf(iFloor3)) : contextA2.getResources().getString(R.string.appwidget_released_weeks_ago_two) : contextA2.getResources().getString(R.string.appwidget_released_weeks_ago_one);
                                        }
                                    } else if (iFloor2 != 1) {
                                        stringForDisplay = iFloor2 != 2 ? contextA2.getResources().getQuantityString(R.plurals.appwidget_released_days_ago, iFloor2, Integer.valueOf(iFloor2)) : contextA2.getResources().getString(R.string.appwidget_released_days_ago_two);
                                    } else {
                                        stringForDisplay = contextA2.getResources().getString(R.string.appwidget_released_days_ago_one);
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
                        i10 = new I(id2, str3, mediaEntity2.getImageUrl(), mediaEntity2, false, mediaEntity2.isExplicit(), str, quantityString, null);
                    }
                }
            }
            if (i10 != null) {
                arrayList2.add(i10);
            }
        }
        return arrayList2;
    }

    @Override // p263mc.AbstractC5489h
    public final e.a<String> c() {
        return f77657f;
    }

    @Override // p263mc.AbstractC5489h
    public final e.a<String> d() {
        return f77658g;
    }

    @Override // p263mc.AbstractC5489h
    public final AbstractC2753f0 e() {
        return g.f77621c;
    }

    @Override // p263mc.AbstractC5489h
    public final Object f(String str, C5485d c5485d) {
        return k(str, c5485d);
    }

    @Override // p263mc.AbstractC5489h
    public final String h(int i10) {
        String moduleName;
        RecommendationType recommendationType = (RecommendationType) v.e0(((Number) h1.c().d(h.b(h1.f60828c.f14422a + i10), 0)).intValue(), RecommendationType.getEntries());
        return (recommendationType == null || (moduleName = recommendationType.getModuleName()) == null) ? RecommendationType.TOP_PICKS.getModuleName() : moduleName;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object k(String str, c cVar) {
        m mVar;
        F f10;
        String str2;
        MediaApiQueryCmd.Builder builder;
        F f11;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f77643f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f77643f = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object obj = mVar.f77641d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f77643f;
        String str3 = null;
        Object[] objArr = 0;
        int i12 = 1;
        if (i11 != 0) {
            if (i11 == 1) {
                builder = mVar.f77640c;
                f10 = mVar.f77639b;
                str2 = (String) mVar.f77638a;
                r.b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f11 = (F) mVar.f77638a;
                r.b(obj);
            }
            return f11.f62969a;
        }
        r.b(obj);
        if (str == null) {
            str = RecommendationType.TOP_PICKS.getModuleName();
        }
        F f12 = new F();
        MediaApiQueryCmd.Builder builderWithSources = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(str3, "listen-now", i12, objArr == true ? 1 : 0)).withSources(b.m(new Integer(1)));
        t tVar = RecommendationHelper.f45194c;
        RecommendationHelper recommendationHelperA = RecommendationHelper.b.a();
        mVar.f77638a = str;
        mVar.f77639b = f12;
        mVar.f77640c = builderWithSources;
        mVar.f77643f = 1;
        Serializable serializableB = recommendationHelperA.b(mVar);
        if (serializableB != aVar) {
            f10 = f12;
            obj = serializableB;
            str2 = str;
            builder = builderWithSources;
        }
        return aVar;
        InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(builder.withUrlQueryParams((Map) obj).build());
        n nVar = new n(str2, f10);
        mVar.f77638a = f10;
        mVar.f77639b = null;
        mVar.f77640c = null;
        mVar.f77643f = 2;
        if (interfaceC1832gQueryEntityWithFlow.collect(nVar, mVar) != aVar) {
            f11 = f10;
            return f11.f62969a;
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:35:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object l(ArrayList arrayList, c cVar) {
        o oVar;
        F f10;
        List list;
        MediaApiQueryCmd.Builder builder;
        F f11;
        List<Recommendation> list2;
        Attributes attributes;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f77651f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f77651f = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object obj = oVar.f77649d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = oVar.f77651f;
        String str = null;
        Object[] objArr = 0;
        int i12 = 1;
        if (i11 == 0) {
            F fA = C1367y.a(obj);
            MediaApiQueryCmd.Builder builderWithSources = new MediaApiQueryCmd.Builder().forEntity(new Recommendation(str, "listen-now", i12, objArr == true ? 1 : 0)).withSources(b.m(new Integer(1)));
            t tVar = RecommendationHelper.f45194c;
            RecommendationHelper recommendationHelperA = RecommendationHelper.b.a();
            oVar.f77646a = arrayList;
            oVar.f77647b = fA;
            oVar.f77648c = builderWithSources;
            oVar.f77651f = 1;
            Serializable serializableB = recommendationHelperA.b(oVar);
            if (serializableB != aVar) {
                f10 = fA;
                obj = serializableB;
                list = arrayList;
                builder = builderWithSources;
            }
            return aVar;
        }
        if (i11 == 1) {
            builder = oVar.f77648c;
            f10 = oVar.f77647b;
            list = (List) oVar.f77646a;
            r.b(obj);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f11 = (F) oVar.f77646a;
            r.b(obj);
        }
        list2 = (List) f11.f62969a;
        if (list2 != null) {
            for (Recommendation recommendation : list2) {
                f77654c.getClass();
                attributes = recommendation.getAttributes();
                if (attributes != null) {
                    attributes.getCanonicalKind();
                }
            }
        }
        return f11.f62969a;
        InterfaceC1832g<MediaApiResponse> interfaceC1832gQueryEntityWithFlow = MediaApiRepositoryHolder.INSTANCE.getInstance().queryEntityWithFlow(builder.withUrlQueryParams((Map) obj).build());
        p pVar = new p(list, f10);
        oVar.f77646a = f10;
        oVar.f77647b = null;
        oVar.f77648c = null;
        oVar.f77651f = 2;
        if (interfaceC1832gQueryEntityWithFlow.collect(pVar, oVar) != aVar) {
            f11 = f10;
            list2 = (List) f11.f62969a;
            if (list2 != null) {
                while (r7.hasNext()) {
                    f77654c.getClass();
                    attributes = recommendation.getAttributes();
                    if (attributes != null) {
                        attributes.getCanonicalKind();
                    }
                }
            }
            return f11.f62969a;
        }
        return aVar;
    }
}
