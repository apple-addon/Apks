package Mb;

import G4.C1138f;
import Gj.C1150b;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.responses.connect.BaseResponse;
import com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse;
import com.apple.android.music.storeapi.model.responses.social.RecommendedFriendsResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialBadgeResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileAdditionalSettingsResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import p020ai.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, p150gi.c cVar) throws Exception {
        c cVar2;
        RecommendedFriendsResponse.Companion companion;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f12378c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f12378c = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(cVar);
            }
        } else {
            cVar2 = new c(cVar);
        }
        Object obj = cVar2.f12377b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f12378c;
        if (i11 == 0) {
            r.b(obj);
            RecommendedFriendsResponse.Companion companion2 = RecommendedFriendsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/recommendedFriends";
            aVar2.e(Request.Method.GET);
            aVar2.g("v", "1");
            aVar2.g("id", str);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            cVar2.f12376a = companion2;
            cVar2.f12378c = 1;
            Object objA = p400tb.c.a(bVarA, cVar2);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = cVar2.f12376a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toRecommendedFriendsResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(boolean z10, p150gi.c cVar) throws Exception {
        d dVar;
        SocialBadgeResponse.Companion companion;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f12381c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f12381c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(cVar);
            }
        } else {
            dVar = new d(cVar);
        }
        Object objA = dVar.f12380b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f12381c;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicFriends/socialBadging";
            aVarB.e(Request.Method.GET);
            aVarB.g("v", "1");
            aVarB.g("isSocialEnabled", "true");
            aVarB.f76194f = true;
            aVarB.f76198j.enableCache(true);
            if (z10) {
                aVarB.g("time", String.valueOf(System.currentTimeMillis()));
            }
            companion = SocialBadgeResponse.INSTANCE;
            p400tb.b bVarA = aVarB.a();
            dVar.f12379a = companion;
            dVar.f12381c = 1;
            objA = p400tb.c.a(bVarA, dVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = dVar.f12379a;
            r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion.toSocialBadgeResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(String str, boolean z10, p150gi.c cVar) throws Exception {
        e eVar;
        SocialProfileResponse.Companion companion;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f12384c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f12384c = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(cVar);
            }
        } else {
            eVar = new e(cVar);
        }
        Object objA = eVar.f12383b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f12384c;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicFriends/socialProfile";
            aVarB.e(Request.Method.GET);
            aVarB.g("v", "1");
            aVarB.g("includeHiddenEngagement", String.valueOf(z10));
            aVarB.f76194f = true;
            if (str != null) {
                aVarB.g(PersonalSocialProfile.Attribute.HANDLE, str);
            }
            companion = SocialProfileResponse.INSTANCE;
            p400tb.b bVarA = aVarB.a();
            eVar.f12382a = companion;
            eVar.f12384c = 1;
            objA = p400tb.c.a(bVarA, eVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = eVar.f12382a;
            r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion.toSocialProfileResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object d(p150gi.c cVar) throws Exception {
        f fVar;
        SocialProfileAdditionalSettingsResponse.Companion companion;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f12387c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f12387c = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(cVar);
            }
        } else {
            fVar = new f(cVar);
        }
        Object obj = fVar.f12386b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f12387c;
        if (i11 == 0) {
            r.b(obj);
            SocialProfileAdditionalSettingsResponse.Companion companion2 = SocialProfileAdditionalSettingsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/getListeningToSettings";
            aVar2.e(Request.Method.GET);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            fVar.f12385a = companion2;
            fVar.f12387c = 1;
            Object objA = p400tb.c.a(bVarA, fVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = fVar.f12385a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar2 = (p400tb.f) obj;
        H1.n.i(fVar2);
        return companion.toSocialProfileAdditionalSettingsResponse(fVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object e(String str, p150gi.c cVar) throws Exception {
        g gVar;
        SocialProfileFollowRequestsResponse.Companion companion;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f12390c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f12390c = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(cVar);
            }
        } else {
            gVar = new g(cVar);
        }
        Object objA = gVar.f12389b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f12390c;
        if (i11 == 0) {
            tb.c.a aVarB = C1138f.b(objA);
            aVarB.f76189a = "musicFriends/followRequests";
            aVarB.e(Request.Method.GET);
            aVarB.f76194f = true;
            if (str != null) {
                aVarB.g("offsetId", str);
            }
            companion = SocialProfileFollowRequestsResponse.INSTANCE;
            p400tb.b bVarA = aVarB.a();
            gVar.f12388a = companion;
            gVar.f12390c = 1;
            objA = p400tb.c.a(bVarA, gVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = gVar.f12388a;
            r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion.toSocialProfileFollowRequestsResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object f(String str, String str2, p150gi.c cVar) throws Exception {
        h hVar;
        SocialProfileFollowResponse.Companion companion;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f12393c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f12393c = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(cVar);
            }
        } else {
            hVar = new h(cVar);
        }
        Object obj = hVar.f12392b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f12393c;
        if (i11 == 0) {
            r.b(obj);
            SocialProfileFollowResponse.Companion companion2 = SocialProfileFollowResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            String keyName = "musicFriends/" + str;
            kotlin.jvm.internal.l.g(keyName, "keyName");
            aVar2.f76189a = keyName;
            aVar2.e(Request.Method.POST);
            byte[] bytes = str2.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            hVar.f12391a = companion2;
            hVar.f12393c = 1;
            Object objA = p400tb.c.a(bVarA, hVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = hVar.f12391a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toSocialProfileFollowResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object g(String str, p150gi.c cVar) throws Exception {
        i iVar;
        BaseResponse.Companion companion;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f12396c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f12396c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(cVar);
            }
        } else {
            iVar = new i(cVar);
        }
        Object obj = iVar.f12395b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f12396c;
        if (i11 == 0) {
            r.b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/setListeningToSettings";
            aVar2.e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            iVar.f12394a = companion2;
            iVar.f12396c = 1;
            Object objA = p400tb.c.a(bVarA, iVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = iVar.f12394a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toBaseResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(String str, p150gi.c cVar) throws Exception {
        j jVar;
        BaseResponse.Companion companion;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f12399c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f12399c = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(cVar);
            }
        } else {
            jVar = new j(cVar);
        }
        Object obj = jVar.f12398b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f12399c;
        if (i11 == 0) {
            r.b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/updateListeningToPreferences";
            aVar2.e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            jVar.f12397a = companion2;
            jVar.f12399c = 1;
            Object objA = p400tb.c.a(bVarA, jVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = jVar.f12397a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toBaseResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object i(p150gi.c cVar) throws Exception {
        k kVar;
        BaseResponse.Companion companion;
        if (cVar instanceof k) {
            kVar = (k) cVar;
            int i10 = kVar.f12402c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f12402c = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(cVar);
            }
        } else {
            kVar = new k(cVar);
        }
        Object obj = kVar.f12401b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = kVar.f12402c;
        if (i11 == 0) {
            r.b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/offboard";
            aVar2.e(Request.Method.POST);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            kVar.f12400a = companion2;
            kVar.f12402c = 1;
            Object objA = p400tb.c.a(bVarA, kVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = kVar.f12400a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toBaseResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object j(p150gi.c cVar) throws Exception {
        l lVar;
        BaseResponse.Companion companion;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f12405c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f12405c = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(cVar);
            }
        } else {
            lVar = new l(cVar);
        }
        Object obj = lVar.f12404b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f12405c;
        if (i11 == 0) {
            r.b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/onboard";
            aVar2.e(Request.Method.POST);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            lVar.f12403a = companion2;
            lVar.f12405c = 1;
            Object objA = p400tb.c.a(bVarA, lVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = lVar.f12403a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toBaseResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object k(String str, p150gi.c cVar) throws Exception {
        m mVar;
        BaseResponse.Companion companion;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f12408c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f12408c = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(cVar);
            }
        } else {
            mVar = new m(cVar);
        }
        Object obj = mVar.f12407b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f12408c;
        if (i11 == 0) {
            r.b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f(str);
            aVar2.e(Request.Method.GET);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            mVar.f12406a = companion2;
            mVar.f12408c = 1;
            Object objA = p400tb.c.a(bVarA, mVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = mVar.f12406a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toBaseResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object l(String str, p150gi.c cVar) throws Exception {
        n nVar;
        SocialProfileFollowResponse.Companion companion;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f12411c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f12411c = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(cVar);
            }
        } else {
            nVar = new n(cVar);
        }
        Object obj = nVar.f12410b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = nVar.f12411c;
        if (i11 == 0) {
            r.b(obj);
            SocialProfileFollowResponse.Companion companion2 = SocialProfileFollowResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "musicFriends/followRequest";
            aVar2.e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1150b.f5517b);
            kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
            aVar2.b(bytes);
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            nVar.f12409a = companion2;
            nVar.f12411c = 1;
            Object objA = p400tb.c.a(bVarA, nVar);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = nVar.f12409a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toSocialProfileFollowResponse(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object m(p150gi.c cVar, String str, byte[] bArr) throws Exception {
        o oVar;
        ProfileImageUpdateResponse.Companion companion;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f12414c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f12414c = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(cVar);
            }
        } else {
            oVar = new o(cVar);
        }
        Object obj = oVar.f12413b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = oVar.f12414c;
        if (i11 == 0) {
            r.b(obj);
            ProfileImageUpdateResponse.Companion companion2 = ProfileImageUpdateResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.f76189a = "directUploaderRichPostImage";
            aVar2.e(Request.Method.POST);
            aVar2.b(bArr);
            aVar2.c("Content-Type", "image/png");
            aVar2.c("Content-Length", String.valueOf(bArr.length));
            aVar2.c("X-Original-Filename", str);
            aVar2.f76194f = true;
            p400tb.b bVarA = aVar2.a();
            oVar.f12412a = companion2;
            oVar.f12414c = 1;
            Object objA = p400tb.c.a(bVarA, oVar);
            if (objA == aVar) {
                return aVar;
            }
            companion = companion2;
            obj = objA;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = oVar.f12412a;
            r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion.toProfileImageUpdateResponse(fVar);
    }
}
