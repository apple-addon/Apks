package com.apple.android.music.shareplay;

import Gj.C1150b;
import J3.r;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Base64;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.player.MediaPlaybackService;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.svgroupactivities.generated.InvitationDataOuterClass;
import com.apple.android.svgroupactivities.generated.MRGroupSessions;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.protobuf.L;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONException;
import org.json.JSONObject;
import p042bi.n;
import p477xc.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000  2\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\f\u001a\u00020\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u00172\b\u0010\u0015\u001a\u0004\u0018\u00010\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u000fR$\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/apple/android/music/shareplay/SharePlayJoinSessionModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "getLoaderDisplayText", "hostInfo", "Ljava/util/Map;", "entryUrl", "Ljava/lang/String;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharePlayJoinSessionModel extends JoinSocialSessionModel {
    public static final int $stable = 8;
    private static final String TAG = "SharePlayJoinSessionModel";
    private String entryUrl;
    private Map<String, ? extends Object> hostInfo;

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getLoaderDisplayText() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.shareplay_active_loader, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellButtonLabel() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.shareplay_invite_upsell_button_label, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellHeader() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.shareplay_invite_upsell_name_title, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellMessage() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.shareplay_invite_upsell_message, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellTitle(Map<String, ? extends Object> dataInfo) {
        String str = "";
        if (dataInfo == null || dataInfo.isEmpty()) {
            return "";
        }
        Object obj = dataInfo.get("HOST_DISPLAY_NAME");
        String string = obj != null ? obj.toString() : null;
        if (string == null) {
            string = "";
        }
        Object obj2 = dataInfo.get("ROUTE_TYPE");
        String string2 = obj2 != null ? obj2.toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        try {
            int iA = a.valueOf(string2).a();
            int[] intArray = contextA.getResources().getIntArray(R.array.shareplay_sessionroute_type_values);
            l.f(intArray, "getIntArray(...)");
            String[] stringArray = contextA.getResources().getStringArray(R.array.shareplay_sessionroute_type_labels);
            l.f(stringArray, "getStringArray(...)");
            String str2 = stringArray[n.X(iA, intArray)];
            if (str2 != null) {
                str = str2;
            }
            if (str.length() > 0) {
                String string3 = contextA.getString(R.string.shareplay_invite_upsell_title, string, str);
                l.d(string3);
                return string3;
            }
            String string4 = contextA.getString(R.string.shareplay_invite_upsell_title_alternative, string);
            l.d(string4);
            return string4;
        } catch (Exception unused) {
            String string5 = contextA.getString(R.string.shareplay_invite_upsell_title_alternative, string);
            l.f(string5, "getString(...)");
            return string5;
        }
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
        return R.drawable.np_wrangler_card_largecar;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellWarningMessage() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return r.e(R.string.shareplay_invite_upsell_name_warning, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public Map<String, Object> parseArguments(Bundle bundle) throws JSONException, L {
        JSONObject jSONObjectPut;
        LinkedHashMap linkedHashMap = null;
        String string = bundle != null ? bundle.getString("intent_key_open_share_play_dialog_path") : null;
        this.entryUrl = bundle != null ? bundle.getString("intent_key_open_share_entry_url") : null;
        if (string != null) {
            if (string.length() == 0) {
                jSONObjectPut = null;
            } else {
                byte[] bArrDecode = Base64.decode(string, 8);
                l.d(bArrDecode);
                new String(bArrDecode, C1150b.f5517b);
                InvitationDataOuterClass.InvitationData from = InvitationDataOuterClass.InvitationData.parseFrom(bArrDecode);
                Objects.toString(from);
                jSONObjectPut = new JSONObject().put("HANDLE", from.getHostConnectionInfo().getHandle()).put("HOST_DISPLAY_NAME", from.getDisplayName()).put("SOURCE_PROVIDER_NAME", from.getDisplayName()).put("INVITATION_ID", Base64.encodeToString(from.getInvitationID().A(), 2)).put("ROUTE_TYPE", MRGroupSessions.GroupSessionRouteType.forNumber(from.getUserInfo().d(0))).put("PUBLIC_KEY_DATA", Base64.encodeToString(from.getHostConnectionInfo().getPublicKey().A(), 2));
            }
            if (jSONObjectPut != null) {
                linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectPut.keys();
                l.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jSONObjectPut.get(next);
                    l.f(obj, "get(...)");
                    linkedHashMap.put(next, obj);
                }
                this.hostInfo = linkedHashMap;
            }
        }
        return linkedHashMap;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(String socialProfileName, String socialProfileId) {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        if (socialProfileName == null && socialProfileId == null) {
            JoinSocialSessionModel.a callbacks = getCallbacks();
            if (callbacks != null) {
                callbacks.b();
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        if (socialProfileId != null) {
            bundle.putString("SOCIAL_PROFILE_ID", socialProfileId);
            bundle.putString("SOCIAL_PROFILE_NAME", socialProfileName);
            bundle.putString("ENTRY_URL", this.entryUrl);
        }
        Map<String, ? extends Object> map = this.hostInfo;
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                if (entry.getValue() instanceof String) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    l.e(value, "null cannot be cast to non-null type kotlin.String");
                    bundle.putString(key, (String) value);
                } else if (entry.getValue() instanceof Integer) {
                    String key2 = entry.getKey();
                    Object value2 = entry.getValue();
                    l.e(value2, "null cannot be cast to non-null type kotlin.Int");
                    bundle.putInt(key2, ((Integer) value2).intValue());
                } else {
                    bundle.putString(entry.getKey(), entry.getValue().toString());
                }
            }
        }
        Intent intent = new Intent(contextA, (Class<?>) MediaPlaybackService.class);
        intent.putExtra("com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE_EXTRA_INFO_BUNDLE", bundle);
        intent.setAction("com.apple.android.music.playback.service.ACTION_CONNECT_TO_MEDIA_REMOTE");
        contextA.startService(intent);
    }
}
