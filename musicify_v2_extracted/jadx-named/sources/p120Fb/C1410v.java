package p120Fb;

import ai.C8541r;
import bi.C10055G;
import bi.C10056H;
import com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse;
import com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudTermsConditionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.C16311C;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p118F9.C1358d;
import p134G4.C1521c;
import p134G4.C1524f;
import p149Gj.C1711b;
import p152H1.C1878n;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p914vb.C23721e;

/* JADX INFO: renamed from: Fb.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1410v {

    /* JADX INFO: renamed from: a */
    public static final C1410v f4358a = new C1410v();

    /* JADX INFO: renamed from: p */
    public static String m2389p(Map map) {
        String json = new Gson().toJson(map);
        C19981l.m26524f(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m2390a(String str, String str2, String str3, String str4, AbstractC18775c abstractC18775c) throws Exception {
        C1389a c1389a;
        Map mapM14324s;
        AcceptFamilyInvitationResponse.Companion companion;
        AcceptFamilyInvitationResponse.Companion companion2;
        if (abstractC18775c instanceof C1389a) {
            c1389a = (C1389a) abstractC18775c;
            int i10 = c1389a.f4232g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1389a.f4232g = i10 - Integer.MIN_VALUE;
            } else {
                c1389a = new C1389a(this, abstractC18775c);
            }
        } else {
            c1389a = new C1389a(this, abstractC18775c);
        }
        Object objM30074a = c1389a.f4230e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1389a.f4232g;
        if (i11 == 0) {
            C8541r.m11034b(objM30074a);
            mapM14324s = C10056H.m14324s(new Pair("invitationCode", str2), new Pair("appleIdForPurchases", str3), new Pair("passwordToken", str4));
            companion = AcceptFamilyInvitationResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1389a.f4226a = this;
            c1389a.f4227b = str;
            c1389a.f4228c = mapM14324s;
            c1389a.f4229d = companion;
            c1389a.f4232g = 1;
            objM30074a = C23721e.m30074a(aVar, "acceptInvitation", null, c1389a);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            AcceptFamilyInvitationResponse.Companion companion3 = c1389a.f4229d;
            Map map = (Map) c1389a.f4228c;
            String str5 = c1389a.f4227b;
            C1410v c1410v = (C1410v) c1389a.f4226a;
            C8541r.m11034b(objM30074a);
            companion = companion3;
            this = c1410v;
            mapM14324s = map;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (AcceptFamilyInvitationResponse.Companion) c1389a.f4226a;
            C8541r.m11034b(objM30074a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM30074a;
        C1878n.m3126i(c23313f);
        return companion2.toAcceptFamilyInvitationResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(mapM14324s), C1711b.f5563b, "getBytes(...)", aVar2);
        c1389a.f4226a = companion;
        c1389a.f4227b = null;
        c1389a.f4228c = null;
        c1389a.f4229d = null;
        c1389a.f4232g = 2;
        objM30074a = AbstractC23310c.m29616a(c23309bM2624d, c1389a);
        if (objM30074a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM30074a;
            C1878n.m3126i(c23313f2);
            return companion2.toAcceptFamilyInvitationResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m2391b(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, AbstractC18775c abstractC18775c) throws Exception {
        C1390b c1390b;
        LinkedHashMap linkedHashMap;
        FamilyMemberDetailsResponse.Companion companion;
        Object objM30074a;
        FamilyMemberDetailsResponse.Companion companion2;
        if (abstractC18775c instanceof C1390b) {
            c1390b = (C1390b) abstractC18775c;
            int i10 = c1390b.f4239g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1390b.f4239g = i10 - Integer.MIN_VALUE;
            } else {
                c1390b = new C1390b(this, abstractC18775c);
            }
        } else {
            c1390b = new C1390b(this, abstractC18775c);
        }
        Object objM29616a = c1390b.f4237e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1390b.f4239g;
        if (i11 != 0) {
            if (i11 == 1) {
                FamilyMemberDetailsResponse.Companion companion3 = c1390b.f4236d;
                LinkedHashMap linkedHashMap2 = c1390b.f4235c;
                String str7 = c1390b.f4234b;
                C1410v c1410v = (C1410v) c1390b.f4233a;
                C8541r.m11034b(objM29616a);
                companion = companion3;
                this = c1410v;
                objM30074a = objM29616a;
                linkedHashMap = linkedHashMap2;
                str = str7;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (FamilyMemberDetailsResponse.Companion) c1390b.f4233a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            return companion2.toFamilyMemberDetailsResponse(c23313f);
        }
        C8541r.m11034b(objM29616a);
        linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("appleId", str2);
        linkedHashMap.put("password", str3);
        linkedHashMap.put("appleIdForPurchases", str4);
        linkedHashMap.put("appleIdForPurchasesPassword", str5);
        linkedHashMap.put("verificationToken", str6);
        if (bool != null) {
            linkedHashMap.put("hasAskToBuyEnabled", String.valueOf(bool.booleanValue()));
        }
        companion = FamilyMemberDetailsResponse.INSTANCE;
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        c1390b.f4233a = this;
        c1390b.f4234b = str;
        c1390b.f4235c = linkedHashMap;
        c1390b.f4236d = companion;
        c1390b.f4239g = 1;
        objM30074a = C23721e.m30074a(aVar, "addFamilyMember", null, c1390b);
        if (objM30074a != enumC18475a) {
        }
        return enumC18475a;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(linkedHashMap), C1711b.f5563b, "getBytes(...)", aVar2);
        c1390b.f4233a = companion;
        c1390b.f4234b = null;
        c1390b.f4235c = null;
        c1390b.f4236d = null;
        c1390b.f4239g = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1390b);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyMemberDetailsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m2392c(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C1391c c1391c;
        Map mapM14318o;
        FamilyMemberDetailsResponse.Companion companion;
        Object objM30074a;
        FamilyMemberDetailsResponse.Companion companion2;
        if (abstractC18775c instanceof C1391c) {
            c1391c = (C1391c) abstractC18775c;
            int i10 = c1391c.f4246g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1391c.f4246g = i10 - Integer.MIN_VALUE;
            } else {
                c1391c = new C1391c(this, abstractC18775c);
            }
        } else {
            c1391c = new C1391c(this, abstractC18775c);
        }
        Object obj = c1391c.f4244e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1391c.f4246g;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            mapM14318o = C10055G.m14318o(new Pair("email", str2));
            companion = FamilyMemberDetailsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1391c.f4240a = this;
            c1391c.f4241b = str;
            c1391c.f4242c = mapM14318o;
            c1391c.f4243d = companion;
            c1391c.f4246g = 1;
            objM30074a = C23721e.m30074a(aVar, "cancelInvitation", null, c1391c);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion3 = c1391c.f4243d;
            Map map = c1391c.f4242c;
            String str3 = c1391c.f4241b;
            C1410v c1410v = (C1410v) c1391c.f4240a;
            C8541r.m11034b(obj);
            companion = companion3;
            this = c1410v;
            objM30074a = obj;
            mapM14318o = map;
            str = str3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) c1391c.f4240a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion2.toFamilyMemberDetailsResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(mapM14318o), C1711b.f5563b, "getBytes(...)", aVar2);
        c1391c.f4240a = companion;
        c1391c.f4241b = null;
        c1391c.f4242c = null;
        c1391c.f4243d = null;
        c1391c.f4246g = 2;
        Object objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1391c);
        if (objM29616a != enumC18475a) {
            FamilyMemberDetailsResponse.Companion companion4 = companion;
            obj = objM29616a;
            companion2 = companion4;
            C23313f<? extends Response> c23313f2 = (C23313f) obj;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyMemberDetailsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m2393d(String str, String str2, String str3, String str4, String str5, AbstractC18775c abstractC18775c) throws Exception {
        C1392d c1392d;
        AppleIdAvailabilityResponse.Companion companion;
        StringBuilder sb2;
        AppleIdAvailabilityResponse.Companion companion2;
        if (abstractC18775c instanceof C1392d) {
            c1392d = (C1392d) abstractC18775c;
            int i10 = c1392d.f4252f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1392d.f4252f = i10 - Integer.MIN_VALUE;
            } else {
                c1392d = new C1392d(this, abstractC18775c);
            }
        } else {
            c1392d = new C1392d(this, abstractC18775c);
        }
        Object objM29616a = c1392d.f4250d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1392d.f4252f;
        if (i11 != 0) {
            if (i11 == 1) {
                AppleIdAvailabilityResponse.Companion companion3 = c1392d.f4249c;
                sb2 = c1392d.f4248b;
                String str6 = (String) c1392d.f4247a;
                C8541r.m11034b(objM29616a);
                companion = companion3;
                str = str6;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (AppleIdAvailabilityResponse.Companion) c1392d.f4247a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            return companion2.toAppleIdAvailabilityResponse(c23313f);
        }
        C8541r.m11034b(objM29616a);
        StringBuilder sb3 = new StringBuilder();
        if (str2 != null) {
            sb3.append("appleId=");
            sb3.append(URLEncoder.encode(str2, C16311C.UTF8_NAME));
        }
        if (str3 != null) {
            sb3.append("&firstName=");
            sb3.append(URLEncoder.encode(str3, C16311C.UTF8_NAME));
        }
        if (str4 != null) {
            sb3.append("&lastName=");
            sb3.append(URLEncoder.encode(str4, C16311C.UTF8_NAME));
        }
        if (str5 != null) {
            sb3.append("&password=");
            sb3.append(URLEncoder.encode(str5, C16311C.UTF8_NAME));
        }
        companion = AppleIdAvailabilityResponse.INSTANCE;
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        c1392d.f4247a = str;
        c1392d.f4248b = sb3;
        c1392d.f4249c = companion;
        c1392d.f4252f = 1;
        Object objM30074a = C23721e.m30074a(aVar, "checkAppleIdAvailability", str2, c1392d);
        if (objM30074a != enumC18475a) {
            sb2 = sb3;
            objM29616a = objM30074a;
        }
        return enumC18475a;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeForm);
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        C23309b c23309bM2624d = C1521c.m2624d(string, C1711b.f5563b, "getBytes(...)", aVar2);
        c1392d.f4247a = companion;
        c1392d.f4248b = null;
        c1392d.f4249c = null;
        c1392d.f4252f = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1392d);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toAppleIdAvailabilityResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m2394e(String str, AbstractC18775c abstractC18775c) throws Exception {
        C1393e c1393e;
        FamilyEligibilityResponse.Companion companion;
        FamilyEligibilityResponse.Companion companion2;
        if (abstractC18775c instanceof C1393e) {
            c1393e = (C1393e) abstractC18775c;
            int i10 = c1393e.f4257e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1393e.f4257e = i10 - Integer.MIN_VALUE;
            } else {
                c1393e = new C1393e(this, abstractC18775c);
            }
        } else {
            c1393e = new C1393e(this, abstractC18775c);
        }
        Object objM29616a = c1393e.f4255c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1393e.f4257e;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            FamilyEligibilityResponse.Companion companion3 = FamilyEligibilityResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1393e.f4253a = str;
            c1393e.f4254b = companion3;
            c1393e.f4257e = 1;
            Object objM30074a = C23721e.m30074a(aVar, "checkEligibility", null, c1393e);
            if (objM30074a != enumC18475a) {
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            FamilyEligibilityResponse.Companion companion4 = c1393e.f4254b;
            String str2 = (String) c1393e.f4253a;
            C8541r.m11034b(objM29616a);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyEligibilityResponse.Companion) c1393e.f4253a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toFamilyEligibilityResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.GET);
        C23721e.m30077d(aVar2, str);
        C23309b c23309bM29618a = aVar2.m29618a();
        c1393e.f4253a = companion;
        c1393e.f4254b = null;
        c1393e.f4257e = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1393e);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyEligibilityResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m2395f(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C1394f c1394f;
        String str3;
        CheckICloudMemberResponse.Companion companion;
        CheckICloudMemberResponse.Companion companion2;
        if (abstractC18775c instanceof C1394f) {
            c1394f = (C1394f) abstractC18775c;
            int i10 = c1394f.f4263f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1394f.f4263f = i10 - Integer.MIN_VALUE;
            } else {
                c1394f = new C1394f(this, abstractC18775c);
            }
        } else {
            c1394f = new C1394f(this, abstractC18775c);
        }
        Object objM29616a = c1394f.f4261d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1394f.f4263f;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            CheckICloudMemberResponse.Companion companion3 = CheckICloudMemberResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1394f.f4258a = str;
            c1394f.f4259b = str2;
            c1394f.f4260c = companion3;
            c1394f.f4263f = 1;
            Object objM30074a = C23721e.m30074a(aVar, "checkiCloudMember", null, c1394f);
            if (objM30074a != enumC18475a) {
                str3 = str2;
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            CheckICloudMemberResponse.Companion companion4 = c1394f.f4260c;
            String str4 = c1394f.f4259b;
            String str5 = (String) c1394f.f4258a;
            C8541r.m11034b(objM29616a);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (CheckICloudMemberResponse.Companion) c1394f.f4258a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toCheckICloudMemberResponse(c23313f);
        String str6 = str3;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.GET);
        C23721e.m30077d(aVar2, str);
        aVar2.m29624g("email-address", str6);
        C23309b c23309bM29618a = aVar2.m29618a();
        c1394f.f4258a = companion;
        c1394f.f4259b = null;
        c1394f.f4260c = null;
        c1394f.f4263f = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1394f);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toCheckICloudMemberResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m2396g(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C1395g c1395g;
        String str3;
        CreateChildAccountResponse.Companion companion;
        CreateChildAccountResponse.Companion companion2;
        if (abstractC18775c instanceof C1395g) {
            c1395g = (C1395g) abstractC18775c;
            int i10 = c1395g.f4269f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1395g.f4269f = i10 - Integer.MIN_VALUE;
            } else {
                c1395g = new C1395g(this, abstractC18775c);
            }
        } else {
            c1395g = new C1395g(this, abstractC18775c);
        }
        Object objM29616a = c1395g.f4267d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1395g.f4269f;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            CreateChildAccountResponse.Companion companion3 = CreateChildAccountResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1395g.f4264a = str;
            c1395g.f4265b = str2;
            c1395g.f4266c = companion3;
            c1395g.f4269f = 1;
            Object objM30074a = C23721e.m30074a(aVar, "createChildAccount", null, c1395g);
            if (objM30074a != enumC18475a) {
                str3 = str2;
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            CreateChildAccountResponse.Companion companion4 = c1395g.f4266c;
            String str4 = c1395g.f4265b;
            String str5 = (String) c1395g.f4264a;
            C8541r.m11034b(objM29616a);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (CreateChildAccountResponse.Companion) c1395g.f4264a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toCreateChildAccountResponse(c23313f);
        String str6 = str3;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        C23309b c23309bM2624d = C1521c.m2624d(str6, C1711b.f5563b, "getBytes(...)", aVar2);
        c1395g.f4264a = companion;
        c1395g.f4265b = null;
        c1395g.f4266c = null;
        c1395g.f4269f = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1395g);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toCreateChildAccountResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m2397h(String str, AbstractC18775c abstractC18775c) throws Exception {
        C1396h c1396h;
        FamilyResponse.Companion companion;
        FamilyResponse.Companion companion2;
        if (abstractC18775c instanceof C1396h) {
            c1396h = (C1396h) abstractC18775c;
            int i10 = c1396h.f4274e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1396h.f4274e = i10 - Integer.MIN_VALUE;
            } else {
                c1396h = new C1396h(this, abstractC18775c);
            }
        } else {
            c1396h = new C1396h(this, abstractC18775c);
        }
        Object objM29616a = c1396h.f4272c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1396h.f4274e;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            FamilyResponse.Companion companion3 = FamilyResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1396h.f4270a = str;
            c1396h.f4271b = companion3;
            c1396h.f4274e = 1;
            Object objM30074a = C23721e.m30074a(aVar, "createFamilyIfEligible", null, c1396h);
            if (objM30074a != enumC18475a) {
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            FamilyResponse.Companion companion4 = c1396h.f4271b;
            String str2 = (String) c1396h.f4270a;
            C8541r.m11034b(objM29616a);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyResponse.Companion) c1396h.f4270a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toFamilyResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.GET);
        C23721e.m30077d(aVar2, str);
        C23309b c23309bM29618a = aVar2.m29618a();
        c1396h.f4270a = companion;
        c1396h.f4271b = null;
        c1396h.f4274e = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1396h);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m2398i(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C1397i c1397i;
        Map mapM14318o;
        ICloudBaseResponse.Companion companion;
        Object objM30074a;
        ICloudBaseResponse.Companion companion2;
        if (abstractC18775c instanceof C1397i) {
            c1397i = (C1397i) abstractC18775c;
            int i10 = c1397i.f4281g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1397i.f4281g = i10 - Integer.MIN_VALUE;
            } else {
                c1397i = new C1397i(this, abstractC18775c);
            }
        } else {
            c1397i = new C1397i(this, abstractC18775c);
        }
        Object obj = c1397i.f4279e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1397i.f4281g;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            mapM14318o = C10055G.m14318o(new Pair("invitationCode", str2));
            companion = ICloudBaseResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1397i.f4275a = this;
            c1397i.f4276b = str;
            c1397i.f4277c = mapM14318o;
            c1397i.f4278d = companion;
            c1397i.f4281g = 1;
            objM30074a = C23721e.m30074a(aVar, "rejectInvitation", null, c1397i);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            ICloudBaseResponse.Companion companion3 = c1397i.f4278d;
            Map map = c1397i.f4277c;
            String str3 = c1397i.f4276b;
            C1410v c1410v = (C1410v) c1397i.f4275a;
            C8541r.m11034b(obj);
            companion = companion3;
            this = c1410v;
            objM30074a = obj;
            mapM14318o = map;
            str = str3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ICloudBaseResponse.Companion) c1397i.f4275a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion2.toICloudBaseResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(mapM14318o), C1711b.f5563b, "getBytes(...)", aVar2);
        c1397i.f4275a = companion;
        c1397i.f4276b = null;
        c1397i.f4277c = null;
        c1397i.f4278d = null;
        c1397i.f4281g = 2;
        Object objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1397i);
        if (objM29616a != enumC18475a) {
            ICloudBaseResponse.Companion companion4 = companion;
            obj = objM29616a;
            companion2 = companion4;
            C23313f<? extends Response> c23313f2 = (C23313f) obj;
            C1878n.m3126i(c23313f2);
            return companion2.toICloudBaseResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m2399j(String str, AbstractC18775c abstractC18775c) throws Exception {
        C1398j c1398j;
        SecurityQuestionsResponse.Companion companion;
        SecurityQuestionsResponse.Companion companion2;
        if (abstractC18775c instanceof C1398j) {
            c1398j = (C1398j) abstractC18775c;
            int i10 = c1398j.f4286e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1398j.f4286e = i10 - Integer.MIN_VALUE;
            } else {
                c1398j = new C1398j(this, abstractC18775c);
            }
        } else {
            c1398j = new C1398j(this, abstractC18775c);
        }
        Object objM29616a = c1398j.f4284c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1398j.f4286e;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            SecurityQuestionsResponse.Companion companion3 = SecurityQuestionsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1398j.f4282a = str;
            c1398j.f4283b = companion3;
            c1398j.f4286e = 1;
            Object objM30074a = C23721e.m30074a(aVar, "childSecurityQuestions", null, c1398j);
            if (objM30074a != enumC18475a) {
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            SecurityQuestionsResponse.Companion companion4 = c1398j.f4283b;
            String str2 = (String) c1398j.f4282a;
            C8541r.m11034b(objM29616a);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (SecurityQuestionsResponse.Companion) c1398j.f4282a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toSecurityQuestionsResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.GET);
        C23721e.m30077d(aVar2, str);
        C23309b c23309bM29618a = aVar2.m29618a();
        c1398j.f4282a = companion;
        c1398j.f4283b = null;
        c1398j.f4286e = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1398j);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toSecurityQuestionsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cb, code lost:
    
        if (r5 == r10) goto L31;
     */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m2400k(String str, String str2, String str3, Map map, AbstractC18775c abstractC18775c) throws Exception {
        C1399k c1399k;
        ICloudTermsConditionsResponse.Companion companion;
        if (abstractC18775c instanceof C1399k) {
            c1399k = (C1399k) abstractC18775c;
            int i10 = c1399k.f4293g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1399k.f4293g = i10 - Integer.MIN_VALUE;
            } else {
                c1399k = new C1399k(this, abstractC18775c);
            }
        } else {
            c1399k = new C1399k(this, abstractC18775c);
        }
        Object objM30074a = c1399k.f4291e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1399k.f4293g;
        if (i11 == 0) {
            AbstractC23310c.a aVarM2628b = C1524f.m2628b(objM30074a);
            c1399k.f4287a = str;
            c1399k.f4288b = str2;
            c1399k.f4289c = str3;
            c1399k.f4290d = map;
            c1399k.f4293g = 1;
            objM30074a = C23721e.m30074a(aVarM2628b, "getTermsAndConditions", null, c1399k);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            map = c1399k.f4290d;
            str3 = c1399k.f4289c;
            str2 = c1399k.f4288b;
            str = (String) c1399k.f4287a;
            C8541r.m11034b(objM30074a);
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = (ICloudTermsConditionsResponse.Companion) c1399k.f4287a;
            C8541r.m11034b(objM30074a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM30074a;
        C1878n.m3126i(c23313f);
        return companion.toTermsConditionsResponse(c23313f);
        AbstractC23310c.a aVar = (AbstractC23310c.a) objM30074a;
        C23721e.m30077d(aVar, str);
        aVar.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        aVar.m29624g("country", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                aVar.m29624g((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (map != null || str3 == null) {
            aVar.m29622e(Request.Method.GET);
        } else {
            aVar.m29622e(Request.Method.POST);
            byte[] bytes = str3.getBytes(C1711b.f5563b);
            C19981l.m26524f(bytes, "getBytes(...)");
            aVar.m29619b(bytes);
        }
        companion = ICloudTermsConditionsResponse.INSTANCE;
        C23309b c23309bM29618a = aVar.m29618a();
        c1399k.f4287a = companion;
        c1399k.f4288b = null;
        c1399k.f4289c = null;
        c1399k.f4290d = null;
        c1399k.f4293g = 2;
        objM30074a = AbstractC23310c.m29616a(c23309bM29618a, c1399k);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: l */
    public final Object m2401l(String str, AbstractC18775c abstractC18775c) throws Exception {
        C1400l c1400l;
        FamilyMemberDetailsResponse.Companion companion;
        FamilyMemberDetailsResponse.Companion companion2;
        if (abstractC18775c instanceof C1400l) {
            c1400l = (C1400l) abstractC18775c;
            int i10 = c1400l.f4298e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1400l.f4298e = i10 - Integer.MIN_VALUE;
            } else {
                c1400l = new C1400l(this, abstractC18775c);
            }
        } else {
            c1400l = new C1400l(this, abstractC18775c);
        }
        Object objM29616a = c1400l.f4296c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1400l.f4298e;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            FamilyMemberDetailsResponse.Companion companion3 = FamilyMemberDetailsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1400l.f4294a = str;
            c1400l.f4295b = companion3;
            c1400l.f4298e = 1;
            Object objM30074a = C23721e.m30074a(aVar, "getFamilyMemberDetails", null, c1400l);
            if (objM30074a != enumC18475a) {
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion4 = c1400l.f4295b;
            String str2 = (String) c1400l.f4294a;
            C8541r.m11034b(objM29616a);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) c1400l.f4294a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toFamilyMemberDetailsResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.GET);
        C23721e.m30077d(aVar2, str);
        C23309b c23309bM29618a = aVar2.m29618a();
        c1400l.f4294a = companion;
        c1400l.f4295b = null;
        c1400l.f4298e = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1400l);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyMemberDetailsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m */
    public final Object m2402m(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C1401m c1401m;
        String str3;
        ParentConsentTermsConditionsResponse.Companion companion;
        ParentConsentTermsConditionsResponse.Companion companion2;
        if (abstractC18775c instanceof C1401m) {
            c1401m = (C1401m) abstractC18775c;
            int i10 = c1401m.f4304f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1401m.f4304f = i10 - Integer.MIN_VALUE;
            } else {
                c1401m = new C1401m(this, abstractC18775c);
            }
        } else {
            c1401m = new C1401m(this, abstractC18775c);
        }
        Object objM29616a = c1401m.f4302d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1401m.f4304f;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            ParentConsentTermsConditionsResponse.Companion companion3 = ParentConsentTermsConditionsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1401m.f4299a = str;
            c1401m.f4300b = str2;
            c1401m.f4301c = companion3;
            c1401m.f4304f = 1;
            Object objM30074a = C23721e.m30074a(aVar, "getParentalConsentTerms", null, c1401m);
            if (objM30074a != enumC18475a) {
                str3 = str2;
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            ParentConsentTermsConditionsResponse.Companion companion4 = c1401m.f4301c;
            String str4 = c1401m.f4300b;
            String str5 = (String) c1401m.f4299a;
            C8541r.m11034b(objM29616a);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ParentConsentTermsConditionsResponse.Companion) c1401m.f4299a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toParentConsentTermsConditionsResponse(c23313f);
        String str6 = str3;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        C23309b c23309bM2624d = C1521c.m2624d(str6, C1711b.f5563b, "getBytes(...)", aVar2);
        c1401m.f4299a = companion;
        c1401m.f4300b = null;
        c1401m.f4301c = null;
        c1401m.f4304f = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1401m);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toParentConsentTermsConditionsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: n */
    public final Object m2403n(String str, long j10, boolean z10, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C1402n c1402n;
        LinkedHashMap linkedHashMap;
        ITunesAccountPaymentInfoResponse.Companion companion;
        Object objM30074a;
        ITunesAccountPaymentInfoResponse.Companion companion2;
        if (abstractC18775c instanceof C1402n) {
            c1402n = (C1402n) abstractC18775c;
            int i10 = c1402n.f4311g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1402n.f4311g = i10 - Integer.MIN_VALUE;
            } else {
                c1402n = new C1402n(this, abstractC18775c);
            }
        } else {
            c1402n = new C1402n(this, abstractC18775c);
        }
        Object objM29616a = c1402n.f4309e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1402n.f4311g;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("organizerDSID", String.valueOf(j10));
            linkedHashMap.put("hasSharableMusicSub", String.valueOf(z10));
            if (str2 != null) {
                linkedHashMap.put("userAction", str2);
            }
            companion = ITunesAccountPaymentInfoResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1402n.f4305a = this;
            c1402n.f4306b = str;
            c1402n.f4307c = linkedHashMap;
            c1402n.f4308d = companion;
            c1402n.f4311g = 1;
            objM30074a = C23721e.m30074a(aVar, "getiTunesAccountPaymentInfo", null, c1402n);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            ITunesAccountPaymentInfoResponse.Companion companion3 = c1402n.f4308d;
            LinkedHashMap linkedHashMap2 = c1402n.f4307c;
            String str3 = c1402n.f4306b;
            C1410v c1410v = (C1410v) c1402n.f4305a;
            C8541r.m11034b(objM29616a);
            companion = companion3;
            this = c1410v;
            objM30074a = objM29616a;
            linkedHashMap = linkedHashMap2;
            str = str3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ITunesAccountPaymentInfoResponse.Companion) c1402n.f4305a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toITunesAccountPaymentInfoResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(linkedHashMap), C1711b.f5563b, "getBytes(...)", aVar2);
        c1402n.f4305a = companion;
        c1402n.f4306b = null;
        c1402n.f4307c = null;
        c1402n.f4308d = null;
        c1402n.f4311g = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1402n);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toITunesAccountPaymentInfoResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: o */
    public final Object m2404o(String str, AbstractC18775c abstractC18775c) throws Exception {
        C1403o c1403o;
        LeaveFamilyResponse.Companion companion;
        LeaveFamilyResponse.Companion companion2;
        if (abstractC18775c instanceof C1403o) {
            c1403o = (C1403o) abstractC18775c;
            int i10 = c1403o.f4316e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1403o.f4316e = i10 - Integer.MIN_VALUE;
            } else {
                c1403o = new C1403o(this, abstractC18775c);
            }
        } else {
            c1403o = new C1403o(this, abstractC18775c);
        }
        Object objM29616a = c1403o.f4314c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1403o.f4316e;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            LeaveFamilyResponse.Companion companion3 = LeaveFamilyResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1403o.f4312a = str;
            c1403o.f4313b = companion3;
            c1403o.f4316e = 1;
            Object objM30074a = C23721e.m30074a(aVar, "leaveFamily", null, c1403o);
            if (objM30074a != enumC18475a) {
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            LeaveFamilyResponse.Companion companion4 = c1403o.f4313b;
            String str2 = (String) c1403o.f4312a;
            C8541r.m11034b(objM29616a);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (LeaveFamilyResponse.Companion) c1403o.f4312a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toLeaveFamilyResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.GET);
        C23721e.m30077d(aVar2, str);
        C23309b c23309bM29618a = aVar2.m29618a();
        c1403o.f4312a = companion;
        c1403o.f4313b = null;
        c1403o.f4316e = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM29618a, c1403o);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toLeaveFamilyResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: q */
    public final Object m2405q(long j10, AbstractC18775c abstractC18775c, String str) throws Exception {
        C1404p c1404p;
        Map mapM2285a;
        FamilyMemberDetailsResponse.Companion companion;
        FamilyMemberDetailsResponse.Companion companion2;
        if (abstractC18775c instanceof C1404p) {
            c1404p = (C1404p) abstractC18775c;
            int i10 = c1404p.f4323g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1404p.f4323g = i10 - Integer.MIN_VALUE;
            } else {
                c1404p = new C1404p(this, abstractC18775c);
            }
        } else {
            c1404p = new C1404p(this, abstractC18775c);
        }
        Object objM30074a = c1404p.f4321e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1404p.f4323g;
        if (i11 == 0) {
            C8541r.m11034b(objM30074a);
            mapM2285a = C1358d.m2285a(AccountProperties.DSID, String.valueOf(j10));
            companion = FamilyMemberDetailsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1404p.f4317a = this;
            c1404p.f4318b = str;
            c1404p.f4319c = mapM2285a;
            c1404p.f4320d = companion;
            c1404p.f4323g = 1;
            objM30074a = C23721e.m30074a(aVar, "removeFamilyMember", null, c1404p);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion3 = c1404p.f4320d;
            mapM2285a = c1404p.f4319c;
            str = c1404p.f4318b;
            C1410v c1410v = (C1410v) c1404p.f4317a;
            C8541r.m11034b(objM30074a);
            companion = companion3;
            this = c1410v;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) c1404p.f4317a;
            C8541r.m11034b(objM30074a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM30074a;
        C1878n.m3126i(c23313f);
        return companion2.toFamilyMemberDetailsResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(mapM2285a), C1711b.f5563b, "getBytes(...)", aVar2);
        c1404p.f4317a = companion;
        c1404p.f4318b = null;
        c1404p.f4319c = null;
        c1404p.f4320d = null;
        c1404p.f4323g = 2;
        objM30074a = AbstractC23310c.m29616a(c23309bM2624d, c1404p);
        if (objM30074a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM30074a;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyMemberDetailsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: r */
    public final Object m2406r(String str, String str2, String str3, boolean z10, boolean z11, String str4, AbstractC18775c abstractC18775c) throws Exception {
        C1405q c1405q;
        LinkedHashMap linkedHashMap;
        FamilyMemberDetailsResponse.Companion companion;
        Object objM30074a;
        FamilyMemberDetailsResponse.Companion companion2;
        if (abstractC18775c instanceof C1405q) {
            c1405q = (C1405q) abstractC18775c;
            int i10 = c1405q.f4330g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1405q.f4330g = i10 - Integer.MIN_VALUE;
            } else {
                c1405q = new C1405q(this, abstractC18775c);
            }
        } else {
            c1405q = new C1405q(this, abstractC18775c);
        }
        Object objM29616a = c1405q.f4328e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1405q.f4330g;
        if (i11 != 0) {
            if (i11 == 1) {
                FamilyMemberDetailsResponse.Companion companion3 = c1405q.f4327d;
                LinkedHashMap linkedHashMap2 = c1405q.f4326c;
                String str5 = c1405q.f4325b;
                C1410v c1410v = (C1410v) c1405q.f4324a;
                C8541r.m11034b(objM29616a);
                companion = companion3;
                this = c1410v;
                objM30074a = objM29616a;
                linkedHashMap = linkedHashMap2;
                str = str5;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (FamilyMemberDetailsResponse.Companion) c1405q.f4324a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            return companion2.toFamilyMemberDetailsResponse(c23313f);
        }
        C8541r.m11034b(objM29616a);
        linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("email", str2);
        if (z11) {
            if (str4 != null) {
                linkedHashMap.put("membershipStatus", str4);
            }
            linkedHashMap.put("isResend", "true");
        } else if (str3 != null) {
            linkedHashMap.put("verificationToken", str3);
        }
        linkedHashMap.put("hasAskToBuyEnabled", String.valueOf(z10));
        companion = FamilyMemberDetailsResponse.INSTANCE;
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        c1405q.f4324a = this;
        c1405q.f4325b = str;
        c1405q.f4326c = linkedHashMap;
        c1405q.f4327d = companion;
        c1405q.f4330g = 1;
        objM30074a = C23721e.m30074a(aVar, "sendInvitation", null, c1405q);
        if (objM30074a != enumC18475a) {
        }
        return enumC18475a;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(linkedHashMap), C1711b.f5563b, "getBytes(...)", aVar2);
        c1405q.f4324a = companion;
        c1405q.f4325b = null;
        c1405q.f4326c = null;
        c1405q.f4327d = null;
        c1405q.f4330g = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1405q);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyMemberDetailsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: s */
    public final Object m2407s(String str, String str2, String str3, String str4, AbstractC18775c abstractC18775c) throws Exception {
        C1406r c1406r;
        Map mapM14324s;
        ICloudBaseResponse.Companion companion;
        ICloudBaseResponse.Companion companion2;
        if (abstractC18775c instanceof C1406r) {
            c1406r = (C1406r) abstractC18775c;
            int i10 = c1406r.f4337g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1406r.f4337g = i10 - Integer.MIN_VALUE;
            } else {
                c1406r = new C1406r(this, abstractC18775c);
            }
        } else {
            c1406r = new C1406r(this, abstractC18775c);
        }
        Object objM30074a = c1406r.f4335e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1406r.f4337g;
        if (i11 == 0) {
            C8541r.m11034b(objM30074a);
            mapM14324s = C10056H.m14324s(new Pair("tc-email", str2), new Pair("tos-versions", str3), new Pair("organizer-storefront", str4));
            companion = ICloudBaseResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1406r.f4331a = this;
            c1406r.f4332b = str;
            c1406r.f4333c = mapM14324s;
            c1406r.f4334d = companion;
            c1406r.f4337g = 1;
            objM30074a = C23721e.m30074a(aVar, "sendTOS", null, c1406r);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            ICloudBaseResponse.Companion companion3 = c1406r.f4334d;
            Map map = (Map) c1406r.f4333c;
            String str5 = c1406r.f4332b;
            C1410v c1410v = (C1410v) c1406r.f4331a;
            C8541r.m11034b(objM30074a);
            companion = companion3;
            this = c1410v;
            mapM14324s = map;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ICloudBaseResponse.Companion) c1406r.f4331a;
            C8541r.m11034b(objM30074a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM30074a;
        C1878n.m3126i(c23313f);
        return companion2.toICloudBaseResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(mapM14324s), C1711b.f5563b, "getBytes(...)", aVar2);
        c1406r.f4331a = companion;
        c1406r.f4332b = null;
        c1406r.f4333c = null;
        c1406r.f4334d = null;
        c1406r.f4337g = 2;
        objM30074a = AbstractC23310c.m29616a(c23309bM2624d, c1406r);
        if (objM30074a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM30074a;
            C1878n.m3126i(c23313f2);
            return companion2.toICloudBaseResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: t */
    public final Object m2408t(String str, String str2, AbstractC18775c abstractC18775c) throws Exception {
        C1407s c1407s;
        String str3;
        FamilyMemberDetailsResponse.Companion companion;
        FamilyMemberDetailsResponse.Companion companion2;
        if (abstractC18775c instanceof C1407s) {
            c1407s = (C1407s) abstractC18775c;
            int i10 = c1407s.f4343f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1407s.f4343f = i10 - Integer.MIN_VALUE;
            } else {
                c1407s = new C1407s(this, abstractC18775c);
            }
        } else {
            c1407s = new C1407s(this, abstractC18775c);
        }
        Object objM29616a = c1407s.f4341d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1407s.f4343f;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
            FamilyMemberDetailsResponse.Companion companion3 = FamilyMemberDetailsResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1407s.f4338a = str;
            c1407s.f4339b = str2;
            c1407s.f4340c = companion3;
            c1407s.f4343f = 1;
            Object objM30074a = C23721e.m30074a(aVar, "updateFamilyMember", null, c1407s);
            if (objM30074a != enumC18475a) {
                str3 = str2;
                companion = companion3;
                objM29616a = objM30074a;
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion4 = c1407s.f4340c;
            String str4 = c1407s.f4339b;
            String str5 = (String) c1407s.f4338a;
            C8541r.m11034b(objM29616a);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) c1407s.f4338a;
            C8541r.m11034b(objM29616a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM29616a;
        C1878n.m3126i(c23313f);
        return companion2.toFamilyMemberDetailsResponse(c23313f);
        String str6 = str3;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM29616a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        C23309b c23309bM2624d = C1521c.m2624d(str6, C1711b.f5563b, "getBytes(...)", aVar2);
        c1407s.f4338a = companion;
        c1407s.f4339b = null;
        c1407s.f4340c = null;
        c1407s.f4343f = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1407s);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toFamilyMemberDetailsResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public final Object m2409u(String str, String str2, String str3, AbstractC18775c abstractC18775c) throws Exception {
        C1408t c1408t;
        Map mapM14324s;
        AppleIdValidityResponse.Companion companion;
        AppleIdValidityResponse.Companion companion2;
        if (abstractC18775c instanceof C1408t) {
            c1408t = (C1408t) abstractC18775c;
            int i10 = c1408t.f4350g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1408t.f4350g = i10 - Integer.MIN_VALUE;
            } else {
                c1408t = new C1408t(this, abstractC18775c);
            }
        } else {
            c1408t = new C1408t(this, abstractC18775c);
        }
        Object objM30074a = c1408t.f4348e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1408t.f4350g;
        if (i11 == 0) {
            C8541r.m11034b(objM30074a);
            mapM14324s = C10056H.m14324s(new Pair("appleId", str2), new Pair("password", str3));
            companion = AppleIdValidityResponse.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            c1408t.f4344a = this;
            c1408t.f4345b = str;
            c1408t.f4346c = mapM14324s;
            c1408t.f4347d = companion;
            c1408t.f4350g = 1;
            objM30074a = C23721e.m30074a(aVar, "validateAppleID", null, c1408t);
            if (objM30074a != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            AppleIdValidityResponse.Companion companion3 = c1408t.f4347d;
            Map map = (Map) c1408t.f4346c;
            String str4 = c1408t.f4345b;
            C1410v c1410v = (C1410v) c1408t.f4344a;
            C8541r.m11034b(objM30074a);
            companion = companion3;
            this = c1410v;
            mapM14324s = map;
            str = str4;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (AppleIdValidityResponse.Companion) c1408t.f4344a;
            C8541r.m11034b(objM30074a);
        }
        C23313f<? extends Response> c23313f = (C23313f) objM30074a;
        C1878n.m3126i(c23313f);
        return companion2.toAppleIdValidityResponse(c23313f);
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) objM30074a;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(mapM14324s), C1711b.f5563b, "getBytes(...)", aVar2);
        c1408t.f4344a = companion;
        c1408t.f4345b = null;
        c1408t.f4346c = null;
        c1408t.f4347d = null;
        c1408t.f4350g = 2;
        objM30074a = AbstractC23310c.m29616a(c23309bM2624d, c1408t);
        if (objM30074a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM30074a;
            C1878n.m3126i(c23313f2);
            return companion2.toAppleIdValidityResponse(c23313f2);
        }
        return enumC18475a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX INFO: renamed from: v */
    public final Object m2410v(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, AbstractC18775c abstractC18775c) throws Exception {
        C1409u c1409u;
        LinkedHashMap linkedHashMap;
        VerifyCVVResponse.Companion companion;
        Object obj;
        String str9;
        VerifyCVVResponse.Companion companion2;
        C1410v c1410v = this;
        if (abstractC18775c instanceof C1409u) {
            c1409u = (C1409u) abstractC18775c;
            int i10 = c1409u.f4357g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1409u.f4357g = i10 - Integer.MIN_VALUE;
            } else {
                c1409u = new C1409u(c1410v, abstractC18775c);
            }
        } else {
            c1409u = new C1409u(c1410v, abstractC18775c);
        }
        Object objM29616a = c1409u.f4355e;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c1409u.f4357g;
        if (i11 != 0) {
            if (i11 == 1) {
                VerifyCVVResponse.Companion companion3 = c1409u.f4354d;
                LinkedHashMap linkedHashMap2 = c1409u.f4353c;
                str9 = c1409u.f4352b;
                C1410v c1410v2 = (C1410v) c1409u.f4351a;
                C8541r.m11034b(objM29616a);
                companion = companion3;
                c1410v = c1410v2;
                obj = objM29616a;
                linkedHashMap = linkedHashMap2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (VerifyCVVResponse.Companion) c1409u.f4351a;
                C8541r.m11034b(objM29616a);
            }
            C23313f<? extends Response> c23313f = (C23313f) objM29616a;
            C1878n.m3126i(c23313f);
            return companion2.toVerifyCVVResponse(c23313f);
        }
        C8541r.m11034b(objM29616a);
        linkedHashMap = new LinkedHashMap();
        if (str2 != null) {
            linkedHashMap.put("creditCardId", str2);
        }
        if (str3 != null) {
            linkedHashMap.put("creditCardLastFourDigits", str3);
        }
        if (str4 != null) {
            linkedHashMap.put("securityCode", str4);
        }
        if (str5 != null) {
            linkedHashMap.put("billingType", str5);
        }
        if (str6 != null) {
            linkedHashMap.put("verificationType", str6);
        }
        if (str7 != null) {
            linkedHashMap.put("smsSessionID", str7);
        }
        if (str8 != null) {
            linkedHashMap.put("liteSMSSessionID", str8);
        }
        companion = VerifyCVVResponse.INSTANCE;
        AbstractC23310c.a aVar = new AbstractC23310c.a();
        c1409u.f4351a = c1410v;
        c1409u.f4352b = str;
        c1409u.f4353c = linkedHashMap;
        c1409u.f4354d = companion;
        c1409u.f4357g = 1;
        Object objM30074a = C23721e.m30074a(aVar, "verifyCVV", null, c1409u);
        if (objM30074a != enumC18475a) {
            obj = objM30074a;
            str9 = str;
        }
        return enumC18475a;
        AbstractC23310c.a aVar2 = (AbstractC23310c.a) obj;
        aVar2.m29622e(Request.Method.POST);
        C23721e.m30077d(aVar2, str9);
        aVar2.m29620c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        c1410v.getClass();
        C23309b c23309bM2624d = C1521c.m2624d(m2389p(linkedHashMap), C1711b.f5563b, "getBytes(...)", aVar2);
        c1409u.f4351a = companion;
        c1409u.f4352b = null;
        c1409u.f4353c = null;
        c1409u.f4354d = null;
        c1409u.f4357g = 2;
        objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c1409u);
        if (objM29616a != enumC18475a) {
            companion2 = companion;
            C23313f<? extends Response> c23313f2 = (C23313f) objM29616a;
            C1878n.m3126i(c23313f2);
            return companion2.toVerifyCVVResponse(c23313f2);
        }
        return enumC18475a;
    }
}
