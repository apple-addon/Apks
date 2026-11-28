package com.apple.android.music.social.viewmodel;

import ai.C8541r;
import android.accounts.NetworkErrorException;
import android.app.Application;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import androidx.lifecycle.C9161c0;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.ErrorMeta;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.UpdateProfileStatus;
import com.apple.android.music.storeapi.model.UserProfile;
import com.apple.android.music.storeapi.model.UserProfileImage;
import com.apple.android.music.storeapi.model.responses.social.ProfileImageUpdateResponse;
import com.apple.android.music.storeapi.model.responses.social.SocialProfileSuggestedHandlesResponse;
import com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface;
import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.material.textfield.TextInputEditText;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p033Bb.C0347g;
import p035Bd.C0354c;
import p047C3.C0496J;
import p047C3.C0514b;
import p064Ck.C0729z0;
import p067D1.C0767v;
import p114F5.C1288j;
import p118F9.C1364j;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p170I.C2141q0;
import p195J3.C2448C;
import p195J3.C2505j;
import p196J4.C2802w1;
import p264Mb.C3693p;
import p279N5.C3861P;
import p279N5.C3862Q;
import p279N5.C3863S;
import p279N5.C3864T;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p389Sb.C6166w1;
import p487Xa.C7768q;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p508Yb.C7967a;
import p599d8.InterfaceC18065a;
import p602db.C18080f;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19403T0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p994zb.C25789q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0017\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004\u0087\u0001\u0088\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\b¢\u0006\u0004\b\u0012\u0010\fJ\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f¢\u0006\u0004\b\u0017\u0010\u0016J3\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\r2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0013\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u001f\u0010\u0016J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0004¢\u0006\u0004\b!\u0010\"J7\u0010&\u001a\u0004\u0018\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\r2\b\u0010$\u001a\u0004\u0018\u00010\u001b2\b\u0010%\u001a\u0004\u0018\u00010\u001bH\u0004¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\rH\u0004¢\u0006\u0004\b(\u0010)J\"\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@¢\u0006\u0004\b-\u0010.J\"\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@¢\u0006\u0004\b/\u0010.J\u0011\u00101\u001a\u0004\u0018\u000100H\u0004¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000200H\u0084@¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010,H\u0004¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0004¢\u0006\u0004\b<\u0010=J\u001b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020:2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bC\u0010DJ\u0019\u0010E\u001a\u00020\r2\b\u0010?\u001a\u0004\u0018\u00010>H\u0004¢\u0006\u0004\bE\u0010FJ5\u0010H\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\b\b\u0002\u0010G\u001a\u00020\r¢\u0006\u0004\bH\u0010IJ\u000f\u0010J\u001a\u00020\u000fH\u0002¢\u0006\u0004\bJ\u0010\u0016J*\u0010L\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010K\u001a\u00020@H\u0082@¢\u0006\u0004\bL\u0010MJ-\u0010T\u001a\u00020\u000f2\n\u0010P\u001a\u00060Nj\u0002`O2\u0006\u0010Q\u001a\u00020@2\b\b\u0002\u0010S\u001a\u00020RH\u0002¢\u0006\u0004\bT\u0010UJ\u001b\u0010X\u001a\u0004\u0018\u0001002\b\u0010W\u001a\u0004\u0018\u00010VH\u0002¢\u0006\u0004\bX\u0010YR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010Z\u001a\u0004\b[\u0010\\R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010]\u001a\u0004\b^\u0010\fR$\u0010`\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0\b8\u0006¢\u0006\f\n\u0004\bf\u0010]\u001a\u0004\bg\u0010\fR\u001a\u0010h\u001a\b\u0012\u0004\u0012\u00020\r0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010]R\"\u0010j\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010]R&\u0010k\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010]R\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010nR\u001a\u0010o\u001a\u00020l8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bo\u0010n\u001a\u0004\bp\u0010qR(\u0010w\u001a\u0004\u0018\u00010@2\b\u0010r\u001a\u0004\u0018\u00010@8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR$\u0010z\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010)\"\u0004\by\u0010\u0011R$\u0010}\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010)\"\u0004\b|\u0010\u0011R+\u0010\u0082\u0001\u001a\u0004\u0018\u00010V2\b\u0010r\u001a\u0004\u0018\u00010V8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R!\u0010\u0084\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\b8F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\fR\u0019\u0010\u0085\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\b8F¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\f¨\u0006\u0089\u0001"}, m26487d2 = {"Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;", "Lcom/apple/android/music/social/viewmodel/SocialViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "Landroidx/lifecycle/SavedStateHandle;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V", "Landroidx/lifecycle/MutableLiveData;", "Lcom/apple/android/music/common/T0;", "", "getUpdateSocialProfileResultLiveData", "()Landroidx/lifecycle/MutableLiveData;", "", "loading", "", "setLoading", "(Z)V", "getUpdateUserProfileUIWithCropImageURI", "updateUserProfile", "updateUserProfileUIWithCropImageURI", "invalidate", "()V", "loadUserProfileWithHandleSuggestion", "Lcom/apple/android/music/storeapi/model/UserProfile;", "currentProfile", "shouldUpdateUserProfilePrivacy", "Lcom/google/android/material/textfield/TextInputEditText;", "userHandleEditText", "userNameEditText", "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)V", "postLoadingState", "", "validateAndGetDsid", "()Ljava/lang/Long;", "shouldUpdatePrivacy", "handleEditText", "nameEditText", "buildProfileUpdateObject", "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)Lcom/apple/android/music/storeapi/model/UserProfile;", "shouldUploadProfileImage", "()Z", AccountProperties.DSID, "updateProfile", "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;", "updateProfileWithImage", "(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateProfileWithoutImage", "", "readImageData", "()[B", "imageData", "Lcom/apple/android/music/storeapi/model/UserProfileImage;", "uploadImageToServer", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "profile", "postSuccessResult", "(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)V", "Ldb/f;", "failure", "postUpdateFailure", "(Ldb/f;)V", "Lcom/apple/android/music/mediaapi/models/Error;", "error", "", "suggestedHandleFrom", "(Lcom/apple/android/music/mediaapi/models/Error;)Ljava/lang/String;", "profileWriteFailureFor", "(Lcom/apple/android/music/mediaapi/models/Error;)Ldb/f;", "isHandleAlreadyInUse", "(Lcom/apple/android/music/mediaapi/models/Error;)Z", "ignoreHandle", "createUserProfileUploadObject", "(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Z)Lcom/apple/android/music/storeapi/model/UserProfile;", "updateSharedPreferencesForImage", "updateType", "executeProfileUpdate", "(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "logMessage", "Lcom/apple/android/music/common/U0;", "state", "postError", "(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V", "Landroid/net/Uri;", "uri", "getImageAsByteArray", "(Landroid/net/Uri;)[B", "Landroidx/lifecycle/SavedStateHandle;", "getSavedStateHandle", "()Landroidx/lifecycle/SavedStateHandle;", "Landroidx/lifecycle/MutableLiveData;", "getLoading", "Ld8/a;", "addOnResults", "Ld8/a;", "getAddOnResults", "()Ld8/a;", "setAddOnResults", "(Ld8/a;)V", "pickedImageUri", "getPickedImageUri", "needUpdate", "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;", "_userProfileResult", "_updateSocialProfileResult", "LNj/D;", "userProfileErrorHandler", "LNj/D;", "updateUserProfileErrorHandler", "getUpdateUserProfileErrorHandler", "()LNj/D;", "value", "getImageUrl", "()Ljava/lang/String;", "setImageUrl", "(Ljava/lang/String;)V", "imageUrl", "getHasProfileChanged", "setHasProfileChanged", "hasProfileChanged", "getHasProfileImageChanged", "setHasProfileImageChanged", "hasProfileImageChanged", "getCroppedImageFileUri", "()Landroid/net/Uri;", "setCroppedImageFileUri", "(Landroid/net/Uri;)V", "croppedImageFileUri", "getUserProfileResult", "userProfileResult", "isLoadingLiveData", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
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
    private MutableLiveData<C11590T0<Object>> _updateSocialProfileResult;
    private final MutableLiveData<C11590T0<C15223b>> _userProfileResult;
    private InterfaceC18065a addOnResults;
    private final MutableLiveData<Boolean> loading;
    private final MutableLiveData<Boolean> needUpdate;
    private final MutableLiveData<Uri> pickedImageUri;
    private final SavedStateHandle savedStateHandle;
    private final InterfaceC4046D updateUserProfileErrorHandler;
    private final InterfaceC4046D userProfileErrorHandler;

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15223b {

        /* JADX INFO: renamed from: a */
        public final UserProfile f51681a;

        /* JADX INFO: renamed from: b */
        public final String f51682b;

        public C15223b(UserProfile userProfile, String str) {
            this.f51681a = userProfile;
            this.f51682b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15223b)) {
                return false;
            }
            C15223b c15223b = (C15223b) obj;
            return C19981l.m26521c(this.f51681a, c15223b.f51681a) && C19981l.m26521c(this.f51682b, c15223b.f51682b);
        }

        public final int hashCode() {
            UserProfile userProfile = this.f51681a;
            int iHashCode = (userProfile == null ? 0 : userProfile.hashCode()) * 31;
            String str = this.f51682b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            return "UserProfileData(userProfile=" + this.f51681a + ", suggestedHandle=" + this.f51682b + ")";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", m24904f = "ProfileEditViewModel.kt", m24905l = {528}, m24906m = "executeProfileUpdate")
    public static final class C15224c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ProfileEditViewModel f51683a;

        /* JADX INFO: renamed from: b */
        public String f51684b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51685c;

        /* JADX INFO: renamed from: e */
        public int f51687e;

        public C15224c(Continuation<? super C15224c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51685c = obj;
            this.f51687e |= Integer.MIN_VALUE;
            return ProfileEditViewModel.this.executeProfileUpdate(0L, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$loadUserProfileWithHandleSuggestion$1", m24904f = "ProfileEditViewModel.kt", m24905l = {C13449BR.imageUrls, C13449BR.invitee_first_name}, m24906m = "invokeSuspend")
    public static final class C15225d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public UserProfile f51688a;

        /* JADX INFO: renamed from: b */
        public int f51689b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f51690c;

        public C15225d(Continuation<? super C15225d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15225d c15225d = ProfileEditViewModel.this.new C15225d(continuation);
            c15225d.f51690c = obj;
            return c15225d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15225d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:38:0x00f7  */
        /* JADX WARN: Code duplicated, block: B:41:0x00fe A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:42:0x0100  */
        /* JADX WARN: Code duplicated, block: B:43:0x0105  */
        /* JADX WARN: Code duplicated, block: B:56:0x0127  */
        /* JADX WARN: Code duplicated, block: B:61:0x0135  */
        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            InterfaceC4052G interfaceC4052G;
            Object objM32202a;
            UserProfile userProfile;
            Exception e10;
            InterfaceC4052G interfaceC4052G2;
            UserProfile userProfile2;
            SocialProfileSuggestedHandlesResponse socialProfileSuggestedHandlesResponse;
            String handle;
            String str;
            List<String> handles;
            List<String> list;
            List<String> handles2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51689b;
            ProfileEditViewModel profileEditViewModel = ProfileEditViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    interfaceC4052G = (InterfaceC4052G) this.f51690c;
                    C19981l.m26525g(interfaceC4052G, "<this>");
                    profileEditViewModel.setLoading(true);
                    profileEditViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.LOADING, null, null));
                    AccountStoreInterface accountStoreInterfaceM26791a = C0767v.m1394e().m26791a();
                    if (accountStoreInterfaceM26791a == null) {
                        IllegalStateException illegalStateException = new IllegalStateException("AccountStore is null");
                        C0514b.m950i(interfaceC4052G, new C2141q0(illegalStateException, 9));
                        profileEditViewModel.setLoading(false);
                        profileEditViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, illegalStateException));
                        return Unit.f64582a;
                    }
                    long jDsid = accountStoreInterfaceM26791a.dsid();
                    if (jDsid == 0) {
                        IllegalStateException illegalStateException2 = new IllegalStateException(C0496J.m865b(jDsid, "Invalid DSID: "));
                        C0514b.m950i(interfaceC4052G, new C1288j(illegalStateException2, 8));
                        profileEditViewModel.setLoading(false);
                        profileEditViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.FAIL, null, illegalStateException2));
                        return Unit.f64582a;
                    }
                    C0767v.m1394e();
                    this.f51690c = interfaceC4052G;
                    this.f51689b = 1;
                    objM32202a = C25789q.m32202a(jDsid, this);
                    if (objM32202a != enumC18475a) {
                    }
                    return enumC18475a;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    userProfile2 = this.f51688a;
                    interfaceC4052G2 = (InterfaceC4052G) this.f51690c;
                    try {
                        C8541r.m11034b(obj);
                        socialProfileSuggestedHandlesResponse = (SocialProfileSuggestedHandlesResponse) obj;
                    } catch (Exception e11) {
                        e10 = e11;
                        C0514b.m950i(interfaceC4052G2, new C6166w1(e10, 8));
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
                            C19981l.m26525g(interfaceC4052G2, "<this>");
                        } else if (socialProfileSuggestedHandlesResponse != null && (handles2 = socialProfileSuggestedHandlesResponse.getHandles()) != null && (str = (String) C10083v.m14448d0(handles2)) != null) {
                            C19981l.m26525g(interfaceC4052G2, "<this>");
                        }
                        str = null;
                    } else {
                        C19981l.m26525g(interfaceC4052G2, "<this>");
                        str = null;
                    }
                    if (str != null && !C1708A.m2860Q(str)) {
                        if (userProfile2 != null) {
                            userProfile2.setHandle(str);
                        }
                        C19981l.m26525g(interfaceC4052G2, "<this>");
                    }
                    profileEditViewModel.setLoading(false);
                    profileEditViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, new C15223b(userProfile2, str), null));
                    C19981l.m26525g(interfaceC4052G2, "<this>");
                    return Unit.f64582a;
                }
                InterfaceC4052G interfaceC4052G3 = (InterfaceC4052G) this.f51690c;
                C8541r.m11034b(obj);
                objM32202a = obj;
                interfaceC4052G = interfaceC4052G3;
                C0767v.m1394e();
                this.f51690c = interfaceC4052G;
                this.f51688a = userProfile;
                this.f51689b = 2;
                Object objM554d = C0347g.m554d(this);
                if (objM554d != enumC18475a) {
                    InterfaceC4052G interfaceC4052G4 = interfaceC4052G;
                    obj = objM554d;
                    interfaceC4052G2 = interfaceC4052G4;
                    userProfile2 = userProfile;
                    socialProfileSuggestedHandlesResponse = (SocialProfileSuggestedHandlesResponse) obj;
                    if (userProfile2 != null) {
                        handle = userProfile2.getHandle();
                    } else {
                        handle = null;
                    }
                    if (TextUtils.isEmpty(handle)) {
                        C19981l.m26525g(interfaceC4052G2, "<this>");
                        str = null;
                    } else {
                        if (socialProfileSuggestedHandlesResponse != null) {
                            handles = socialProfileSuggestedHandlesResponse.getHandles();
                        } else {
                            handles = null;
                        }
                        list = handles;
                        if (list != null) {
                            C19981l.m26525g(interfaceC4052G2, "<this>");
                            str = null;
                        } else {
                            C19981l.m26525g(interfaceC4052G2, "<this>");
                            str = null;
                        }
                    }
                    if (str != null) {
                        if (userProfile2 != null) {
                            userProfile2.setHandle(str);
                        }
                        C19981l.m26525g(interfaceC4052G2, "<this>");
                    }
                    profileEditViewModel.setLoading(false);
                    profileEditViewModel._userProfileResult.postValue(new C11590T0(EnumC11592U0.SUCCESS, new C15223b(userProfile2, str), null));
                    C19981l.m26525g(interfaceC4052G2, "<this>");
                    return Unit.f64582a;
                }
                return enumC18475a;
            } catch (Exception e12) {
                InterfaceC4052G interfaceC4052G5 = interfaceC4052G;
                e10 = e12;
                interfaceC4052G2 = interfaceC4052G5;
                userProfile2 = userProfile;
                C0514b.m950i(interfaceC4052G2, new C6166w1(e10, 8));
                socialProfileSuggestedHandlesResponse = null;
            }
            userProfile = (UserProfile) objM32202a;
            C19981l.m26525g(interfaceC4052G, "<this>");
            C7768q.m10244a(userProfile);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15226e extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ProfileEditViewModel f51692a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15226e(ProfileEditViewModel profileEditViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51692a = profileEditViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15232k c15232k = C15232k.f51712a;
            ProfileEditViewModel profileEditViewModel = this.f51692a;
            C0514b.m950i(profileEditViewModel, c15232k);
            profileEditViewModel.setLoading(false);
            profileEditViewModel._userProfileResult.postValue(new C11590T0(profileEditViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15227f extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ProfileEditViewModel f51693a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15227f(ProfileEditViewModel profileEditViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51693a = profileEditViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            C15230i c15230i = C15230i.f51707a;
            ProfileEditViewModel profileEditViewModel = this.f51693a;
            C0514b.m950i(profileEditViewModel, c15230i);
            profileEditViewModel.setLoading(false);
            profileEditViewModel._updateSocialProfileResult.postValue(new C11590T0(profileEditViewModel.isNetworkError(th2) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL, null, th2));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", m24904f = "ProfileEditViewModel.kt", m24905l = {C13449BR.sortOrdering, C13449BR.stationProviderName}, m24906m = "updateProfileWithImage")
    public static final class C15228g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ProfileEditViewModel f51694a;

        /* JADX INFO: renamed from: b */
        public UserProfile f51695b;

        /* JADX INFO: renamed from: c */
        public long f51696c;

        /* JADX INFO: renamed from: d */
        public /* synthetic */ Object f51697d;

        /* JADX INFO: renamed from: f */
        public int f51699f;

        public C15228g(Continuation<? super C15228g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51697d = obj;
            this.f51699f |= Integer.MIN_VALUE;
            return ProfileEditViewModel.this.updateProfileWithImage(0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel$updateUserProfile$1", m24904f = "ProfileEditViewModel.kt", m24905l = {C13449BR.maskResource, C13449BR.maxLevelText}, m24906m = "invokeSuspend")
    public static final class C15229h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51700a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51701b;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ UserProfile f51703d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f51704e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ TextInputEditText f51705f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ TextInputEditText f51706g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15229h(UserProfile userProfile, boolean z10, TextInputEditText textInputEditText, TextInputEditText textInputEditText2, Continuation<? super C15229h> continuation) {
            super(2, continuation);
            this.f51703d = userProfile;
            this.f51704e = z10;
            this.f51705f = textInputEditText;
            this.f51706g = textInputEditText2;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C15229h c15229h = ProfileEditViewModel.this.new C15229h(this.f51703d, this.f51704e, this.f51705f, this.f51706g, continuation);
            c15229h.f51701b = obj;
            return c15229h;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15229h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            UserProfile userProfile;
            InterfaceC4052G interfaceC4052G;
            UpdateProfileStatus updateProfileStatus;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51700a;
            ProfileEditViewModel profileEditViewModel = ProfileEditViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4052G interfaceC4052G2 = (InterfaceC4052G) this.f51701b;
                C19981l.m26525g(interfaceC4052G2, "<this>");
                profileEditViewModel.postLoadingState();
                Long lValidateAndGetDsid = profileEditViewModel.validateAndGetDsid();
                if (lValidateAndGetDsid == null) {
                    return Unit.f64582a;
                }
                long jLongValue = lValidateAndGetDsid.longValue();
                boolean hasProfileChanged = profileEditViewModel.getHasProfileChanged();
                boolean z10 = this.f51704e;
                UserProfile userProfile2 = this.f51703d;
                if (hasProfileChanged) {
                    userProfile = profileEditViewModel.buildProfileUpdateObject(userProfile2, z10, this.f51705f, this.f51706g);
                    if (userProfile == null) {
                        return Unit.f64582a;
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
                    this.f51701b = interfaceC4052G2;
                    this.f51700a = 1;
                    Object objUpdateProfileWithImage = profileEditViewModel.updateProfileWithImage(jLongValue, userProfile, this);
                    if (objUpdateProfileWithImage != enumC18475a) {
                        obj = objUpdateProfileWithImage;
                        interfaceC4052G = interfaceC4052G2;
                        updateProfileStatus = (UpdateProfileStatus) obj;
                    }
                } else {
                    this.f51701b = interfaceC4052G2;
                    this.f51700a = 2;
                    Object objUpdateProfileWithoutImage = profileEditViewModel.updateProfileWithoutImage(jLongValue, userProfile, this);
                    if (objUpdateProfileWithoutImage != enumC18475a) {
                        obj = objUpdateProfileWithoutImage;
                        interfaceC4052G = interfaceC4052G2;
                        updateProfileStatus = (UpdateProfileStatus) obj;
                    }
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                interfaceC4052G = (InterfaceC4052G) this.f51701b;
                C8541r.m11034b(obj);
                updateProfileStatus = (UpdateProfileStatus) obj;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4052G = (InterfaceC4052G) this.f51701b;
                C8541r.m11034b(obj);
                updateProfileStatus = (UpdateProfileStatus) obj;
            }
            if (updateProfileStatus != null) {
                profileEditViewModel.postSuccessResult(updateProfileStatus);
                C19981l.m26525g(interfaceC4052G, "<this>");
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15230i implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15230i f51707a = new C15230i();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error updating user profile: ";
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel", m24904f = "ProfileEditViewModel.kt", m24905l = {C13449BR.widthPercent}, m24906m = "uploadImageToServer")
    public static final class C15231j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public ProfileEditViewModel f51708a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51709b;

        /* JADX INFO: renamed from: d */
        public int f51711d;

        public C15231j(Continuation<? super C15231j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51709b = obj;
            this.f51711d |= Integer.MIN_VALUE;
            return ProfileEditViewModel.this.uploadImageToServer(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.viewmodel.ProfileEditViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15232k implements InterfaceC21222a<String> {

        /* JADX INFO: renamed from: a */
        public static final C15232k f51712a = new C15232k();

        @Override // p803oi.InterfaceC21222a
        public final /* bridge */ /* synthetic */ String invoke() {
            return "Error loading user profile: ";
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileEditViewModel(Application application, SavedStateHandle savedStateHandle) {
        super(application);
        C19981l.m26525g(application, "application");
        C19981l.m26525g(savedStateHandle, "savedStateHandle");
        this.savedStateHandle = savedStateHandle;
        this.loading = new MutableLiveData<>();
        this.pickedImageUri = savedStateHandle.m12791b(KEY_PICKED_IMAGE_URI, false, null);
        this.needUpdate = new MutableLiveData<>();
        this._userProfileResult = new MutableLiveData<>();
        this._updateSocialProfileResult = new MutableLiveData<>();
        this.userProfileErrorHandler = new C15226e(this);
        this.updateUserProfileErrorHandler = new C15227f(this);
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
        C15224c c15224c;
        if (continuation instanceof C15224c) {
            c15224c = (C15224c) continuation;
            int i10 = c15224c.f51687e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15224c.f51687e = i10 - Integer.MIN_VALUE;
            } else {
                c15224c = new C15224c(continuation);
            }
        } else {
            c15224c = new C15224c(continuation);
        }
        Object objM32203b = c15224c.f51685c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15224c.f51687e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM32203b);
                C0767v.m1394e();
                c15224c.f51683a = this;
                c15224c.f51684b = str;
                c15224c.f51687e = 1;
                objM32203b = C25789q.m32203b(j10, userProfile, c15224c);
                if (objM32203b == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = c15224c.f51684b;
                this = c15224c.f51683a;
                C8541r.m11034b(objM32203b);
            }
            UpdateProfileStatus updateProfileStatus = (UpdateProfileStatus) objM32203b;
            C19981l.m26525g(this, "<this>");
            return updateProfileStatus;
        } catch (Exception e10) {
            this.postError(e10, C1364j.m2297c("Profile update failed (", str, ")"), ((e10 instanceof NetworkErrorException) || (e10 instanceof ConnectException)) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL);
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
                    C0514b.m950i(this, new C3862Q(uri, 7));
                    return null;
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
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
                                C0354c.m563g(inputStreamOpenInputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            C0354c.m563g(byteArrayOutputStream, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            } catch (FileNotFoundException unused) {
                C0514b.m950i(this, new C3863S(uri, 11));
            } catch (IOException unused2) {
                C0514b.m950i(this, new C3864T(uri, 10));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getImageAsByteArray$lambda$28$lambda$27(Uri uri) {
        return C2448C.m3856e(uri, "ContentResolver returned null InputStream for URI: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getImageAsByteArray$lambda$32(Uri uri) {
        return C2448C.m3856e(uri, "Image file not found: ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String getImageAsByteArray$lambda$33(Uri uri) {
        return C2448C.m3856e(uri, "Error reading image file: ");
    }

    private final void postError(Exception exception, String logMessage, EnumC11592U0 state) {
        C0514b.m950i(this, new C0729z0(logMessage, 4, exception));
        setLoading(false);
        this._updateSocialProfileResult.postValue(new C11590T0<>(state, null, exception));
    }

    public static /* synthetic */ void postError$default(ProfileEditViewModel profileEditViewModel, Exception exc, String str, EnumC11592U0 enumC11592U0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postError");
        }
        if ((i10 & 4) != 0) {
            enumC11592U0 = EnumC11592U0.FAIL;
        }
        profileEditViewModel.postError(exc, str, enumC11592U0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String postError$lambda$26(String str, Exception exc) {
        return C2802w1.m4655d("✗ ", str, ": ", exc.getMessage());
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
                C19403T0.m25726n(true);
                C19403T0.m25717e().m25683h(C19403T0.f62142j, string);
            }
        } catch (Exception e10) {
            C0514b.m951j(this, new C7967a(e10, 3));
        }
    }

    private static final String updateSharedPreferencesForImage$lambda$21() {
        return "[Step 3.2] SharedPreferences updated";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String updateSharedPreferencesForImage$lambda$22(Exception exc) {
        return C0001b.m5e("[Step 3.2] Warning: SharedPreferences update failed: ", exc.getMessage());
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
        return C0001b.m5e("[Step 1] Exception getting DSID: ", exc.getMessage());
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
                postError$default(profileEditViewModel, new IllegalStateException(C0001b.m5e("Failed to build profile object: ", exc.getMessage()), exc), "Profile object creation failed", null, 4, null);
                return null;
            }
        } catch (Exception e11) {
            e = e11;
            profileEditViewModel = this;
        }
    }

    public final UserProfile createUserProfileUploadObject(UserProfile currentProfile, TextInputEditText userHandleEditText, TextInputEditText userNameEditText, boolean ignoreHandle) {
        String strM2865V;
        Editable text;
        String string;
        Editable text2;
        String string2 = getApplication().getString(R.string.account_handle_prefix);
        C19981l.m26524f(string2, "getString(...)");
        UserProfile userProfile = new UserProfile();
        String str = "";
        if (userHandleEditText == null || (text2 = userHandleEditText.getText()) == null || (strM2865V = text2.toString()) == null) {
            strM2865V = "";
        }
        if (ignoreHandle || (currentProfile != null && (currentProfile.getHandle() == null || !C19981l.m26521c(currentProfile.getHandle(), strM2865V)))) {
            if (C1732w.m2973E(strM2865V, string2, false)) {
                strM2865V = C1708A.m2865V(strM2865V, string2);
            }
            userProfile.setHandle(strM2865V);
        } else if (currentProfile != null) {
            userProfile.setHandle(currentProfile.getHandle());
        }
        if (userNameEditText != null && (text = userNameEditText.getText()) != null && (string = text.toString()) != null) {
            str = string;
        }
        userProfile.setName(str);
        return userProfile;
    }

    public final InterfaceC18065a getAddOnResults() {
        return this.addOnResults;
    }

    public final Uri getCroppedImageFileUri() {
        return (Uri) this.savedStateHandle.m12790a(KEY_CROPPED_IMAGE_URI);
    }

    public final boolean getHasProfileChanged() {
        Boolean bool = (Boolean) this.savedStateHandle.m12790a(KEY_HAS_PROFILE_CHANGED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getHasProfileImageChanged() {
        Boolean bool = (Boolean) this.savedStateHandle.m12790a(KEY_HAS_PROFILE_IMAGE_CHANGED);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final String getImageUrl() {
        return (String) this.savedStateHandle.m12790a(KEY_IMAGE_URL);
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

    public final MutableLiveData<C11590T0<Object>> getUpdateSocialProfileResultLiveData() {
        return this._updateSocialProfileResult;
    }

    public final InterfaceC4046D getUpdateUserProfileErrorHandler() {
        return this.updateUserProfileErrorHandler;
    }

    public final MutableLiveData<Boolean> getUpdateUserProfileUIWithCropImageURI() {
        return this.needUpdate;
    }

    public final MutableLiveData<C11590T0<C15223b>> getUserProfileResult() {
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
        if (C19981l.m26521c(error.getCode(), ERROR_CODE_HANDLE_ALREADY_IN_USE)) {
            return true;
        }
        return error.getCode() == null && (status = error.getStatus()) != null && status.intValue() == 409;
    }

    public final MutableLiveData<Boolean> isLoadingLiveData() {
        return this.loading;
    }

    public final void loadUserProfileWithHandleSuggestion() {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.userProfileErrorHandler), null, new C15225d(null), 2);
    }

    public final void postLoadingState() {
        this._updateSocialProfileResult.postValue(new C11590T0<>(EnumC11592U0.LOADING, null, null));
    }

    public final void postSuccessResult(UpdateProfileStatus profile) {
        setLoading(false);
        this._updateSocialProfileResult.postValue(new C11590T0<>(EnumC11592U0.SUCCESS, profile, null));
    }

    public final void postUpdateFailure(C18080f failure) {
        C19981l.m26525g(failure, "failure");
        setLoading(false);
        this._updateSocialProfileResult.postValue(new C11590T0<>(EnumC11592U0.FAIL, failure, null));
    }

    public final C18080f profileWriteFailureFor(Error error) {
        return isHandleAlreadyInUse(error) ? new C18080f(R.string.userprofile_handle_unavailable_update_error_title, suggestedHandleFrom(error)) : new C18080f(R.string.userprofile_update_common_error_onboarding_title, null);
    }

    public final byte[] readImageData() {
        byte[] imageAsByteArray = getImageAsByteArray(getCroppedImageFileUri());
        if (imageAsByteArray != null && imageAsByteArray.length != 0) {
            return imageAsByteArray;
        }
        postError$default(this, new IllegalStateException("Failed to read image from URI: " + getCroppedImageFileUri() + " - data is " + (imageAsByteArray == null ? "null" : "empty")), "Image reading failed", null, 4, null);
        return null;
    }

    public final void setAddOnResults(InterfaceC18065a interfaceC18065a) {
        this.addOnResults = interfaceC18065a;
    }

    public final void setCroppedImageFileUri(Uri uri) {
        this.savedStateHandle.m12792c(KEY_CROPPED_IMAGE_URI, uri);
    }

    public final void setHasProfileChanged(boolean z10) {
        this.savedStateHandle.m12792c(KEY_HAS_PROFILE_CHANGED, Boolean.valueOf(z10));
    }

    public final void setHasProfileImageChanged(boolean z10) {
        this.savedStateHandle.m12792c(KEY_HAS_PROFILE_IMAGE_CHANGED, Boolean.valueOf(z10));
    }

    public final void setImageUrl(String str) {
        this.savedStateHandle.m12792c(KEY_IMAGE_URL, str);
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
        return (String) C10083v.m14448d0(suggestedHandles);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object updateProfileWithImage(long j10, UserProfile userProfile, Continuation<? super UpdateProfileStatus> continuation) {
        C15228g c15228g;
        if (continuation instanceof C15228g) {
            c15228g = (C15228g) continuation;
            int i10 = c15228g.f51699f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15228g.f51699f = i10 - Integer.MIN_VALUE;
            } else {
                c15228g = new C15228g(continuation);
            }
        } else {
            c15228g = new C15228g(continuation);
        }
        C15228g c15228g2 = c15228g;
        Object objUploadImageToServer = c15228g2.f51697d;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15228g2.f51699f;
        if (i11 == 0) {
            C8541r.m11034b(objUploadImageToServer);
            byte[] imageData = readImageData();
            if (imageData != null) {
                c15228g2.f51694a = this;
                c15228g2.f51695b = userProfile;
                c15228g2.f51696c = j10;
                c15228g2.f51699f = 1;
                objUploadImageToServer = uploadImageToServer(imageData, c15228g2);
                if (objUploadImageToServer != enumC18475a) {
                }
            }
            return null;
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objUploadImageToServer);
            return objUploadImageToServer;
        }
        j10 = c15228g2.f51696c;
        userProfile = c15228g2.f51695b;
        this = c15228g2.f51694a;
        C8541r.m11034b(objUploadImageToServer);
        ProfileEditViewModel profileEditViewModel = this;
        UserProfileImage userProfileImage = (UserProfileImage) objUploadImageToServer;
        if (userProfileImage != null) {
            userProfile.setProfileImage(userProfileImage);
            C19981l.m26525g(profileEditViewModel, "<this>");
            c15228g2.f51694a = null;
            c15228g2.f51695b = null;
            c15228g2.f51699f = 2;
            Object objExecuteProfileUpdate = profileEditViewModel.executeProfileUpdate(j10, userProfile, "with image", c15228g2);
            return objExecuteProfileUpdate == enumC18475a ? enumC18475a : objExecuteProfileUpdate;
        }
        return null;
    }

    public final Object updateProfileWithoutImage(long j10, UserProfile userProfile, Continuation<? super UpdateProfileStatus> continuation) {
        return executeProfileUpdate(j10, userProfile, "without image", continuation);
    }

    public final void updateUserProfile(UserProfile currentProfile, boolean shouldUpdateUserProfilePrivacy, TextInputEditText userHandleEditText, TextInputEditText userNameEditText) {
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(this.updateUserProfileErrorHandler), null, new C15229h(currentProfile, shouldUpdateUserProfilePrivacy, userHandleEditText, userNameEditText, null), 2);
    }

    public final void updateUserProfileUIWithCropImageURI(boolean updateUserProfile) {
        this.needUpdate.postValue(Boolean.valueOf(updateUserProfile));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object uploadImageToServer(byte[] bArr, Continuation<? super UserProfileImage> continuation) {
        C15231j c15231j;
        Exception exc;
        String tokenType;
        if (continuation instanceof C15231j) {
            c15231j = (C15231j) continuation;
            int i10 = c15231j.f51711d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15231j.f51711d = i10 - Integer.MIN_VALUE;
            } else {
                c15231j = new C15231j(continuation);
            }
        } else {
            c15231j = new C15231j(continuation);
        }
        Object objM5716m = c15231j.f51709b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15231j.f51711d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM5716m);
                C0767v.m1394e();
                c15231j.f51708a = this;
                c15231j.f51711d = 1;
                objM5716m = C3693p.m5716m(c15231j, IMAGE_FILE_NAME, bArr);
                if (objM5716m == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c15231j.f51708a;
                C8541r.m11034b(objM5716m);
            }
            ProfileEditViewModel profileEditViewModel = this;
            try {
                ProfileImageUpdateResponse profileImageUpdateResponse = (ProfileImageUpdateResponse) objM5716m;
                C19981l.m26525g(profileEditViewModel, "<this>");
                String token = profileImageUpdateResponse.getToken();
                if (token == null || token.length() == 0 || (tokenType = profileImageUpdateResponse.getTokenType()) == null || tokenType.length() == 0) {
                    postError$default(profileEditViewModel, new IllegalStateException(C2505j.m3999e("Invalid upload response - token: '", profileImageUpdateResponse.getToken(), "', tokenType: '", profileImageUpdateResponse.getTokenType(), "'")), "Image upload validation failed", null, 4, null);
                    return null;
                }
                profileEditViewModel.updateSharedPreferencesForImage();
                return UserProfileImage.INSTANCE.fromUpdateUser(UserProfileImage.ImageType.ProfileImage, profileImageUpdateResponse.getToken(), profileImageUpdateResponse.getTokenType());
            } catch (Exception e10) {
                exc = e10;
                this = profileEditViewModel;
                this.postError(exc, "Image upload failed", ((exc instanceof NetworkErrorException) || (exc instanceof ConnectException)) ? EnumC11592U0.NETWORK_FAIL : EnumC11592U0.FAIL);
                return null;
            }
        } catch (Exception e11) {
            exc = e11;
        }
    }

    public final Long validateAndGetDsid() {
        AccountStoreInterface accountStoreInterfaceM26791a = C0767v.m1394e().m26791a();
        if (accountStoreInterfaceM26791a == null) {
            postError$default(this, new IllegalStateException("AccountStore is null - cannot update profile"), "AccountStore validation failed", null, 4, null);
            return null;
        }
        try {
            long jDsid = accountStoreInterfaceM26791a.dsid();
            if (jDsid != 0) {
                return Long.valueOf(jDsid);
            }
            postError$default(this, new IllegalStateException(C0496J.m865b(jDsid, "Invalid DSID: ")), "DSID validation failed", null, 4, null);
            return null;
        } catch (Exception e10) {
            C0514b.m950i(this, new C3861P(e10, 10));
            postError$default(this, new IllegalStateException(C0001b.m5e("Failed to get DSID: ", e10.getMessage()), e10), "DSID retrieval failed", null, 4, null);
            return null;
        }
    }
}
