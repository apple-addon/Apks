package p264Mb;

import ai.C8541r;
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
import fi.EnumC18475a;
import gi.AbstractC18775c;
import kotlin.jvm.internal.C19981l;
import p134G4.C1524f;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Mb.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C3693p {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m5704a(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3680c c3680c;
        RecommendedFriendsResponse.Companion companion;
        if (abstractC18775c instanceof C3680c) {
            c3680c = (C3680c) abstractC18775c;
            int i10 = c3680c.f12530c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3680c.f12530c = i10 - Integer.MIN_VALUE;
            } else {
                c3680c = new C3680c(abstractC18775c);
            }
        } else {
            c3680c = new C3680c(abstractC18775c);
        }
        Object obj = c3680c.f12529b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3680c.f12530c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            RecommendedFriendsResponse.Companion companion2 = RecommendedFriendsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/recommendedFriends";
            aVar.m29622e(Request.Method.GET);
            aVar.m29624g("v", "1");
            aVar.m29624g("id", str);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3680c.f12528a = companion2;
            c3680c.f12530c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3680c);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3680c.f12528a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toRecommendedFriendsResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m5705b(boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C3681d c3681d;
        SocialBadgeResponse.Companion companion;
        if (abstractC18775c instanceof C3681d) {
            c3681d = (C3681d) abstractC18775c;
            int i10 = c3681d.f12533c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3681d.f12533c = i10 - Integer.MIN_VALUE;
            } else {
                c3681d = new C3681d(abstractC18775c);
            }
        } else {
            c3681d = new C3681d(abstractC18775c);
        }
        Object objM29616a = c3681d.f12532b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3681d.f12533c;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicFriends/socialBadging";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.m29624g("v", "1");
            aVarM2628b.m29624g("isSocialEnabled", "true");
            aVarM2628b.f77939f = true;
            aVarM2628b.f77943j.enableCache(true);
            if (z10) {
                aVarM2628b.m29624g("time", String.valueOf(System.currentTimeMillis()));
            }
            companion = SocialBadgeResponse.INSTANCE;
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c3681d.f12531a = companion;
            c3681d.f12533c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3681d);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3681d.f12531a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toSocialBadgeResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m5706c(String str, boolean z10, AbstractC18775c abstractC18775c) throws Exception {
        C3682e c3682e;
        SocialProfileResponse.Companion companion;
        if (abstractC18775c instanceof C3682e) {
            c3682e = (C3682e) abstractC18775c;
            int i10 = c3682e.f12536c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3682e.f12536c = i10 - Integer.MIN_VALUE;
            } else {
                c3682e = new C3682e(abstractC18775c);
            }
        } else {
            c3682e = new C3682e(abstractC18775c);
        }
        Object objM29616a = c3682e.f12535b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3682e.f12536c;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicFriends/socialProfile";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.m29624g("v", "1");
            aVarM2628b.m29624g("includeHiddenEngagement", String.valueOf(z10));
            aVarM2628b.f77939f = true;
            if (str != null) {
                aVarM2628b.m29624g(PersonalSocialProfile.Attribute.HANDLE, str);
            }
            companion = SocialProfileResponse.INSTANCE;
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c3682e.f12534a = companion;
            c3682e.f12536c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3682e);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3682e.f12534a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toSocialProfileResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m5707d(AbstractC18775c abstractC18775c) throws Exception {
        C3683f c3683f;
        SocialProfileAdditionalSettingsResponse.Companion companion;
        if (abstractC18775c instanceof C3683f) {
            c3683f = (C3683f) abstractC18775c;
            int i10 = c3683f.f12539c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3683f.f12539c = i10 - Integer.MIN_VALUE;
            } else {
                c3683f = new C3683f(abstractC18775c);
            }
        } else {
            c3683f = new C3683f(abstractC18775c);
        }
        Object obj = c3683f.f12538b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3683f.f12539c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SocialProfileAdditionalSettingsResponse.Companion companion2 = SocialProfileAdditionalSettingsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/getListeningToSettings";
            aVar.m29622e(Request.Method.GET);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3683f.f12537a = companion2;
            c3683f.f12539c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3683f);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3683f.f12537a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSocialProfileAdditionalSettingsResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m5708e(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3684g c3684g;
        SocialProfileFollowRequestsResponse.Companion companion;
        if (abstractC18775c instanceof C3684g) {
            c3684g = (C3684g) abstractC18775c;
            int i10 = c3684g.f12542c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3684g.f12542c = i10 - Integer.MIN_VALUE;
            } else {
                c3684g = new C3684g(abstractC18775c);
            }
        } else {
            c3684g = new C3684g(abstractC18775c);
        }
        Object objM29616a = c3684g.f12541b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3684g.f12542c;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicFriends/followRequests";
            aVarM2628b.m29622e(Request.Method.GET);
            aVarM2628b.f77939f = true;
            if (str != null) {
                aVarM2628b.m29624g("offsetId", str);
            }
            companion = SocialProfileFollowRequestsResponse.INSTANCE;
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c3684g.f12540a = companion;
            c3684g.f12542c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3684g);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3684g.f12540a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toSocialProfileFollowRequestsResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m5709f(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C3685h c3685h;
        SocialProfileFollowResponse.Companion companion;
        if (abstractC18775c instanceof C3685h) {
            c3685h = (C3685h) abstractC18775c;
            int i10 = c3685h.f12545c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3685h.f12545c = i10 - Integer.MIN_VALUE;
            } else {
                c3685h = new C3685h(abstractC18775c);
            }
        } else {
            c3685h = new C3685h(abstractC18775c);
        }
        Object obj = c3685h.f12544b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3685h.f12545c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SocialProfileFollowResponse.Companion companion2 = SocialProfileFollowResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            String keyName = "musicFriends/" + str;
            C19981l.m26525g(keyName, "keyName");
            aVar.f77934a = keyName;
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str2.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3685h.f12543a = companion2;
            c3685h.f12545c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3685h);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3685h.f12543a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSocialProfileFollowResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public static final Object m5710g(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3686i c3686i;
        BaseResponse.Companion companion;
        if (abstractC18775c instanceof C3686i) {
            c3686i = (C3686i) abstractC18775c;
            int i10 = c3686i.f12548c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3686i.f12548c = i10 - Integer.MIN_VALUE;
            } else {
                c3686i = new C3686i(abstractC18775c);
            }
        } else {
            c3686i = new C3686i(abstractC18775c);
        }
        Object obj = c3686i.f12547b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3686i.f12548c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/setListeningToSettings";
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3686i.f12546a = companion2;
            c3686i.f12548c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3686i);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3686i.f12546a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toBaseResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m5711h(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3687j c3687j;
        BaseResponse.Companion companion;
        if (abstractC18775c instanceof C3687j) {
            c3687j = (C3687j) abstractC18775c;
            int i10 = c3687j.f12551c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3687j.f12551c = i10 - Integer.MIN_VALUE;
            } else {
                c3687j = new C3687j(abstractC18775c);
            }
        } else {
            c3687j = new C3687j(abstractC18775c);
        }
        Object obj = c3687j.f12550b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3687j.f12551c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/updateListeningToPreferences";
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3687j.f12549a = companion2;
            c3687j.f12551c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3687j);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3687j.f12549a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toBaseResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public static final Object m5712i(AbstractC18775c abstractC18775c) throws Exception {
        C3688k c3688k;
        BaseResponse.Companion companion;
        if (abstractC18775c instanceof C3688k) {
            c3688k = (C3688k) abstractC18775c;
            int i10 = c3688k.f12554c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3688k.f12554c = i10 - Integer.MIN_VALUE;
            } else {
                c3688k = new C3688k(abstractC18775c);
            }
        } else {
            c3688k = new C3688k(abstractC18775c);
        }
        Object obj = c3688k.f12553b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3688k.f12554c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/offboard";
            aVar.m29622e(Request.Method.POST);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3688k.f12552a = companion2;
            c3688k.f12554c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3688k);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3688k.f12552a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toBaseResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public static final Object m5713j(AbstractC18775c abstractC18775c) throws Exception {
        C3689l c3689l;
        BaseResponse.Companion companion;
        if (abstractC18775c instanceof C3689l) {
            c3689l = (C3689l) abstractC18775c;
            int i10 = c3689l.f12557c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3689l.f12557c = i10 - Integer.MIN_VALUE;
            } else {
                c3689l = new C3689l(abstractC18775c);
            }
        } else {
            c3689l = new C3689l(abstractC18775c);
        }
        Object obj = c3689l.f12556b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3689l.f12557c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/onboard";
            aVar.m29622e(Request.Method.POST);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3689l.f12555a = companion2;
            c3689l.f12557c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3689l);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3689l.f12555a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toBaseResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: k */
    public static final Object m5714k(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3690m c3690m;
        BaseResponse.Companion companion;
        if (abstractC18775c instanceof C3690m) {
            c3690m = (C3690m) abstractC18775c;
            int i10 = c3690m.f12560c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3690m.f12560c = i10 - Integer.MIN_VALUE;
            } else {
                c3690m = new C3690m(abstractC18775c);
            }
        } else {
            c3690m = new C3690m(abstractC18775c);
        }
        Object obj = c3690m.f12559b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3690m.f12560c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            BaseResponse.Companion companion2 = BaseResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.GET);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3690m.f12558a = companion2;
            c3690m.f12560c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3690m);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3690m.f12558a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toBaseResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public static final Object m5715l(String str, AbstractC18775c abstractC18775c) throws Exception {
        C3691n c3691n;
        SocialProfileFollowResponse.Companion companion;
        if (abstractC18775c instanceof C3691n) {
            c3691n = (C3691n) abstractC18775c;
            int i10 = c3691n.f12563c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3691n.f12563c = i10 - Integer.MIN_VALUE;
            } else {
                c3691n = new C3691n(abstractC18775c);
            }
        } else {
            c3691n = new C3691n(abstractC18775c);
        }
        Object obj = c3691n.f12562b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3691n.f12563c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SocialProfileFollowResponse.Companion companion2 = SocialProfileFollowResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/followRequest";
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3691n.f12561a = companion2;
            c3691n.f12563c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3691n);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3691n.f12561a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSocialProfileFollowResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public static final Object m5716m(AbstractC18775c abstractC18775c, String str, byte[] bArr) throws Exception {
        C3692o c3692o;
        ProfileImageUpdateResponse.Companion companion;
        if (abstractC18775c instanceof C3692o) {
            c3692o = (C3692o) abstractC18775c;
            int i10 = c3692o.f12566c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c3692o.f12566c = i10 - Integer.MIN_VALUE;
            } else {
                c3692o = new C3692o(abstractC18775c);
            }
        } else {
            c3692o = new C3692o(abstractC18775c);
        }
        Object obj = c3692o.f12565b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c3692o.f12566c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            ProfileImageUpdateResponse.Companion companion2 = ProfileImageUpdateResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "directUploaderRichPostImage";
            aVar.m29622e(Request.Method.POST);
            aVar.m29619b(bArr);
            aVar.m29620c("Content-Type", "image/png");
            aVar.m29620c("Content-Length", String.valueOf(bArr.length));
            aVar.m29620c("X-Original-Filename", str);
            aVar.f77939f = true;
            C23309b c23309bM29618a = aVar.m29618a();
            c3692o.f12564a = companion2;
            c3692o.f12566c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c3692o);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c3692o.f12564a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toProfileImageUpdateResponse(c23313f);
    }
}
