package com.apple.android.music.social.viewmodel;

import C3.C0984b;
import C3.J;
import Ck.z0;
import D1.v;
import Gj.A;
import Gj.w;
import I.C1260q0;
import J3.C1344j;
import J4.C1480w1;
import N5.P;
import N5.Q;
import N5.S;
import N5.T;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Sb.C2307w1;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.c0;
import com.apple.android.music.R;
import com.apple.android.music.common.T0;
import com.apple.android.music.common.U0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.UpdateProfileStatus;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.textfield.TextInputEditText;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p308oi.p;
import p516zb.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0017\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004\u0087\u0001\u0088\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0016J3\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0013\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u001f\u0010\u0016J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0004¢\u0006\u0004\b!\u0010\"J7\u0010&\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0004¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0004¢\u0006\u0004\b(\u0010)J\"\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@¢\u0006\u0004\b-\u0010.J\"\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@¢\u0006\u0004\b/\u0010.J\u0011\u00101\u001a\u0004\u0018\u000100H\u0004¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000200H\u0084@¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010,H\u0004¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0004¢\u0006\u0004\b<\u0010=J\u001b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020:2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\r2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bE\u0010FJ5\u0010H\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010G\u001a\u00020\r¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u000fH\u0002¢\u0006\u0004\bJ\u0010\u0016J*\u0010L\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010K\u001a\u00020@H\u0082@¢\u0006\u0004\bL\u0010MJ-\u0010T\u001a\u00020\u000f2\n\u0010P\u001a\u00060Nj\u0002`O2\u0006\u0010Q\u001a\u00020@2\b\b\u0002\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ\u001b\u0010X\u001a\u0004\u0018\u0001002\b\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bX\u0010YR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010]\u001a\u0004\b^\u0010\fR$\u0010`\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0\b8\u0006¢\u0006\f\n\u0004\bf\u0010]\u001a\u0004\bg\u0010\fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010]R\"\u0010j\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010]R&\u0010k\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010]R\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010o\u001a\u00020l8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bo\u0010n\u001a\u0004\bp\u0010qR(\u0010w\u001a\u0004\u0018\u00010@2\b\u0010r\u001a\u0004\u0018\u00010@8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010z\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010)\"\u0004\by\u0010\u0011R$\u0010}\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010)\"\u0004\b|\u0010\u0011R+\u0010\u0082\u0001\u001a\u0004\u0018\u00010V2\b\u0010r\u001a\u0004\u0018\u00010V8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0084\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\b8F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\fR\u0019\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\b8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\f¨\u0006\u0089\u0001"}, d2 = {"Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "", "getUpdateSocialProfileResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "", "loading", "", "setLoading", "(Z)V", "getUpdateUserProfileUIWithCropImageURI", "updateUserProfile", "updateUserProfileUIWithCropImageURI", "invalidate", "()V", "loadUserProfileWithHandleSuggestion", "Lcom/apple/android/music/storeapi/model/UserProfile;", "currentProfile", "shouldUpdateUserProfilePrivacy", "Lcom/google/android/material/textfield/TextInputEditText;", "userHandleEditText", "userNameEditText", "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)V", "postLoadingState", "", "validateAndGetDsid", "()Ljava/lang/Long;", "shouldUpdatePrivacy", "handleEditText", "nameEditText", "buildProfileUpdateObject", "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)Lcom/apple/android/music/storeapi/model/UserProfile;", "shouldUploadProfileImage", "()Z", AccountProperties.DSID, "updateProfile", "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "updateProfileWithImage", "(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfileWithoutImage", "", "readImageData", "()[B", "imageData", "Lcom/apple/android/music/storeapi/model/UserProfileImage;", "uploadImageToServer", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile", "postSuccessResult", "(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)V", "Ldb/f;", "failure", "postUpdateFailure", "(Ldb/f;)V", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "", "suggestedHandleFrom", "(Lcom/apple/android/music/mediaapi/models/Error;)Ljava/lang/String;", "profileWriteFailureFor", "(Lcom/apple/android/music/mediaapi/models/Error;)Ldb/f;", "isHandleAlreadyInUse", "(Lcom/apple/android/music/mediaapi/models/Error;)Z", "ignoreHandle", "createUserProfileUploadObject", "(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Z)Lcom/apple/android/music/storeapi/model/UserProfile;", "updateSharedPreferencesForImage", "updateType", "executeProfileUpdate", "(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "logMessage", "Lcom/apple/android/music/common/U0;", "state", "postError", "(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V", "Landroid/net/Uri;", "uri", "getImageAsByteArray", "(Landroid/net/Uri;)[B", "Landroidx/lifecycle/SavedStateHandle;", "getSavedStateHandle", "()Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/MutableLiveData;", "getLoading", "Ld8/a;", "addOnResults", "Ld8/a;", "getAddOnResults", "()Ld8/a;", "setAddOnResults", "(Ld8/a;)V", "pickedImageUri", "getPickedImageUri", "needUpdate", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;", "_userProfileResult", "_updateSocialProfileResult", "LNj/D;", "userProfileErrorHandler", "LNj/D;", "updateUserProfileErrorHandler", "getUpdateUserProfileErrorHandler", "()LNj/D;", "value", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "imageUrl", "getHasProfileChanged", "setHasProfileChanged", "hasProfileChanged", "getHasProfileImageChanged", "setHasProfileImageChanged", "hasProfileImageChanged", "getCroppedImageFileUri", "()Landroid/net/Uri;", "setCroppedImageFileUri", "(Landroid/net/Uri;)V", "croppedImageFileUri", "getUserProfileResult", "userProfileResult", "isLoadingLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ProfileEditViewModel extends SocialViewModel {
    public static final int $stable = 8;
    private static final String ERROR_CODE_HANDLE_ALREADY_IN_USE = "40901";
    private static final int HTTP_STATUS_CONFLICT = 409;
    public static final String IMAGE_FILE_NAME = "photo_upload.png";
    private static final String KEY_CROPPED_IMAGE_URI = "profileEdit.croppedImageFileUri";
    private static final String KEY_HAS_PROFILE_CHANGED = "profileEdit.hasProfileChanged";
    private static final String KEY_HAS_PROFILE_IMAGE_CHANGED = "profileEdit.hasProfileImageChanged";
    private static final String KEY_IMAGE_URL = "profileEdit.imageUrl";
    private static final String KEY_PICKED_IMAGE_URI = "profileEdit.pickedImageUri";
    private MutableLiveData<T0<Object>> _updateSocialProfileResult;
    private final MutableLiveData<T0<b>> _userProfileResult;
    private p076d8.a addOnResults;
    private final MutableLiveData<Boolean> loading;
    private final MutableLiveData<Boolean> needUpdate;
    private final MutableLiveData<Uri> pickedImageUri;
    private final SavedStateHandle savedStateHandle;
    private final D updateUserProfileErrorHandler;
    private final D userProfileErrorHandler;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UserProfile f50310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f50311b;

        public b(UserProfile userProfile, String str) {
            this.f50310a = userProfile;
            this.f50311b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f50310a, bVar.f50310a) && l.c(this.f50311b, bVar.f50311b);
        }

        public final int hashCode() {
            UserProfile userProfile = this.f50310a;
            int iHashCode = (userProfile == null ? 0 : userProfile.hashCode()) * 31;
            String str = this.f50311b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            return "UserProfileData(userProfile=" + this.f50310a + ", suggestedHandle=" + this.f50311b + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", f = "ProfileEditViewModel.kt", l = {528}, m = "executeProfileUpdate")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ProfileEditViewModel f50312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f50313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50314c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50316e;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f50314c = obj;
            this.f50316e |= Integer.MIN_VALUE;
            return ProfileEditViewModel.this.executeProfileUpdate(0L, null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$loadUserProfileWithHandleSuggestion$1", f = "ProfileEditViewModel.kt", l = {BR.imageUrls, BR.invitee_first_name}, m = "invokeSuspend")
    public static final class d extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UserProfile f50317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f50318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f50319c;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = ProfileEditViewModel.this.new d(continuation);
            dVar.f50319c = obj;
            return dVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:41:0x00fe A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x0100  */
        /* JADX WARN: Code duplicated, block: B:43:0x0105  */
        /* JADX WARN: Code duplicated, block: B:56:0x0127  */
        /* JADX WARN: Code duplicated, block: B:61:0x0135  */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            Object objA;
            UserProfile userProfile;
            Exception e10;
            G g11;
            UserProfile userProfile2;
            SocialProfileSuggestedHandlesResponse socialProfileSuggestedHandlesResponse;
            String handle;
            String str;
            List<String> handles;
            List<String> list;
            List<String> handles2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50318b;
            ProfileEditViewModel profileEditViewModel = ProfileEditViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    g10 = (G) this.f50319c;
                    l.g(g10, "<this>");
                    profileEditViewModel.setLoading(true);
                    profileEditViewModel._userProfileResult.postValue(new T0(U0.LOADING, null, null));
                    AccountStoreInterface accountStoreInterfaceA = v.e().a();
                    if (accountStoreInterfaceA == null) {
                        IllegalStateException illegalStateException = new IllegalStateException("AccountStore is null");
                        C0984b.i(g10, new C1260q0(illegalStateException, 9));
                        profileEditViewModel.setLoading(false);
                        profileEditViewModel._userProfileResult.postValue(new T0(U0.FAIL, null, illegalStateException));
                        return Unit.f62964a;
                    }
                    long jDsid = accountStoreInterfaceA.dsid();
                    if (jDsid == 0) {
                        IllegalStateException illegalStateException2 = new IllegalStateException(J.b(jDsid, "Invalid DSID: "));
                        C0984b.i(g10, new F5.j(illegalStateException2, 8));
                        profileEditViewModel.setLoading(false);
                        profileEditViewModel._userProfileResult.postValue(new T0(U0.FAIL, null, illegalStateException2));
                        return Unit.f62964a;
                    }
                    v.e();
                    this.f50319c = g10;
                    this.f50318b = 1;
                    objA = q.a(jDsid, this);
                    if (objA != aVar) {
                    }
                    return aVar;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    userProfile2 = this.f50317a;
                    g11 = (G) this.f50319c;
                    try {
                        r.b(obj);
                        socialProfileSuggestedHandlesResponse = (SocialProfileSuggestedHandlesResponse) obj;
                    } catch (Exception e11) {
                        e10 = e11;
                        C0984b.i(g11, new C2307w1(e10, 8));
                        socialProfileSuggestedHandlesResponse = null;
                    }
                    if (userProfile2 != null) {
                        handle = userProfile2.getHandle();
                    } else {
                        handle = null;
                    }
                    if (TextUtils.isEmpty(handle)) {
                        if (socialProfileSuggestedHandlesResponse != null) {
                            handles = socialProfileSuggestedHandlesResponse.getHandles();
                        } else {
                            handles = null;
                        }
                        list = handles;
                        if (list != null || list.isEmpty()) {
                            l.g(g11, "<this>");
                        } else if (socialProfileSuggestedHandlesResponse != null && (handles2 = socialProfileSuggestedHandlesResponse.getHandles()) != null && (str = (String) p042bi.v.d0(handles2)) != null) {
                            l.g(g11, "<this>");
                        }
                        str = null;
                    } else {
                        l.g(g11, "<this>");
                        str = null;
                    }
                    if (str != null && !A.Q(str)) {
                        if (userProfile2 != null) {
                            userProfile2.setHandle(str);
                        }
                        l.g(g11, "<this>");
                    }
                    profileEditViewModel.setLoading(false);
                    profileEditViewModel._userProfileResult.postValue(new T0(U0.SUCCESS, new b(userProfile2, str), null));
                    l.g(g11, "<this>");
                    return Unit.f62964a;
                }
                G g12 = (G) this.f50319c;
                r.b(obj);
                objA = obj;
                g10 = g12;
                v.e();
                this.f50319c = g10;
                this.f50317a = userProfile;
                this.f50318b = 2;
                Object objD = Bb.g.d(this);
                if (objD != aVar) {
                    G g13 = g10;
                    obj = objD;
                    g11 = g13;
                    userProfile2 = userProfile;
                    socialProfileSuggestedHandlesResponse = (SocialProfileSuggestedHandlesResponse) obj;
                    if (userProfile2 != null) {
                        handle = userProfile2.getHandle();
                    } else {
                        handle = null;
                    }
                    if (TextUtils.isEmpty(handle)) {
                        l.g(g11, "<this>");
                        str = null;
                    } else {
                        if (socialProfileSuggestedHandlesResponse != null) {
                            handles = socialProfileSuggestedHandlesResponse.getHandles();
                        } else {
                            handles = null;
                        }
                        list = handles;
                        if (list != null) {
                            l.g(g11, "<this>");
                            str = null;
                        } else {
                            l.g(g11, "<this>");
                            str = null;
                        }
                    }
                    if (str != null) {
                        if (userProfile2 != null) {
                            userProfile2.setHandle(str);
                        }
                        l.g(g11, "<this>");
                    }
                    profileEditViewModel.setLoading(false);
                    profileEditViewModel._userProfileResult.postValue(new T0(U0.SUCCESS, new b(userProfile2, str), null));
                    l.g(g11, "<this>");
                    return Unit.f62964a;
                }
                return aVar;
            } catch (Exception e12) {
                G g14 = g10;
                e10 = e12;
                g11 = g14;
                userProfile2 = userProfile;
                C0984b.i(g11, new C2307w1(e10, 8));
                socialProfileSuggestedHandlesResponse = null;
            }
            userProfile = (UserProfile) objA;
            l.g(g10, "<this>");
            Xa.q.a(userProfile);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ProfileEditViewModel f50321a;

        /* JADX WARN: Illegal instructions before constructor call */
        public e(ProfileEditViewModel profileEditViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50321a = profileEditViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            k kVar = k.f50341a;
            ProfileEditViewModel profileEditViewModel = this.f50321a;
            C0984b.i(profileEditViewModel, kVar);
            profileEditViewModel.setLoading(false);
            profileEditViewModel._userProfileResult.postValue(new T0(profileEditViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ProfileEditViewModel f50322a;

        /* JADX WARN: Illegal instructions before constructor call */
        public f(ProfileEditViewModel profileEditViewModel) {
            D.a aVar = D.a.f13561a;
            this.f50322a = profileEditViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            i iVar = i.f50336a;
            ProfileEditViewModel profileEditViewModel = this.f50322a;
            C0984b.i(profileEditViewModel, iVar);
            profileEditViewModel.setLoading(false);
            profileEditViewModel._updateSocialProfileResult.postValue(new T0(profileEditViewModel.isNetworkError(th2) ? U0.NETWORK_FAIL : U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", f = "ProfileEditViewModel.kt", l = {BR.sortOrdering, BR.stationProviderName}, m = "updateProfileWithImage")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ProfileEditViewModel f50323a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public UserProfile f50324b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f50325c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public /* synthetic */ Object f50326d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f50328f;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f50326d = obj;
            this.f50328f |= Integer.MIN_VALUE;
            return ProfileEditViewModel.this.updateProfileWithImage(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$updateUserProfile$1", f = "ProfileEditViewModel.kt", l = {BR.maskResource, BR.maxLevelText}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50330b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ UserProfile f50332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f50333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ TextInputEditText f50334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ TextInputEditText f50335g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(UserProfile userProfile, boolean z10, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f50332d = userProfile;
            this.f50333e = z10;
            this.f50334f = textInputEditText;
            this.f50335g = textInputEditText2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = ProfileEditViewModel.this.new h(this.f50332d, this.f50333e, this.f50334f, this.f50335g, continuation);
            hVar.f50330b = obj;
            return hVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            UserProfile userProfile;
            G g10;
            UpdateProfileStatus updateProfileStatus;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f50329a;
            ProfileEditViewModel profileEditViewModel = ProfileEditViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                G g11 = (G) this.f50330b;
                l.g(g11, "<this>");
                profileEditViewModel.postLoadingState();
                Long lValidateAndGetDsid = profileEditViewModel.validateAndGetDsid();
                if (lValidateAndGetDsid == null) {
                    return Unit.f62964a;
                }
                long jLongValue = lValidateAndGetDsid.longValue();
                boolean hasProfileChanged = profileEditViewModel.getHasProfileChanged();
                boolean z10 = this.f50333e;
                UserProfile userProfile2 = this.f50332d;
                if (hasProfileChanged) {
                    userProfile = profileEditViewModel.buildProfileUpdateObject(userProfile2, z10, this.f50334f, this.f50335g);
                    if (userProfile == null) {
                        return Unit.f62964a;
                    }
                } else {
                    userProfile = new UserProfile();
                    if (z10) {
                        boolean z11 = false;
                        if (userProfile2 != null && userProfile2.getIsPrivate()) {
                            z11 = true;
                        }
                        userProfile.setPrivate(z11);
                    }
                }
                if (profileEditViewModel.getHasProfileImageChanged() && !profileEditViewModel.shouldUploadProfileImage()) {
                    userProfile.setProfileImage(UserProfileImage.INSTANCE.fromUpdateUser(UserProfileImage.ImageType.ProfileImage, " ", " "));
                }
                if (profileEditViewModel.shouldUploadProfileImage()) {
                    this.f50330b = g11;
                    this.f50329a = 1;
                    Object objUpdateProfileWithImage = profileEditViewModel.updateProfileWithImage(jLongValue, userProfile, this);
                    if (objUpdateProfileWithImage != aVar) {
                        obj = objUpdateProfileWithImage;
                        g10 = g11;
                        updateProfileStatus = (UpdateProfileStatus) obj;
                    }
                } else {
                    this.f50330b = g11;
                    this.f50329a = 2;
                    Object objUpdateProfileWithoutImage = profileEditViewModel.updateProfileWithoutImage(jLongValue, userProfile, this);
                    if (objUpdateProfileWithoutImage != aVar) {
                        obj = objUpdateProfileWithoutImage;
                        g10 = g11;
                        updateProfileStatus = (UpdateProfileStatus) obj;
                    }
                }
                return aVar;
            }
            if (i10 == 1) {
                g10 = (G) this.f50330b;
                r.b(obj);
                updateProfileStatus = (UpdateProfileStatus) obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f50330b;
                r.b(obj);
                updateProfileStatus = (UpdateProfileStatus) obj;
            }
            if (updateProfileStatus != null) {
                profileEditViewModel.postSuccessResult(updateProfileStatus);
                l.g(g10, "<this>");
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f50336a = new i();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error updating user profile: ";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", f = "ProfileEditViewModel.kt", l = {BR.widthPercent}, m = "uploadImageToServer")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ProfileEditViewModel f50337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f50338b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50340d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f50338b = obj;
            this.f50340d |= Integer.MIN_VALUE;
            return ProfileEditViewModel.this.uploadImageToServer(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k implements p308oi.a<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f50341a = new k();

        @Override // p308oi.a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading user profile: ";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileEditViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        l.g(application, "application");
        l.g(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.loading = new MutableLiveData<>();
        this.pickedImageUri = savedStateHandle.b(KEY_PICKED_IMAGE_URI, false, null);
        this.needUpdate = new MutableLiveData<>();
        this._userProfileResult = new MutableLiveData<>();
        this._updateSocialProfileResult = new MutableLiveData<>();
        this.userProfileErrorHandler = new e(this);
        this.updateUserProfileErrorHandler = new f(this);
    }

    private static final String buildProfileUpdateObject$lambda$10(UserProfile userProfile) {
        return "[Step 2] Privacy updated: " + userProfile.getIsPrivate();
    }

    private static final String buildProfileUpdateObject$lambda$11() {
        return "[Step 2] ✓ Profile object built successfully";
    }

    private static final String buildProfileUpdateObject$lambda$5() {
        return "[Step 2] Building profile update object...";
    }

    private static final String buildProfileUpdateObject$lambda$7$lambda$6() {
        return "[Step 2] Profile changes detected";
    }

    private static final String buildProfileUpdateObject$lambda$9$lambda$8() {
        return "[Step 2] No profile changes detected";
    }

    public static /* synthetic */ UserProfile createUserProfileUploadObject$default(ProfileEditViewModel profileEditViewModel, UserProfile userProfile, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createUserProfileUploadObject");
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return profileEditViewModel.createUserProfileUploadObject(userProfile, textInputEditText, textInputEditText2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeProfileUpdate(long j10, UserProfile userProfile, String str, Continuation<? super UpdateProfileStatus> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f50316e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f50316e = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object objB = cVar.f50314c;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f50316e;
        try {
            if (i11 == 0) {
                r.b(objB);
                v.e();
                cVar.f50312a = this;
                cVar.f50313b = str;
                cVar.f50316e = 1;
                objB = q.b(j10, userProfile, cVar);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = cVar.f50313b;
                this = cVar.f50312a;
                r.b(objB);
            }
            UpdateProfileStatus updateProfileStatus = (UpdateProfileStatus) objB;
            l.g(this, "<this>");
            return updateProfileStatus;
        } catch (Exception e10) {
            this.postError(e10, F9.j.c("Profile update failed (", str, ")"), ((e10 instanceof NetworkErrorException) || (e10 instanceof ConnectException)) ? U0.NETWORK_FAIL : U0.FAIL);
            return null;
        }
    }

    private static final String executeProfileUpdate$lambda$24() {
        return "[Step 3.3] ✓ Profile updated successfully";
    }

    private static final String executeProfileUpdate$lambda$25(UpdateProfileStatus updateProfileStatus) {
        return "[Step 3.3] Response: " + updateProfileStatus;
    }

    private final byte[] getImageAsByteArray(Uri uri) {
        if (uri != null) {
            try {
                InputStream inputStreamOpenInputStream = getApplication().getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream == null) {
                    C0984b.i(this, new Q(uri, 7));
                    return null;
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[C.ROLE_FLAG_EASY_TO_READ];
                        while (true) {
                            int i10 = inputStreamOpenInputStream.read(bArr);
                            if (i10 == -1) {
                                byteArrayOutputStream.flush();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                inputStreamOpenInputStream.close();
                                return byteArray;
                            }
                            byteArrayOutputStream.write(bArr, 0, i10);
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                Bd.c.g(inputStreamOpenInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            Bd.c.g(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (FileNotFoundException unused) {
                C0984b.i(this, new S(uri, 11));
            } catch (IOException unused2) {
                C0984b.i(this, new T(uri, 10));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getImageAsByteArray$lambda$28$lambda$27(Uri uri) {
        return J3.C.e(uri, "ContentResolver returned null InputStream for URI: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getImageAsByteArray$lambda$32(Uri uri) {
        return J3.C.e(uri, "Image file not found: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getImageAsByteArray$lambda$33(Uri uri) {
        return J3.C.e(uri, "Error reading image file: ");
    }

    private final void postError(Exception exception, String logMessage, U0 state) {
        C0984b.i(this, new z0(logMessage, 4, exception));
        setLoading(false);
        this._updateSocialProfileResult.postValue(new T0<>(state, null, exception));
    }

    public static /* synthetic */ void postError$default(ProfileEditViewModel profileEditViewModel, Exception exc, String str, U0 u9, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postError");
        }
        if ((i10 & 4) != 0) {
            u9 = U0.FAIL;
        }
        profileEditViewModel.postError(exc, str, u9);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String postError$lambda$26(String str, Exception exc) {
        return C1480w1.d("✗ ", str, ": ", exc.getMessage());
    }

    private static final String readImageData$lambda$16() {
        return "[Step 3.1] Reading image data...";
    }

    private static final String updateProfileWithImage$lambda$12() {
        return "[Step 3] Updating profile WITH image...";
    }

    private static final String updateProfileWithImage$lambda$14() {
        return "[Step 3] Image attached to profile";
    }

    private static final String updateProfileWithoutImage$lambda$15() {
        return "[Step 3] Updating profile WITHOUT image...";
    }

    private final void updateSharedPreferencesForImage() {
        String string;
        try {
            Uri croppedImageFileUri = getCroppedImageFileUri();
            if (croppedImageFileUri != null && (string = croppedImageFileUri.toString()) != null) {
                p202ja.T0.n(true);
                p202ja.T0.e().h(p202ja.T0.f60567j, string);
            }
        } catch (Exception e10) {
            C0984b.j(this, new Yb.a(e10, 3));
        }
    }

    private static final String updateSharedPreferencesForImage$lambda$21() {
        return "[Step 3.2] SharedPreferences updated";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String updateSharedPreferencesForImage$lambda$22(Exception exc) {
        return A.b.e("[Step 3.2] Warning: SharedPreferences update failed: ", exc.getMessage());
    }

    private static final String uploadImageToServer$lambda$18() {
        return "[Step 3.2] Uploading image to server...";
    }

    private static final String uploadImageToServer$lambda$19() {
        return "[Step 3.2] Upload response received";
    }

    private static final String uploadImageToServer$lambda$20() {
        return "[Step 3.2] ✓ Image uploaded successfully";
    }

    private static final String validateAndGetDsid$lambda$2() {
        return "[Step 1] Validating AccountStore and DSID...";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String validateAndGetDsid$lambda$3(Exception exc) {
        return A.b.e("[Step 1] Exception getting DSID: ", exc.getMessage());
    }

    public final UserProfile buildProfileUpdateObject(UserProfile currentProfile, boolean shouldUpdatePrivacy, TextInputEditText handleEditText, TextInputEditText nameEditText) {
        ProfileEditViewModel profileEditViewModel;
        UserProfile userProfile;
        UserProfile userProfile2;
        try {
            try {
                if (getHasProfileChanged()) {
                    profileEditViewModel = this;
                    userProfile = currentProfile;
                    userProfile2 = createUserProfileUploadObject$default(profileEditViewModel, userProfile, handleEditText, nameEditText, false, 8, null);
                } else {
                    profileEditViewModel = this;
                    userProfile = currentProfile;
                    userProfile2 = new UserProfile();
                }
                if (shouldUpdatePrivacy) {
                    userProfile2.setPrivate(userProfile != null ? userProfile.getIsPrivate() : false);
                }
                return userProfile2;
            } catch (Exception e10) {
                e = e10;
                Exception exc = e;
                postError$default(profileEditViewModel, new IllegalStateException(A.b.e("Failed to build profile object: ", exc.getMessage()), exc), "Profile object creation failed", null, 4, null);
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            profileEditViewModel = this;
        }
    }

    public final UserProfile createUserProfileUploadObject(UserProfile currentProfile, TextInputEditText userHandleEditText, TextInputEditText userNameEditText, boolean ignoreHandle) {
        String strV;
        Editable text;
        String string;
        Editable text2;
        String string2 = getApplication().getString(R.string.account_handle_prefix);
        l.f(string2, "getString(...)");
        UserProfile userProfile = new UserProfile();
        String str = "";
        if (userHandleEditText == null || (text2 = userHandleEditText.getText()) == null || (strV = text2.toString()) == null) {
            strV = "";
        }
        if (ignoreHandle || (currentProfile != null && (currentProfile.getHandle() == null || !l.c(currentProfile.getHandle(), strV)))) {
            if (w.E(strV, string2, false)) {
                strV = A.V(strV, string2);
            }
            userProfile.setHandle(strV);
        } else if (currentProfile != null) {
            userProfile.setHandle(currentProfile.getHandle());
        }
        if (userNameEditText != null && (text = userNameEditText.getText()) != null && (string = text.toString()) != null) {
            str = string;
        }
        userProfile.setName(str);
        return userProfile;
    }

    public final p076d8.a getAddOnResults() {
        return this.addOnResults;
    }

    public final Uri getCroppedImageFileUri() {
        return (Uri) this.savedStateHandle.a(KEY_CROPPED_IMAGE_URI);
    }

    public final boolean getHasProfileChanged() {
        Boolean bool = (Boolean) this.savedStateHandle.a(KEY_HAS_PROFILE_CHANGED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getHasProfileImageChanged() {
        Boolean bool = (Boolean) this.savedStateHandle.a(KEY_HAS_PROFILE_IMAGE_CHANGED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String getImageUrl() {
        return (String) this.savedStateHandle.a(KEY_IMAGE_URL);
    }

    public final MutableLiveData<Boolean> getLoading() {
        return this.loading;
    }

    public final MutableLiveData<Uri> getPickedImageUri() {
        return this.pickedImageUri;
    }

    public final SavedStateHandle getSavedStateHandle() {
        return this.savedStateHandle;
    }

    public final MutableLiveData<T0<Object>> getUpdateSocialProfileResultLiveData() {
        return this._updateSocialProfileResult;
    }

    public final D getUpdateUserProfileErrorHandler() {
        return this.updateUserProfileErrorHandler;
    }

    public final MutableLiveData<Boolean> getUpdateUserProfileUIWithCropImageURI() {
        return this.needUpdate;
    }

    public final MutableLiveData<T0<b>> getUserProfileResult() {
        return this._userProfileResult;
    }

    public final void invalidate() {
        this.addOnResults = null;
    }

    public final boolean isHandleAlreadyInUse(Error error) {
        Integer status;
        if (error == null) {
            return false;
        }
        if (l.c(error.getCode(), ERROR_CODE_HANDLE_ALREADY_IN_USE)) {
            return true;
        }
        return error.getCode() == null && (status = error.getStatus()) != null && status.intValue() == 409;
    }

    public final MutableLiveData<Boolean> isLoadingLiveData() {
        return this.loading;
    }

    public final void loadUserProfileWithHandleSuggestion() {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.userProfileErrorHandler), null, new d(null), 2);
    }

    public final void postLoadingState() {
        this._updateSocialProfileResult.postValue(new T0<>(U0.LOADING, null, null));
    }

    public final void postSuccessResult(UpdateProfileStatus profile) {
        setLoading(false);
        this._updateSocialProfileResult.postValue(new T0<>(U0.SUCCESS, profile, null));
    }

    public final void postUpdateFailure(p079db.f failure) {
        l.g(failure, "failure");
        setLoading(false);
        this._updateSocialProfileResult.postValue(new T0<>(U0.FAIL, failure, null));
    }

    public final p079db.f profileWriteFailureFor(Error error) {
        return isHandleAlreadyInUse(error) ? new p079db.f(R.string.userprofile_handle_unavailable_update_error_title, suggestedHandleFrom(error)) : new p079db.f(R.string.userprofile_update_common_error_onboarding_title, null);
    }

    public final byte[] readImageData() {
        byte[] imageAsByteArray = getImageAsByteArray(getCroppedImageFileUri());
        if (imageAsByteArray != null && imageAsByteArray.length != 0) {
            return imageAsByteArray;
        }
        postError$default(this, new IllegalStateException("Failed to read image from URI: " + getCroppedImageFileUri() + " - data is " + (imageAsByteArray == null ? "null" : "empty")), "Image reading failed", null, 4, null);
        return null;
    }

    public final void setAddOnResults(p076d8.a aVar) {
        this.addOnResults = aVar;
    }

    public final void setCroppedImageFileUri(Uri uri) {
        this.savedStateHandle.c(KEY_CROPPED_IMAGE_URI, uri);
    }

    public final void setHasProfileChanged(boolean z10) {
        this.savedStateHandle.c(KEY_HAS_PROFILE_CHANGED, Boolean.valueOf(z10));
    }

    public final void setHasProfileImageChanged(boolean z10) {
        this.savedStateHandle.c(KEY_HAS_PROFILE_IMAGE_CHANGED, Boolean.valueOf(z10));
    }

    public final void setImageUrl(String str) {
        this.savedStateHandle.c(KEY_IMAGE_URL, str);
    }

    public final void setLoading(boolean loading) {
        this.loading.postValue(Boolean.valueOf(loading));
    }

    public final boolean shouldUploadProfileImage() {
        return getCroppedImageFileUri() != null && String.valueOf(getCroppedImageFileUri()).length() > 0;
    }

    public final String suggestedHandleFrom(Error error) {
        ErrorMeta meta;
        List<String> suggestedHandles;
        if (error == null || (meta = error.getMeta()) == null || (suggestedHandles = meta.getSuggestedHandles()) == null) {
            return null;
        }
        return (String) p042bi.v.d0(suggestedHandles);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object updateProfileWithImage(long j10, UserProfile userProfile, Continuation<? super UpdateProfileStatus> continuation) {
        g gVar;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f50328f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f50328f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        g gVar2 = gVar;
        Object objUploadImageToServer = gVar2.f50326d;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar2.f50328f;
        if (i11 == 0) {
            r.b(objUploadImageToServer);
            byte[] imageData = readImageData();
            if (imageData != null) {
                gVar2.f50323a = this;
                gVar2.f50324b = userProfile;
                gVar2.f50325c = j10;
                gVar2.f50328f = 1;
                objUploadImageToServer = uploadImageToServer(imageData, gVar2);
                if (objUploadImageToServer != aVar) {
                }
            }
            return null;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objUploadImageToServer);
            return objUploadImageToServer;
        }
        j10 = gVar2.f50325c;
        userProfile = gVar2.f50324b;
        this = gVar2.f50323a;
        r.b(objUploadImageToServer);
        ProfileEditViewModel profileEditViewModel = this;
        UserProfileImage userProfileImage = (UserProfileImage) objUploadImageToServer;
        if (userProfileImage != null) {
            userProfile.setProfileImage(userProfileImage);
            l.g(profileEditViewModel, "<this>");
            gVar2.f50323a = null;
            gVar2.f50324b = null;
            gVar2.f50328f = 2;
            Object objExecuteProfileUpdate = profileEditViewModel.executeProfileUpdate(j10, userProfile, "with image", gVar2);
            return objExecuteProfileUpdate == aVar ? aVar : objExecuteProfileUpdate;
        }
        return null;
    }

    public final Object updateProfileWithoutImage(long j10, UserProfile userProfile, Continuation<? super UpdateProfileStatus> continuation) {
        return executeProfileUpdate(j10, userProfile, "without image", continuation);
    }

    public final void updateUserProfile(UserProfile currentProfile, boolean shouldUpdateUserProfilePrivacy, TextInputEditText userHandleEditText, TextInputEditText userNameEditText) {
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(this.updateUserProfileErrorHandler), null, new h(currentProfile, shouldUpdateUserProfilePrivacy, userHandleEditText, userNameEditText, null), 2);
    }

    public final void updateUserProfileUIWithCropImageURI(boolean updateUserProfile) {
        this.needUpdate.postValue(Boolean.valueOf(updateUserProfile));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uploadImageToServer(byte[] bArr, Continuation<? super UserProfileImage> continuation) {
        j jVar;
        Exception exc;
        String tokenType;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f50340d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f50340d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objM = jVar.f50338b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f50340d;
        try {
            if (i11 == 0) {
                r.b(objM);
                v.e();
                jVar.f50337a = this;
                jVar.f50340d = 1;
                objM = Mb.p.m(jVar, IMAGE_FILE_NAME, bArr);
                if (objM == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = jVar.f50337a;
                r.b(objM);
            }
            ProfileEditViewModel profileEditViewModel = this;
            try {
                ProfileImageUpdateResponse profileImageUpdateResponse = (ProfileImageUpdateResponse) objM;
                l.g(profileEditViewModel, "<this>");
                String token = profileImageUpdateResponse.getToken();
                if (token == null || token.length() == 0 || (tokenType = profileImageUpdateResponse.getTokenType()) == null || tokenType.length() == 0) {
                    postError$default(profileEditViewModel, new IllegalStateException(C1344j.e("Invalid upload response - token: '", profileImageUpdateResponse.getToken(), "', tokenType: '", profileImageUpdateResponse.getTokenType(), "'")), "Image upload validation failed", null, 4, null);
                    return null;
                }
                profileEditViewModel.updateSharedPreferencesForImage();
                return UserProfileImage.INSTANCE.fromUpdateUser(UserProfileImage.ImageType.ProfileImage, profileImageUpdateResponse.getToken(), profileImageUpdateResponse.getTokenType());
            } catch (Exception e10) {
                exc = e10;
                this = profileEditViewModel;
                this.postError(exc, "Image upload failed", ((exc instanceof NetworkErrorException) || (exc instanceof ConnectException)) ? U0.NETWORK_FAIL : U0.FAIL);
                return null;
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    public final Long validateAndGetDsid() {
        AccountStoreInterface accountStoreInterfaceA = v.e().a();
        if (accountStoreInterfaceA == null) {
            postError$default(this, new IllegalStateException("AccountStore is null - cannot update profile"), "AccountStore validation failed", null, 4, null);
            return null;
        }
        try {
            long jDsid = accountStoreInterfaceA.dsid();
            if (jDsid != 0) {
                return Long.valueOf(jDsid);
            }
            postError$default(this, new IllegalStateException(J.b(jDsid, "Invalid DSID: ")), "DSID validation failed", null, 4, null);
            return null;
        } catch (Exception e10) {
            C0984b.i(this, new P(e10, 10));
            postError$default(this, new IllegalStateException(A.b.e("Failed to get DSID: ", e10.getMessage()), e10), "DSID retrieval failed", null, 4, null);
            return null;
        }
    }
}
