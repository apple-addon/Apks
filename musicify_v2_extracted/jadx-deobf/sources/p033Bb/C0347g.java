package p033Bb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialPlaylistResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse;
import com.apple.android.music.storeapi.model.responses.update.SoftwareUpdatesResponse;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;
import p134G4.C1524f;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: Bb.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C0347g {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m551a(AbstractC18775c abstractC18775c) throws Exception {
        C0341a c0341a;
        SoftwareUpdatesResponse.Companion companion;
        if (abstractC18775c instanceof C0341a) {
            c0341a = (C0341a) abstractC18775c;
            int i10 = c0341a.f1201c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0341a.f1201c = i10 - Integer.MIN_VALUE;
            } else {
                c0341a = new C0341a(abstractC18775c);
            }
        } else {
            c0341a = new C0341a(abstractC18775c);
        }
        Object obj = c0341a.f1200b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0341a.f1201c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SoftwareUpdatesResponse.Companion companion2 = SoftwareUpdatesResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "android-app-versions";
            aVar.m29622e(Request.Method.GET);
            C23309b c23309bM29618a = aVar.m29618a();
            c0341a.f1199a = companion2;
            c0341a.f1201c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0341a);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0341a.f1199a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSoftwareUpdatesResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m552b(AbstractC18775c abstractC18775c) throws Exception {
        C0342b c0342b;
        FollowRecommendationsResponse.Companion companion;
        if (abstractC18775c instanceof C0342b) {
            c0342b = (C0342b) abstractC18775c;
            int i10 = c0342b.f1204c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0342b.f1204c = i10 - Integer.MIN_VALUE;
            } else {
                c0342b = new C0342b(abstractC18775c);
            }
        } else {
            c0342b = new C0342b(abstractC18775c);
        }
        Object obj = c0342b.f1203b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0342b.f1204c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            FollowRecommendationsResponse.Companion companion2 = FollowRecommendationsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicConnect/recommendedEntities";
            aVar.m29622e(Request.Method.GET);
            C23309b c23309bM29618a = aVar.m29618a();
            c0342b.f1202a = companion2;
            c0342b.f1204c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0342b);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0342b.f1202a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toFollowRecommendationsResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m553c(String str, HashMap map, Map map2, AbstractC18775c abstractC18775c) throws Exception {
        C0343c c0343c;
        if (abstractC18775c instanceof C0343c) {
            c0343c = (C0343c) abstractC18775c;
            int i10 = c0343c.f1206b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0343c.f1206b = i10 - Integer.MIN_VALUE;
            } else {
                c0343c = new C0343c(abstractC18775c);
            }
        } else {
            c0343c = new C0343c(abstractC18775c);
        }
        Object objM29616a = c0343c.f1205a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0343c.f1206b;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.GET);
            aVar.m29625h(map);
            aVar.m29621d(map2);
            C23309b c23309bM29618a = aVar.m29618a();
            c0343c.f1206b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0343c);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        String strBodyAsString = c23313f.f77956b.bodyAsString();
        return strBodyAsString == null ? "" : strBodyAsString;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public static final Object m554d(AbstractC18775c abstractC18775c) throws Exception {
        C0344d c0344d;
        SocialProfileSuggestedHandlesResponse.Companion companion;
        if (abstractC18775c instanceof C0344d) {
            c0344d = (C0344d) abstractC18775c;
            int i10 = c0344d.f1209c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0344d.f1209c = i10 - Integer.MIN_VALUE;
            } else {
                c0344d = new C0344d(abstractC18775c);
            }
        } else {
            c0344d = new C0344d(abstractC18775c);
        }
        Object objM29616a = c0344d.f1208b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0344d.f1209c;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM29616a);
            aVarM2628b.f77934a = "musicSubscription/profile-suggested-handle";
            aVarM2628b.m29622e(Request.Method.GET);
            SocialProfileSuggestedHandlesResponse.Companion companion2 = SocialProfileSuggestedHandlesResponse.INSTANCE;
            C23309b c23309bM29618a = aVarM2628b.m29618a();
            c0344d.f1207a = companion2;
            c0344d.f1209c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0344d);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0344d.f1207a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion.toSocialProfileSuggestedHandlesResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public static final Object m555e(AbstractC18775c abstractC18775c) throws Exception {
        C0345e c0345e;
        SocialPlaylistResponse.Companion companion;
        if (abstractC18775c instanceof C0345e) {
            c0345e = (C0345e) abstractC18775c;
            int i10 = c0345e.f1212c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0345e.f1212c = i10 - Integer.MIN_VALUE;
            } else {
                c0345e = new C0345e(abstractC18775c);
            }
        } else {
            c0345e = new C0345e(abstractC18775c);
        }
        Object obj = c0345e.f1211b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0345e.f1212c;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            SocialPlaylistResponse.Companion companion2 = SocialPlaylistResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "musicFriends/getPrivateSocialPlaylists";
            aVar.m29622e(Request.Method.GET);
            C23309b c23309bM29618a = aVar.m29618a();
            c0345e.f1210a = companion2;
            c0345e.f1212c = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0345e);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            companion = companion2;
            obj = objM29616a;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c0345e.f1210a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSocialPlaylistResponse(c23313f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public static final Object m556f(AbstractC18775c abstractC18775c, String str, String str2, Map map) throws Exception {
        C0346f c0346f;
        byte[] bytes;
        if (abstractC18775c instanceof C0346f) {
            c0346f = (C0346f) abstractC18775c;
            int i10 = c0346f.f1214b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0346f.f1214b = i10 - Integer.MIN_VALUE;
            } else {
                c0346f = new C0346f(abstractC18775c);
            }
        } else {
            c0346f = new C0346f(abstractC18775c);
        }
        Object objM29616a = c0346f.f1213a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0346f.f1214b;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29623f(str);
            aVar.m29622e(Request.Method.POST);
            aVar.m29621d(map);
            if (str2 != null) {
                bytes = str2.getBytes(C1711b.f5563b);
                C19981l.m26524f(bytes, "getBytes(...)");
            } else {
                bytes = new byte[0];
            }
            aVar.m29619b(bytes);
            C23309b c23309bM29618a = aVar.m29618a();
            c0346f.f1214b = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c0346f);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM29616a);
        }
        C23313f c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        String strBodyAsString = c23313f.f77956b.bodyAsString();
        return strBodyAsString == null ? "" : strBodyAsString;
    }
}
