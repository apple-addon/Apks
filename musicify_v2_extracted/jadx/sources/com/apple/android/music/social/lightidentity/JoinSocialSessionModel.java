package com.apple.android.music.social.lightidentity;

import A.b;
import D1.v;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Ua.N;
import android.net.Uri;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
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
import com.apple.android.music.playback.BR;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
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
import kotlin.jvm.internal.C5263g;
import p020ai.k;
import p020ai.l;
import p020ai.r;
import p042bi.H;
import p042bi.n;
import p150gi.i;
import p202ja.S0;
import p202ja.T0;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H&¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u001fH\u0086@¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010\u0003J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010\u001eJ\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010%R$\u00105\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00102\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u0010%R$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006O"}, d2 = {"Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "", "hasProfile", "()Z", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "checkSocialProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createLiteProfile", "profileImageUrl", "updateProfileImage", "(Ljava/lang/String;)V", "checkForSelfIdentity", "Landroid/net/Uri;", "uri", "", "readImageBytes", "(Landroid/net/Uri;)[B", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasAcceptedTerms", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getHasAcceptedTerms", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "userName", "Ljava/lang/String;", "getUserName", "setUserName", "imageToken", "getImageToken", "setImageToken", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "socialProfile", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialProfile", "()Lcom/apple/android/music/mediaapi/models/SocialProfile;", "setSocialProfile", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "callbacks", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "getCallbacks", "()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "setCallbacks", "(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;)V", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Companion", "b", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class JoinSocialSessionModel extends b0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final String IMAGE_FILE_NAME = "photo_upload.png";
    private static final String KEY_UPSELL_API_RESULT = "COLLAB_UPSELL_API_RESULT";
    private static final String KEY_UPSELL_DISMISSED = "COLLAB_UPSELL_DISMISSED";
    private static final String TAG = "JoinSocialSessionModel";
    private a callbacks;
    private String imageToken;
    private SocialProfile socialProfile;
    private String userName;
    private final AtomicBoolean hasAcceptedTerms = new AtomicBoolean(false);

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final k mediaApi = l.b(new N(2));

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default void a() {
            String unused = JoinSocialSessionModel.TAG;
        }

        default void b() {
            String unused = JoinSocialSessionModel.TAG;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel", f = "JoinSocialSessionModel.kt", l = {71}, m = "checkSocialProfile")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public JoinSocialSessionModel f50275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50276b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50278d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f50276b = obj;
            this.f50278d |= Integer.MIN_VALUE;
            return JoinSocialSessionModel.this.checkSocialProfile(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements D {
        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = JoinSocialSessionModel.TAG;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$createLiteProfile$1", f = "JoinSocialSessionModel.kt", l = {106}, m = "invokeSuspend")
    public static final class e extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50280b;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = JoinSocialSessionModel.this.new e(continuation);
            eVar.f50280b = obj;
            return eVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((e) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object objU;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50279a;
            JoinSocialSessionModel joinSocialSessionModel = JoinSocialSessionModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g10 = (G) this.f50280b;
                Attributes attributes = new Attributes((String) null, (String) null, (Date) null, (String) null, (String[]) null, (String) null, (Artwork) null, (PlayParams) null, (Integer) null, (Boolean) null, (EditorialNotes) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (String) null, (Description) null, (String) null, (String) null, (Integer) null, (Boolean) null, (Boolean) null, (Integer) null, (Boolean) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (Boolean) null, (String) null, (String) null, (AirTime) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Boolean) null, (Boolean) null, (Integer) null, (Long) null, (String) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String) null, (String) null, (List) null, (Map) null, (Float) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Boolean) null, (Boolean) null, (Display) null, (Title) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (String) null, (Map) null, (Boolean) null, (Reason) null, (Title) null, (String) null, (Link) null, (Map) null, (Map) null, (String) null, (String) null, (Map) null, (Map) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Integer) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String) null, (Long) null, (Map) null, (Boolean) null, (Float) null, (Boolean) null, (Float) null, (String) null, (String) null, (Map) null, (String) null, (String) null, (String) null, (MainBegEnding) null, (MainBegEnding) null, (Loudness) null, (BPM) null, (MainBegEnding) null, (MainBegEnding) null, (MainBegEnding) null, (Beats) null, (Key) null, (LoudnessCurve) null, (Fades) null, (MovieClip[]) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (Boolean) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (Link[]) null, (Boolean) null, (String) null, (String) null, (Artwork) null, (String) null, (String) null, (Boolean) null, (String) null, (String) null, (String) null, (String) null, (String[]) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (String[]) null, (String) null, (Integer) null, (Integer) null, (String) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, (Artwork) null, (String) null, false, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, (String) null, (String) null, (String) null, (Ticket[]) null, (DataProvider[]) null, (StructuredAddress) null, (GeoLocation) null, (String) null, (String) null, (String) null, (AiTrait[]) null, -1, -1, -1, -1, -1, 16777215, (C5263g) null);
                attributes.setPreviewProgress(null);
                attributes.setName(joinSocialSessionModel.getUserName());
                attributes.setArtworkToken(joinSocialSessionModel.getImageToken());
                attributes.setAcceptedTerms(new String[]{PersonalSocialProfile.ACCEPTED_TERMS_DISPLAY_NAME, PersonalSocialProfile.ACCEPTED_TERMS_COLLABORATION});
                LinkedHashMap linkedHashMapT = H.t(new Pair("attributes", attributes));
                Qb.a.f15781a.getClass();
                boolean zJ = Qb.a.j();
                String strStoreFrontLanguageOrDefault = v.e().d().storeFrontLanguageOrDefault();
                HashMap map = new HashMap();
                if (!b.g() || !zJ) {
                    map.put("with", "nonSubscribers,nonOnboarded");
                }
                map.put("representation", "resources");
                map.put("include", "social-profile");
                map.put("l", strStoreFrontLanguageOrDefault);
                InterfaceC6589a mediaApi = joinSocialSessionModel.getMediaApi();
                this.f50280b = g10;
                this.f50279a = 1;
                objU = mediaApi.U(map, linkedHashMapT, this);
                if (objU == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                objU = obj;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objU;
            String unused = JoinSocialSessionModel.TAG;
            if (mediaApiResponse != null) {
                mediaApiResponse.getHttpStatusCode();
            }
            Integer httpStatusCode = mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null;
            if (httpStatusCode == null || !new p425ui.f(200, BR.isActivated, 1).g(httpStatusCode.intValue())) {
                Exception exc = new Exception(" Social Profile not created. Response: " + mediaApiResponse);
                String unused2 = JoinSocialSessionModel.TAG;
                exc.getMessage();
                joinSocialSessionModel.proceedWithSession(null, null);
            } else {
                MediaEntity[] data = mediaApiResponse.getData();
                MediaEntity mediaEntity = data != null ? (MediaEntity) n.S(data) : null;
                PersonalSocialProfile personalSocialProfile = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
                if (personalSocialProfile != null) {
                    joinSocialSessionModel.setSocialProfile(personalSocialProfile.getSocialProfile());
                    boolean z10 = joinSocialSessionModel.getSocialProfile() != null;
                    T0.l(z10);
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
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ JoinSocialSessionModel f50282a;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(JoinSocialSessionModel joinSocialSessionModel) {
            D.a aVar = D.a.f13561a;
            this.f50282a = joinSocialSessionModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            String unused = JoinSocialSessionModel.TAG;
            this.f50282a.proceedWithSession(null, null);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$updateProfileImage$1", f = "JoinSocialSessionModel.kt", l = {BR.friendsSetting, BR.hasArtistLink}, m = "invokeSuspend")
    public static final class g extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uri f50283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f50285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ JoinSocialSessionModel f50286d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, JoinSocialSessionModel joinSocialSessionModel, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f50285c = str;
            this.f50286d = joinSocialSessionModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f50285c, this.f50286d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
        
            if (r9 == r0) goto L20;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) throws java.lang.Exception {
            /*
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f50284b
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r2 = r8.f50286d
                r3 = 2
                r4 = 0
                r5 = 1
                if (r1 == 0) goto L21
                if (r1 == r5) goto L1b
                if (r1 != r3) goto L13
                p020ai.r.b(r9)
                goto L6b
            L13:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L1b:
                android.net.Uri r1 = r8.f50283a
                p020ai.r.b(r9)
                goto L47
            L21:
                p020ai.r.b(r9)
                java.lang.String r9 = r8.f50285c
                android.net.Uri r1 = android.net.Uri.parse(r9)
                kotlin.jvm.internal.l.d(r1)
                byte[] r9 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$readImageBytes(r2, r1)
                if (r9 == 0) goto L80
                int r6 = r9.length
                if (r6 != 0) goto L37
                goto L80
            L37:
                D1.v.e()
                r8.f50283a = r1
                r8.f50284b = r5
                java.lang.String r6 = "photo_upload.png"
                java.lang.Object r9 = Mb.p.m(r8, r6, r9)
                if (r9 != r0) goto L47
                goto L6a
            L47:
                com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r9 = (com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse) r9
                p202ja.T0.n(r5)
                java.lang.String r1 = r1.toString()
                ja.E0 r6 = p202ja.T0.e()
                O2.e$a<java.lang.String> r7 = p202ja.T0.f60567j
                r6.h(r7, r1)
                java.lang.String r9 = r9.getToken()
                r2.setImageToken(r9)
                r8.f50283a = r4
                r8.f50284b = r3
                java.lang.Object r9 = r2.checkSocialProfile(r8)
                if (r9 != r0) goto L6b
            L6a:
                return r0
            L6b:
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r9 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r9
                if (r9 == 0) goto L7a
                com.apple.android.music.mediaapi.models.SocialProfile r8 = r9.getSocialProfile()
                if (r8 == 0) goto L76
                goto L77
            L76:
                r5 = 0
            L77:
                p202ja.T0.l(r5)
            L7a:
                r2.createLiteProfile()
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            L80:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                r2.proceedWithSession(r4, r4)
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.social.lightidentity.JoinSocialSessionModel.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApi();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final byte[] readImageBytes(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return null;
        }
        try {
            return li.d.i(new File(path));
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
        c cVar;
        Attributes attributes;
        Boolean isOnboarded;
        SocialProfile socialProfile;
        Attributes attributes2;
        MediaEntity[] data;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f50278d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f50278d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objM = cVar.f50276b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f50278d;
        if (i11 == 0) {
            r.b(objM);
            String strStoreFrontLanguageOrDefault = v.e().d().storeFrontLanguageOrDefault();
            InterfaceC6589a mediaApi = getMediaApi();
            Qb.a.f15781a.getClass();
            boolean zJ = Qb.a.j();
            cVar.f50275a = this;
            cVar.f50278d = 1;
            objM = mediaApi.M(strStoreFrontLanguageOrDefault, zJ, cVar);
            if (objM == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = cVar.f50275a;
            r.b(objM);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objM;
        MediaEntity mediaEntity = (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) ? null : (MediaEntity) n.S(data);
        PersonalSocialProfile personalSocialProfile = mediaEntity instanceof PersonalSocialProfile ? (PersonalSocialProfile) mediaEntity : null;
        this.socialProfile = personalSocialProfile != null ? personalSocialProfile.getSocialProfile() : null;
        if (personalSocialProfile != null && (attributes2 = personalSocialProfile.getAttributes()) != null) {
            attributes2.getIsOnboarded();
        }
        if (personalSocialProfile != null && (socialProfile = personalSocialProfile.getSocialProfile()) != null) {
            socialProfile.getTitle();
        }
        T0.m((personalSocialProfile == null || (attributes = personalSocialProfile.getAttributes()) == null || (isOnboarded = attributes.getIsOnboarded()) == null) ? false : isOnboarded.booleanValue());
        return personalSocialProfile;
    }

    public final void createLiteProfile() {
        d dVar = new d(D.a.f13561a);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(dVar), null, new e(null), 2);
    }

    public final a getCallbacks() {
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
        Boolean bool = T0.f60572p;
        if (bool != null) {
            return bool.booleanValue();
        }
        synchronized (T0.f60558a) {
            Boolean bool2 = T0.f60572p;
            if (bool2 != null) {
                return bool2.booleanValue();
            }
            Xj.c cVar = Y.f13596a;
            Boolean bool3 = (Boolean) C1699g.d(Xj.b.f26480b, new S0(2, null));
            boolean zBooleanValue = bool3.booleanValue();
            T0.f60572p = bool3;
            return zBooleanValue;
        }
    }

    public abstract Map<String, Object> parseArguments(Bundle bundle);

    public abstract void proceedWithSession(String socialProfileName, String socialProfileId);

    public final void setCallbacks(a aVar) {
        this.callbacks = aVar;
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
        kotlin.jvm.internal.l.g(profileImageUrl, "profileImageUrl");
        f fVar = new f(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(fVar), null, new g(profileImageUrl, this, null), 2);
    }
}
