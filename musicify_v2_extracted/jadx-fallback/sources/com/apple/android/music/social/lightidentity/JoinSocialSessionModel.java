package com.apple.android.music.social.lightidentity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b'\u0018\u0000 L2\u00020\u0001:\u0002MNB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\t\u0010\nJ'\u0010\f\u001a\u0004\u0018\u00010\u00072\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006H&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0010\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\u0007H&¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0019\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H&¢\u0006\u0004\b\u001b\u0010\u000fJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u001fH\u0086@¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0018¢\u0006\u0004\b\"\u0010\u0003J\u0015\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u001cH\u0016¢\u0006\u0004\b&\u0010\u001eJ\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+R\u0017\u0010-\u001a\u00020,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R$\u00101\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u000f\"\u0004\b4\u0010%R$\u00105\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00102\u001a\u0004\b6\u0010\u000f\"\u0004\b7\u0010%R$\u00109\u001a\u0004\u0018\u0001088\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010@\u001a\u0004\u0018\u00010?8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\u001b\u0010K\u001a\u00020F8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J¨\u0006O"}, d2 = {"Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "Landroid/os/Bundle;", "bundle", "", "", "", "parseArguments", "(Landroid/os/Bundle;)Ljava/util/Map;", "dataInfo", "getUpsellTitle", "(Ljava/util/Map;)Ljava/lang/String;", "getUpsellMessage", "()Ljava/lang/String;", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "", "getUpsellTopImage", "()I", "socialProfileName", "socialProfileId", "", "proceedWithSession", "(Ljava/lang/String;Ljava/lang/String;)V", "getUpsellHeader", "", "hasProfile", "()Z", "Lcom/apple/android/music/mediaapi/models/PersonalSocialProfile;", "checkSocialProfile", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createLiteProfile", "profileImageUrl", "updateProfileImage", "(Ljava/lang/String;)V", "checkForSelfIdentity", "Landroid/net/Uri;", "uri", "", "readImageBytes", "(Landroid/net/Uri;)[B", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasAcceptedTerms", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getHasAcceptedTerms", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "userName", "Ljava/lang/String;", "getUserName", "setUserName", "imageToken", "getImageToken", "setImageToken", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "socialProfile", "Lcom/apple/android/music/mediaapi/models/SocialProfile;", "getSocialProfile", "()Lcom/apple/android/music/mediaapi/models/SocialProfile;", "setSocialProfile", "(Lcom/apple/android/music/mediaapi/models/SocialProfile;)V", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "callbacks", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "getCallbacks", "()Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;", "setCallbacks", "(Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel$a;)V", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Companion", "b", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class JoinSocialSessionModel extends androidx.lifecycle.b0 {
    public static final int $stable = 8;
    public static final com.apple.android.music.social.lightidentity.JoinSocialSessionModel.b Companion = null;
    private static final java.lang.String IMAGE_FILE_NAME = "photo_upload.png";
    private static final java.lang.String KEY_UPSELL_API_RESULT = "COLLAB_UPSELL_API_RESULT";
    private static final java.lang.String KEY_UPSELL_DISMISSED = "COLLAB_UPSELL_DISMISSED";
    private static final java.lang.String TAG = "JoinSocialSessionModel";
    private com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a callbacks;
    private final java.util.concurrent.atomic.AtomicBoolean hasAcceptedTerms;
    private java.lang.String imageToken;
    private final p020ai.k mediaApi$delegate;
    private com.apple.android.music.mediaapi.models.SocialProfile socialProfile;
    private java.lang.String userName;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        default void a() {
                r0 = this;
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                return
        }

        default void b() {
                r0 = this;
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel", f = "JoinSocialSessionModel.kt", l = {71}, m = "checkSocialProfile")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.social.lightidentity.JoinSocialSessionModel f50275a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50276b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.JoinSocialSessionModel f50277c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50278d;

        public c(com.apple.android.music.social.lightidentity.JoinSocialSessionModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.lightidentity.JoinSocialSessionModel.c> r2) {
                r0 = this;
                r0.f50277c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f50276b = r2
                int r2 = r1.f50278d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f50278d = r2
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r2 = r1.f50277c
                java.lang.Object r1 = r2.checkSocialProfile(r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends p108ei.a implements Nj.D {
        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$createLiteProfile$1", f = "JoinSocialSessionModel.kt", l = {106}, m = "invokeSuspend")
    public static final class e extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50279a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50280b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.JoinSocialSessionModel f50281c;

        public e(com.apple.android.music.social.lightidentity.JoinSocialSessionModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.lightidentity.JoinSocialSessionModel.e> r2) {
                r0 = this;
                r0.f50281c = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel$e r0 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$e
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r1 = r1.f50281c
                r0.<init>(r1, r3)
                r0.f50280b = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel$e r0 = (com.apple.android.music.social.lightidentity.JoinSocialSessionModel.e) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r199) {
                r198 = this;
                r0 = r198
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r0.f50279a
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r3 = r0.f50281c
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L21
                if (r2 != r4) goto L19
                java.lang.Object r0 = r0.f50280b
                Nj.G r0 = (Nj.G) r0
                p020ai.r.b(r199)
                r0 = r199
                goto L219
            L19:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L21:
                p020ai.r.b(r199)
                java.lang.Object r2 = r0.f50280b
                Nj.G r2 = (Nj.G) r2
                com.apple.android.music.mediaapi.models.internals.Attributes r6 = new com.apple.android.music.mediaapi.models.internals.Attributes
                r194 = -1
                r195 = -1
                r196 = 16777215(0xffffff, float:2.3509886E-38)
                r197 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r10 = 0
                r11 = 0
                r12 = 0
                r13 = 0
                r14 = 0
                r15 = 0
                r16 = 0
                r17 = 0
                r18 = 0
                r19 = 0
                r20 = 0
                r21 = 0
                r22 = 0
                r23 = 0
                r24 = 0
                r25 = 0
                r26 = 0
                r27 = 0
                r28 = 0
                r29 = 0
                r30 = 0
                r31 = 0
                r32 = 0
                r33 = 0
                r34 = 0
                r35 = 0
                r36 = 0
                r37 = 0
                r38 = 0
                r39 = 0
                r40 = 0
                r41 = 0
                r42 = 0
                r43 = 0
                r44 = 0
                r45 = 0
                r46 = 0
                r47 = 0
                r48 = 0
                r49 = 0
                r50 = 0
                r51 = 0
                r52 = 0
                r53 = 0
                r54 = 0
                r55 = 0
                r56 = 0
                r57 = 0
                r58 = 0
                r59 = 0
                r60 = 0
                r61 = 0
                r62 = 0
                r63 = 0
                r64 = 0
                r65 = 0
                r66 = 0
                r67 = 0
                r68 = 0
                r69 = 0
                r70 = 0
                r71 = 0
                r72 = 0
                r73 = 0
                r74 = 0
                r75 = 0
                r76 = 0
                r77 = 0
                r78 = 0
                r79 = 0
                r80 = 0
                r81 = 0
                r82 = 0
                r83 = 0
                r84 = 0
                r85 = 0
                r86 = 0
                r87 = 0
                r88 = 0
                r89 = 0
                r90 = 0
                r91 = 0
                r92 = 0
                r93 = 0
                r94 = 0
                r95 = 0
                r96 = 0
                r97 = 0
                r98 = 0
                r99 = 0
                r100 = 0
                r101 = 0
                r102 = 0
                r103 = 0
                r104 = 0
                r105 = 0
                r106 = 0
                r107 = 0
                r108 = 0
                r109 = 0
                r110 = 0
                r111 = 0
                r112 = 0
                r113 = 0
                r114 = 0
                r115 = 0
                r116 = 0
                r117 = 0
                r118 = 0
                r119 = 0
                r120 = 0
                r121 = 0
                r122 = 0
                r123 = 0
                r124 = 0
                r125 = 0
                r126 = 0
                r127 = 0
                r128 = 0
                r129 = 0
                r130 = 0
                r131 = 0
                r132 = 0
                r133 = 0
                r134 = 0
                r135 = 0
                r136 = 0
                r137 = 0
                r138 = 0
                r139 = 0
                r140 = 0
                r141 = 0
                r142 = 0
                r143 = 0
                r144 = 0
                r145 = 0
                r146 = 0
                r147 = 0
                r148 = 0
                r149 = 0
                r150 = 0
                r151 = 0
                r152 = 0
                r153 = 0
                r154 = 0
                r155 = 0
                r156 = 0
                r157 = 0
                r158 = 0
                r159 = 0
                r160 = 0
                r161 = 0
                r162 = 0
                r163 = 0
                r164 = 0
                r165 = 0
                r166 = 0
                r167 = 0
                r168 = 0
                r169 = 0
                r170 = 0
                r171 = 0
                r172 = 0
                r173 = 0
                r174 = 0
                r175 = 0
                r176 = 0
                r177 = 0
                r178 = 0
                r179 = 0
                r180 = 0
                r181 = 0
                r182 = 0
                r183 = 0
                r184 = 0
                r185 = 0
                r186 = 0
                r187 = 0
                r188 = 0
                r189 = 0
                r190 = 0
                r191 = -1
                r192 = -1
                r193 = -1
                r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192, r193, r194, r195, r196, r197)
                r6.setPreviewProgress(r5)
                java.lang.String r7 = r3.getUserName()
                r6.setName(r7)
                java.lang.String r7 = r3.getImageToken()
                r6.setArtworkToken(r7)
                java.lang.String r7 = "displayName"
                java.lang.String r8 = "collaboration"
                java.lang.String[] r7 = new java.lang.String[]{r7, r8}
                r6.setAcceptedTerms(r7)
                kotlin.Pair r7 = new kotlin.Pair
                java.lang.String r8 = "attributes"
                r7.<init>(r8, r6)
                kotlin.Pair[] r6 = new kotlin.Pair[]{r7}
                java.util.LinkedHashMap r6 = p042bi.H.t(r6)
                Qb.a r7 = Qb.a.f15781a
                r7.getClass()
                boolean r7 = Qb.a.j()
                lb.b r8 = D1.v.e()
                com.apple.android.music.storeapi.stores.ConfigurationStore r8 = r8.d()
                java.lang.String r8 = r8.storeFrontLanguageOrDefault()
                java.util.HashMap r9 = new java.util.HashMap
                r9.<init>()
                boolean r10 = A.b.g()
                if (r10 == 0) goto L1f0
                if (r7 != 0) goto L1f7
            L1f0:
                java.lang.String r7 = "with"
                java.lang.String r10 = "nonSubscribers,nonOnboarded"
                r9.put(r7, r10)
            L1f7:
                java.lang.String r7 = "representation"
                java.lang.String r10 = "resources"
                r9.put(r7, r10)
                java.lang.String r7 = "include"
                java.lang.String r10 = "social-profile"
                r9.put(r7, r10)
                java.lang.String r7 = "l"
                r9.put(r7, r8)
                w9.a r7 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getMediaApi(r3)
                r0.f50280b = r2
                r0.f50279a = r4
                java.lang.Object r0 = r7.U(r9, r6, r0)
                if (r0 != r1) goto L219
                return r1
            L219:
                com.apple.android.music.mediaapi.repository.MediaApiResponse r0 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r0
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                if (r0 == 0) goto L223
                r0.getHttpStatusCode()
            L223:
                if (r0 == 0) goto L22a
                java.lang.Integer r1 = r0.getHttpStatusCode()
                goto L22b
            L22a:
                r1 = r5
            L22b:
                if (r1 == 0) goto L297
                ui.f r2 = new ui.f
                r6 = 200(0xc8, float:2.8E-43)
                r7 = 204(0xcc, float:2.86E-43)
                r2.<init>(r6, r7, r4)
                int r1 = r1.intValue()
                boolean r1 = r2.g(r1)
                if (r1 == 0) goto L297
                com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getData()
                if (r0 == 0) goto L24d
                java.lang.Object r0 = p042bi.n.S(r0)
                com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
                goto L24e
            L24d:
                r0 = r5
            L24e:
                boolean r1 = r0 instanceof com.apple.android.music.mediaapi.models.PersonalSocialProfile
                if (r1 == 0) goto L255
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r0 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r0
                goto L256
            L255:
                r0 = r5
            L256:
                if (r0 == 0) goto L290
                com.apple.android.music.mediaapi.models.SocialProfile r1 = r0.getSocialProfile()
                r3.setSocialProfile(r1)
                com.apple.android.music.mediaapi.models.SocialProfile r1 = r3.getSocialProfile()
                if (r1 == 0) goto L266
                goto L267
            L266:
                r4 = 0
            L267:
                p202ja.T0.l(r4)
                if (r4 != 0) goto L273
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                r3.proceedWithSession(r5, r5)
                goto L2b3
            L273:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                com.apple.android.music.mediaapi.models.internals.Attributes r0 = r0.getAttributes()
                if (r0 == 0) goto L281
                java.lang.String r0 = r0.getName()
                goto L282
            L281:
                r0 = r5
            L282:
                com.apple.android.music.mediaapi.models.SocialProfile r1 = r3.getSocialProfile()
                if (r1 == 0) goto L28c
                java.lang.String r5 = r1.getId()
            L28c:
                r3.proceedWithSession(r0, r5)
                goto L2b3
            L290:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                r3.proceedWithSession(r5, r5)
                goto L2b3
            L297:
                java.lang.Exception r1 = new java.lang.Exception
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                java.lang.String r4 = " Social Profile not created. Response: "
                r2.<init>(r4)
                r2.append(r0)
                java.lang.String r0 = r2.toString()
                r1.<init>(r0)
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                r1.getMessage()
                r3.proceedWithSession(r5, r5)
            L2b3:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.JoinSocialSessionModel f50282a;

        public f(com.apple.android.music.social.lightidentity.JoinSocialSessionModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50282a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r1, java.lang.Throwable r2) {
                r0 = this;
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel.access$getTAG$cp()
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r0.f50282a
                r1 = 0
                r0.proceedWithSession(r1, r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionModel$updateProfileImage$1", f = "JoinSocialSessionModel.kt", l = {150, 154}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.net.Uri f50283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f50285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.JoinSocialSessionModel f50286d;

        public g(java.lang.String r1, com.apple.android.music.social.lightidentity.JoinSocialSessionModel r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.lightidentity.JoinSocialSessionModel.g> r3) {
                r0 = this;
                r0.f50285c = r1
                r0.f50286d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel$g r2 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$g
                java.lang.String r0 = r1.f50285c
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r1 = r1.f50286d
                r2.<init>(r0, r1, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel$g r0 = (com.apple.android.music.social.lightidentity.JoinSocialSessionModel.g) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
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
        }
    }

    static {
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b r0 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$b
            r0.<init>()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel.Companion = r0
            return
    }

    public JoinSocialSessionModel() {
            r2 = this;
            r2.<init>()
            java.util.concurrent.atomic.AtomicBoolean r0 = new java.util.concurrent.atomic.AtomicBoolean
            r1 = 0
            r0.<init>(r1)
            r2.hasAcceptedTerms = r0
            Ua.N r0 = new Ua.N
            r1 = 2
            r0.<init>(r1)
            ai.t r0 = p020ai.l.b(r0)
            r2.mediaApi$delegate = r0
            return
    }

    public static /* synthetic */ p455w9.InterfaceC6589a a() {
            w9.a r0 = mediaApi_delegate$lambda$0()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getKEY_UPSELL_API_RESULT$cp() {
            java.lang.String r0 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.KEY_UPSELL_API_RESULT
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getKEY_UPSELL_DISMISSED$cp() {
            java.lang.String r0 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.KEY_UPSELL_DISMISSED
            return r0
    }

    public static final /* synthetic */ p455w9.InterfaceC6589a access$getMediaApi(com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0) {
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.TAG
            return r0
    }

    public static final /* synthetic */ byte[] access$readImageBytes(com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0, android.net.Uri r1) {
            byte[] r0 = r0.readImageBytes(r1)
            return r0
    }

    private final p455w9.InterfaceC6589a getMediaApi() {
            r0 = this;
            ai.k r0 = r0.mediaApi$delegate
            java.lang.Object r0 = r0.getValue()
            w9.a r0 = (p455w9.InterfaceC6589a) r0
            return r0
    }

    private static final p455w9.InterfaceC6589a mediaApi_delegate$lambda$0() {
            com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder$Companion r0 = com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder.Companion
            w9.a r0 = r0.getMediaApi()
            return r0
    }

    private final byte[] readImageBytes(android.net.Uri r2) {
            r1 = this;
            java.lang.String r1 = r2.getPath()
            if (r1 != 0) goto L7
            goto L14
        L7:
            java.io.File r0 = new java.io.File     // Catch: java.io.IOException -> L11
            r0.<init>(r1)     // Catch: java.io.IOException -> L11
            byte[] r1 = li.d.i(r0)     // Catch: java.io.IOException -> L11
            return r1
        L11:
            r2.toString()
        L14:
            r1 = 0
            return r1
    }

    public boolean checkForSelfIdentity() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final java.lang.Object checkSocialProfile(kotlin.coroutines.Continuation<? super com.apple.android.music.mediaapi.models.PersonalSocialProfile> r6) {
            r5 = this;
            boolean r0 = r6 instanceof com.apple.android.music.social.lightidentity.JoinSocialSessionModel.c
            if (r0 == 0) goto L13
            r0 = r6
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$c r0 = (com.apple.android.music.social.lightidentity.JoinSocialSessionModel.c) r0
            int r1 = r0.f50278d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50278d = r1
            goto L18
        L13:
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$c r0 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f50276b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f50278d
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r5 = r0.f50275a
            p020ai.r.b(r6)
            goto L58
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L31:
            p020ai.r.b(r6)
            lb.b r6 = D1.v.e()
            com.apple.android.music.storeapi.stores.ConfigurationStore r6 = r6.d()
            java.lang.String r6 = r6.storeFrontLanguageOrDefault()
            w9.a r2 = r5.getMediaApi()
            Qb.a r4 = Qb.a.f15781a
            r4.getClass()
            boolean r4 = Qb.a.j()
            r0.f50275a = r5
            r0.f50278d = r3
            java.lang.Object r6 = r2.M(r6, r4, r0)
            if (r6 != r1) goto L58
            return r1
        L58:
            com.apple.android.music.mediaapi.repository.MediaApiResponse r6 = (com.apple.android.music.mediaapi.repository.MediaApiResponse) r6
            r0 = 0
            if (r6 == 0) goto L6a
            com.apple.android.music.mediaapi.models.MediaEntity[] r6 = r6.getData()
            if (r6 == 0) goto L6a
            java.lang.Object r6 = p042bi.n.S(r6)
            com.apple.android.music.mediaapi.models.MediaEntity r6 = (com.apple.android.music.mediaapi.models.MediaEntity) r6
            goto L6b
        L6a:
            r6 = r0
        L6b:
            boolean r1 = r6 instanceof com.apple.android.music.mediaapi.models.PersonalSocialProfile
            if (r1 == 0) goto L72
            com.apple.android.music.mediaapi.models.PersonalSocialProfile r6 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r6
            goto L73
        L72:
            r6 = r0
        L73:
            if (r6 == 0) goto L79
            com.apple.android.music.mediaapi.models.SocialProfile r0 = r6.getSocialProfile()
        L79:
            r5.socialProfile = r0
            if (r6 == 0) goto L86
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto L86
            r5.isOnboarded()
        L86:
            if (r6 == 0) goto L91
            com.apple.android.music.mediaapi.models.SocialProfile r5 = r6.getSocialProfile()
            if (r5 == 0) goto L91
            r5.getTitle()
        L91:
            if (r6 == 0) goto La4
            com.apple.android.music.mediaapi.models.internals.Attributes r5 = r6.getAttributes()
            if (r5 == 0) goto La4
            java.lang.Boolean r5 = r5.isOnboarded()
            if (r5 == 0) goto La4
            boolean r5 = r5.booleanValue()
            goto La5
        La4:
            r5 = 0
        La5:
            p202ja.T0.m(r5)
            return r6
    }

    public final void createLiteProfile() {
            r4 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$d r1 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$d
            r1.<init>(r0)
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r1 = r2.plus(r1)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$e r2 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$e
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a getCallbacks() {
            r0 = this;
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$a r0 = r0.callbacks
            return r0
    }

    public final java.util.concurrent.atomic.AtomicBoolean getHasAcceptedTerms() {
            r0 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r0.hasAcceptedTerms
            return r0
    }

    public final java.lang.String getImageToken() {
            r0 = this;
            java.lang.String r0 = r0.imageToken
            return r0
    }

    public abstract java.lang.String getLoaderDisplayText();

    public final com.apple.android.music.mediaapi.models.SocialProfile getSocialProfile() {
            r0 = this;
            com.apple.android.music.mediaapi.models.SocialProfile r0 = r0.socialProfile
            return r0
    }

    public abstract java.lang.String getUpsellButtonLabel();

    public abstract java.lang.String getUpsellHeader();

    public abstract java.lang.String getUpsellMessage();

    public abstract java.lang.String getUpsellTitle(java.util.Map<java.lang.String, ? extends java.lang.Object> r1);

    public abstract int getUpsellTopImage();

    public abstract java.lang.String getUpsellWarningMessage();

    public final java.lang.String getUserName() {
            r0 = this;
            java.lang.String r0 = r0.userName
            return r0
    }

    public final boolean hasProfile() {
            r4 = this;
            java.lang.Boolean r4 = p202ja.T0.f60572p
            if (r4 == 0) goto L9
            boolean r4 = r4.booleanValue()
            return r4
        L9:
            ja.T0 r4 = p202ja.T0.f60558a
            monitor-enter(r4)
            java.lang.Boolean r0 = p202ja.T0.f60572p     // Catch: java.lang.Throwable -> L16
            if (r0 == 0) goto L18
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L16
            monitor-exit(r4)
            return r0
        L16:
            r0 = move-exception
            goto L31
        L18:
            Xj.c r0 = Nj.Y.f13596a     // Catch: java.lang.Throwable -> L16
            Xj.b r0 = Xj.b.f26480b     // Catch: java.lang.Throwable -> L16
            ja.S0 r1 = new ja.S0     // Catch: java.lang.Throwable -> L16
            r2 = 2
            r3 = 0
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L16
            java.lang.Object r0 = Nj.C1699g.d(r0, r1)     // Catch: java.lang.Throwable -> L16
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L16
            boolean r1 = r0.booleanValue()     // Catch: java.lang.Throwable -> L16
            p202ja.T0.f60572p = r0     // Catch: java.lang.Throwable -> L16
            monitor-exit(r4)
            return r1
        L31:
            monitor-exit(r4)
            throw r0
    }

    public abstract java.util.Map<java.lang.String, java.lang.Object> parseArguments(android.os.Bundle r1);

    public abstract void proceedWithSession(java.lang.String r1, java.lang.String r2);

    public final void setCallbacks(com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a r1) {
            r0 = this;
            r0.callbacks = r1
            return
    }

    public final void setImageToken(java.lang.String r1) {
            r0 = this;
            r0.imageToken = r1
            return
    }

    public final void setSocialProfile(com.apple.android.music.mediaapi.models.SocialProfile r1) {
            r0 = this;
            r0.socialProfile = r1
            return
    }

    public final void setUserName(java.lang.String r1) {
            r0 = this;
            r0.userName = r1
            return
    }

    public final void updateProfileImage(java.lang.String r5) {
            r4 = this;
            java.lang.String r0 = "profileImageUrl"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$f r0 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$f
            r0.<init>(r4)
            u3.a r1 = androidx.lifecycle.c0.a(r4)
            Xj.c r2 = Nj.Y.f13596a
            Xj.b r2 = Xj.b.f26480b
            ei.e r0 = r2.plus(r0)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$g r2 = new com.apple.android.music.social.lightidentity.JoinSocialSessionModel$g
            r3 = 0
            r2.<init>(r5, r4, r3)
            r4 = 2
            Nj.C1699g.c(r1, r0, r3, r2, r4)
            return
    }
}
