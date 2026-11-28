package Xa;

import H.C1151a;
import J3.F;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.Contact;
import com.apple.android.music.model.ContactHash;
import com.apple.android.music.model.ContactRequestBodyModel;
import com.apple.android.music.model.PageModule;
import com.apple.android.music.model.PageModuleExtras;
import com.apple.android.music.model.SocialNetwork;
import com.apple.android.music.model.SocialProfile;
import com.apple.android.music.model.SocialProfileAdditionalSettings;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.utils.B0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;
import p202ja.T0;
import p202ja.a1;
import p224kb.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a approve;
        public static final a approveAll;
        public static final a cancel;
        public static final a decline;

        static {
            a aVar = new a("cancel", 0);
            cancel = aVar;
            a aVar2 = new a("approve", 1);
            approve = aVar2;
            a aVar3 = new a("decline", 2);
            decline = aVar3;
            a aVar4 = new a("approveAll", 3);
            approveAll = aVar4;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b hide;
        public static final b unhide;

        static {
            b bVar = new b("hide", 0);
            hide = bVar;
            b bVar2 = new b("unhide", 1);
            unhide = bVar2;
            $VALUES = new b[]{bVar, bVar2};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    public static void a(PageModule pageModule, List<SocialNetwork> list) {
        Map<String, PageModuleExtras> recommendedProfilesToSocialNetworks = pageModule.getRecommendedProfilesToSocialNetworks();
        if (!pageModule.getRecommendedProfilesToSocialNetworks().isEmpty()) {
            for (int i10 = 0; i10 < pageModule.getItemCount(); i10++) {
                CollectionItemView itemAtIndex = pageModule.getItemAtIndex(i10);
                if (recommendedProfilesToSocialNetworks.containsKey(itemAtIndex.getId()) && (itemAtIndex instanceof SocialProfile)) {
                    PageModuleExtras pageModuleExtras = recommendedProfilesToSocialNetworks.get(itemAtIndex.getId());
                    SocialProfile socialProfile = (SocialProfile) itemAtIndex;
                    socialProfile.setSecondarySubTitle(pageModuleExtras.getReason());
                    if (list != null) {
                        String source = pageModuleExtras.getSource();
                        for (SocialNetwork socialNetwork : list) {
                            if (socialNetwork.getName().equals(source)) {
                                socialProfile.setNetworkBadgeUrl(socialNetwork.getImageUrl());
                                break;
                            }
                        }
                    }
                }
            }
        }
        Iterator<PageModule> it = pageModule.getChildren().iterator();
        while (it.hasNext()) {
            a(it.next(), list);
        }
    }

    public static SocialProfile b(Contact contact, ContactRequestBodyModel contactRequestBodyModel, boolean z10) {
        SocialProfile socialProfile = new SocialProfile();
        socialProfile.setCaption(contact.getStringForDisplay());
        socialProfile.setPrivate(contact.isPrivate());
        socialProfile.setId(contact.getSocialProfileId());
        socialProfile.setContactDetails(contactRequestBodyModel);
        if (contact.getProfileImage() != null) {
            socialProfile.setImageUrl(contact.getProfileImage());
        } else if (contactRequestBodyModel != null) {
            socialProfile.setImageUrl(contactRequestBodyModel.getImageUrl());
        }
        if (contact.getName() != null) {
            socialProfile.setTitle(contact.getName());
        } else {
            socialProfile.setTitle(contactRequestBodyModel.getName());
        }
        socialProfile.setSecondarySubTitle(contact.getStringForDisplay());
        socialProfile.setSocialProfileFollowStatus(z10 ? SocialProfileStatus.PROFILE_NONE : SocialProfileStatus.PROFILE_NOT_FOLLOWING);
        return socialProfile;
    }

    public static UserProfile c() {
        return D1.v.e().i().userProfile(F.b());
    }

    public static ArrayList d(Map map, Map map2, List list, boolean z10) {
        TreeMap treeMap = new TreeMap();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Contact contact = (Contact) it.next();
                if (contact.isHashedContact()) {
                    ContactHash contactHash = (ContactHash) map2.get(contact.getContactId());
                    if (contactHash != null && contactHash.fullHash != null) {
                        try {
                            String strB = Za.b.b(contact.getPayload(), contactHash.fullHash, Za.b.EnumC0319b.AES_256);
                            if (map != null && !map.isEmpty() && strB.length() != 0) {
                                Contact contactB = B0.b(strB);
                                if (z10) {
                                    ContactRequestBodyModel contactRequestBodyModel = (ContactRequestBodyModel) map.get(contactHash.localContactId);
                                    if (!treeMap.containsKey(contactRequestBodyModel.getId())) {
                                        treeMap.put(contactRequestBodyModel.getId(), b(contactB, (ContactRequestBodyModel) map.get(contactHash.localContactId), z10));
                                    }
                                } else if (!treeMap.containsKey(contactB.getSocialProfileId())) {
                                    treeMap.put(contactB.getSocialProfileId(), b(contactB, (ContactRequestBodyModel) map.get(contactHash.localContactId), z10));
                                }
                            }
                        } catch (Za.a unused) {
                        } catch (Exception e10) {
                            e10.getMessage();
                        }
                    }
                } else if (z10) {
                    if (contact.getSocialProfileId() != null && !treeMap.containsKey(contact.getSocialProfileId())) {
                        treeMap.put(contact.getSocialProfileId(), b(contact, null, z10));
                    }
                } else if (contact.getSocialProfileId() != null && !treeMap.containsKey(contact.getSocialProfileId())) {
                    treeMap.put(contact.getSocialProfileId(), b(contact, null, z10));
                }
            }
        }
        return new ArrayList(treeMap.values());
    }

    public static boolean e() {
        BagConfig bagConfigB;
        if (A.b.g() && T0.a() && !a1.k() && (bagConfigB = C1151a.b()) != null) {
            return bagConfigB.getIsAMFEnabled();
        }
        return false;
    }

    public static Mh.a f(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", str);
        } catch (JSONException unused) {
        }
        String jsonBody = jSONObject.toString();
        kotlin.jvm.internal.l.g(jsonBody, "jsonBody");
        return new Mh.a(new p224kb.y(str2, jsonBody));
    }

    public static Mh.a g(SocialProfileAdditionalSettings socialProfileAdditionalSettings) {
        String strV = B0.v(socialProfileAdditionalSettings);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("listeningToSettings", new JSONObject(strV));
        } catch (JSONException unused) {
        }
        String jsonBody = jSONObject.toString();
        kotlin.jvm.internal.l.g(jsonBody, "jsonBody");
        return new Mh.a(new z(jsonBody));
    }
}
