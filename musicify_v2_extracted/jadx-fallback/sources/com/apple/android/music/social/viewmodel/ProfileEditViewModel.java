package com.apple.android.music.social.viewmodel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0017\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004\u0087\u0001\u0088\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0016J3\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0013\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u001f\u0010\u0016J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0004¢\u0006\u0004\b!\u0010\"J7\u0010&\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0004¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0004¢\u0006\u0004\b(\u0010)J\"\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@¢\u0006\u0004\b-\u0010.J\"\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@¢\u0006\u0004\b/\u0010.J\u0011\u00101\u001a\u0004\u0018\u000100H\u0004¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000200H\u0084@¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010,H\u0004¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0004¢\u0006\u0004\b<\u0010=J\u001b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020:2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\r2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bE\u0010FJ5\u0010H\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010G\u001a\u00020\r¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u000fH\u0002¢\u0006\u0004\bJ\u0010\u0016J*\u0010L\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010K\u001a\u00020@H\u0082@¢\u0006\u0004\bL\u0010MJ-\u0010T\u001a\u00020\u000f2\n\u0010P\u001a\u00060Nj\u0002`O2\u0006\u0010Q\u001a\u00020@2\b\b\u0002\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ\u001b\u0010X\u001a\u0004\u0018\u0001002\b\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bX\u0010YR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010]\u001a\u0004\b^\u0010\fR$\u0010`\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0\b8\u0006¢\u0006\f\n\u0004\bf\u0010]\u001a\u0004\bg\u0010\fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010]R\"\u0010j\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010]R&\u0010k\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010]R\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010o\u001a\u00020l8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bo\u0010n\u001a\u0004\bp\u0010qR(\u0010w\u001a\u0004\u0018\u00010@2\b\u0010r\u001a\u0004\u0018\u00010@8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010z\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010)\"\u0004\by\u0010\u0011R$\u0010}\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010)\"\u0004\b|\u0010\u0011R+\u0010\u0082\u0001\u001a\u0004\u0018\u00010V2\b\u0010r\u001a\u0004\u0018\u00010V8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0084\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\b8F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\fR\u0019\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\b8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\f¨\u0006\u0089\u0001"}, d2 = {"Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", "application", "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "", "getUpdateSocialProfileResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "", "loading", "", "setLoading", "(Z)V", "getUpdateUserProfileUIWithCropImageURI", "updateUserProfile", "updateUserProfileUIWithCropImageURI", "invalidate", "()V", "loadUserProfileWithHandleSuggestion", "Lcom/apple/android/music/storeapi/model/UserProfile;", "currentProfile", "shouldUpdateUserProfilePrivacy", "Lcom/google/android/material/textfield/TextInputEditText;", "userHandleEditText", "userNameEditText", "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)V", "postLoadingState", "", "validateAndGetDsid", "()Ljava/lang/Long;", "shouldUpdatePrivacy", "handleEditText", "nameEditText", "buildProfileUpdateObject", "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)Lcom/apple/android/music/storeapi/model/UserProfile;", "shouldUploadProfileImage", "()Z", "dsid", "updateProfile", "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "updateProfileWithImage", "(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfileWithoutImage", "", "readImageData", "()[B", "imageData", "Lcom/apple/android/music/storeapi/model/UserProfileImage;", "uploadImageToServer", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile", "postSuccessResult", "(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)V", "Ldb/f;", "failure", "postUpdateFailure", "(Ldb/f;)V", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "", "suggestedHandleFrom", "(Lcom/apple/android/music/mediaapi/models/Error;)Ljava/lang/String;", "profileWriteFailureFor", "(Lcom/apple/android/music/mediaapi/models/Error;)Ldb/f;", "isHandleAlreadyInUse", "(Lcom/apple/android/music/mediaapi/models/Error;)Z", "ignoreHandle", "createUserProfileUploadObject", "(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Z)Lcom/apple/android/music/storeapi/model/UserProfile;", "updateSharedPreferencesForImage", "updateType", "executeProfileUpdate", "(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "logMessage", "Lcom/apple/android/music/common/U0;", "state", "postError", "(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V", "Landroid/net/Uri;", "uri", "getImageAsByteArray", "(Landroid/net/Uri;)[B", "Landroidx/lifecycle/SavedStateHandle;", "getSavedStateHandle", "()Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/MutableLiveData;", "getLoading", "Ld8/a;", "addOnResults", "Ld8/a;", "getAddOnResults", "()Ld8/a;", "setAddOnResults", "(Ld8/a;)V", "pickedImageUri", "getPickedImageUri", "needUpdate", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;", "_userProfileResult", "_updateSocialProfileResult", "LNj/D;", "userProfileErrorHandler", "LNj/D;", "updateUserProfileErrorHandler", "getUpdateUserProfileErrorHandler", "()LNj/D;", "value", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "imageUrl", "getHasProfileChanged", "setHasProfileChanged", "hasProfileChanged", "getHasProfileImageChanged", "setHasProfileImageChanged", "hasProfileImageChanged", "getCroppedImageFileUri", "()Landroid/net/Uri;", "setCroppedImageFileUri", "(Landroid/net/Uri;)V", "croppedImageFileUri", "getUserProfileResult", "userProfileResult", "isLoadingLiveData", "Companion", "a", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ProfileEditViewModel extends com.apple.android.music.social.viewmodel.SocialViewModel {
    public static final int $stable = 8;
    public static final com.apple.android.music.social.viewmodel.ProfileEditViewModel.a Companion = null;
    private static final java.lang.String ERROR_CODE_HANDLE_ALREADY_IN_USE = "40901";
    private static final int HTTP_STATUS_CONFLICT = 409;
    public static final java.lang.String IMAGE_FILE_NAME = "photo_upload.png";
    private static final java.lang.String KEY_CROPPED_IMAGE_URI = "profileEdit.croppedImageFileUri";
    private static final java.lang.String KEY_HAS_PROFILE_CHANGED = "profileEdit.hasProfileChanged";
    private static final java.lang.String KEY_HAS_PROFILE_IMAGE_CHANGED = "profileEdit.hasProfileImageChanged";
    private static final java.lang.String KEY_IMAGE_URL = "profileEdit.imageUrl";
    private static final java.lang.String KEY_PICKED_IMAGE_URI = "profileEdit.pickedImageUri";
    private androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> _updateSocialProfileResult;
    private final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.social.viewmodel.ProfileEditViewModel.b>> _userProfileResult;
    private p076d8.a addOnResults;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> loading;
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> needUpdate;
    private final androidx.lifecycle.MutableLiveData<android.net.Uri> pickedImageUri;
    private final androidx.lifecycle.SavedStateHandle savedStateHandle;
    private final Nj.D updateUserProfileErrorHandler;
    private final Nj.D userProfileErrorHandler;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final com.apple.android.music.storeapi.model.UserProfile f50310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f50311b;

        public b(com.apple.android.music.storeapi.model.UserProfile r1, java.lang.String r2) {
                r0 = this;
                r0.<init>()
                r0.f50310a = r1
                r0.f50311b = r2
                return
        }

        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.social.viewmodel.ProfileEditViewModel.b
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$b r5 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.b) r5
                com.apple.android.music.storeapi.model.UserProfile r1 = r5.f50310a
                com.apple.android.music.storeapi.model.UserProfile r3 = r4.f50310a
                boolean r1 = kotlin.jvm.internal.l.c(r3, r1)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r4 = r4.f50311b
                java.lang.String r5 = r5.f50311b
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L22
                return r2
            L22:
                return r0
        }

        public final int hashCode() {
                r2 = this;
                r0 = 0
                com.apple.android.music.storeapi.model.UserProfile r1 = r2.f50310a
                if (r1 != 0) goto L7
                r1 = r0
                goto Lb
            L7:
                int r1 = r1.hashCode()
            Lb:
                int r1 = r1 * 31
                java.lang.String r2 = r2.f50311b
                if (r2 != 0) goto L12
                goto L16
            L12:
                int r0 = r2.hashCode()
            L16:
                int r1 = r1 + r0
                return r1
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "UserProfileData(userProfile="
                r0.<init>(r1)
                com.apple.android.music.storeapi.model.UserProfile r1 = r2.f50310a
                r0.append(r1)
                java.lang.String r1 = ", suggestedHandle="
                r0.append(r1)
                java.lang.String r2 = r2.f50311b
                r0.append(r2)
                java.lang.String r2 = ")"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", f = "ProfileEditViewModel.kt", l = {528}, m = "executeProfileUpdate")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.social.viewmodel.ProfileEditViewModel f50312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.lang.String f50313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50314c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.ProfileEditViewModel f50315d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50316e;

        public c(com.apple.android.music.social.viewmodel.ProfileEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.ProfileEditViewModel.c> r2) {
                r0 = this;
                r0.f50315d = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                r6 = this;
                r6.f50314c = r7
                int r7 = r6.f50316e
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r7 = r7 | r0
                r6.f50316e = r7
                r3 = 0
                r4 = 0
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r0 = r6.f50315d
                r1 = 0
                r5 = r6
                java.lang.Object r6 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.access$executeProfileUpdate(r0, r1, r3, r4, r5)
                return r6
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$loadUserProfileWithHandleSuggestion$1", f = "ProfileEditViewModel.kt", l = {191, 199}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.storeapi.model.UserProfile f50317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.ProfileEditViewModel f50320d;

        public d(com.apple.android.music.social.viewmodel.ProfileEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.ProfileEditViewModel.d> r2) {
                r0 = this;
                r0.f50320d = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$d r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$d
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r1 = r1.f50320d
                r0.<init>(r1, r3)
                r0.f50319c = r2
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$d r0 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.d) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
                r13 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r13.f50318b
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r2 = r13.f50320d
                java.lang.String r3 = "<this>"
                r4 = 2
                r5 = 0
                r6 = 1
                r7 = 0
                if (r1 == 0) goto L34
                if (r1 == r6) goto L28
                if (r1 != r4) goto L20
                com.apple.android.music.storeapi.model.UserProfile r0 = r13.f50317a
                java.lang.Object r13 = r13.f50319c
                Nj.G r13 = (Nj.G) r13
                p020ai.r.b(r14)     // Catch: java.lang.Exception -> L1d
                goto Ldb
            L1d:
                r14 = move-exception
                goto Le5
            L20:
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
                r13.<init>(r14)
                throw r13
            L28:
                java.lang.Object r1 = r13.f50319c
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r14)
                r12 = r1
                r1 = r14
                r14 = r12
                goto Lbf
            L34:
                p020ai.r.b(r14)
                java.lang.Object r14 = r13.f50319c
                Nj.G r14 = (Nj.G) r14
                kotlin.jvm.internal.l.g(r14, r3)
                r2.setLoading(r6)
                androidx.lifecycle.MutableLiveData r1 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r8 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r9 = com.apple.android.music.common.U0.LOADING
                r8.<init>(r9, r7, r7)
                r1.postValue(r8)
                lb.b r1 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
                if (r1 != 0) goto L7e
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "AccountStore is null"
                r13.<init>(r0)
                I.q0 r0 = new I.q0
                r1 = 9
                r0.<init>(r13, r1)
                C3.C0984b.i(r14, r0)
                r2.setLoading(r5)
                androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r7, r13)
                r14.postValue(r0)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            L7e:
                long r8 = r1.dsid()
                r10 = 0
                int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
                if (r1 != 0) goto Lb1
                java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
                java.lang.String r0 = "Invalid DSID: "
                java.lang.String r0 = C3.J.b(r8, r0)
                r13.<init>(r0)
                F5.j r0 = new F5.j
                r1 = 8
                r0.<init>(r13, r1)
                C3.C0984b.i(r14, r0)
                r2.setLoading(r5)
                androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
                r0.<init>(r1, r7, r13)
                r14.postValue(r0)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
            Lb1:
                D1.v.e()
                r13.f50319c = r14
                r13.f50318b = r6
                java.lang.Object r1 = p516zb.q.a(r8, r13)
                if (r1 != r0) goto Lbf
                goto Ld6
            Lbf:
                com.apple.android.music.storeapi.model.UserProfile r1 = (com.apple.android.music.storeapi.model.UserProfile) r1
                kotlin.jvm.internal.l.g(r14, r3)
                Xa.q.a(r1)
                D1.v.e()     // Catch: java.lang.Exception -> Le3
                r13.f50319c = r14     // Catch: java.lang.Exception -> Le3
                r13.f50317a = r1     // Catch: java.lang.Exception -> Le3
                r13.f50318b = r4     // Catch: java.lang.Exception -> Le3
                java.lang.Object r13 = Bb.g.d(r13)     // Catch: java.lang.Exception -> Le3
                if (r13 != r0) goto Ld7
            Ld6:
                return r0
            Ld7:
                r0 = r14
                r14 = r13
                r13 = r0
                r0 = r1
            Ldb:
                com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse r14 = (com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse) r14     // Catch: java.lang.Exception -> L1d
                goto Lf0
            Lde:
                r0 = r14
                r14 = r13
                r13 = r0
                r0 = r1
                goto Le5
            Le3:
                r13 = move-exception
                goto Lde
            Le5:
                Sb.w1 r1 = new Sb.w1
                r4 = 8
                r1.<init>(r14, r4)
                C3.C0984b.i(r13, r1)
                r14 = r7
            Lf0:
                if (r0 == 0) goto Lf7
                java.lang.String r1 = r0.getHandle()
                goto Lf8
            Lf7:
                r1 = r7
            Lf8:
                boolean r1 = android.text.TextUtils.isEmpty(r1)
                if (r1 == 0) goto L127
                if (r14 == 0) goto L105
                java.util.List r1 = r14.getHandles()
                goto L106
            L105:
                r1 = r7
            L106:
                java.util.Collection r1 = (java.util.Collection) r1
                if (r1 == 0) goto L127
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L111
                goto L127
            L111:
                if (r14 == 0) goto L125
                java.util.List r14 = r14.getHandles()
                if (r14 == 0) goto L125
                java.lang.Object r14 = p042bi.v.d0(r14)
                java.lang.String r14 = (java.lang.String) r14
                if (r14 == 0) goto L125
                kotlin.jvm.internal.l.g(r13, r3)
                goto L12b
            L125:
                r14 = r7
                goto L12b
            L127:
                kotlin.jvm.internal.l.g(r13, r3)
                goto L125
            L12b:
                if (r14 == 0) goto L13b
                boolean r1 = Gj.A.Q(r14)
                if (r1 != 0) goto L13b
                if (r0 == 0) goto L138
                r0.setHandle(r14)
            L138:
                kotlin.jvm.internal.l.g(r13, r3)
            L13b:
                r2.setLoading(r5)
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$b r1 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$b
                r1.<init>(r0, r14)
                androidx.lifecycle.MutableLiveData r14 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.SUCCESS
                r0.<init>(r2, r1, r7)
                r14.postValue(r0)
                kotlin.jvm.internal.l.g(r13, r3)
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.ProfileEditViewModel f50321a;

        public e(com.apple.android.music.social.viewmodel.ProfileEditViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50321a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$k r3 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.k.f50341a
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r2 = r2.f50321a
                C3.C0984b.i(r2, r3)
                r3 = 0
                r2.setLoading(r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.access$get_userProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L1a
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L1c
            L1a:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L1c:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements Nj.D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.ProfileEditViewModel f50322a;

        public f(com.apple.android.music.social.viewmodel.ProfileEditViewModel r2) {
                r1 = this;
                Nj.D$a r0 = Nj.D.a.f13561a
                r1.f50322a = r2
                r1.<init>(r0)
                return
        }

        @Override // Nj.D
        public final void handleException(p108ei.e r3, java.lang.Throwable r4) {
                r2 = this;
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$i r3 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.i.f50336a
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r2 = r2.f50322a
                C3.C0984b.i(r2, r3)
                r3 = 0
                r2.setLoading(r3)
                androidx.lifecycle.MutableLiveData r3 = com.apple.android.music.social.viewmodel.ProfileEditViewModel.access$get_updateSocialProfileResult$p(r2)
                com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
                boolean r2 = r2.isNetworkError(r4)
                if (r2 == 0) goto L1a
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.NETWORK_FAIL
                goto L1c
            L1a:
                com.apple.android.music.common.U0 r2 = com.apple.android.music.common.U0.FAIL
            L1c:
                r1 = 0
                r0.<init>(r2, r1, r4)
                r3.postValue(r0)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", f = "ProfileEditViewModel.kt", l = {408, 415}, m = "updateProfileWithImage")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.social.viewmodel.ProfileEditViewModel f50323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.storeapi.model.UserProfile f50324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f50325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50326d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.ProfileEditViewModel f50327e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f50328f;

        public g(com.apple.android.music.social.viewmodel.ProfileEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.ProfileEditViewModel.g> r2) {
                r0 = this;
                r0.f50327e = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
                r3 = this;
                r3.f50326d = r4
                int r4 = r3.f50328f
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r4 = r4 | r0
                r3.f50328f = r4
                r0 = 0
                r4 = 0
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r2 = r3.f50327e
                java.lang.Object r3 = r2.updateProfileWithImage(r0, r4, r3)
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$updateUserProfile$1", f = "ProfileEditViewModel.kt", l = {284, 286}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.ProfileEditViewModel f50331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.storeapi.model.UserProfile f50332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.TextInputEditText f50334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.textfield.TextInputEditText f50335g;

        public h(com.apple.android.music.social.viewmodel.ProfileEditViewModel r1, com.apple.android.music.storeapi.model.UserProfile r2, boolean r3, com.google.android.material.textfield.TextInputEditText r4, com.google.android.material.textfield.TextInputEditText r5, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.ProfileEditViewModel.h> r6) {
                r0 = this;
                r0.f50331c = r1
                r0.f50332d = r2
                r0.f50333e = r3
                r0.f50334f = r4
                r0.f50335g = r5
                r1 = 2
                r0.<init>(r1, r6)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r8, kotlin.coroutines.Continuation<?> r9) {
                r7 = this;
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$h r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$h
                com.google.android.material.textfield.TextInputEditText r4 = r7.f50334f
                com.google.android.material.textfield.TextInputEditText r5 = r7.f50335g
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r1 = r7.f50331c
                com.apple.android.music.storeapi.model.UserProfile r2 = r7.f50332d
                boolean r3 = r7.f50333e
                r6 = r9
                r0.<init>(r1, r2, r3, r4, r5, r6)
                r0.f50330b = r8
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$h r0 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.h) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                r12 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r12.f50329a
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r2 = r12.f50331c
                java.lang.String r3 = "<this>"
                r4 = 2
                r5 = 1
                if (r1 == 0) goto L2a
                if (r1 == r5) goto L21
                if (r1 != r4) goto L19
                java.lang.Object r12 = r12.f50330b
                Nj.G r12 = (Nj.G) r12
                p020ai.r.b(r13)
                goto Laa
            L19:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L21:
                java.lang.Object r12 = r12.f50330b
                Nj.G r12 = (Nj.G) r12
                p020ai.r.b(r13)
                goto L99
            L2a:
                p020ai.r.b(r13)
                java.lang.Object r13 = r12.f50330b
                Nj.G r13 = (Nj.G) r13
                kotlin.jvm.internal.l.g(r13, r3)
                r2.postLoadingState()
                java.lang.Long r1 = r2.validateAndGetDsid()
                if (r1 == 0) goto Lb7
                long r6 = r1.longValue()
                boolean r1 = r2.getHasProfileChanged()
                boolean r8 = r12.f50333e
                com.apple.android.music.storeapi.model.UserProfile r9 = r12.f50332d
                if (r1 == 0) goto L58
                com.google.android.material.textfield.TextInputEditText r1 = r12.f50334f
                com.google.android.material.textfield.TextInputEditText r10 = r12.f50335g
                com.apple.android.music.storeapi.model.UserProfile r1 = r2.buildProfileUpdateObject(r9, r8, r1, r10)
                if (r1 != 0) goto L6c
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            L58:
                com.apple.android.music.storeapi.model.UserProfile r1 = new com.apple.android.music.storeapi.model.UserProfile
                r1.<init>()
                if (r8 == 0) goto L6c
                r8 = 0
                if (r9 == 0) goto L69
                boolean r9 = r9.isPrivate()
                if (r9 != r5) goto L69
                r8 = r5
            L69:
                r1.setPrivate(r8)
            L6c:
                boolean r8 = r2.getHasProfileImageChanged()
                if (r8 == 0) goto L85
                boolean r8 = r2.shouldUploadProfileImage()
                if (r8 != 0) goto L85
                com.apple.android.music.storeapi.model.UserProfileImage$Companion r8 = com.apple.android.music.storeapi.model.UserProfileImage.Companion
                com.apple.android.music.storeapi.model.UserProfileImage$ImageType r9 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.ProfileImage
                java.lang.String r10 = " "
                com.apple.android.music.storeapi.model.UserProfileImage r8 = r8.fromUpdateUser(r9, r10, r10)
                r1.setProfileImage(r8)
            L85:
                boolean r8 = r2.shouldUploadProfileImage()
                if (r8 == 0) goto L9c
                r12.f50330b = r13
                r12.f50329a = r5
                java.lang.Object r12 = r2.updateProfileWithImage(r6, r1, r12)
                if (r12 != r0) goto L96
                goto La6
            L96:
                r11 = r13
                r13 = r12
                r12 = r11
            L99:
                com.apple.android.music.storeapi.model.UpdateProfileStatus r13 = (com.apple.android.music.storeapi.model.UpdateProfileStatus) r13
                goto Lac
            L9c:
                r12.f50330b = r13
                r12.f50329a = r4
                java.lang.Object r12 = r2.updateProfileWithoutImage(r6, r1, r12)
                if (r12 != r0) goto La7
            La6:
                return r0
            La7:
                r11 = r13
                r13 = r12
                r12 = r11
            Laa:
                com.apple.android.music.storeapi.model.UpdateProfileStatus r13 = (com.apple.android.music.storeapi.model.UpdateProfileStatus) r13
            Lac:
                if (r13 == 0) goto Lb4
                r2.postSuccessResult(r13)
                kotlin.jvm.internal.l.g(r12, r3)
            Lb4:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
            Lb7:
                kotlin.Unit r12 = kotlin.Unit.f62964a
                return r12
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.ProfileEditViewModel.i f50336a = null;

        static {
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$i r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$i
                r0.<init>()
                com.apple.android.music.social.viewmodel.ProfileEditViewModel.i.f50336a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error updating user profile: "
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", f = "ProfileEditViewModel.kt", l = {462}, m = "uploadImageToServer")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.social.viewmodel.ProfileEditViewModel f50337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.viewmodel.ProfileEditViewModel f50339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50340d;

        public j(com.apple.android.music.social.viewmodel.ProfileEditViewModel r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.viewmodel.ProfileEditViewModel.j> r2) {
                r0 = this;
                r0.f50339c = r1
                r0.<init>(r2)
                return
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                r1.f50338b = r2
                int r2 = r1.f50340d
                r0 = -2147483648(0xffffffff80000000, float:-0.0)
                r2 = r2 | r0
                r1.f50340d = r2
                com.apple.android.music.social.viewmodel.ProfileEditViewModel r2 = r1.f50339c
                r0 = 0
                java.lang.Object r1 = r2.uploadImageToServer(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p308oi.a<java.lang.String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final com.apple.android.music.social.viewmodel.ProfileEditViewModel.k f50341a = null;

        static {
                com.apple.android.music.social.viewmodel.ProfileEditViewModel$k r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$k
                r0.<init>()
                com.apple.android.music.social.viewmodel.ProfileEditViewModel.k.f50341a = r0
                return
        }

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ java.lang.String invoke() {
                r0 = this;
                java.lang.String r0 = "Error loading user profile: "
                return r0
        }
    }

    static {
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$a r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$a
            r0.<init>()
            com.apple.android.music.social.viewmodel.ProfileEditViewModel.Companion = r0
            return
    }

    public ProfileEditViewModel(android.app.Application r3, androidx.lifecycle.SavedStateHandle r4) {
            r2 = this;
            java.lang.String r0 = "application"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "savedStateHandle"
            kotlin.jvm.internal.l.g(r4, r0)
            r2.<init>(r3)
            r2.savedStateHandle = r4
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.loading = r3
            r3 = 0
            java.lang.String r0 = "profileEdit.pickedImageUri"
            r1 = 0
            androidx.lifecycle.SavedStateHandle$SavingStateLiveData r3 = r4.b(r0, r1, r3)
            r2.pickedImageUri = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2.needUpdate = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._userProfileResult = r3
            androidx.lifecycle.MutableLiveData r3 = new androidx.lifecycle.MutableLiveData
            r3.<init>()
            r2._updateSocialProfileResult = r3
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$e r3 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$e
            r3.<init>(r2)
            r2.userProfileErrorHandler = r3
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$f r3 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$f
            r3.<init>(r2)
            r2.updateUserProfileErrorHandler = r3
            return
    }

    public static /* synthetic */ java.lang.String a(android.net.Uri r0) {
            java.lang.String r0 = getImageAsByteArray$lambda$28$lambda$27(r0)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$executeProfileUpdate(com.apple.android.music.social.viewmodel.ProfileEditViewModel r0, long r1, com.apple.android.music.storeapi.model.UserProfile r3, java.lang.String r4, kotlin.coroutines.Continuation r5) {
            java.lang.Object r0 = r0.executeProfileUpdate(r1, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_updateSocialProfileResult$p(com.apple.android.music.social.viewmodel.ProfileEditViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r0 = r0._updateSocialProfileResult
            return r0
    }

    public static final /* synthetic */ androidx.lifecycle.MutableLiveData access$get_userProfileResult$p(com.apple.android.music.social.viewmodel.ProfileEditViewModel r0) {
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.social.viewmodel.ProfileEditViewModel$b>> r0 = r0._userProfileResult
            return r0
    }

    public static /* synthetic */ java.lang.String b(java.lang.Exception r0) {
            java.lang.String r0 = updateSharedPreferencesForImage$lambda$22(r0)
            return r0
    }

    private static final java.lang.String buildProfileUpdateObject$lambda$10(com.apple.android.music.storeapi.model.UserProfile r2) {
            boolean r2 = r2.isPrivate()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[Step 2] Privacy updated: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    private static final java.lang.String buildProfileUpdateObject$lambda$11() {
            java.lang.String r0 = "[Step 2] ✓ Profile object built successfully"
            return r0
    }

    private static final java.lang.String buildProfileUpdateObject$lambda$5() {
            java.lang.String r0 = "[Step 2] Building profile update object..."
            return r0
    }

    private static final java.lang.String buildProfileUpdateObject$lambda$7$lambda$6() {
            java.lang.String r0 = "[Step 2] Profile changes detected"
            return r0
    }

    private static final java.lang.String buildProfileUpdateObject$lambda$9$lambda$8() {
            java.lang.String r0 = "[Step 2] No profile changes detected"
            return r0
    }

    public static /* synthetic */ java.lang.String c(android.net.Uri r0) {
            java.lang.String r0 = getImageAsByteArray$lambda$32(r0)
            return r0
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.UserProfile createUserProfileUploadObject$default(com.apple.android.music.social.viewmodel.ProfileEditViewModel r0, com.apple.android.music.storeapi.model.UserProfile r1, com.google.android.material.textfield.TextInputEditText r2, com.google.android.material.textfield.TextInputEditText r3, boolean r4, int r5, java.lang.Object r6) {
            if (r6 != 0) goto Lc
            r5 = r5 & 8
            if (r5 == 0) goto L7
            r4 = 0
        L7:
            com.apple.android.music.storeapi.model.UserProfile r0 = r0.createUserProfileUploadObject(r1, r2, r3, r4)
            return r0
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: createUserProfileUploadObject"
            r0.<init>(r1)
            throw r0
    }

    public static /* synthetic */ java.lang.String d(java.lang.String r0, java.lang.Exception r1) {
            java.lang.String r0 = postError$lambda$26(r0, r1)
            return r0
    }

    public static /* synthetic */ java.lang.String e(java.lang.Exception r0) {
            java.lang.String r0 = validateAndGetDsid$lambda$3(r0)
            return r0
    }

    private final java.lang.Object executeProfileUpdate(long r5, com.apple.android.music.storeapi.model.UserProfile r7, java.lang.String r8, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.UpdateProfileStatus> r9) {
            r4 = this;
            boolean r0 = r9 instanceof com.apple.android.music.social.viewmodel.ProfileEditViewModel.c
            if (r0 == 0) goto L13
            r0 = r9
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$c r0 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.c) r0
            int r1 = r0.f50316e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50316e = r1
            goto L18
        L13:
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$c r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$c
            r0.<init>(r4, r9)
        L18:
            java.lang.Object r9 = r0.f50314c
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f50316e
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.String r8 = r0.f50313b
            com.apple.android.music.social.viewmodel.ProfileEditViewModel r4 = r0.f50312a
            p020ai.r.b(r9)     // Catch: java.lang.Exception -> L2b
            goto L48
        L2b:
            r5 = move-exception
            goto L50
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            p020ai.r.b(r9)
            D1.v.e()     // Catch: java.lang.Exception -> L2b
            r0.f50312a = r4     // Catch: java.lang.Exception -> L2b
            r0.f50313b = r8     // Catch: java.lang.Exception -> L2b
            r0.f50316e = r3     // Catch: java.lang.Exception -> L2b
            java.lang.Object r9 = p516zb.q.b(r5, r7, r0)     // Catch: java.lang.Exception -> L2b
            if (r9 != r1) goto L48
            return r1
        L48:
            com.apple.android.music.storeapi.model.UpdateProfileStatus r9 = (com.apple.android.music.storeapi.model.UpdateProfileStatus) r9     // Catch: java.lang.Exception -> L2b
            java.lang.String r5 = "<this>"
            kotlin.jvm.internal.l.g(r4, r5)     // Catch: java.lang.Exception -> L2b
            return r9
        L50:
            boolean r6 = r5 instanceof android.accounts.NetworkErrorException
            if (r6 != 0) goto L5c
            boolean r6 = r5 instanceof java.net.ConnectException
            if (r6 == 0) goto L59
            goto L5c
        L59:
            com.apple.android.music.common.U0 r6 = com.apple.android.music.common.U0.FAIL
            goto L5e
        L5c:
            com.apple.android.music.common.U0 r6 = com.apple.android.music.common.U0.NETWORK_FAIL
        L5e:
            java.lang.String r7 = "Profile update failed ("
            java.lang.String r9 = ")"
            java.lang.String r7 = F9.j.c(r7, r8, r9)
            r4.postError(r5, r7, r6)
            r4 = 0
            return r4
    }

    private static final java.lang.String executeProfileUpdate$lambda$23(java.lang.String r2) {
            java.lang.String r0 = "[Step 3.3] Executing profile update ("
            java.lang.String r1 = ")..."
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }

    private static final java.lang.String executeProfileUpdate$lambda$24() {
            java.lang.String r0 = "[Step 3.3] ✓ Profile updated successfully"
            return r0
    }

    private static final java.lang.String executeProfileUpdate$lambda$25(com.apple.android.music.storeapi.model.UpdateProfileStatus r2) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[Step 3.3] Response: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }

    public static /* synthetic */ java.lang.String f(android.net.Uri r0) {
            java.lang.String r0 = getImageAsByteArray$lambda$33(r0)
            return r0
    }

    private final byte[] getImageAsByteArray(android.net.Uri r7) {
            r6 = this;
            r0 = 0
            if (r7 != 0) goto L4
            goto L63
        L4:
            android.app.Application r1 = r6.getApplication()     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            android.content.ContentResolver r1 = r1.getContentResolver()     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            java.io.InputStream r1 = r1.openInputStream(r7)     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            if (r1 != 0) goto L1c
            N5.Q r1 = new N5.Q     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            r2 = 7
            r1.<init>(r7, r2)     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            C3.C0984b.i(r6, r1)     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            return r0
        L1c:
            java.io.ByteArrayOutputStream r2 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L47
            r2.<init>()     // Catch: java.lang.Throwable -> L47
            r3 = 8192(0x2000, float:1.148E-41)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L31
        L25:
            int r4 = r1.read(r3)     // Catch: java.lang.Throwable -> L31
            r5 = -1
            if (r4 == r5) goto L33
            r5 = 0
            r2.write(r3, r5, r4)     // Catch: java.lang.Throwable -> L31
            goto L25
        L31:
            r3 = move-exception
            goto L41
        L33:
            r2.flush()     // Catch: java.lang.Throwable -> L31
            byte[] r3 = r2.toByteArray()     // Catch: java.lang.Throwable -> L31
            r2.close()     // Catch: java.lang.Throwable -> L47
            r1.close()     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            return r3
        L41:
            throw r3     // Catch: java.lang.Throwable -> L42
        L42:
            r4 = move-exception
            Bd.c.g(r2, r3)     // Catch: java.lang.Throwable -> L47
            throw r4     // Catch: java.lang.Throwable -> L47
        L47:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L49
        L49:
            r3 = move-exception
            Bd.c.g(r1, r2)     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
            throw r3     // Catch: java.io.IOException -> L4e java.io.FileNotFoundException -> L59
        L4e:
            N5.T r1 = new N5.T
            r2 = 10
            r1.<init>(r7, r2)
            C3.C0984b.i(r6, r1)
            goto L63
        L59:
            N5.S r1 = new N5.S
            r2 = 11
            r1.<init>(r7, r2)
            C3.C0984b.i(r6, r1)
        L63:
            return r0
    }

    private static final java.lang.String getImageAsByteArray$lambda$28$lambda$27(android.net.Uri r1) {
            java.lang.String r0 = "ContentResolver returned null InputStream for URI: "
            java.lang.String r1 = J3.C.e(r1, r0)
            return r1
    }

    private static final java.lang.String getImageAsByteArray$lambda$32(android.net.Uri r1) {
            java.lang.String r0 = "Image file not found: "
            java.lang.String r1 = J3.C.e(r1, r0)
            return r1
    }

    private static final java.lang.String getImageAsByteArray$lambda$33(android.net.Uri r1) {
            java.lang.String r0 = "Error reading image file: "
            java.lang.String r1 = J3.C.e(r1, r0)
            return r1
    }

    private final void postError(java.lang.Exception r3, java.lang.String r4, com.apple.android.music.common.U0 r5) {
            r2 = this;
            Ck.z0 r0 = new Ck.z0
            r1 = 4
            r0.<init>(r4, r1, r3)
            C3.C0984b.i(r2, r0)
            r4 = 0
            r2.setLoading(r4)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r2 = r2._updateSocialProfileResult
            com.apple.android.music.common.T0 r4 = new com.apple.android.music.common.T0
            r0 = 0
            r4.<init>(r5, r0, r3)
            r2.postValue(r4)
            return
    }

    public static /* synthetic */ void postError$default(com.apple.android.music.social.viewmodel.ProfileEditViewModel r0, java.lang.Exception r1, java.lang.String r2, com.apple.android.music.common.U0 r3, int r4, java.lang.Object r5) {
            if (r5 != 0) goto Lc
            r4 = r4 & 4
            if (r4 == 0) goto L8
            com.apple.android.music.common.U0 r3 = com.apple.android.music.common.U0.FAIL
        L8:
            r0.postError(r1, r2, r3)
            return
        Lc:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Super calls with default arguments not supported in this target, function: postError"
            r0.<init>(r1)
            throw r0
    }

    private static final java.lang.String postError$lambda$26(java.lang.String r2, java.lang.Exception r3) {
            java.lang.String r3 = r3.getMessage()
            java.lang.String r0 = "✗ "
            java.lang.String r1 = ": "
            java.lang.String r2 = J4.C1480w1.d(r0, r2, r1, r3)
            return r2
    }

    private static final java.lang.String readImageData$lambda$16() {
            java.lang.String r0 = "[Step 3.1] Reading image data..."
            return r0
    }

    private static final java.lang.String readImageData$lambda$17(byte[] r2) {
            int r2 = r2.length
            java.lang.String r0 = "[Step 3.1] ✓ Image data read: "
            java.lang.String r1 = " bytes"
            java.lang.String r2 = J3.C1358q.d(r2, r0, r1)
            return r2
    }

    private static final java.lang.String updateProfileWithImage$lambda$12() {
            java.lang.String r0 = "[Step 3] Updating profile WITH image..."
            return r0
    }

    private static final java.lang.String updateProfileWithImage$lambda$13(com.apple.android.music.social.viewmodel.ProfileEditViewModel r1) {
            android.net.Uri r1 = r1.getCroppedImageFileUri()
            java.lang.String r0 = "[Step 3] Image URI: "
            java.lang.String r1 = J3.C.e(r1, r0)
            return r1
    }

    private static final java.lang.String updateProfileWithImage$lambda$14() {
            java.lang.String r0 = "[Step 3] Image attached to profile"
            return r0
    }

    private static final java.lang.String updateProfileWithoutImage$lambda$15() {
            java.lang.String r0 = "[Step 3] Updating profile WITHOUT image..."
            return r0
    }

    private final void updateSharedPreferencesForImage() {
            r3 = this;
            android.net.Uri r0 = r3.getCroppedImageFileUri()     // Catch: java.lang.Exception -> L1b
            if (r0 == 0) goto L25
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> L1b
            if (r0 != 0) goto Ld
            goto L25
        Ld:
            r1 = 1
            p202ja.T0.n(r1)     // Catch: java.lang.Exception -> L1b
            ja.E0 r1 = p202ja.T0.e()     // Catch: java.lang.Exception -> L1b
            O2.e$a<java.lang.String> r2 = p202ja.T0.f60567j     // Catch: java.lang.Exception -> L1b
            r1.h(r2, r0)     // Catch: java.lang.Exception -> L1b
            return
        L1b:
            r0 = move-exception
            Yb.a r1 = new Yb.a
            r2 = 3
            r1.<init>(r0, r2)
            C3.C0984b.j(r3, r1)
        L25:
            return
    }

    private static final java.lang.String updateSharedPreferencesForImage$lambda$21() {
            java.lang.String r0 = "[Step 3.2] SharedPreferences updated"
            return r0
    }

    private static final java.lang.String updateSharedPreferencesForImage$lambda$22(java.lang.Exception r1) {
            java.lang.String r1 = r1.getMessage()
            java.lang.String r0 = "[Step 3.2] Warning: SharedPreferences update failed: "
            java.lang.String r1 = A.b.e(r0, r1)
            return r1
    }

    private static final java.lang.String uploadImageToServer$lambda$18() {
            java.lang.String r0 = "[Step 3.2] Uploading image to server..."
            return r0
    }

    private static final java.lang.String uploadImageToServer$lambda$19() {
            java.lang.String r0 = "[Step 3.2] Upload response received"
            return r0
    }

    private static final java.lang.String uploadImageToServer$lambda$20() {
            java.lang.String r0 = "[Step 3.2] ✓ Image uploaded successfully"
            return r0
    }

    private static final java.lang.String validateAndGetDsid$lambda$2() {
            java.lang.String r0 = "[Step 1] Validating AccountStore and DSID..."
            return r0
    }

    private static final java.lang.String validateAndGetDsid$lambda$3(java.lang.Exception r1) {
            java.lang.String r1 = r1.getMessage()
            java.lang.String r0 = "[Step 1] Exception getting DSID: "
            java.lang.String r1 = A.b.e(r0, r1)
            return r1
    }

    private static final java.lang.String validateAndGetDsid$lambda$4(long r1) {
            java.lang.String r0 = "[Step 1] ✓ Validation successful - DSID: "
            java.lang.String r1 = C3.J.b(r1, r0)
            return r1
    }

    public final com.apple.android.music.storeapi.model.UserProfile buildProfileUpdateObject(com.apple.android.music.storeapi.model.UserProfile r9, boolean r10, com.google.android.material.textfield.TextInputEditText r11, com.google.android.material.textfield.TextInputEditText r12) {
            r8 = this;
            boolean r0 = r8.getHasProfileChanged()     // Catch: java.lang.Exception -> L2b
            if (r0 == 0) goto L16
            r7 = 0
            r5 = 0
            r6 = 8
            r1 = r8
            r2 = r9
            r3 = r11
            r4 = r12
            com.apple.android.music.storeapi.model.UserProfile r8 = createUserProfileUploadObject$default(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L13
            goto L1d
        L13:
            r0 = move-exception
        L14:
            r8 = r0
            goto L2e
        L16:
            r1 = r8
            r2 = r9
            com.apple.android.music.storeapi.model.UserProfile r8 = new com.apple.android.music.storeapi.model.UserProfile     // Catch: java.lang.Exception -> L13
            r8.<init>()     // Catch: java.lang.Exception -> L13
        L1d:
            if (r10 == 0) goto L2a
            if (r2 == 0) goto L26
            boolean r9 = r2.isPrivate()
            goto L27
        L26:
            r9 = 0
        L27:
            r8.setPrivate(r9)
        L2a:
            return r8
        L2b:
            r0 = move-exception
            r1 = r8
            goto L14
        L2e:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r9 = r8.getMessage()
            java.lang.String r10 = "Failed to build profile object: "
            java.lang.String r9 = A.b.e(r10, r9)
            r2.<init>(r9, r8)
            java.lang.String r3 = "Profile object creation failed"
            r4 = 0
            r5 = 4
            r6 = 0
            postError$default(r1, r2, r3, r4, r5, r6)
            r8 = 0
            return r8
    }

    public final com.apple.android.music.storeapi.model.UserProfile createUserProfileUploadObject(com.apple.android.music.storeapi.model.UserProfile r3, com.google.android.material.textfield.TextInputEditText r4, com.google.android.material.textfield.TextInputEditText r5, boolean r6) {
            r2 = this;
            android.app.Application r2 = r2.getApplication()
            r0 = 2132017444(0x7f140124, float:1.9673167E38)
            java.lang.String r2 = r2.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.storeapi.model.UserProfile r0 = new com.apple.android.music.storeapi.model.UserProfile
            r0.<init>()
            java.lang.String r1 = ""
            if (r4 == 0) goto L25
            android.text.Editable r4 = r4.getText()
            if (r4 == 0) goto L25
            java.lang.String r4 = r4.toString()
            if (r4 != 0) goto L26
        L25:
            r4 = r1
        L26:
            if (r6 != 0) goto L45
            if (r3 == 0) goto L3b
            java.lang.String r6 = r3.getHandle()
            if (r6 == 0) goto L45
            java.lang.String r6 = r3.getHandle()
            boolean r6 = kotlin.jvm.internal.l.c(r6, r4)
            if (r6 != 0) goto L3b
            goto L45
        L3b:
            if (r3 == 0) goto L53
            java.lang.String r2 = r3.getHandle()
            r0.setHandle(r2)
            goto L53
        L45:
            r3 = 0
            boolean r3 = Gj.w.E(r4, r2, r3)
            if (r3 == 0) goto L50
            java.lang.String r4 = Gj.A.V(r4, r2)
        L50:
            r0.setHandle(r4)
        L53:
            if (r5 == 0) goto L63
            android.text.Editable r2 = r5.getText()
            if (r2 == 0) goto L63
            java.lang.String r2 = r2.toString()
            if (r2 != 0) goto L62
            goto L63
        L62:
            r1 = r2
        L63:
            r0.setName(r1)
            return r0
    }

    public final p076d8.a getAddOnResults() {
            r0 = this;
            d8.a r0 = r0.addOnResults
            return r0
    }

    public final android.net.Uri getCroppedImageFileUri() {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.String r0 = "profileEdit.croppedImageFileUri"
            java.lang.Object r1 = r1.a(r0)
            android.net.Uri r1 = (android.net.Uri) r1
            return r1
    }

    public final boolean getHasProfileChanged() {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.String r0 = "profileEdit.hasProfileChanged"
            java.lang.Object r1 = r1.a(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L11
            boolean r1 = r1.booleanValue()
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final boolean getHasProfileImageChanged() {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.String r0 = "profileEdit.hasProfileImageChanged"
            java.lang.Object r1 = r1.a(r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L11
            boolean r1 = r1.booleanValue()
            return r1
        L11:
            r1 = 0
            return r1
    }

    public final java.lang.String getImageUrl() {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.String r0 = "profileEdit.imageUrl"
            java.lang.Object r1 = r1.a(r0)
            java.lang.String r1 = (java.lang.String) r1
            return r1
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getLoading() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.loading
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<android.net.Uri> getPickedImageUri() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<android.net.Uri> r0 = r0.pickedImageUri
            return r0
    }

    public final androidx.lifecycle.SavedStateHandle getSavedStateHandle() {
            r0 = this;
            androidx.lifecycle.SavedStateHandle r0 = r0.savedStateHandle
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> getUpdateSocialProfileResultLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r0 = r0._updateSocialProfileResult
            return r0
    }

    public final Nj.D getUpdateUserProfileErrorHandler() {
            r0 = this;
            Nj.D r0 = r0.updateUserProfileErrorHandler
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> getUpdateUserProfileUIWithCropImageURI() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.needUpdate
            return r0
    }

    public final androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.social.viewmodel.ProfileEditViewModel.b>> getUserProfileResult() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<com.apple.android.music.social.viewmodel.ProfileEditViewModel$b>> r0 = r0._userProfileResult
            return r0
    }

    public final void invalidate() {
            r1 = this;
            r0 = 0
            r1.addOnResults = r0
            return
    }

    public final boolean isHandleAlreadyInUse(com.apple.android.music.mediaapi.models.Error r3) {
            r2 = this;
            r2 = 0
            if (r3 != 0) goto L4
            return r2
        L4:
            java.lang.String r0 = r3.getCode()
            java.lang.String r1 = "40901"
            boolean r0 = kotlin.jvm.internal.l.c(r0, r1)
            if (r0 != 0) goto L27
            java.lang.String r0 = r3.getCode()
            if (r0 != 0) goto L26
            java.lang.Integer r3 = r3.getStatus()
            if (r3 != 0) goto L1d
            goto L26
        L1d:
            int r3 = r3.intValue()
            r0 = 409(0x199, float:5.73E-43)
            if (r3 != r0) goto L26
            goto L27
        L26:
            return r2
        L27:
            r2 = 1
            return r2
    }

    public final androidx.lifecycle.MutableLiveData<java.lang.Boolean> isLoadingLiveData() {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.loading
            return r0
    }

    public final void loadUserProfileWithHandleSuggestion() {
            r4 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r4)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r4.userProfileErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$d r2 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$d
            r3 = 0
            r2.<init>(r4, r3)
            r4 = 2
            Nj.C1699g.c(r0, r1, r3, r2, r4)
            return
    }

    public final void postLoadingState() {
            r3 = this;
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r3 = r3._updateSocialProfileResult
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.LOADING
            r2 = 0
            r0.<init>(r1, r2, r2)
            r3.postValue(r0)
            return
    }

    public final void postSuccessResult(com.apple.android.music.storeapi.model.UpdateProfileStatus r4) {
            r3 = this;
            r0 = 0
            r3.setLoading(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r3 = r3._updateSocialProfileResult
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.SUCCESS
            r2 = 0
            r0.<init>(r1, r4, r2)
            r3.postValue(r0)
            return
    }

    public final void postUpdateFailure(p079db.f r4) {
            r3 = this;
            java.lang.String r0 = "failure"
            kotlin.jvm.internal.l.g(r4, r0)
            r0 = 0
            r3.setLoading(r0)
            androidx.lifecycle.MutableLiveData<com.apple.android.music.common.T0<java.lang.Object>> r3 = r3._updateSocialProfileResult
            com.apple.android.music.common.T0 r0 = new com.apple.android.music.common.T0
            com.apple.android.music.common.U0 r1 = com.apple.android.music.common.U0.FAIL
            r2 = 0
            r0.<init>(r1, r4, r2)
            r3.postValue(r0)
            return
    }

    public final p079db.f profileWriteFailureFor(com.apple.android.music.mediaapi.models.Error r3) {
            r2 = this;
            boolean r0 = r2.isHandleAlreadyInUse(r3)
            if (r0 == 0) goto L13
            db.f r0 = new db.f
            r1 = 2132020151(0x7f140bb7, float:1.9678657E38)
            java.lang.String r2 = r2.suggestedHandleFrom(r3)
            r0.<init>(r1, r2)
            return r0
        L13:
            db.f r2 = new db.f
            r3 = 2132020157(0x7f140bbd, float:1.967867E38)
            r0 = 0
            r2.<init>(r3, r0)
            return r2
    }

    public final byte[] readImageData() {
            r8 = this;
            android.net.Uri r0 = r8.getCroppedImageFileUri()
            byte[] r0 = r8.getImageAsByteArray(r0)
            if (r0 == 0) goto Lf
            int r1 = r0.length
            if (r1 != 0) goto Le
            goto Lf
        Le:
            return r0
        Lf:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            android.net.Uri r1 = r8.getCroppedImageFileUri()
            if (r0 != 0) goto L1a
            java.lang.String r0 = "null"
            goto L1c
        L1a:
            java.lang.String r0 = "empty"
        L1c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "Failed to read image from URI: "
            r2.<init>(r4)
            r2.append(r1)
            java.lang.String r1 = " - data is "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r3.<init>(r0)
            java.lang.String r4 = "Image reading failed"
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r8
            postError$default(r2, r3, r4, r5, r6, r7)
            r8 = 0
            return r8
    }

    public final void setAddOnResults(p076d8.a r1) {
            r0 = this;
            r0.addOnResults = r1
            return
    }

    public final void setCroppedImageFileUri(android.net.Uri r2) {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.String r0 = "profileEdit.croppedImageFileUri"
            r1.c(r0, r2)
            return
    }

    public final void setHasProfileChanged(boolean r2) {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r0 = "profileEdit.hasProfileChanged"
            r1.c(r0, r2)
            return
    }

    public final void setHasProfileImageChanged(boolean r2) {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            java.lang.String r0 = "profileEdit.hasProfileImageChanged"
            r1.c(r0, r2)
            return
    }

    public final void setImageUrl(java.lang.String r2) {
            r1 = this;
            androidx.lifecycle.SavedStateHandle r1 = r1.savedStateHandle
            java.lang.String r0 = "profileEdit.imageUrl"
            r1.c(r0, r2)
            return
    }

    public final void setLoading(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.loading
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.postValue(r1)
            return
    }

    public final boolean shouldUploadProfileImage() {
            r1 = this;
            android.net.Uri r0 = r1.getCroppedImageFileUri()
            if (r0 == 0) goto L16
            android.net.Uri r1 = r1.getCroppedImageFileUri()
            java.lang.String r1 = java.lang.String.valueOf(r1)
            int r1 = r1.length()
            if (r1 <= 0) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final java.lang.String suggestedHandleFrom(com.apple.android.music.mediaapi.models.Error r1) {
            r0 = this;
            if (r1 == 0) goto L15
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = r1.getMeta()
            if (r0 == 0) goto L15
            java.util.List r0 = r0.getSuggestedHandles()
            if (r0 == 0) goto L15
            java.lang.Object r0 = p042bi.v.d0(r0)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L15:
            r0 = 0
            return r0
    }

    public final java.lang.Object updateProfileWithImage(long r8, com.apple.android.music.storeapi.model.UserProfile r10, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.UpdateProfileStatus> r11) {
            r7 = this;
            boolean r0 = r11 instanceof com.apple.android.music.social.viewmodel.ProfileEditViewModel.g
            if (r0 == 0) goto L14
            r0 = r11
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$g r0 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.g) r0
            int r1 = r0.f50328f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f50328f = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$g r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$g
            r0.<init>(r7, r11)
            goto L12
        L1a:
            java.lang.Object r11 = r6.f50326d
            fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
            int r1 = r6.f50328f
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L40
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2d
            p020ai.r.b(r11)
            return r11
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            long r8 = r6.f50325c
            com.apple.android.music.storeapi.model.UserProfile r10 = r6.f50324b
            com.apple.android.music.social.viewmodel.ProfileEditViewModel r7 = r6.f50323a
            p020ai.r.b(r11)
        L3e:
            r1 = r7
            goto L59
        L40:
            p020ai.r.b(r11)
            byte[] r11 = r7.readImageData()
            if (r11 != 0) goto L4a
            goto L5d
        L4a:
            r6.f50323a = r7
            r6.f50324b = r10
            r6.f50325c = r8
            r6.f50328f = r3
            java.lang.Object r11 = r7.uploadImageToServer(r11, r6)
            if (r11 != r0) goto L3e
            goto L76
        L59:
            com.apple.android.music.storeapi.model.UserProfileImage r11 = (com.apple.android.music.storeapi.model.UserProfileImage) r11
            if (r11 != 0) goto L5e
        L5d:
            return r4
        L5e:
            r10.setProfileImage(r11)
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.l.g(r1, r7)
            r6.f50323a = r4
            r6.f50324b = r4
            r6.f50328f = r2
            java.lang.String r5 = "with image"
            r2 = r8
            r4 = r10
            java.lang.Object r7 = r1.executeProfileUpdate(r2, r4, r5, r6)
            if (r7 != r0) goto L77
        L76:
            return r0
        L77:
            return r7
    }

    public final java.lang.Object updateProfileWithoutImage(long r7, com.apple.android.music.storeapi.model.UserProfile r9, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.UpdateProfileStatus> r10) {
            r6 = this;
            java.lang.String r4 = "without image"
            r0 = r6
            r1 = r7
            r3 = r9
            r5 = r10
            java.lang.Object r6 = r0.executeProfileUpdate(r1, r3, r4, r5)
            return r6
    }

    public final void updateUserProfile(com.apple.android.music.storeapi.model.UserProfile r10, boolean r11, com.google.android.material.textfield.TextInputEditText r12, com.google.android.material.textfield.TextInputEditText r13) {
            r9 = this;
            u3.a r0 = androidx.lifecycle.c0.a(r9)
            Xj.c r1 = Nj.Y.f13596a
            Xj.b r1 = Xj.b.f26480b
            Nj.D r2 = r9.updateUserProfileErrorHandler
            ei.e r1 = r1.plus(r2)
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$h r2 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$h
            r8 = 0
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r2.<init>(r3, r4, r5, r6, r7, r8)
            r9 = 2
            r10 = 0
            Nj.C1699g.c(r0, r1, r10, r2, r9)
            return
    }

    public final void updateUserProfileUIWithCropImageURI(boolean r1) {
            r0 = this;
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.needUpdate
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r0.postValue(r1)
            return
    }

    public final java.lang.Object uploadImageToServer(byte[] r12, kotlin.coroutines.Continuation<? super com.apple.android.music.storeapi.model.UserProfileImage> r13) {
            r11 = this;
            boolean r0 = r13 instanceof com.apple.android.music.social.viewmodel.ProfileEditViewModel.j
            if (r0 == 0) goto L13
            r0 = r13
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$j r0 = (com.apple.android.music.social.viewmodel.ProfileEditViewModel.j) r0
            int r1 = r0.f50340d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f50340d = r1
            goto L18
        L13:
            com.apple.android.music.social.viewmodel.ProfileEditViewModel$j r0 = new com.apple.android.music.social.viewmodel.ProfileEditViewModel$j
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f50338b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f50340d
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            com.apple.android.music.social.viewmodel.ProfileEditViewModel r11 = r0.f50337a
            p020ai.r.b(r13)     // Catch: java.lang.Exception -> L2b
        L29:
            r5 = r11
            goto L4a
        L2b:
            r0 = move-exception
            r12 = r0
            goto La2
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            p020ai.r.b(r13)
            D1.v.e()     // Catch: java.lang.Exception -> L2b
            java.lang.String r13 = "photo_upload.png"
            r0.f50337a = r11     // Catch: java.lang.Exception -> L2b
            r0.f50340d = r3     // Catch: java.lang.Exception -> L2b
            java.lang.Object r13 = Mb.p.m(r0, r13, r12)     // Catch: java.lang.Exception -> L2b
            if (r13 != r1) goto L29
            return r1
        L4a:
            com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse r13 = (com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse) r13     // Catch: java.lang.Exception -> L9f
            java.lang.String r11 = "<this>"
            kotlin.jvm.internal.l.g(r5, r11)
            java.lang.String r11 = r13.getToken()
            if (r11 == 0) goto L7f
            int r11 = r11.length()
            if (r11 != 0) goto L5e
            goto L7f
        L5e:
            java.lang.String r11 = r13.getTokenType()
            if (r11 == 0) goto L7f
            int r11 = r11.length()
            if (r11 != 0) goto L6b
            goto L7f
        L6b:
            r5.updateSharedPreferencesForImage()
            com.apple.android.music.storeapi.model.UserProfileImage$Companion r11 = com.apple.android.music.storeapi.model.UserProfileImage.Companion
            com.apple.android.music.storeapi.model.UserProfileImage$ImageType r12 = com.apple.android.music.storeapi.model.UserProfileImage.ImageType.ProfileImage
            java.lang.String r0 = r13.getToken()
            java.lang.String r13 = r13.getTokenType()
            com.apple.android.music.storeapi.model.UserProfileImage r11 = r11.fromUpdateUser(r12, r0, r13)
            return r11
        L7f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r11 = r13.getToken()
            java.lang.String r12 = r13.getTokenType()
            java.lang.String r13 = "Invalid upload response - token: '"
            java.lang.String r0 = "', tokenType: '"
            java.lang.String r1 = "'"
            java.lang.String r11 = J3.C1344j.e(r13, r11, r0, r12, r1)
            r6.<init>(r11)
            java.lang.String r7 = "Image upload validation failed"
            r8 = 0
            r9 = 4
            r10 = 0
            postError$default(r5, r6, r7, r8, r9, r10)
            return r4
        L9f:
            r0 = move-exception
            r12 = r0
            r11 = r5
        La2:
            boolean r13 = r12 instanceof android.accounts.NetworkErrorException
            if (r13 != 0) goto Lae
            boolean r13 = r12 instanceof java.net.ConnectException
            if (r13 == 0) goto Lab
            goto Lae
        Lab:
            com.apple.android.music.common.U0 r13 = com.apple.android.music.common.U0.FAIL
            goto Lb0
        Lae:
            com.apple.android.music.common.U0 r13 = com.apple.android.music.common.U0.NETWORK_FAIL
        Lb0:
            java.lang.String r0 = "Image upload failed"
            r11.postError(r12, r0, r13)
            return r4
    }

    public final java.lang.Long validateAndGetDsid() {
            r14 = this;
            lb.b r0 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r0 = r0.a()
            r1 = 0
            if (r0 != 0) goto L1c
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r0 = "AccountStore is null - cannot update profile"
            r3.<init>(r0)
            java.lang.String r4 = "AccountStore validation failed"
            r5 = 0
            r6 = 4
            r7 = 0
            r2 = r14
            postError$default(r2, r3, r4, r5, r6, r7)
            return r1
        L1c:
            r8 = r14
            long r2 = r0.dsid()     // Catch: java.lang.Exception -> L40
            r4 = 0
            int r14 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r14 != 0) goto L3b
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r14 = "Invalid DSID: "
            java.lang.String r14 = C3.J.b(r2, r14)
            r9.<init>(r14)
            java.lang.String r10 = "DSID validation failed"
            r11 = 0
            r12 = 4
            r13 = 0
            postError$default(r8, r9, r10, r11, r12, r13)
            return r1
        L3b:
            java.lang.Long r14 = java.lang.Long.valueOf(r2)
            return r14
        L40:
            r0 = move-exception
            r14 = r0
            N5.P r0 = new N5.P
            r2 = 10
            r0.<init>(r14, r2)
            C3.C0984b.i(r8, r0)
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = r14.getMessage()
            java.lang.String r2 = "Failed to get DSID: "
            java.lang.String r0 = A.b.e(r2, r0)
            r9.<init>(r0, r14)
            java.lang.String r10 = "DSID retrieval failed"
            r11 = 0
            r12 = 4
            r13 = 0
            postError$default(r8, r9, r10, r11, r12, r13)
            return r1
    }
}
