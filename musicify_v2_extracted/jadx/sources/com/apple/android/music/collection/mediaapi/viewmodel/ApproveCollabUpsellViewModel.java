package com.apple.android.music.collection.mediaapi.viewmodel;

import Nj.C1699g;
import Nj.G;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 F2\u00020\u0001:\u0001GB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u0004*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J%\u0010\u0012\u001a\u00020\u00042\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0016¢\u0006\u0004\b \u0010\u0015J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#R\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0015R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010%\u001a\u0004\b'\u0010\u0015\"\u0004\b(\u0010\bR$\u0010)\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\bR$\u0010,\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0015\"\u0004\b.\u0010\bR\"\u0010/\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010%\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\bR\u0018\u00103\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\"\u00105\u001a\u00020!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u0010#\"\u0004\b8\u00109R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001d\u0010B\u001a\b\u0012\u0004\u0012\u00020!0A8\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006H"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/viewmodel/ApproveCollabUpsellViewModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "", "url", "", "getInviteeSocialProfile", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "resolveInviteeUrl", "(Landroid/os/Bundle;)Ljava/lang/String;", "bundle", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "", "checkForSelfIdentity", "()Z", "TAG", "Ljava/lang/String;", "getTAG", "getUrl", "setUrl", "title", "getTitle", "setTitle", "message", "getMessage", "setMessage", "inviteeSocialProfileId", "getInviteeSocialProfileId", "setInviteeSocialProfileId", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "upsellType", "Lcom/apple/android/music/collection/mediaapi/viewmodel/f;", "hasProfile", "Z", "getHasProfile", "setHasProfile", "(Z)V", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "collaborator", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getCollaborator", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "setCollaborator", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V", "Landroidx/lifecycle/MutableLiveData;", "refreshLiveData", "Landroidx/lifecycle/MutableLiveData;", "getRefreshLiveData", "()Landroidx/lifecycle/MutableLiveData;", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApproveCollabUpsellViewModel extends JoinSocialSessionModel {
    public static final int $stable = 8;
    private static final List<String> URL_ARGUMENT_KEYS = p042bi.o.t("notificationUrl", "collab_url", "url", "content_uri");
    private MediaEntity collaborator;
    private boolean hasProfile;
    private String message;
    private String title;
    private f upsellType;
    private String url;
    private final String TAG = "ApproveCollabUpsellViewModel";
    private String inviteeSocialProfileId = "";
    private final MutableLiveData<Boolean> refreshLiveData = new MutableLiveData<>();

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel$getInviteeSocialProfile$1", f = "ApproveCollabUpsellViewModel.kt", l = {36}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39389a;

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ApproveCollabUpsellViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Attributes attributes;
            Artwork artwork;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f39389a;
            ApproveCollabUpsellViewModel approveCollabUpsellViewModel = ApproveCollabUpsellViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                Xa.h.a aVar2 = Xa.h.f26124a;
                List listL = Bd.c.l(approveCollabUpsellViewModel.getInviteeSocialProfileId());
                this.f39389a = 1;
                obj = aVar2.a(listL, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            Object obj2 = ((Map) obj).get(approveCollabUpsellViewModel.getInviteeSocialProfileId());
            approveCollabUpsellViewModel.setSocialProfile(obj2 instanceof SocialProfile ? (SocialProfile) obj2 : null);
            approveCollabUpsellViewModel.getTAG();
            SocialProfile socialProfile = approveCollabUpsellViewModel.getSocialProfile();
            if (socialProfile != null) {
                socialProfile.getTitle();
            }
            SocialProfile socialProfile2 = approveCollabUpsellViewModel.getSocialProfile();
            if (socialProfile2 != null && (attributes = socialProfile2.getAttributes()) != null && (artwork = attributes.getArtwork()) != null) {
                artwork.getUrl();
            }
            approveCollabUpsellViewModel.getRefreshLiveData().postValue(Boolean.TRUE);
            return Unit.f62964a;
        }
    }

    private final void getInviteeSocialProfile(String url) {
        if (url != null) {
            String queryParameter = Uri.parse(url).getQueryParameter("p");
            if (queryParameter == null) {
                queryParameter = "";
            }
            this.inviteeSocialProfileId = queryParameter;
            if (queryParameter.length() > 0) {
                C1699g.c(c0.a(this), null, null, new b(null), 3);
            }
        }
    }

    private final String resolveInviteeUrl(Bundle bundle) {
        String str;
        Iterator<T> it = URL_ARGUMENT_KEYS.iterator();
        do {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            String string = bundle.getString((String) it.next());
            if (string != null && Uri.parse(string).getQueryParameter("p") != null) {
                str = string;
            }
        } while (str == null);
        return str;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public boolean checkForSelfIdentity() {
        return false;
    }

    public final MediaEntity getCollaborator() {
        return this.collaborator;
    }

    public final boolean getHasProfile() {
        return this.hasProfile;
    }

    public final String getInviteeSocialProfileId() {
        return this.inviteeSocialProfileId;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getLoaderDisplayText() {
        return "";
    }

    public final String getMessage() {
        return this.message;
    }

    public final MutableLiveData<Boolean> getRefreshLiveData() {
        return this.refreshLiveData;
    }

    public final String getTAG() {
        return this.TAG;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellButtonLabel() {
        return null;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellHeader() {
        return "";
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellMessage() {
        String str = this.message;
        if (str != null) {
            return str;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return J3.r.e(R.string.collab_host_approve_message, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellTitle(Map<String, ? extends Object> dataInfo) {
        String title;
        String str = this.title;
        if (str != null) {
            return str;
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        Context contextA = AppleMusicApplication.a.a();
        SocialProfile socialProfile = getSocialProfile();
        if (socialProfile == null || (title = socialProfile.getTitle()) == null) {
            title = "";
        }
        String string = contextA.getString(R.string.collab_host_approve_title, title);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        return string;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
        return 0;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellWarningMessage() {
        return null;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public Map<String, Object> parseArguments(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString("collab_upsell_type")) != null) {
            this.upsellType = f.valueOf(string);
        }
        this.title = bundle != null ? bundle.getString("notificationTitle") : null;
        this.message = bundle != null ? bundle.getString("notificationText") : null;
        String strResolveInviteeUrl = bundle != null ? resolveInviteeUrl(bundle) : null;
        this.url = strResolveInviteeUrl;
        getInviteeSocialProfile(strResolveInviteeUrl);
        return null;
    }

    public final void setCollaborator(MediaEntity mediaEntity) {
        this.collaborator = mediaEntity;
    }

    public final void setHasProfile(boolean z10) {
        this.hasProfile = z10;
    }

    public final void setInviteeSocialProfileId(String str) {
        kotlin.jvm.internal.l.g(str, "<set-?>");
        this.inviteeSocialProfileId = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(String socialProfileName, String socialProfileId) {
    }
}
