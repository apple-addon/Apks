package Bb;

import G4.C1138f;
import Gj.C1150b;
import H1.n;
import com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse;
import com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.l;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(p150gi.c cVar) throws Exception {
        a aVar;
        SoftwareUpdatesResponse.Companion companion;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f1219c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f1219c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(cVar);
            }
        } else {
            aVar = new a(cVar);
        }
        Object obj = aVar.f1218b;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f1219c;
        if (i11 == 0) {
            r.b(obj);
            SoftwareUpdatesResponse.Companion companion2 = SoftwareUpdatesResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar3.f76189a = "android-app-versions";
            aVar3.e(Request.Method.GET);
            p400tb.b bVarA = aVar3.a();
            aVar.f1217a = companion2;
            aVar.f1219c = 1;
            Object objA = p400tb.c.a(bVarA, aVar);
            if (objA == aVar2) {
                return aVar2;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = aVar.f1217a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        n.i(fVar);
        return companion.toSoftwareUpdatesResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(p150gi.c cVar) throws Exception {
        b bVar;
        FollowRecommendationsResponse.Companion companion;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f1222c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f1222c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(cVar);
            }
        } else {
            bVar = new b(cVar);
        }
        Object obj = bVar.f1221b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f1222c;
        if (i11 == 0) {
            r.b(obj);
            FollowRecommendationsResponse.Companion companion2 = FollowRecommendationsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicConnect/recommendedEntities";
            aVar2.e(Request.Method.GET);
            p400tb.b bVarA = aVar2.a();
            bVar.f1220a = companion2;
            bVar.f1222c = 1;
            Object objA = p400tb.c.a(bVarA, bVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = bVar.f1220a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        n.i(fVar);
        return companion.toFollowRecommendationsResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(String str, HashMap map, Map map2, p150gi.c cVar) throws Exception {
        c cVar2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f1224b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f1224b = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object objA = cVar2.f1223a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f1224b;
        if (i11 == 0) {
            r.b(objA);
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f(str);
            aVar2.e(Request.Method.GET);
            aVar2.h(map);
            aVar2.d(map2);
            p400tb.b bVarA = aVar2.a();
            cVar2.f1224b = 1;
            objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        p400tb.f fVar = (p400tb.f) objA;
        n.i(fVar);
        String strBodyAsString = fVar.f76211b.bodyAsString();
        return strBodyAsString == null ? "" : strBodyAsString;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(p150gi.c cVar) throws Exception {
        d dVar;
        SocialProfileSuggestedHandlesResponse.Companion companion;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f1227c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f1227c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object objA = dVar.f1226b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f1227c;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicSubscription/profile-suggested-handle";
            aVarB.e(Request.Method.GET);
            SocialProfileSuggestedHandlesResponse.Companion companion2 = SocialProfileSuggestedHandlesResponse.INSTANCE;
            p400tb.b bVarA = aVarB.a();
            dVar.f1225a = companion2;
            dVar.f1227c = 1;
            objA = p400tb.c.a(bVarA, dVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = dVar.f1225a;
            r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        n.i(fVar);
        return companion.toSocialProfileSuggestedHandlesResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(p150gi.c cVar) throws Exception {
        e eVar;
        SocialPlaylistResponse.Companion companion;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f1230c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f1230c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(cVar);
            }
        } else {
            eVar = new e(cVar);
        }
        Object obj = eVar.f1229b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f1230c;
        if (i11 == 0) {
            r.b(obj);
            SocialPlaylistResponse.Companion companion2 = SocialPlaylistResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/getPrivateSocialPlaylists";
            aVar2.e(Request.Method.GET);
            p400tb.b bVarA = aVar2.a();
            eVar.f1228a = companion2;
            eVar.f1230c = 1;
            Object objA = p400tb.c.a(bVarA, eVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = eVar.f1228a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        n.i(fVar);
        return companion.toSocialPlaylistResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(p150gi.c cVar, String str, String str2, Map map) throws Exception {
        f fVar;
        byte[] bytes;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f1232b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f1232b = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(cVar);
            }
        } else {
            fVar = new f(cVar);
        }
        Object objA = fVar.f1231a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f1232b;
        if (i11 == 0) {
            r.b(objA);
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f(str);
            aVar2.e(Request.Method.POST);
            aVar2.d(map);
            if (str2 != null) {
                bytes = str2.getBytes(C1150b.f5517b);
                l.f(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
            aVar2.b(bytes);
            p400tb.b bVarA = aVar2.a();
            fVar.f1232b = 1;
            objA = p400tb.c.a(bVarA, fVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objA);
        }
        p400tb.f fVar2 = (p400tb.f) objA;
        n.i(fVar2);
        String strBodyAsString = fVar2.f76211b.bodyAsString();
        return strBodyAsString == null ? "" : strBodyAsString;
    }
}
