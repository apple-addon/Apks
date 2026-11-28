package com.apple.android.music.social.lightidentity;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import bi.C10056H;
import bi.C10075n;
import com.apple.android.music.mediaapi.models.DataProvider;
import com.apple.android.music.mediaapi.models.GeoLocation;
import com.apple.android.music.mediaapi.models.Link;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Beats;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Fades;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Key;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.LoudnessCurve;
import com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding;
import com.apple.android.music.mediaapi.models.internals.AiTrait;
import com.apple.android.music.mediaapi.models.internals.AirTime;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Description;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.MovieClip;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.StructuredAddress;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.File;
import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import li.C20405d;
import p000A.C0001b;
import p067D1.C0767v;
import p264Mb.C3693p;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p347Qb.C4777a;
import p429Ua.C6689N;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19401S0;
import p712ja.C19403T0;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p902ui.C23535f;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H&¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u001fH\u0086@¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010\u0003J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010\u001eJ\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010%R$\u00105\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00102\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u0010%R$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006O"}, m26487d2 = {"Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "", "hasProfile", "()Z", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "checkSocialProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createLiteProfile", "profileImageUrl", "updateProfileImage", "(Ljava/lang/String;)V", "checkForSelfIdentity", "Landroid/net/Uri;", "uri", "", "readImageBytes", "(Landroid/net/Uri;)[B", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasAcceptedTerms", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getHasAcceptedTerms", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "userName", "Ljava/lang/String;", "getUserName", "setUserName", "imageToken", "getImageToken", "setImageToken", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "socialProfile", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialProfile", "()Lcom/apple/android/music/mediaapi/models/SocialProfile;", "setSocialProfile", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "callbacks", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "getCallbacks", "()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "setCallbacks", "(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;)V", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public abstract class JoinSocialSessionModel extends AbstractC9159b0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final String IMAGE_FILE_NAME = "photo_upload.png";
    private static final String KEY_UPSELL_API_RESULT = "COLLAB_UPSELL_API_RESULT";
    private static final String KEY_UPSELL_DISMISSED = "COLLAB_UPSELL_DISMISSED";
    private static final String TAG = "JoinSocialSessionModel";
    private InterfaceC15214a callbacks;
    private String imageToken;
    private SocialProfile socialProfile;
    private String userName;
    private final AtomicBoolean hasAcceptedTerms = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi = C8535l.m11031b(new C6689N(2));

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC15214a {
        /* JADX INFO: renamed from: a */
        default void mo19156a() {
            String unused = JoinSocialSessionModel.TAG;
        }

        /* JADX INFO: renamed from: b */
        default void mo19157b() {
            String unused = JoinSocialSessionModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel", m24904f = "JoinSocialSessionModel.kt", m24905l = {71}, m24906m = "checkSocialProfile")
    public static final class C15216c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public JoinSocialSessionModel f51646a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51647b;

        /* JADX INFO: renamed from: d */
        public int f51649d;

        public C15216c(Continuation<? super C15216c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51647b = obj;
            this.f51649d |= Integer.MIN_VALUE;
            return JoinSocialSessionModel.this.checkSocialProfile(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15217d extends AbstractC18306a implements InterfaceC4046D {
        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = JoinSocialSessionModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$createLiteProfile$1", m24904f = "JoinSocialSessionModel.kt", m24905l = {106}, m24906m = "invokeSuspend")
    public static final class C15218e extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51650a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51651b;

        public C15218e(Continuation<? super C15218e> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15218e c15218e = JoinSocialSessionModel.this.new C15218e(continuation);
            c15218e.f51651b = obj;
            return c15218e;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15218e) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object objMo30592U;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51650a;
            JoinSocialSessionModel joinSocialSessionModel = JoinSocialSessionModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f51651b;
                Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C19976g) null);
                attributes.setPreviewProgress(null);
                attributes.setName(joinSocialSessionModel.getUserName());
                attributes.setArtworkToken(joinSocialSessionModel.getImageToken());
                attributes.setAcceptedTerms(new String[]{PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, PersonalSocialProfile.ACCEPTED_TERMS_COLLABORATION});
                LinkedHashMap linkedHashMapM14325t = C10056H.m14325t(new Pair("attributes", attributes));
                C4777a.f15977a.getClass();
                boolean zM7056j = C4777a.m7056j();
                String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
                HashMap map = new HashMap();
                if (!C0001b.m7g() || !zM7056j) {
                    map.put("with", "nonSubscribers,nonOnboarded");
                }
                map.put("representation", "resources");
                map.put("include", "social-profile");
                map.put("l", strStoreFrontLanguageOrDefault);
                InterfaceC24474a mediaApi = joinSocialSessionModel.getMediaApi();
                this.f51651b = interfaceC4052G;
                this.f51650a = 1;
                objMo30592U = mediaApi.mo30592U(map, linkedHashMapM14325t, this);
                if (objMo30592U == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
                objMo30592U = obj;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30592U;
            String unused = JoinSocialSessionModel.TAG;
            if (mediaApiResponse != null) {
                mediaApiResponse.getHttpStatusCode();
            }
            Integer httpStatusCode = mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null;
            if (httpStatusCode == null || !new C23535f(200, C13449BR.isActivated, 1).m29857g(httpStatusCode.intValue())) {
                Exception exc = new Exception(" Social Profile not created. Response: " + mediaApiResponse);
                String unused2 = JoinSocialSessionModel.TAG;
                exc.getMessage();
                joinSocialSessionModel.proceedWithSession(null, null);
            } else {
                MediaEntity[] data = mediaApiResponse.getData();
                MediaEntity mediaEntity = data != null ? (MediaEntity) C10075n.m14359S(data) : null;
                PersonalSocialProfile personalSocialProfile = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
                if (personalSocialProfile != null) {
                    joinSocialSessionModel.setSocialProfile(personalSocialProfile.getSocialProfile());
                    boolean z10 = joinSocialSessionModel.getSocialProfile() != null;
                    C19403T0.m25724l(z10);
                    if (z10) {
                        String unused3 = JoinSocialSessionModel.TAG;
                        Attributes attributes2 = personalSocialProfile.getAttributes();
                        String name = attributes2 != null ? attributes2.getName() : null;
                        SocialProfile socialProfile = joinSocialSessionModel.getSocialProfile();
                        joinSocialSessionModel.proceedWithSession(name, socialProfile != null ? socialProfile.getId() : null);
                    } else {
                        String unused4 = JoinSocialSessionModel.TAG;
                        joinSocialSessionModel.proceedWithSession(null, null);
                    }
                } else {
                    String unused5 = JoinSocialSessionModel.TAG;
                    joinSocialSessionModel.proceedWithSession(null, null);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15219f extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ JoinSocialSessionModel f51653a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15219f(JoinSocialSessionModel joinSocialSessionModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51653a = joinSocialSessionModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            String unused = JoinSocialSessionModel.TAG;
            this.f51653a.proceedWithSession(null, null);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$updateProfileImage$1", m24904f = "JoinSocialSessionModel.kt", m24905l = {C13449BR.friendsSetting, C13449BR.hasArtistLink}, m24906m = "invokeSuspend")
    public static final class C15220g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public Uri f51654a;

        /* JADX INFO: renamed from: b */
        public int f51655b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f51656c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ JoinSocialSessionModel f51657d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15220g(String str, JoinSocialSessionModel joinSocialSessionModel, Continuation<? super C15220g> continuation) {
            super(2, continuation);
            this.f51656c = str;
            this.f51657d = joinSocialSessionModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15220g(this.f51656c, this.f51657d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15220g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
        
            if (r9 == r0) goto L20;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Exception {
            Uri uri;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51655b;
            JoinSocialSessionModel joinSocialSessionModel = this.f51657d;
            if (i10 != 0) {
                if (i10 == 1) {
                    uri = this.f51654a;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                PersonalSocialProfile personalSocialProfile = (PersonalSocialProfile) obj;
                if (personalSocialProfile != null) {
                    C19403T0.m25724l(personalSocialProfile.getSocialProfile() != null);
                }
                joinSocialSessionModel.createLiteProfile();
                return Unit.f64582a;
            }
            C8541r.m11034b(obj);
            uri = Uri.parse(this.f51656c);
            C19981l.m26522d(uri);
            byte[] imageBytes = joinSocialSessionModel.readImageBytes(uri);
            if (imageBytes == null || imageBytes.length == 0) {
                String unused = JoinSocialSessionModel.TAG;
                joinSocialSessionModel.proceedWithSession(null, null);
                return Unit.f64582a;
            }
            C0767v.m1394e();
            this.f51654a = uri;
            this.f51655b = 1;
            obj = C3693p.m5716m(this, "photo_upload.png", imageBytes);
            if (obj != enumC18475a) {
            }
            return enumC18475a;
            C19403T0.m25726n(true);
            C19403T0.m25717e().m25683h(C19403T0.f62142j, uri.toString());
            joinSocialSessionModel.setImageToken(((ProfileImageUpdateResponse) obj).getToken());
            this.f51654a = null;
            this.f51655b = 2;
            obj = joinSocialSessionModel.checkSocialProfile(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] readImageBytes(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return null;
        }
        try {
            return C20405d.m26883i(new File(path));
        } catch (IOException unused) {
            uri.toString();
            return null;
        }
    }

    public boolean checkForSelfIdentity() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkSocialProfile(Continuation<? super PersonalSocialProfile> continuation) {
        C15216c c15216c;
        Attributes attributes;
        Boolean isOnboarded;
        SocialProfile socialProfile;
        Attributes attributes2;
        MediaEntity[] data;
        if (continuation instanceof C15216c) {
            c15216c = (C15216c) continuation;
            int i10 = c15216c.f51649d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15216c.f51649d = i10 - Integer.MIN_VALUE;
            } else {
                c15216c = new C15216c(continuation);
            }
        } else {
            c15216c = new C15216c(continuation);
        }
        Object objMo30583M = c15216c.f51647b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15216c.f51649d;
        if (i11 == 0) {
            C8541r.m11034b(objMo30583M);
            String strStoreFrontLanguageOrDefault = C0767v.m1394e().m26792d().storeFrontLanguageOrDefault();
            InterfaceC24474a mediaApi = getMediaApi();
            C4777a.f15977a.getClass();
            boolean zM7056j = C4777a.m7056j();
            c15216c.f51646a = this;
            c15216c.f51649d = 1;
            objMo30583M = mediaApi.mo30583M(strStoreFrontLanguageOrDefault, zM7056j, c15216c);
            if (objMo30583M == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c15216c.f51646a;
            C8541r.m11034b(objMo30583M);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objMo30583M;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) C10075n.m14359S(data);
        PersonalSocialProfile personalSocialProfile = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
        this.socialProfile = personalSocialProfile != null ? personalSocialProfile.getSocialProfile() : null;
        if (personalSocialProfile != null && (attributes2 = personalSocialProfile.getAttributes()) != null) {
            attributes2.getIsOnboarded();
        }
        if (personalSocialProfile != null && (socialProfile = personalSocialProfile.getSocialProfile()) != null) {
            socialProfile.getTitle();
        }
        C19403T0.m25725m((personalSocialProfile == null || (attributes = personalSocialProfile.getAttributes()) == null || (isOnboarded = attributes.getIsOnboarded()) == null) ? false : isOnboarded.booleanValue());
        return personalSocialProfile;
    }

    public final void createLiteProfile() {
        C15217d c15217d = new C15217d(InterfaceC4046D.a.f13735a);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c15217d), null, new C15218e(null), 2);
    }

    public final InterfaceC15214a getCallbacks() {
        return this.callbacks;
    }

    public final AtomicBoolean getHasAcceptedTerms() {
        return this.hasAcceptedTerms;
    }

    public final String getImageToken() {
        return this.imageToken;
    }

    public abstract String getLoaderDisplayText();

    public final SocialProfile getSocialProfile() {
        return this.socialProfile;
    }

    public abstract String getUpsellButtonLabel();

    public abstract String getUpsellHeader();

    public abstract String getUpsellMessage();

    public abstract String getUpsellTitle(Map<String, ? extends Object> dataInfo);

    public abstract int getUpsellTopImage();

    public abstract String getUpsellWarningMessage();

    public final String getUserName() {
        return this.userName;
    }

    public final boolean hasProfile() {
        Boolean bool = C19403T0.f62148p;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (C19403T0.f62133a) {
            Boolean bool2 = C19403T0.f62148p;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            C7858c c7858c = C4087Y.f13770a;
            Boolean bool3 = (Boolean) C4101g.m6222d(ExecutorC7857b.f26834b, new C19401S0(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            C19403T0.f62148p = bool3;
            return zBooleanValue;
        }
    }

    public abstract Map<String, Object> parseArguments(Bundle bundle);

    public abstract void proceedWithSession(String socialProfileName, String socialProfileId);

    public final void setCallbacks(InterfaceC15214a interfaceC15214a) {
        this.callbacks = interfaceC15214a;
    }

    public final void setImageToken(String str) {
        this.imageToken = str;
    }

    public final void setSocialProfile(SocialProfile socialProfile) {
        this.socialProfile = socialProfile;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }

    public final void updateProfileImage(String profileImageUrl) {
        C19981l.m26525g(profileImageUrl, "profileImageUrl");
        C15219f c15219f = new C15219f(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c15219f), null, new C15220g(profileImageUrl, this, null), 2);
    }
}
