package p487Xa;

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
import com.apple.android.music.utils.C15483B0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.C19981l;
import org.json.JSONException;
import org.json.JSONObject;
import p000A.C0001b;
import p067D1.C0767v;
import p150H.C1787a;
import p195J3.C2454F;
import p270Mh.C3747a;
import p528Za.C8252a;
import p528Za.C8253b;
import p712ja.C19403T0;
import p712ja.C19418a1;
import p734kb.C19911y;
import p734kb.C19912z;

/* JADX INFO: renamed from: Xa.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C7754c {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Xa.c$a */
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
    /* JADX INFO: renamed from: Xa.c$b */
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

    /* JADX INFO: renamed from: a */
    public static void m10233a(PageModule pageModule, List<SocialNetwork> list) {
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
            m10233a(it.next(), list);
        }
    }

    /* JADX INFO: renamed from: b */
    public static SocialProfile m10234b(Contact contact, ContactRequestBodyModel contactRequestBodyModel, boolean z10) {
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

    /* JADX INFO: renamed from: c */
    public static UserProfile m10235c() {
        return C0767v.m1394e().m26797i().userProfile(C2454F.m3864b());
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m10236d(Map map, Map map2, List list, boolean z10) {
        TreeMap treeMap = new TreeMap();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Contact contact = (Contact) it.next();
                if (contact.isHashedContact()) {
                    ContactHash contactHash = (ContactHash) map2.get(contact.getContactId());
                    if (contactHash != null && contactHash.fullHash != null) {
                        try {
                            String strM10801b = C8253b.m10801b(contact.getPayload(), contactHash.fullHash, C8253b.b.AES_256);
                            if (map != null && !map.isEmpty() && strM10801b.length() != 0) {
                                Contact contactM19271b = C15483B0.m19271b(strM10801b);
                                if (z10) {
                                    ContactRequestBodyModel contactRequestBodyModel = (ContactRequestBodyModel) map.get(contactHash.localContactId);
                                    if (!treeMap.containsKey(contactRequestBodyModel.getId())) {
                                        treeMap.put(contactRequestBodyModel.getId(), m10234b(contactM19271b, (ContactRequestBodyModel) map.get(contactHash.localContactId), z10));
                                    }
                                } else if (!treeMap.containsKey(contactM19271b.getSocialProfileId())) {
                                    treeMap.put(contactM19271b.getSocialProfileId(), m10234b(contactM19271b, (ContactRequestBodyModel) map.get(contactHash.localContactId), z10));
                                }
                            }
                        } catch (C8252a unused) {
                        } catch (Exception e10) {
                            e10.getMessage();
                        }
                    }
                } else if (z10) {
                    if (contact.getSocialProfileId() != null && !treeMap.containsKey(contact.getSocialProfileId())) {
                        treeMap.put(contact.getSocialProfileId(), m10234b(contact, null, z10));
                    }
                } else if (contact.getSocialProfileId() != null && !treeMap.containsKey(contact.getSocialProfileId())) {
                    treeMap.put(contact.getSocialProfileId(), m10234b(contact, null, z10));
                }
            }
        }
        return new ArrayList(treeMap.values());
    }

    /* JADX INFO: renamed from: e */
    public static boolean m10237e() {
        BagConfig bagConfigM3016b;
        if (C0001b.m7g() && C19403T0.m25713a() && !C19418a1.m25770k() && (bagConfigM3016b = C1787a.m3016b()) != null) {
            return bagConfigM3016b.getIsAMFEnabled();
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public static C3747a m10238f(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", str);
        } catch (JSONException unused) {
        }
        String jsonBody = jSONObject.toString();
        C19981l.m26525g(jsonBody, "jsonBody");
        return new C3747a(new C19911y(str2, jsonBody));
    }

    /* JADX INFO: renamed from: g */
    public static C3747a m10239g(SocialProfileAdditionalSettings socialProfileAdditionalSettings) {
        String strM19291v = C15483B0.m19291v(socialProfileAdditionalSettings);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("listeningToSettings", new JSONObject(strM19291v));
        } catch (JSONException unused) {
        }
        String jsonBody = jSONObject.toString();
        C19981l.m26525g(jsonBody, "jsonBody");
        return new C3747a(new C19912z(jsonBody));
    }
}
