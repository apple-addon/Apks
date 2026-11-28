package Fb;

import G4.C1135c;
import Gj.C1150b;
import com.apple.android.music.storeapi.model.responses.icloud.AcceptFamilyInvitationResponse;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdAvailabilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.CheckICloudMemberResponse;
import com.apple.android.music.storeapi.model.responses.icloud.CreateChildAccountResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyEligibilityResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyMemberDetailsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.FamilyResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ITunesAccountPaymentInfoResponse;
import com.apple.android.music.storeapi.model.responses.icloud.LeaveFamilyResponse;
import com.apple.android.music.storeapi.model.responses.icloud.ParentConsentTermsConditionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.SecurityQuestionsResponse;
import com.apple.android.music.storeapi.model.responses.icloud.VerifyCVVResponse;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.google.android.exoplayer2.C;
import com.google.gson.Gson;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import p042bi.G;
import p042bi.H;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f4339a = new v();

    public static String p(Map map) {
        String json = new Gson().toJson(map);
        kotlin.jvm.internal.l.f(json, "toJson(...)");
        return json;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, String str2, String str3, String str4, p150gi.c cVar) throws Exception {
        a aVar;
        Map mapS;
        AcceptFamilyInvitationResponse.Companion companion;
        AcceptFamilyInvitationResponse.Companion companion2;
        if (cVar instanceof a) {
            aVar = (a) cVar;
            int i10 = aVar.f4213g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f4213g = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, cVar);
            }
        } else {
            aVar = new a(this, cVar);
        }
        Object objA = aVar.f4211e;
        p129fi.a aVar2 = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f4213g;
        if (i11 == 0) {
            p020ai.r.b(objA);
            mapS = H.s(new Pair("invitationCode", str2), new Pair("appleIdForPurchases", str3), new Pair("passwordToken", str4));
            companion = AcceptFamilyInvitationResponse.INSTANCE;
            tb.c.a aVar3 = new tb.c.a();
            aVar.f4207a = this;
            aVar.f4208b = str;
            aVar.f4209c = mapS;
            aVar.f4210d = companion;
            aVar.f4213g = 1;
            objA = p438vb.e.a(aVar3, "acceptInvitation", null, aVar);
            if (objA != aVar2) {
            }
            return aVar2;
        }
        if (i11 == 1) {
            AcceptFamilyInvitationResponse.Companion companion3 = aVar.f4210d;
            Map map = (Map) aVar.f4209c;
            String str5 = aVar.f4208b;
            v vVar = (v) aVar.f4207a;
            p020ai.r.b(objA);
            companion = companion3;
            this = vVar;
            mapS = map;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (AcceptFamilyInvitationResponse.Companion) aVar.f4207a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toAcceptFamilyInvitationResponse(fVar);
        tb.c.a aVar4 = (tb.c.a) objA;
        aVar4.e(Request.Method.POST);
        p438vb.e.d(aVar4, str);
        aVar4.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(mapS), C1150b.f5517b, "getBytes(...)", aVar4);
        aVar.f4207a = companion;
        aVar.f4208b = null;
        aVar.f4209c = null;
        aVar.f4210d = null;
        aVar.f4213g = 2;
        objA = p400tb.c.a(bVarD, aVar);
        if (objA != aVar2) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toAcceptFamilyInvitationResponse(fVar2);
        }
        return aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, p150gi.c cVar) throws Exception {
        b bVar;
        LinkedHashMap linkedHashMap;
        FamilyMemberDetailsResponse.Companion companion;
        Object objA;
        FamilyMemberDetailsResponse.Companion companion2;
        if (cVar instanceof b) {
            bVar = (b) cVar;
            int i10 = bVar.f4220g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f4220g = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, cVar);
            }
        } else {
            bVar = new b(this, cVar);
        }
        Object objA2 = bVar.f4218e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f4220g;
        if (i11 != 0) {
            if (i11 == 1) {
                FamilyMemberDetailsResponse.Companion companion3 = bVar.f4217d;
                LinkedHashMap linkedHashMap2 = bVar.f4216c;
                String str7 = bVar.f4215b;
                v vVar = (v) bVar.f4214a;
                p020ai.r.b(objA2);
                companion = companion3;
                this = vVar;
                objA = objA2;
                linkedHashMap = linkedHashMap2;
                str = str7;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (FamilyMemberDetailsResponse.Companion) bVar.f4214a;
                p020ai.r.b(objA2);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA2;
            H1.n.i(fVar);
            return companion2.toFamilyMemberDetailsResponse(fVar);
        }
        p020ai.r.b(objA2);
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
        tb.c.a aVar2 = new tb.c.a();
        bVar.f4214a = this;
        bVar.f4215b = str;
        bVar.f4216c = linkedHashMap;
        bVar.f4217d = companion;
        bVar.f4220g = 1;
        objA = p438vb.e.a(aVar2, "addFamilyMember", null, bVar);
        if (objA != aVar) {
        }
        return aVar;
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(linkedHashMap), C1150b.f5517b, "getBytes(...)", aVar3);
        bVar.f4214a = companion;
        bVar.f4215b = null;
        bVar.f4216c = null;
        bVar.f4217d = null;
        bVar.f4220g = 2;
        objA2 = p400tb.c.a(bVarD, bVar);
        if (objA2 != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA2;
            H1.n.i(fVar2);
            return companion2.toFamilyMemberDetailsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, p150gi.c cVar) throws Exception {
        c cVar2;
        Map mapO;
        FamilyMemberDetailsResponse.Companion companion;
        Object objA;
        FamilyMemberDetailsResponse.Companion companion2;
        if (cVar instanceof c) {
            cVar2 = (c) cVar;
            int i10 = cVar2.f4227g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f4227g = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new c(this, cVar);
            }
        } else {
            cVar2 = new c(this, cVar);
        }
        Object obj = cVar2.f4225e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar2.f4227g;
        if (i11 == 0) {
            p020ai.r.b(obj);
            mapO = G.o(new Pair("email", str2));
            companion = FamilyMemberDetailsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            cVar2.f4221a = this;
            cVar2.f4222b = str;
            cVar2.f4223c = mapO;
            cVar2.f4224d = companion;
            cVar2.f4227g = 1;
            objA = p438vb.e.a(aVar2, "cancelInvitation", null, cVar2);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion3 = cVar2.f4224d;
            Map map = cVar2.f4223c;
            String str3 = cVar2.f4222b;
            v vVar = (v) cVar2.f4221a;
            p020ai.r.b(obj);
            companion = companion3;
            this = vVar;
            objA = obj;
            mapO = map;
            str = str3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) cVar2.f4221a;
            p020ai.r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion2.toFamilyMemberDetailsResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(mapO), C1150b.f5517b, "getBytes(...)", aVar3);
        cVar2.f4221a = companion;
        cVar2.f4222b = null;
        cVar2.f4223c = null;
        cVar2.f4224d = null;
        cVar2.f4227g = 2;
        Object objA2 = p400tb.c.a(bVarD, cVar2);
        if (objA2 != aVar) {
            FamilyMemberDetailsResponse.Companion companion4 = companion;
            obj = objA2;
            companion2 = companion4;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) obj;
            H1.n.i(fVar2);
            return companion2.toFamilyMemberDetailsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, String str2, String str3, String str4, String str5, p150gi.c cVar) throws Exception {
        d dVar;
        AppleIdAvailabilityResponse.Companion companion;
        StringBuilder sb2;
        AppleIdAvailabilityResponse.Companion companion2;
        if (cVar instanceof d) {
            dVar = (d) cVar;
            int i10 = dVar.f4233f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f4233f = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(this, cVar);
            }
        } else {
            dVar = new d(this, cVar);
        }
        Object objA = dVar.f4231d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = dVar.f4233f;
        if (i11 != 0) {
            if (i11 == 1) {
                AppleIdAvailabilityResponse.Companion companion3 = dVar.f4230c;
                sb2 = dVar.f4229b;
                String str6 = (String) dVar.f4228a;
                p020ai.r.b(objA);
                companion = companion3;
                str = str6;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (AppleIdAvailabilityResponse.Companion) dVar.f4228a;
                p020ai.r.b(objA);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA;
            H1.n.i(fVar);
            return companion2.toAppleIdAvailabilityResponse(fVar);
        }
        p020ai.r.b(objA);
        StringBuilder sb3 = new StringBuilder();
        if (str2 != null) {
            sb3.append("appleId=");
            sb3.append(URLEncoder.encode(str2, C.UTF8_NAME));
        }
        if (str3 != null) {
            sb3.append("&firstName=");
            sb3.append(URLEncoder.encode(str3, C.UTF8_NAME));
        }
        if (str4 != null) {
            sb3.append("&lastName=");
            sb3.append(URLEncoder.encode(str4, C.UTF8_NAME));
        }
        if (str5 != null) {
            sb3.append("&password=");
            sb3.append(URLEncoder.encode(str5, C.UTF8_NAME));
        }
        companion = AppleIdAvailabilityResponse.INSTANCE;
        tb.c.a aVar2 = new tb.c.a();
        dVar.f4228a = str;
        dVar.f4229b = sb3;
        dVar.f4230c = companion;
        dVar.f4233f = 1;
        Object objA2 = p438vb.e.a(aVar2, "checkAppleIdAvailability", str2, dVar);
        if (objA2 != aVar) {
            sb2 = sb3;
            objA = objA2;
        }
        return aVar;
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeForm);
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        p400tb.b bVarD = C1135c.d(string, C1150b.f5517b, "getBytes(...)", aVar3);
        dVar.f4228a = companion;
        dVar.f4229b = null;
        dVar.f4230c = null;
        dVar.f4233f = 2;
        objA = p400tb.c.a(bVarD, dVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toAppleIdAvailabilityResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, p150gi.c cVar) throws Exception {
        e eVar;
        FamilyEligibilityResponse.Companion companion;
        FamilyEligibilityResponse.Companion companion2;
        if (cVar instanceof e) {
            eVar = (e) cVar;
            int i10 = eVar.f4238e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f4238e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(this, cVar);
            }
        } else {
            eVar = new e(this, cVar);
        }
        Object objA = eVar.f4236c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f4238e;
        if (i11 == 0) {
            p020ai.r.b(objA);
            FamilyEligibilityResponse.Companion companion3 = FamilyEligibilityResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            eVar.f4234a = str;
            eVar.f4235b = companion3;
            eVar.f4238e = 1;
            Object objA2 = p438vb.e.a(aVar2, "checkEligibility", null, eVar);
            if (objA2 != aVar) {
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            FamilyEligibilityResponse.Companion companion4 = eVar.f4235b;
            String str2 = (String) eVar.f4234a;
            p020ai.r.b(objA);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyEligibilityResponse.Companion) eVar.f4234a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toFamilyEligibilityResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.GET);
        p438vb.e.d(aVar3, str);
        p400tb.b bVarA = aVar3.a();
        eVar.f4234a = companion;
        eVar.f4235b = null;
        eVar.f4238e = 2;
        objA = p400tb.c.a(bVarA, eVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toFamilyEligibilityResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, String str2, p150gi.c cVar) throws Exception {
        f fVar;
        String str3;
        CheckICloudMemberResponse.Companion companion;
        CheckICloudMemberResponse.Companion companion2;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f4244f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f4244f = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object objA = fVar.f4242d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = fVar.f4244f;
        if (i11 == 0) {
            p020ai.r.b(objA);
            CheckICloudMemberResponse.Companion companion3 = CheckICloudMemberResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            fVar.f4239a = str;
            fVar.f4240b = str2;
            fVar.f4241c = companion3;
            fVar.f4244f = 1;
            Object objA2 = p438vb.e.a(aVar2, "checkiCloudMember", null, fVar);
            if (objA2 != aVar) {
                str3 = str2;
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            CheckICloudMemberResponse.Companion companion4 = fVar.f4241c;
            String str4 = fVar.f4240b;
            String str5 = (String) fVar.f4239a;
            p020ai.r.b(objA);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (CheckICloudMemberResponse.Companion) fVar.f4239a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
        H1.n.i(fVar2);
        return companion2.toCheckICloudMemberResponse(fVar2);
        String str6 = str3;
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.GET);
        p438vb.e.d(aVar3, str);
        aVar3.g("email-address", str6);
        p400tb.b bVarA = aVar3.a();
        fVar.f4239a = companion;
        fVar.f4240b = null;
        fVar.f4241c = null;
        fVar.f4244f = 2;
        objA = p400tb.c.a(bVarA, fVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar3 = (p400tb.f) objA;
            H1.n.i(fVar3);
            return companion2.toCheckICloudMemberResponse(fVar3);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(String str, String str2, p150gi.c cVar) throws Exception {
        g gVar;
        String str3;
        CreateChildAccountResponse.Companion companion;
        CreateChildAccountResponse.Companion companion2;
        if (cVar instanceof g) {
            gVar = (g) cVar;
            int i10 = gVar.f4250f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f4250f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(this, cVar);
            }
        } else {
            gVar = new g(this, cVar);
        }
        Object objA = gVar.f4248d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f4250f;
        if (i11 == 0) {
            p020ai.r.b(objA);
            CreateChildAccountResponse.Companion companion3 = CreateChildAccountResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            gVar.f4245a = str;
            gVar.f4246b = str2;
            gVar.f4247c = companion3;
            gVar.f4250f = 1;
            Object objA2 = p438vb.e.a(aVar2, "createChildAccount", null, gVar);
            if (objA2 != aVar) {
                str3 = str2;
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            CreateChildAccountResponse.Companion companion4 = gVar.f4247c;
            String str4 = gVar.f4246b;
            String str5 = (String) gVar.f4245a;
            p020ai.r.b(objA);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (CreateChildAccountResponse.Companion) gVar.f4245a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toCreateChildAccountResponse(fVar);
        String str6 = str3;
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        p400tb.b bVarD = C1135c.d(str6, C1150b.f5517b, "getBytes(...)", aVar3);
        gVar.f4245a = companion;
        gVar.f4246b = null;
        gVar.f4247c = null;
        gVar.f4250f = 2;
        objA = p400tb.c.a(bVarD, gVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toCreateChildAccountResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, p150gi.c cVar) throws Exception {
        h hVar;
        FamilyResponse.Companion companion;
        FamilyResponse.Companion companion2;
        if (cVar instanceof h) {
            hVar = (h) cVar;
            int i10 = hVar.f4255e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f4255e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(this, cVar);
            }
        } else {
            hVar = new h(this, cVar);
        }
        Object objA = hVar.f4253c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = hVar.f4255e;
        if (i11 == 0) {
            p020ai.r.b(objA);
            FamilyResponse.Companion companion3 = FamilyResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            hVar.f4251a = str;
            hVar.f4252b = companion3;
            hVar.f4255e = 1;
            Object objA2 = p438vb.e.a(aVar2, "createFamilyIfEligible", null, hVar);
            if (objA2 != aVar) {
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            FamilyResponse.Companion companion4 = hVar.f4252b;
            String str2 = (String) hVar.f4251a;
            p020ai.r.b(objA);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyResponse.Companion) hVar.f4251a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toFamilyResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.GET);
        p438vb.e.d(aVar3, str);
        p400tb.b bVarA = aVar3.a();
        hVar.f4251a = companion;
        hVar.f4252b = null;
        hVar.f4255e = 2;
        objA = p400tb.c.a(bVarA, hVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toFamilyResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, String str2, p150gi.c cVar) throws Exception {
        i iVar;
        Map mapO;
        ICloudBaseResponse.Companion companion;
        Object objA;
        ICloudBaseResponse.Companion companion2;
        if (cVar instanceof i) {
            iVar = (i) cVar;
            int i10 = iVar.f4262g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f4262g = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, cVar);
            }
        } else {
            iVar = new i(this, cVar);
        }
        Object obj = iVar.f4260e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f4262g;
        if (i11 == 0) {
            p020ai.r.b(obj);
            mapO = G.o(new Pair("invitationCode", str2));
            companion = ICloudBaseResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            iVar.f4256a = this;
            iVar.f4257b = str;
            iVar.f4258c = mapO;
            iVar.f4259d = companion;
            iVar.f4262g = 1;
            objA = p438vb.e.a(aVar2, "rejectInvitation", null, iVar);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            ICloudBaseResponse.Companion companion3 = iVar.f4259d;
            Map map = iVar.f4258c;
            String str3 = iVar.f4257b;
            v vVar = (v) iVar.f4256a;
            p020ai.r.b(obj);
            companion = companion3;
            this = vVar;
            objA = obj;
            mapO = map;
            str = str3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ICloudBaseResponse.Companion) iVar.f4256a;
            p020ai.r.b(obj);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) obj;
        H1.n.i(fVar);
        return companion2.toICloudBaseResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(mapO), C1150b.f5517b, "getBytes(...)", aVar3);
        iVar.f4256a = companion;
        iVar.f4257b = null;
        iVar.f4258c = null;
        iVar.f4259d = null;
        iVar.f4262g = 2;
        Object objA2 = p400tb.c.a(bVarD, iVar);
        if (objA2 != aVar) {
            ICloudBaseResponse.Companion companion4 = companion;
            obj = objA2;
            companion2 = companion4;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) obj;
            H1.n.i(fVar2);
            return companion2.toICloudBaseResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, p150gi.c cVar) throws Exception {
        j jVar;
        SecurityQuestionsResponse.Companion companion;
        SecurityQuestionsResponse.Companion companion2;
        if (cVar instanceof j) {
            jVar = (j) cVar;
            int i10 = jVar.f4267e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f4267e = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(this, cVar);
            }
        } else {
            jVar = new j(this, cVar);
        }
        Object objA = jVar.f4265c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f4267e;
        if (i11 == 0) {
            p020ai.r.b(objA);
            SecurityQuestionsResponse.Companion companion3 = SecurityQuestionsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            jVar.f4263a = str;
            jVar.f4264b = companion3;
            jVar.f4267e = 1;
            Object objA2 = p438vb.e.a(aVar2, "childSecurityQuestions", null, jVar);
            if (objA2 != aVar) {
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            SecurityQuestionsResponse.Companion companion4 = jVar.f4264b;
            String str2 = (String) jVar.f4263a;
            p020ai.r.b(objA);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (SecurityQuestionsResponse.Companion) jVar.f4263a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toSecurityQuestionsResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.GET);
        p438vb.e.d(aVar3, str);
        p400tb.b bVarA = aVar3.a();
        jVar.f4263a = companion;
        jVar.f4264b = null;
        jVar.f4267e = 2;
        objA = p400tb.c.a(bVarA, jVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toSecurityQuestionsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cb, code lost:
    
        if (r5 == r10) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r6, java.lang.String r7, java.lang.String r8, java.util.Map r9, p150gi.c r10) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Fb.v.k(java.lang.String, java.lang.String, java.lang.String, java.util.Map, gi.c):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, p150gi.c cVar) throws Exception {
        l lVar;
        FamilyMemberDetailsResponse.Companion companion;
        FamilyMemberDetailsResponse.Companion companion2;
        if (cVar instanceof l) {
            lVar = (l) cVar;
            int i10 = lVar.f4279e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lVar.f4279e = i10 - Integer.MIN_VALUE;
            } else {
                lVar = new l(this, cVar);
            }
        } else {
            lVar = new l(this, cVar);
        }
        Object objA = lVar.f4277c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = lVar.f4279e;
        if (i11 == 0) {
            p020ai.r.b(objA);
            FamilyMemberDetailsResponse.Companion companion3 = FamilyMemberDetailsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            lVar.f4275a = str;
            lVar.f4276b = companion3;
            lVar.f4279e = 1;
            Object objA2 = p438vb.e.a(aVar2, "getFamilyMemberDetails", null, lVar);
            if (objA2 != aVar) {
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion4 = lVar.f4276b;
            String str2 = (String) lVar.f4275a;
            p020ai.r.b(objA);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) lVar.f4275a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toFamilyMemberDetailsResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.GET);
        p438vb.e.d(aVar3, str);
        p400tb.b bVarA = aVar3.a();
        lVar.f4275a = companion;
        lVar.f4276b = null;
        lVar.f4279e = 2;
        objA = p400tb.c.a(bVarA, lVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toFamilyMemberDetailsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(String str, String str2, p150gi.c cVar) throws Exception {
        m mVar;
        String str3;
        ParentConsentTermsConditionsResponse.Companion companion;
        ParentConsentTermsConditionsResponse.Companion companion2;
        if (cVar instanceof m) {
            mVar = (m) cVar;
            int i10 = mVar.f4285f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mVar.f4285f = i10 - Integer.MIN_VALUE;
            } else {
                mVar = new m(this, cVar);
            }
        } else {
            mVar = new m(this, cVar);
        }
        Object objA = mVar.f4283d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = mVar.f4285f;
        if (i11 == 0) {
            p020ai.r.b(objA);
            ParentConsentTermsConditionsResponse.Companion companion3 = ParentConsentTermsConditionsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            mVar.f4280a = str;
            mVar.f4281b = str2;
            mVar.f4282c = companion3;
            mVar.f4285f = 1;
            Object objA2 = p438vb.e.a(aVar2, "getParentalConsentTerms", null, mVar);
            if (objA2 != aVar) {
                str3 = str2;
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            ParentConsentTermsConditionsResponse.Companion companion4 = mVar.f4282c;
            String str4 = mVar.f4281b;
            String str5 = (String) mVar.f4280a;
            p020ai.r.b(objA);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ParentConsentTermsConditionsResponse.Companion) mVar.f4280a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toParentConsentTermsConditionsResponse(fVar);
        String str6 = str3;
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        p400tb.b bVarD = C1135c.d(str6, C1150b.f5517b, "getBytes(...)", aVar3);
        mVar.f4280a = companion;
        mVar.f4281b = null;
        mVar.f4282c = null;
        mVar.f4285f = 2;
        objA = p400tb.c.a(bVarD, mVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toParentConsentTermsConditionsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(String str, long j10, boolean z10, String str2, p150gi.c cVar) throws Exception {
        n nVar;
        LinkedHashMap linkedHashMap;
        ITunesAccountPaymentInfoResponse.Companion companion;
        Object objA;
        ITunesAccountPaymentInfoResponse.Companion companion2;
        if (cVar instanceof n) {
            nVar = (n) cVar;
            int i10 = nVar.f4292g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                nVar.f4292g = i10 - Integer.MIN_VALUE;
            } else {
                nVar = new n(this, cVar);
            }
        } else {
            nVar = new n(this, cVar);
        }
        Object objA2 = nVar.f4290e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = nVar.f4292g;
        if (i11 == 0) {
            p020ai.r.b(objA2);
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("organizerDSID", String.valueOf(j10));
            linkedHashMap.put("hasSharableMusicSub", String.valueOf(z10));
            if (str2 != null) {
                linkedHashMap.put("userAction", str2);
            }
            companion = ITunesAccountPaymentInfoResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            nVar.f4286a = this;
            nVar.f4287b = str;
            nVar.f4288c = linkedHashMap;
            nVar.f4289d = companion;
            nVar.f4292g = 1;
            objA = p438vb.e.a(aVar2, "getiTunesAccountPaymentInfo", null, nVar);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            ITunesAccountPaymentInfoResponse.Companion companion3 = nVar.f4289d;
            LinkedHashMap linkedHashMap2 = nVar.f4288c;
            String str3 = nVar.f4287b;
            v vVar = (v) nVar.f4286a;
            p020ai.r.b(objA2);
            companion = companion3;
            this = vVar;
            objA = objA2;
            linkedHashMap = linkedHashMap2;
            str = str3;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ITunesAccountPaymentInfoResponse.Companion) nVar.f4286a;
            p020ai.r.b(objA2);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA2;
        H1.n.i(fVar);
        return companion2.toITunesAccountPaymentInfoResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(linkedHashMap), C1150b.f5517b, "getBytes(...)", aVar3);
        nVar.f4286a = companion;
        nVar.f4287b = null;
        nVar.f4288c = null;
        nVar.f4289d = null;
        nVar.f4292g = 2;
        objA2 = p400tb.c.a(bVarD, nVar);
        if (objA2 != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA2;
            H1.n.i(fVar2);
            return companion2.toITunesAccountPaymentInfoResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, p150gi.c cVar) throws Exception {
        o oVar;
        LeaveFamilyResponse.Companion companion;
        LeaveFamilyResponse.Companion companion2;
        if (cVar instanceof o) {
            oVar = (o) cVar;
            int i10 = oVar.f4297e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                oVar.f4297e = i10 - Integer.MIN_VALUE;
            } else {
                oVar = new o(this, cVar);
            }
        } else {
            oVar = new o(this, cVar);
        }
        Object objA = oVar.f4295c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = oVar.f4297e;
        if (i11 == 0) {
            p020ai.r.b(objA);
            LeaveFamilyResponse.Companion companion3 = LeaveFamilyResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            oVar.f4293a = str;
            oVar.f4294b = companion3;
            oVar.f4297e = 1;
            Object objA2 = p438vb.e.a(aVar2, "leaveFamily", null, oVar);
            if (objA2 != aVar) {
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            LeaveFamilyResponse.Companion companion4 = oVar.f4294b;
            String str2 = (String) oVar.f4293a;
            p020ai.r.b(objA);
            companion = companion4;
            str = str2;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (LeaveFamilyResponse.Companion) oVar.f4293a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toLeaveFamilyResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.GET);
        p438vb.e.d(aVar3, str);
        p400tb.b bVarA = aVar3.a();
        oVar.f4293a = companion;
        oVar.f4294b = null;
        oVar.f4297e = 2;
        objA = p400tb.c.a(bVarA, oVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toLeaveFamilyResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(long j10, p150gi.c cVar, String str) throws Exception {
        p pVar;
        Map mapA;
        FamilyMemberDetailsResponse.Companion companion;
        FamilyMemberDetailsResponse.Companion companion2;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f4304g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f4304g = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(this, cVar);
            }
        } else {
            pVar = new p(this, cVar);
        }
        Object objA = pVar.f4302e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = pVar.f4304g;
        if (i11 == 0) {
            p020ai.r.b(objA);
            mapA = F9.d.a(AccountProperties.DSID, String.valueOf(j10));
            companion = FamilyMemberDetailsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            pVar.f4298a = this;
            pVar.f4299b = str;
            pVar.f4300c = mapA;
            pVar.f4301d = companion;
            pVar.f4304g = 1;
            objA = p438vb.e.a(aVar2, "removeFamilyMember", null, pVar);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion3 = pVar.f4301d;
            mapA = pVar.f4300c;
            str = pVar.f4299b;
            v vVar = (v) pVar.f4298a;
            p020ai.r.b(objA);
            companion = companion3;
            this = vVar;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) pVar.f4298a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toFamilyMemberDetailsResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(mapA), C1150b.f5517b, "getBytes(...)", aVar3);
        pVar.f4298a = companion;
        pVar.f4299b = null;
        pVar.f4300c = null;
        pVar.f4301d = null;
        pVar.f4304g = 2;
        objA = p400tb.c.a(bVarD, pVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toFamilyMemberDetailsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(String str, String str2, String str3, boolean z10, boolean z11, String str4, p150gi.c cVar) throws Exception {
        q qVar;
        LinkedHashMap linkedHashMap;
        FamilyMemberDetailsResponse.Companion companion;
        Object objA;
        FamilyMemberDetailsResponse.Companion companion2;
        if (cVar instanceof q) {
            qVar = (q) cVar;
            int i10 = qVar.f4311g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                qVar.f4311g = i10 - Integer.MIN_VALUE;
            } else {
                qVar = new q(this, cVar);
            }
        } else {
            qVar = new q(this, cVar);
        }
        Object objA2 = qVar.f4309e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = qVar.f4311g;
        if (i11 != 0) {
            if (i11 == 1) {
                FamilyMemberDetailsResponse.Companion companion3 = qVar.f4308d;
                LinkedHashMap linkedHashMap2 = qVar.f4307c;
                String str5 = qVar.f4306b;
                v vVar = (v) qVar.f4305a;
                p020ai.r.b(objA2);
                companion = companion3;
                this = vVar;
                objA = objA2;
                linkedHashMap = linkedHashMap2;
                str = str5;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (FamilyMemberDetailsResponse.Companion) qVar.f4305a;
                p020ai.r.b(objA2);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA2;
            H1.n.i(fVar);
            return companion2.toFamilyMemberDetailsResponse(fVar);
        }
        p020ai.r.b(objA2);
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
        tb.c.a aVar2 = new tb.c.a();
        qVar.f4305a = this;
        qVar.f4306b = str;
        qVar.f4307c = linkedHashMap;
        qVar.f4308d = companion;
        qVar.f4311g = 1;
        objA = p438vb.e.a(aVar2, "sendInvitation", null, qVar);
        if (objA != aVar) {
        }
        return aVar;
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(linkedHashMap), C1150b.f5517b, "getBytes(...)", aVar3);
        qVar.f4305a = companion;
        qVar.f4306b = null;
        qVar.f4307c = null;
        qVar.f4308d = null;
        qVar.f4311g = 2;
        objA2 = p400tb.c.a(bVarD, qVar);
        if (objA2 != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA2;
            H1.n.i(fVar2);
            return companion2.toFamilyMemberDetailsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(String str, String str2, String str3, String str4, p150gi.c cVar) throws Exception {
        r rVar;
        Map mapS;
        ICloudBaseResponse.Companion companion;
        ICloudBaseResponse.Companion companion2;
        if (cVar instanceof r) {
            rVar = (r) cVar;
            int i10 = rVar.f4318g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rVar.f4318g = i10 - Integer.MIN_VALUE;
            } else {
                rVar = new r(this, cVar);
            }
        } else {
            rVar = new r(this, cVar);
        }
        Object objA = rVar.f4316e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = rVar.f4318g;
        if (i11 == 0) {
            p020ai.r.b(objA);
            mapS = H.s(new Pair("tc-email", str2), new Pair("tos-versions", str3), new Pair("organizer-storefront", str4));
            companion = ICloudBaseResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            rVar.f4312a = this;
            rVar.f4313b = str;
            rVar.f4314c = mapS;
            rVar.f4315d = companion;
            rVar.f4318g = 1;
            objA = p438vb.e.a(aVar2, "sendTOS", null, rVar);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            ICloudBaseResponse.Companion companion3 = rVar.f4315d;
            Map map = (Map) rVar.f4314c;
            String str5 = rVar.f4313b;
            v vVar = (v) rVar.f4312a;
            p020ai.r.b(objA);
            companion = companion3;
            this = vVar;
            mapS = map;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (ICloudBaseResponse.Companion) rVar.f4312a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toICloudBaseResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(mapS), C1150b.f5517b, "getBytes(...)", aVar3);
        rVar.f4312a = companion;
        rVar.f4313b = null;
        rVar.f4314c = null;
        rVar.f4315d = null;
        rVar.f4318g = 2;
        objA = p400tb.c.a(bVarD, rVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toICloudBaseResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(String str, String str2, p150gi.c cVar) throws Exception {
        s sVar;
        String str3;
        FamilyMemberDetailsResponse.Companion companion;
        FamilyMemberDetailsResponse.Companion companion2;
        if (cVar instanceof s) {
            sVar = (s) cVar;
            int i10 = sVar.f4324f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                sVar.f4324f = i10 - Integer.MIN_VALUE;
            } else {
                sVar = new s(this, cVar);
            }
        } else {
            sVar = new s(this, cVar);
        }
        Object objA = sVar.f4322d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = sVar.f4324f;
        if (i11 == 0) {
            p020ai.r.b(objA);
            FamilyMemberDetailsResponse.Companion companion3 = FamilyMemberDetailsResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            sVar.f4319a = str;
            sVar.f4320b = str2;
            sVar.f4321c = companion3;
            sVar.f4324f = 1;
            Object objA2 = p438vb.e.a(aVar2, "updateFamilyMember", null, sVar);
            if (objA2 != aVar) {
                str3 = str2;
                companion = companion3;
                objA = objA2;
            }
            return aVar;
        }
        if (i11 == 1) {
            FamilyMemberDetailsResponse.Companion companion4 = sVar.f4321c;
            String str4 = sVar.f4320b;
            String str5 = (String) sVar.f4319a;
            p020ai.r.b(objA);
            str3 = str4;
            companion = companion4;
            str = str5;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (FamilyMemberDetailsResponse.Companion) sVar.f4319a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toFamilyMemberDetailsResponse(fVar);
        String str6 = str3;
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        p400tb.b bVarD = C1135c.d(str6, C1150b.f5517b, "getBytes(...)", aVar3);
        sVar.f4319a = companion;
        sVar.f4320b = null;
        sVar.f4321c = null;
        sVar.f4324f = 2;
        objA = p400tb.c.a(bVarD, sVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toFamilyMemberDetailsResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(String str, String str2, String str3, p150gi.c cVar) throws Exception {
        t tVar;
        Map mapS;
        AppleIdValidityResponse.Companion companion;
        AppleIdValidityResponse.Companion companion2;
        if (cVar instanceof t) {
            tVar = (t) cVar;
            int i10 = tVar.f4331g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                tVar.f4331g = i10 - Integer.MIN_VALUE;
            } else {
                tVar = new t(this, cVar);
            }
        } else {
            tVar = new t(this, cVar);
        }
        Object objA = tVar.f4329e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = tVar.f4331g;
        if (i11 == 0) {
            p020ai.r.b(objA);
            mapS = H.s(new Pair("appleId", str2), new Pair("password", str3));
            companion = AppleIdValidityResponse.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            tVar.f4325a = this;
            tVar.f4326b = str;
            tVar.f4327c = mapS;
            tVar.f4328d = companion;
            tVar.f4331g = 1;
            objA = p438vb.e.a(aVar2, "validateAppleID", null, tVar);
            if (objA != aVar) {
            }
            return aVar;
        }
        if (i11 == 1) {
            AppleIdValidityResponse.Companion companion3 = tVar.f4328d;
            Map map = (Map) tVar.f4327c;
            String str4 = tVar.f4326b;
            v vVar = (v) tVar.f4325a;
            p020ai.r.b(objA);
            companion = companion3;
            this = vVar;
            mapS = map;
            str = str4;
        } else {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion2 = (AppleIdValidityResponse.Companion) tVar.f4325a;
            p020ai.r.b(objA);
        }
        p400tb.f<? extends Response> fVar = (p400tb.f) objA;
        H1.n.i(fVar);
        return companion2.toAppleIdValidityResponse(fVar);
        tb.c.a aVar3 = (tb.c.a) objA;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        this.getClass();
        p400tb.b bVarD = C1135c.d(p(mapS), C1150b.f5517b, "getBytes(...)", aVar3);
        tVar.f4325a = companion;
        tVar.f4326b = null;
        tVar.f4327c = null;
        tVar.f4328d = null;
        tVar.f4331g = 2;
        objA = p400tb.c.a(bVarD, tVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toAppleIdValidityResponse(fVar2);
        }
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    public final Object v(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, p150gi.c cVar) throws Exception {
        u uVar;
        LinkedHashMap linkedHashMap;
        VerifyCVVResponse.Companion companion;
        Object obj;
        String str9;
        VerifyCVVResponse.Companion companion2;
        v vVar = this;
        if (cVar instanceof u) {
            uVar = (u) cVar;
            int i10 = uVar.f4338g;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                uVar.f4338g = i10 - Integer.MIN_VALUE;
            } else {
                uVar = new u(vVar, cVar);
            }
        } else {
            uVar = new u(vVar, cVar);
        }
        Object objA = uVar.f4336e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = uVar.f4338g;
        if (i11 != 0) {
            if (i11 == 1) {
                VerifyCVVResponse.Companion companion3 = uVar.f4335d;
                LinkedHashMap linkedHashMap2 = uVar.f4334c;
                str9 = uVar.f4333b;
                v vVar2 = (v) uVar.f4332a;
                p020ai.r.b(objA);
                companion = companion3;
                vVar = vVar2;
                obj = objA;
                linkedHashMap = linkedHashMap2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                companion2 = (VerifyCVVResponse.Companion) uVar.f4332a;
                p020ai.r.b(objA);
            }
            p400tb.f<? extends Response> fVar = (p400tb.f) objA;
            H1.n.i(fVar);
            return companion2.toVerifyCVVResponse(fVar);
        }
        p020ai.r.b(objA);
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
        tb.c.a aVar2 = new tb.c.a();
        uVar.f4332a = vVar;
        uVar.f4333b = str;
        uVar.f4334c = linkedHashMap;
        uVar.f4335d = companion;
        uVar.f4338g = 1;
        Object objA2 = p438vb.e.a(aVar2, "verifyCVV", null, uVar);
        if (objA2 != aVar) {
            obj = objA2;
            str9 = str;
        }
        return aVar;
        tb.c.a aVar3 = (tb.c.a) obj;
        aVar3.e(Request.Method.POST);
        p438vb.e.d(aVar3, str9);
        aVar3.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
        vVar.getClass();
        p400tb.b bVarD = C1135c.d(p(linkedHashMap), C1150b.f5517b, "getBytes(...)", aVar3);
        uVar.f4332a = companion;
        uVar.f4333b = null;
        uVar.f4334c = null;
        uVar.f4335d = null;
        uVar.f4338g = 2;
        objA = p400tb.c.a(bVarD, uVar);
        if (objA != aVar) {
            companion2 = companion;
            p400tb.f<? extends Response> fVar2 = (p400tb.f) objA;
            H1.n.i(fVar2);
            return companion2.toVerifyCVVResponse(fVar2);
        }
        return aVar;
    }
}
