package p994zb;

import ai.C8541r;
import bi.C10056H;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.storeapi.model.UpdateProfileStatus;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p134G4.C1521c;
import p149Gj.C1711b;
import p326Pb.C4603e;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;
import p883tb.C23314g;

/* JADX INFO: renamed from: zb.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C25789q {
    /* JADX INFO: renamed from: a */
    public static final Object m32202a(long j10, Continuation continuation) throws C23314g {
        return C4603e.m6901b(new C25787o(j10, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public static final Object m32203b(long j10, UserProfile userProfile, AbstractC18775c abstractC18775c) throws C23314g {
        C25788p c25788p;
        UpdateProfileStatus.Companion companion;
        String tokenType;
        if (abstractC18775c instanceof C25788p) {
            c25788p = (C25788p) abstractC18775c;
            int i10 = c25788p.f89287c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c25788p.f89287c = i10 - Integer.MIN_VALUE;
            } else {
                c25788p = new C25788p(abstractC18775c);
            }
        } else {
            c25788p = new C25788p(abstractC18775c);
        }
        Object objM29616a = c25788p.f89286b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c25788p.f89287c;
        if (i11 == 0) {
            C8541r.m11034b(objM29616a);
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
                    linkedHashMap.put(profileImage.key(), C10056H.m14324s(new Pair("contentToken", profileImage.getToken()), new Pair("contentTokenType", profileImage.getTokenType())));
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
                linkedHashMap.put("owner", C10056H.m14324s(new Pair("id", Long.valueOf(j10)), new Pair("type", "user")));
            }
            if (linkedHashMap == null) {
                throw new IllegalArgumentException("Not enough information to compose an update profile request");
            }
            companion = UpdateProfileStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "musicCommon/updateProfile";
            String json = new Gson().toJson(linkedHashMap);
            C19981l.m26524f(json, "toJson(...)");
            C23309b c23309bM2624d = C1521c.m2624d(json, C1711b.f5563b, "getBytes(...)", aVar);
            c25788p.f89285a = companion;
            c25788p.f89287c = 1;
            objM29616a = AbstractC23310c.m29616a(c23309bM2624d, c25788p);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = c25788p.f89285a;
            C8541r.m11034b(objM29616a);
        }
        return companion.toUpdateProfileStatus((C23313f) objM29616a);
    }
}
