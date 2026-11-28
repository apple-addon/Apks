package p516zb;

import G4.C1135c;
import Gj.C1150b;
import Pb.e;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UpdateProfileStatus;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.gson.Gson;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.H;
import p129fi.a;
import p150gi.c;
import p400tb.b;
import p400tb.f;
import p400tb.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class q {
    public static final Object a(long j10, Continuation continuation) throws g {
        return e.b(new o(j10, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(long j10, UserProfile userProfile, c cVar) throws g {
        p pVar;
        UpdateProfileStatus.Companion companion;
        String tokenType;
        if (cVar instanceof p) {
            pVar = (p) cVar;
            int i10 = pVar.f87341c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                pVar.f87341c = i10 - Integer.MIN_VALUE;
            } else {
                pVar = new p(cVar);
            }
        } else {
            pVar = new p(cVar);
        }
        Object objA = pVar.f87340b;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = pVar.f87341c;
        if (i11 == 0) {
            r.b(objA);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            userProfile.getName();
            String name = userProfile.getName();
            if (name != null) {
                linkedHashMap.put("name", name);
            }
            userProfile.getHandle();
            String handle = userProfile.getHandle();
            if (handle != null) {
                linkedHashMap.put(PersonalSocialProfile.Attribute.HANDLE, handle);
            }
            UserProfileImage profileImage = userProfile.getProfileImage();
            if (profileImage != null) {
                profileImage.key();
                profileImage.getToken();
                profileImage.getTokenType();
                String token = profileImage.getToken();
                if (token != null && token.length() != 0 && (tokenType = profileImage.getTokenType()) != null && tokenType.length() != 0) {
                    linkedHashMap.put(profileImage.key(), H.s(new Pair("contentToken", profileImage.getToken()), new Pair("contentTokenType", profileImage.getTokenType())));
                }
            }
            int modifiedFlags = userProfile.getModifiedFlags();
            if ((modifiedFlags & 2) != 0) {
                linkedHashMap.put(PersonalSocialProfile.Attribute.IS_DISCOVERABLE_BY_CONTACT, Boolean.valueOf(userProfile.getIsDiscoverableByContact()));
                linkedHashMap.put("discoverabilityConsentVersion", Long.valueOf(userProfile.getDiscoverabilityConsentVersion()));
            }
            if ((modifiedFlags & 3) != 0) {
                linkedHashMap.put("isContactsCheckAllowed", Boolean.valueOf(userProfile.getIsContactsCheckAllowed()));
            }
            if ((modifiedFlags & 1) != 0) {
                linkedHashMap.put(PersonalSocialProfile.Attribute.IS_PRIVATE, Boolean.valueOf(userProfile.getIsPrivate()));
            }
            if (linkedHashMap.isEmpty()) {
                linkedHashMap = null;
            } else {
                linkedHashMap.put("owner", H.s(new Pair("id", Long.valueOf(j10)), new Pair("type", "user")));
            }
            if (linkedHashMap == null) {
                throw new IllegalArgumentException("Not enough information to compose an update profile request");
            }
            companion = UpdateProfileStatus.INSTANCE;
            tb.c.a aVar2 = new tb.c.a();
            aVar2.e(Request.Method.POST);
            aVar2.f76189a = "musicCommon/updateProfile";
            String json = new Gson().toJson(linkedHashMap);
            l.f(json, "toJson(...)");
            b bVarD = C1135c.d(json, C1150b.f5517b, "getBytes(...)", aVar2);
            pVar.f87339a = companion;
            pVar.f87341c = 1;
            objA = p400tb.c.a(bVarD, pVar);
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = pVar.f87339a;
            r.b(objA);
        }
        return companion.toUpdateProfileStatus((f) objA);
    }
}
