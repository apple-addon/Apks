.class public Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;
.super Lcom/apple/android/music/social/viewmodel/SocialViewModel;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$a;,
        Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u001d\u0008\u0017\u0018\u0000 \u0086\u00012\u00020\u0001:\u0004\u0087\u0001\u0088\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0013\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\r0\u0008\u00a2\u0006\u0004\u0008\u0012\u0010\u000cJ\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\r\u00a2\u0006\u0004\u0008\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0017\u0010\u0016J3\u0010\u0013\u001a\u00020\u000f2\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001a\u001a\u00020\r2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001b\u00a2\u0006\u0004\u0008\u0013\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000fH\u0004\u00a2\u0006\u0004\u0008\u001f\u0010\u0016J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0004\u00a2\u0006\u0004\u0008!\u0010\"J7\u0010&\u001a\u0004\u0018\u00010\u00182\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\r2\u0008\u0010$\u001a\u0004\u0018\u00010\u001b2\u0008\u0010%\u001a\u0004\u0018\u00010\u001bH\u0004\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020\rH\u0004\u00a2\u0006\u0004\u0008(\u0010)J\"\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@\u00a2\u0006\u0004\u0008-\u0010.J\"\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u0018H\u0084@\u00a2\u0006\u0004\u0008/\u0010.J\u0011\u00101\u001a\u0004\u0018\u000100H\u0004\u00a2\u0006\u0004\u00081\u00102J\u001a\u00105\u001a\u0004\u0018\u0001042\u0006\u00103\u001a\u000200H\u0084@\u00a2\u0006\u0004\u00085\u00106J\u0019\u00108\u001a\u00020\u000f2\u0008\u00107\u001a\u0004\u0018\u00010,H\u0004\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010<\u001a\u00020\u000f2\u0006\u0010;\u001a\u00020:H\u0004\u00a2\u0006\u0004\u0008<\u0010=J\u001b\u0010A\u001a\u0004\u0018\u00010@2\u0008\u0010?\u001a\u0004\u0018\u00010>H\u0004\u00a2\u0006\u0004\u0008A\u0010BJ\u0019\u0010C\u001a\u00020:2\u0008\u0010?\u001a\u0004\u0018\u00010>H\u0004\u00a2\u0006\u0004\u0008C\u0010DJ\u0019\u0010E\u001a\u00020\r2\u0008\u0010?\u001a\u0004\u0018\u00010>H\u0004\u00a2\u0006\u0004\u0008E\u0010FJ5\u0010H\u001a\u00020\u00182\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001b2\u0008\u0008\u0002\u0010G\u001a\u00020\r\u00a2\u0006\u0004\u0008H\u0010IJ\u000f\u0010J\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008J\u0010\u0016J*\u0010L\u001a\u0004\u0018\u00010,2\u0006\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010K\u001a\u00020@H\u0082@\u00a2\u0006\u0004\u0008L\u0010MJ-\u0010T\u001a\u00020\u000f2\n\u0010P\u001a\u00060Nj\u0002`O2\u0006\u0010Q\u001a\u00020@2\u0008\u0008\u0002\u0010S\u001a\u00020RH\u0002\u00a2\u0006\u0004\u0008T\u0010UJ\u001b\u0010X\u001a\u0004\u0018\u0001002\u0008\u0010W\u001a\u0004\u0018\u00010VH\u0002\u00a2\u0006\u0004\u0008X\u0010YR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010Z\u001a\u0004\u0008[\u0010\\R\u001d\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010]\u001a\u0004\u0008^\u0010\u000cR$\u0010`\u001a\u0004\u0018\u00010_8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008`\u0010a\u001a\u0004\u0008b\u0010c\"\u0004\u0008d\u0010eR\u001f\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010V0\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008f\u0010]\u001a\u0004\u0008g\u0010\u000cR\u001a\u0010h\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008h\u0010]R\"\u0010j\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008j\u0010]R&\u0010k\u001a\u0012\u0012\u000e\u0012\u000c\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t0\u00088\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008k\u0010]R\u0014\u0010m\u001a\u00020l8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008m\u0010nR\u001a\u0010o\u001a\u00020l8\u0004X\u0084\u0004\u00a2\u0006\u000c\n\u0004\u0008o\u0010n\u001a\u0004\u0008p\u0010qR(\u0010w\u001a\u0004\u0018\u00010@2\u0008\u0010r\u001a\u0004\u0018\u00010@8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008s\u0010t\"\u0004\u0008u\u0010vR$\u0010z\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008x\u0010)\"\u0004\u0008y\u0010\u0011R$\u0010}\u001a\u00020\r2\u0006\u0010r\u001a\u00020\r8F@FX\u0086\u000e\u00a2\u0006\u000c\u001a\u0004\u0008{\u0010)\"\u0004\u0008|\u0010\u0011R+\u0010\u0082\u0001\u001a\u0004\u0018\u00010V2\u0008\u0010r\u001a\u0004\u0018\u00010V8F@FX\u0086\u000e\u00a2\u0006\u000e\u001a\u0004\u0008~\u0010\u007f\"\u0006\u0008\u0080\u0001\u0010\u0081\u0001R!\u0010\u0084\u0001\u001a\u0010\u0012\u000c\u0012\n\u0012\u0004\u0012\u00020i\u0018\u00010\t0\u00088F\u00a2\u0006\u0007\u001a\u0005\u0008\u0083\u0001\u0010\u000cR\u0019\u0010\u0085\u0001\u001a\u0008\u0012\u0004\u0012\u00020\r0\u00088F\u00a2\u0006\u0007\u001a\u0005\u0008\u0085\u0001\u0010\u000c\u00a8\u0006\u0089\u0001"
    }
    d2 = {
        "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;",
        "Lcom/apple/android/music/social/viewmodel/SocialViewModel;",
        "Landroid/app/Application;",
        "application",
        "Landroidx/lifecycle/SavedStateHandle;",
        "savedStateHandle",
        "<init>",
        "(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V",
        "Landroidx/lifecycle/MutableLiveData;",
        "Lcom/apple/android/music/common/T0;",
        "",
        "getUpdateSocialProfileResultLiveData",
        "()Landroidx/lifecycle/MutableLiveData;",
        "",
        "loading",
        "",
        "setLoading",
        "(Z)V",
        "getUpdateUserProfileUIWithCropImageURI",
        "updateUserProfile",
        "updateUserProfileUIWithCropImageURI",
        "invalidate",
        "()V",
        "loadUserProfileWithHandleSuggestion",
        "Lcom/apple/android/music/storeapi/model/UserProfile;",
        "currentProfile",
        "shouldUpdateUserProfilePrivacy",
        "Lcom/google/android/material/textfield/TextInputEditText;",
        "userHandleEditText",
        "userNameEditText",
        "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)V",
        "postLoadingState",
        "",
        "validateAndGetDsid",
        "()Ljava/lang/Long;",
        "shouldUpdatePrivacy",
        "handleEditText",
        "nameEditText",
        "buildProfileUpdateObject",
        "(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)Lcom/apple/android/music/storeapi/model/UserProfile;",
        "shouldUploadProfileImage",
        "()Z",
        "dsid",
        "updateProfile",
        "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;",
        "updateProfileWithImage",
        "(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "updateProfileWithoutImage",
        "",
        "readImageData",
        "()[B",
        "imageData",
        "Lcom/apple/android/music/storeapi/model/UserProfileImage;",
        "uploadImageToServer",
        "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "profile",
        "postSuccessResult",
        "(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)V",
        "Ldb/f;",
        "failure",
        "postUpdateFailure",
        "(Ldb/f;)V",
        "Lcom/apple/android/music/mediaapi/models/Error;",
        "error",
        "",
        "suggestedHandleFrom",
        "(Lcom/apple/android/music/mediaapi/models/Error;)Ljava/lang/String;",
        "profileWriteFailureFor",
        "(Lcom/apple/android/music/mediaapi/models/Error;)Ldb/f;",
        "isHandleAlreadyInUse",
        "(Lcom/apple/android/music/mediaapi/models/Error;)Z",
        "ignoreHandle",
        "createUserProfileUploadObject",
        "(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Z)Lcom/apple/android/music/storeapi/model/UserProfile;",
        "updateSharedPreferencesForImage",
        "updateType",
        "executeProfileUpdate",
        "(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Ljava/lang/Exception;",
        "Lkotlin/Exception;",
        "exception",
        "logMessage",
        "Lcom/apple/android/music/common/U0;",
        "state",
        "postError",
        "(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V",
        "Landroid/net/Uri;",
        "uri",
        "getImageAsByteArray",
        "(Landroid/net/Uri;)[B",
        "Landroidx/lifecycle/SavedStateHandle;",
        "getSavedStateHandle",
        "()Landroidx/lifecycle/SavedStateHandle;",
        "Landroidx/lifecycle/MutableLiveData;",
        "getLoading",
        "Ld8/a;",
        "addOnResults",
        "Ld8/a;",
        "getAddOnResults",
        "()Ld8/a;",
        "setAddOnResults",
        "(Ld8/a;)V",
        "pickedImageUri",
        "getPickedImageUri",
        "needUpdate",
        "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;",
        "_userProfileResult",
        "_updateSocialProfileResult",
        "LNj/D;",
        "userProfileErrorHandler",
        "LNj/D;",
        "updateUserProfileErrorHandler",
        "getUpdateUserProfileErrorHandler",
        "()LNj/D;",
        "value",
        "getImageUrl",
        "()Ljava/lang/String;",
        "setImageUrl",
        "(Ljava/lang/String;)V",
        "imageUrl",
        "getHasProfileChanged",
        "setHasProfileChanged",
        "hasProfileChanged",
        "getHasProfileImageChanged",
        "setHasProfileImageChanged",
        "hasProfileImageChanged",
        "getCroppedImageFileUri",
        "()Landroid/net/Uri;",
        "setCroppedImageFileUri",
        "(Landroid/net/Uri;)V",
        "croppedImageFileUri",
        "getUserProfileResult",
        "userProfileResult",
        "isLoadingLiveData",
        "Companion",
        "a",
        "b",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$a;

.field private static final ERROR_CODE_HANDLE_ALREADY_IN_USE:Ljava/lang/String; = "40901"

.field private static final HTTP_STATUS_CONFLICT:I = 0x199

.field public static final IMAGE_FILE_NAME:Ljava/lang/String; = "photo_upload.png"

.field private static final KEY_CROPPED_IMAGE_URI:Ljava/lang/String; = "profileEdit.croppedImageFileUri"

.field private static final KEY_HAS_PROFILE_CHANGED:Ljava/lang/String; = "profileEdit.hasProfileChanged"

.field private static final KEY_HAS_PROFILE_IMAGE_CHANGED:Ljava/lang/String; = "profileEdit.hasProfileImageChanged"

.field private static final KEY_IMAGE_URL:Ljava/lang/String; = "profileEdit.imageUrl"

.field private static final KEY_PICKED_IMAGE_URI:Ljava/lang/String; = "profileEdit.pickedImageUri"


# instance fields
.field private _updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private final _userProfileResult:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;",
            ">;>;"
        }
    .end annotation
.end field

.field private addOnResults:Ld8/a;

.field private final loading:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final needUpdate:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final pickedImageUri:Landroidx/lifecycle/MutableLiveData;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/MutableLiveData<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation
.end field

.field private final savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

.field private final updateUserProfileErrorHandler:LNj/D;

.field private final userProfileErrorHandler:LNj/D;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->Companion:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Landroidx/lifecycle/SavedStateHandle;)V
    .locals 2

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "savedStateHandle"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Lcom/apple/android/music/social/viewmodel/SocialViewModel;-><init>(Landroid/app/Application;)V

    .line 12
    .line 13
    .line 14
    iput-object p2, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 15
    .line 16
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 17
    .line 18
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->loading:Landroidx/lifecycle/MutableLiveData;

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    const-string v0, "profileEdit.pickedImageUri"

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    invoke-virtual {p2, v0, v1, p1}, Landroidx/lifecycle/SavedStateHandle;->b(Ljava/lang/String;ZLjava/lang/Object;)Landroidx/lifecycle/SavedStateHandle$SavingStateLiveData;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->pickedImageUri:Landroidx/lifecycle/MutableLiveData;

    .line 32
    .line 33
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 34
    .line 35
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 36
    .line 37
    .line 38
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->needUpdate:Landroidx/lifecycle/MutableLiveData;

    .line 39
    .line 40
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 41
    .line 42
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 43
    .line 44
    .line 45
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 46
    .line 47
    new-instance p1, Landroidx/lifecycle/MutableLiveData;

    .line 48
    .line 49
    invoke-direct {p1}, Landroidx/lifecycle/MutableLiveData;-><init>()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 53
    .line 54
    new-instance p1, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$e;

    .line 55
    .line 56
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$e;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)V

    .line 57
    .line 58
    .line 59
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->userProfileErrorHandler:LNj/D;

    .line 60
    .line 61
    new-instance p1, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$f;

    .line 62
    .line 63
    invoke-direct {p1, p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$f;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)V

    .line 64
    .line 65
    .line 66
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateUserProfileErrorHandler:LNj/D;

    .line 67
    .line 68
    return-void
.end method

.method public static synthetic a(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getImageAsByteArray$lambda$28$lambda$27(Landroid/net/Uri;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$executeProfileUpdate(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->executeProfileUpdate(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic access$get_updateSocialProfileResult$p(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic access$get_userProfileResult$p(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Landroidx/lifecycle/MutableLiveData;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Exception;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateSharedPreferencesForImage$lambda$22(Ljava/lang/Exception;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final buildProfileUpdateObject$lambda$10(Lcom/apple/android/music/storeapi/model/UserProfile;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v1, "[Step 2] Privacy updated: "

    .line 8
    .line 9
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method private static final buildProfileUpdateObject$lambda$11()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 2] \u2713 Profile object built successfully"

    .line 2
    .line 3
    return-object v0
.end method

.method private static final buildProfileUpdateObject$lambda$5()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 2] Building profile update object..."

    .line 2
    .line 3
    return-object v0
.end method

.method private static final buildProfileUpdateObject$lambda$7$lambda$6()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 2] Profile changes detected"

    .line 2
    .line 3
    return-object v0
.end method

.method private static final buildProfileUpdateObject$lambda$9$lambda$8()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 2] No profile changes detected"

    .line 2
    .line 3
    return-object v0
.end method

.method public static synthetic c(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getImageAsByteArray$lambda$32(Landroid/net/Uri;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic createUserProfileUploadObject$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;ZILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 0

    .line 1
    if-nez p6, :cond_1

    .line 2
    .line 3
    and-int/lit8 p5, p5, 0x8

    .line 4
    .line 5
    if-eqz p5, :cond_0

    .line 6
    .line 7
    const/4 p4, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->createUserProfileUploadObject(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Z)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: createUserProfileUploadObject"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method public static synthetic d(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError$lambda$26(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Ljava/lang/Exception;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->validateAndGetDsid$lambda$3(Ljava/lang/Exception;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final executeProfileUpdate(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p5, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p5

    .line 6
    check-cast v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->e:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->e:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;

    .line 21
    .line 22
    invoke-direct {v0, p0, p5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p5, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->c:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->e:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    if-ne v2, v3, :cond_1

    .line 35
    .line 36
    iget-object p4, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->b:Ljava/lang/String;

    .line 37
    .line 38
    iget-object p0, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 39
    .line 40
    :try_start_0
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception p1

    .line 45
    goto :goto_2

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    invoke-static {p5}, Lai/r;->b(Ljava/lang/Object;)V

    .line 55
    .line 56
    .line 57
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 58
    .line 59
    .line 60
    iput-object p0, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 61
    .line 62
    iput-object p4, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->b:Ljava/lang/String;

    .line 63
    .line 64
    iput v3, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->e:I

    .line 65
    .line 66
    invoke-static {p1, p2, p3, v0}, Lzb/q;->b(JLcom/apple/android/music/storeapi/model/UserProfile;Lgi/c;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p5

    .line 70
    if-ne p5, v1, :cond_3

    .line 71
    .line 72
    return-object v1

    .line 73
    :cond_3
    :goto_1
    check-cast p5, Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;

    .line 74
    .line 75
    const-string p1, "<this>"

    .line 76
    .line 77
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 78
    .line 79
    .line 80
    return-object p5

    .line 81
    :goto_2
    instance-of p2, p1, Landroid/accounts/NetworkErrorException;

    .line 82
    .line 83
    if-nez p2, :cond_5

    .line 84
    .line 85
    instance-of p2, p1, Ljava/net/ConnectException;

    .line 86
    .line 87
    if-eqz p2, :cond_4

    .line 88
    .line 89
    goto :goto_3

    .line 90
    :cond_4
    sget-object p2, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 91
    .line 92
    goto :goto_4

    .line 93
    :cond_5
    :goto_3
    sget-object p2, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 94
    .line 95
    :goto_4
    const-string p3, "Profile update failed ("

    .line 96
    .line 97
    const-string p5, ")"

    .line 98
    .line 99
    invoke-static {p3, p4, p5}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 100
    .line 101
    .line 102
    move-result-object p3

    .line 103
    invoke-direct {p0, p1, p3, p2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V

    .line 104
    .line 105
    .line 106
    const/4 p0, 0x0

    .line 107
    return-object p0
.end method

.method private static final executeProfileUpdate$lambda$23(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "[Step 3.3] Executing profile update ("

    .line 2
    .line 3
    const-string v1, ")..."

    .line 4
    .line 5
    invoke-static {v0, p0, v1}, LF9/j;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final executeProfileUpdate$lambda$24()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3.3] \u2713 Profile updated successfully"

    .line 2
    .line 3
    return-object v0
.end method

.method private static final executeProfileUpdate$lambda$25(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "[Step 3.3] Response: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic f(Landroid/net/Uri;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getImageAsByteArray$lambda$33(Landroid/net/Uri;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final getImageAsByteArray(Landroid/net/Uri;)[B
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    goto :goto_2

    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1, p1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    new-instance v1, LN5/Q;

    .line 20
    .line 21
    const/4 v2, 0x7

    .line 22
    invoke-direct {v1, p1, v2}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    invoke-static {p0, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    return-object v0

    .line 29
    :cond_1
    :try_start_1
    new-instance v2, Ljava/io/ByteArrayOutputStream;

    .line 30
    .line 31
    invoke-direct {v2}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 32
    .line 33
    .line 34
    const/16 v3, 0x2000

    .line 35
    .line 36
    :try_start_2
    new-array v3, v3, [B

    .line 37
    .line 38
    :goto_0
    invoke-virtual {v1, v3}, Ljava/io/InputStream;->read([B)I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    const/4 v5, -0x1

    .line 43
    if-eq v4, v5, :cond_2

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    invoke-virtual {v2, v3, v5, v4}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception v3

    .line 51
    goto :goto_1

    .line 52
    :cond_2
    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 56
    .line 57
    .line 58
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 59
    :try_start_3
    invoke-virtual {v2}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 60
    .line 61
    .line 62
    :try_start_4
    invoke-interface {v1}, Ljava/io/Closeable;->close()V
    :try_end_4
    .catch Ljava/io/FileNotFoundException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    .line 63
    .line 64
    .line 65
    return-object v3

    .line 66
    :goto_1
    :try_start_5
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 67
    :catchall_1
    move-exception v4

    .line 68
    :try_start_6
    invoke-static {v2, v3}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 69
    .line 70
    .line 71
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 72
    :catchall_2
    move-exception v2

    .line 73
    :try_start_7
    throw v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 74
    :catchall_3
    move-exception v3

    .line 75
    :try_start_8
    invoke-static {v1, v2}, LBd/c;->g(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 76
    .line 77
    .line 78
    throw v3
    :try_end_8
    .catch Ljava/io/FileNotFoundException; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    .line 79
    :catch_0
    new-instance v1, LN5/T;

    .line 80
    .line 81
    const/16 v2, 0xa

    .line 82
    .line 83
    invoke-direct {v1, p1, v2}, LN5/T;-><init>(Ljava/lang/Object;I)V

    .line 84
    .line 85
    .line 86
    invoke-static {p0, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 87
    .line 88
    .line 89
    goto :goto_2

    .line 90
    :catch_1
    new-instance v1, LN5/S;

    .line 91
    .line 92
    const/16 v2, 0xb

    .line 93
    .line 94
    invoke-direct {v1, p1, v2}, LN5/S;-><init>(Ljava/lang/Object;I)V

    .line 95
    .line 96
    .line 97
    invoke-static {p0, v1}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 98
    .line 99
    .line 100
    :goto_2
    return-object v0
.end method

.method private static final getImageAsByteArray$lambda$28$lambda$27(Landroid/net/Uri;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "ContentResolver returned null InputStream for URI: "

    .line 2
    .line 3
    invoke-static {p0, v0}, LJ3/C;->e(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final getImageAsByteArray$lambda$32(Landroid/net/Uri;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Image file not found: "

    .line 2
    .line 3
    invoke-static {p0, v0}, LJ3/C;->e(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final getImageAsByteArray$lambda$33(Landroid/net/Uri;)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "Error reading image file: "

    .line 2
    .line 3
    invoke-static {p0, v0}, LJ3/C;->e(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final postError(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V
    .locals 2

    .line 1
    new-instance v0, LCk/z0;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, p2, v1, p1}, LCk/z0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 8
    .line 9
    .line 10
    const/4 p2, 0x0

    .line 11
    invoke-virtual {p0, p2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 15
    .line 16
    new-instance p2, Lcom/apple/android/music/common/T0;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-direct {p2, p3, v0, p1}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p2}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public static synthetic postError$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;ILjava/lang/Object;)V
    .locals 0

    .line 1
    if-nez p5, :cond_1

    .line 2
    .line 3
    and-int/lit8 p4, p4, 0x4

    .line 4
    .line 5
    if-eqz p4, :cond_0

    .line 6
    .line 7
    sget-object p3, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 8
    .line 9
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: postError"

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method

.method private static final postError$lambda$26(Ljava/lang/String;Ljava/lang/Exception;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const-string v0, "\u2717 "

    .line 6
    .line 7
    const-string v1, ": "

    .line 8
    .line 9
    invoke-static {v0, p0, v1, p1}, LJ4/w1;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method private static final readImageData$lambda$16()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3.1] Reading image data..."

    .line 2
    .line 3
    return-object v0
.end method

.method private static final readImageData$lambda$17([B)Ljava/lang/String;
    .locals 2

    .line 1
    array-length p0, p0

    .line 2
    const-string v0, "[Step 3.1] \u2713 Image data read: "

    .line 3
    .line 4
    const-string v1, " bytes"

    .line 5
    .line 6
    invoke-static {p0, v0, v1}, LJ3/q;->d(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final updateProfileWithImage$lambda$12()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3] Updating profile WITH image..."

    .line 2
    .line 3
    return-object v0
.end method

.method private static final updateProfileWithImage$lambda$13(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getCroppedImageFileUri()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "[Step 3] Image URI: "

    .line 6
    .line 7
    invoke-static {p0, v0}, LJ3/C;->e(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final updateProfileWithImage$lambda$14()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3] Image attached to profile"

    .line 2
    .line 3
    return-object v0
.end method

.method private static final updateProfileWithoutImage$lambda$15()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3] Updating profile WITHOUT image..."

    .line 2
    .line 3
    return-object v0
.end method

.method private final updateSharedPreferencesForImage()V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getCroppedImageFileUri()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v1, 0x1

    .line 15
    invoke-static {v1}, Lja/T0;->n(Z)V

    .line 16
    .line 17
    .line 18
    invoke-static {}, Lja/T0;->e()Lja/E0;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    sget-object v2, Lja/T0;->j:LO2/e$a;

    .line 23
    .line 24
    invoke-virtual {v1, v2, v0}, Lja/E0;->h(LO2/e$a;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    return-void

    .line 28
    :catch_0
    move-exception v0

    .line 29
    new-instance v1, LYb/a;

    .line 30
    .line 31
    const/4 v2, 0x3

    .line 32
    invoke-direct {v1, v0, v2}, LYb/a;-><init>(Ljava/lang/Object;I)V

    .line 33
    .line 34
    .line 35
    invoke-static {p0, v1}, LC3/b;->j(Ljava/lang/Object;Loi/a;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    :goto_0
    return-void
.end method

.method private static final updateSharedPreferencesForImage$lambda$21()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3.2] SharedPreferences updated"

    .line 2
    .line 3
    return-object v0
.end method

.method private static final updateSharedPreferencesForImage$lambda$22(Ljava/lang/Exception;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "[Step 3.2] Warning: SharedPreferences update failed: "

    .line 6
    .line 7
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final uploadImageToServer$lambda$18()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3.2] Uploading image to server..."

    .line 2
    .line 3
    return-object v0
.end method

.method private static final uploadImageToServer$lambda$19()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3.2] Upload response received"

    .line 2
    .line 3
    return-object v0
.end method

.method private static final uploadImageToServer$lambda$20()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 3.2] \u2713 Image uploaded successfully"

    .line 2
    .line 3
    return-object v0
.end method

.method private static final validateAndGetDsid$lambda$2()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 1] Validating AccountStore and DSID..."

    .line 2
    .line 3
    return-object v0
.end method

.method private static final validateAndGetDsid$lambda$3(Ljava/lang/Exception;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const-string v0, "[Step 1] Exception getting DSID: "

    .line 6
    .line 7
    invoke-static {v0, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method private static final validateAndGetDsid$lambda$4(J)Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "[Step 1] \u2713 Validation successful - DSID: "

    .line 2
    .line 3
    invoke-static {p0, p1, v0}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final buildProfileUpdateObject(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 8

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getHasProfileChanged()Z

    .line 2
    .line 3
    .line 4
    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v7, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/16 v6, 0x8

    .line 10
    .line 11
    move-object v1, p0

    .line 12
    move-object v2, p1

    .line 13
    move-object v3, p3

    .line 14
    move-object v4, p4

    .line 15
    :try_start_1
    invoke-static/range {v1 .. v7}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->createUserProfileUploadObject$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;ZILjava/lang/Object;)Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    goto :goto_1

    .line 20
    :catch_0
    move-exception v0

    .line 21
    :goto_0
    move-object p0, v0

    .line 22
    goto :goto_3

    .line 23
    :cond_0
    move-object v1, p0

    .line 24
    move-object v2, p1

    .line 25
    new-instance p0, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 26
    .line 27
    invoke-direct {p0}, Lcom/apple/android/music/storeapi/model/UserProfile;-><init>()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 28
    .line 29
    .line 30
    :goto_1
    if-eqz p2, :cond_2

    .line 31
    .line 32
    if-eqz v2, :cond_1

    .line 33
    .line 34
    invoke-virtual {v2}, Lcom/apple/android/music/storeapi/model/UserProfile;->isPrivate()Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    goto :goto_2

    .line 39
    :cond_1
    const/4 p1, 0x0

    .line 40
    :goto_2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setPrivate(Z)V

    .line 41
    .line 42
    .line 43
    :cond_2
    return-object p0

    .line 44
    :catch_1
    move-exception v0

    .line 45
    move-object v1, p0

    .line 46
    goto :goto_0

    .line 47
    :goto_3
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 48
    .line 49
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    const-string p2, "Failed to build profile object: "

    .line 54
    .line 55
    invoke-static {p2, p1}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-direct {v2, p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 60
    .line 61
    .line 62
    const-string v3, "Profile object creation failed"

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    const/4 v5, 0x4

    .line 66
    const/4 v6, 0x0

    .line 67
    invoke-static/range {v1 .. v6}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    return-object p0
.end method

.method public final createUserProfileUploadObject(Lcom/apple/android/music/storeapi/model/UserProfile;Lcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Z)Lcom/apple/android/music/storeapi/model/UserProfile;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/AndroidViewModel;->getApplication()Landroid/app/Application;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f140124

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "getString(...)"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    new-instance v0, Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 18
    .line 19
    invoke-direct {v0}, Lcom/apple/android/music/storeapi/model/UserProfile;-><init>()V

    .line 20
    .line 21
    .line 22
    const-string v1, ""

    .line 23
    .line 24
    if-eqz p2, :cond_0

    .line 25
    .line 26
    invoke-virtual {p2}, Lq/k;->getText()Landroid/text/Editable;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    if-eqz p2, :cond_0

    .line 31
    .line 32
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-nez p2, :cond_1

    .line 37
    .line 38
    :cond_0
    move-object p2, v1

    .line 39
    :cond_1
    if-nez p4, :cond_3

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object p4

    .line 47
    if-eqz p4, :cond_3

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object p4

    .line 53
    invoke-static {p4, p2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p4

    .line 57
    if-nez p4, :cond_2

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_2
    if-eqz p1, :cond_5

    .line 61
    .line 62
    invoke-virtual {p1}, Lcom/apple/android/music/storeapi/model/UserProfile;->getHandle()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    invoke-virtual {v0, p0}, Lcom/apple/android/music/storeapi/model/UserProfile;->setHandle(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 71
    invoke-static {p2, p0, p1}, LGj/w;->E(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 72
    .line 73
    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_4

    .line 76
    .line 77
    invoke-static {p2, p0}, LGj/A;->V(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p2

    .line 81
    :cond_4
    invoke-virtual {v0, p2}, Lcom/apple/android/music/storeapi/model/UserProfile;->setHandle(Ljava/lang/String;)V

    .line 82
    .line 83
    .line 84
    :cond_5
    :goto_1
    if-eqz p3, :cond_7

    .line 85
    .line 86
    invoke-virtual {p3}, Lq/k;->getText()Landroid/text/Editable;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    if-eqz p0, :cond_7

    .line 91
    .line 92
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    if-nez p0, :cond_6

    .line 97
    .line 98
    goto :goto_2

    .line 99
    :cond_6
    move-object v1, p0

    .line 100
    :cond_7
    :goto_2
    invoke-virtual {v0, v1}, Lcom/apple/android/music/storeapi/model/UserProfile;->setName(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    return-object v0
.end method

.method public final getAddOnResults()Ld8/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->addOnResults:Ld8/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getCroppedImageFileUri()Landroid/net/Uri;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    const-string v0, "profileEdit.croppedImageFileUri"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroid/net/Uri;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getHasProfileChanged()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    const-string v0, "profileEdit.hasProfileChanged"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final getHasProfileImageChanged()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    const-string v0, "profileEdit.hasProfileImageChanged"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/Boolean;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0
.end method

.method public final getImageUrl()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    const-string v0, "profileEdit.imageUrl"

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroidx/lifecycle/SavedStateHandle;->a(Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Ljava/lang/String;

    .line 10
    .line 11
    return-object p0
.end method

.method public final getLoading()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->loading:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getPickedImageUri()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Landroid/net/Uri;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->pickedImageUri:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSavedStateHandle()Landroidx/lifecycle/SavedStateHandle;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUpdateSocialProfileResultLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUpdateUserProfileErrorHandler()LNj/D;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateUserProfileErrorHandler:LNj/D;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUpdateUserProfileUIWithCropImageURI()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->needUpdate:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getUserProfileResult()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Lcom/apple/android/music/common/T0<",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$b;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_userProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final invalidate()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->addOnResults:Ld8/a;

    .line 3
    .line 4
    return-void
.end method

.method public final isHandleAlreadyInUse(Lcom/apple/android/music/mediaapi/models/Error;)Z
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return p0

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const-string v1, "40901"

    .line 10
    .line 11
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_3

    .line 16
    .line 17
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->getCode()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->getStatus()Ljava/lang/Integer;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    const/16 v0, 0x199

    .line 35
    .line 36
    if-ne p1, v0, :cond_2

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    :goto_0
    return p0

    .line 40
    :cond_3
    :goto_1
    const/4 p0, 0x1

    .line 41
    return p0
.end method

.method public final isLoadingLiveData()Landroidx/lifecycle/MutableLiveData;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/MutableLiveData<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->loading:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    return-object p0
.end method

.method public final loadUserProfileWithHandleSuggestion()V
    .locals 4

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->userProfileErrorHandler:LNj/D;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    invoke-direct {v2, p0, v3}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$d;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 19
    .line 20
    .line 21
    const/4 p0, 0x2

    .line 22
    invoke-static {v0, v1, v3, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final postLoadingState()V
    .locals 3

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 4
    .line 5
    sget-object v1, Lcom/apple/android/music/common/U0;->LOADING:Lcom/apple/android/music/common/U0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public final postSuccessResult(Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 3
    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 6
    .line 7
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/music/common/U0;->SUCCESS:Lcom/apple/android/music/common/U0;

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final postUpdateFailure(Ldb/f;)V
    .locals 3

    .line 1
    const-string v0, "failure"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->setLoading(Z)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->_updateSocialProfileResult:Landroidx/lifecycle/MutableLiveData;

    .line 11
    .line 12
    new-instance v0, Lcom/apple/android/music/common/T0;

    .line 13
    .line 14
    sget-object v1, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v0, v1, p1, v2}, Lcom/apple/android/music/common/T0;-><init>(Lcom/apple/android/music/common/U0;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final profileWriteFailureFor(Lcom/apple/android/music/mediaapi/models/Error;)Ldb/f;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->isHandleAlreadyInUse(Lcom/apple/android/music/mediaapi/models/Error;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Ldb/f;

    .line 8
    .line 9
    const v1, 0x7f140bb7

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->suggestedHandleFrom(Lcom/apple/android/music/mediaapi/models/Error;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, v1, p0}, Ldb/f;-><init>(ILjava/lang/String;)V

    .line 17
    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance p0, Ldb/f;

    .line 21
    .line 22
    const p1, 0x7f140bbd

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-direct {p0, p1, v0}, Ldb/f;-><init>(ILjava/lang/String;)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method

.method public final readImageData()[B
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getCroppedImageFileUri()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-direct {p0, v0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getImageAsByteArray(Landroid/net/Uri;)[B

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    array-length v1, v0

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-object v0

    .line 16
    :cond_1
    :goto_0
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getCroppedImageFileUri()Landroid/net/Uri;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    const-string v0, "null"

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_2
    const-string v0, "empty"

    .line 28
    .line 29
    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    .line 30
    .line 31
    const-string v4, "Failed to read image from URI: "

    .line 32
    .line 33
    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    const-string v1, " - data is "

    .line 40
    .line 41
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    const-string v4, "Image reading failed"

    .line 55
    .line 56
    const/4 v5, 0x0

    .line 57
    const/4 v6, 0x4

    .line 58
    const/4 v7, 0x0

    .line 59
    move-object v2, p0

    .line 60
    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    const/4 p0, 0x0

    .line 64
    return-object p0
.end method

.method public final setAddOnResults(Ld8/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->addOnResults:Ld8/a;

    .line 2
    .line 3
    return-void
.end method

.method public final setCroppedImageFileUri(Landroid/net/Uri;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    const-string v0, "profileEdit.croppedImageFileUri"

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Landroidx/lifecycle/SavedStateHandle;->c(Ljava/lang/String;Ljava/lang/Comparable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setHasProfileChanged(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "profileEdit.hasProfileChanged"

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/lifecycle/SavedStateHandle;->c(Ljava/lang/String;Ljava/lang/Comparable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final setHasProfileImageChanged(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const-string v0, "profileEdit.hasProfileImageChanged"

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Landroidx/lifecycle/SavedStateHandle;->c(Ljava/lang/String;Ljava/lang/Comparable;)V

    .line 10
    .line 11
    .line 12
    return-void
.end method

.method public final setImageUrl(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->savedStateHandle:Landroidx/lifecycle/SavedStateHandle;

    .line 2
    .line 3
    const-string v0, "profileEdit.imageUrl"

    .line 4
    .line 5
    invoke-virtual {p0, v0, p1}, Landroidx/lifecycle/SavedStateHandle;->c(Ljava/lang/String;Ljava/lang/Comparable;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final setLoading(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->loading:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final shouldUploadProfileImage()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getCroppedImageFileUri()Landroid/net/Uri;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->getCroppedImageFileUri()Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-lez p0, :cond_0

    .line 20
    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method

.method public final suggestedHandleFrom(Lcom/apple/android/music/mediaapi/models/Error;)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/apple/android/music/mediaapi/models/Error;->getMeta()Lcom/apple/android/music/mediaapi/models/ErrorMeta;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/ErrorMeta;->getSuggestedHandles()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    if-eqz p0, :cond_0

    .line 14
    .line 15
    invoke-static {p0}, Lbi/v;->d0(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Ljava/lang/String;

    .line 20
    .line 21
    return-object p0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final updateProfileWithImage(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p4, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p4

    .line 6
    check-cast v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->f:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->f:I

    .line 18
    .line 19
    :goto_0
    move-object v6, v0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    new-instance v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;

    .line 22
    .line 23
    invoke-direct {v0, p0, p4}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :goto_1
    iget-object p4, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->d:Ljava/lang/Object;

    .line 28
    .line 29
    sget-object v0, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 30
    .line 31
    iget v1, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->f:I

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    const/4 v3, 0x1

    .line 35
    const/4 v4, 0x0

    .line 36
    if-eqz v1, :cond_4

    .line 37
    .line 38
    if-eq v1, v3, :cond_2

    .line 39
    .line 40
    if-ne v1, v2, :cond_1

    .line 41
    .line 42
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return-object p4

    .line 46
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 47
    .line 48
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 49
    .line 50
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    throw p0

    .line 54
    :cond_2
    iget-wide p1, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->c:J

    .line 55
    .line 56
    iget-object p3, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->b:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 57
    .line 58
    iget-object p0, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 59
    .line 60
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    :cond_3
    move-object v1, p0

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    invoke-static {p4}, Lai/r;->b(Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->readImageData()[B

    .line 69
    .line 70
    .line 71
    move-result-object p4

    .line 72
    if-nez p4, :cond_5

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_5
    iput-object p0, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 76
    .line 77
    iput-object p3, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->b:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 78
    .line 79
    iput-wide p1, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->c:J

    .line 80
    .line 81
    iput v3, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->f:I

    .line 82
    .line 83
    invoke-virtual {p0, p4, v6}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->uploadImageToServer([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object p4

    .line 87
    if-ne p4, v0, :cond_3

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :goto_2
    check-cast p4, Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 91
    .line 92
    if-nez p4, :cond_6

    .line 93
    .line 94
    :goto_3
    return-object v4

    .line 95
    :cond_6
    invoke-virtual {p3, p4}, Lcom/apple/android/music/storeapi/model/UserProfile;->setProfileImage(Lcom/apple/android/music/storeapi/model/UserProfileImage;)V

    .line 96
    .line 97
    .line 98
    const-string p0, "<this>"

    .line 99
    .line 100
    invoke-static {v1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    iput-object v4, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 104
    .line 105
    iput-object v4, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->b:Lcom/apple/android/music/storeapi/model/UserProfile;

    .line 106
    .line 107
    iput v2, v6, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$g;->f:I

    .line 108
    .line 109
    const-string v5, "with image"

    .line 110
    .line 111
    move-wide v2, p1

    .line 112
    move-object v4, p3

    .line 113
    invoke-direct/range {v1 .. v6}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->executeProfileUpdate(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object p0

    .line 117
    if-ne p0, v0, :cond_7

    .line 118
    .line 119
    :goto_4
    return-object v0

    .line 120
    :cond_7
    return-object p0
.end method

.method public final updateProfileWithoutImage(JLcom/apple/android/music/storeapi/model/UserProfile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lcom/apple/android/music/storeapi/model/UserProfile;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/model/UpdateProfileStatus;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    const-string v4, "without image"

    .line 2
    .line 3
    move-object v0, p0

    .line 4
    move-wide v1, p1

    .line 5
    move-object v3, p3

    .line 6
    move-object v5, p4

    .line 7
    invoke-direct/range {v0 .. v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->executeProfileUpdate(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final updateUserProfile(Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;)V
    .locals 9

    .line 1
    invoke-static {p0}, Landroidx/lifecycle/c0;->a(Landroidx/lifecycle/b0;)Lu3/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, LNj/Y;->a:LXj/c;

    .line 6
    .line 7
    sget-object v1, LXj/b;->b:LXj/b;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateUserProfileErrorHandler:LNj/D;

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lei/a;->plus(Lei/e;)Lei/e;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    new-instance v2, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;

    .line 16
    .line 17
    const/4 v8, 0x0

    .line 18
    move-object v3, p0

    .line 19
    move-object v4, p1

    .line 20
    move v5, p2

    .line 21
    move-object v6, p3

    .line 22
    move-object v7, p4

    .line 23
    invoke-direct/range {v2 .. v8}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$h;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lcom/apple/android/music/storeapi/model/UserProfile;ZLcom/google/android/material/textfield/TextInputEditText;Lcom/google/android/material/textfield/TextInputEditText;Lkotlin/coroutines/Continuation;)V

    .line 24
    .line 25
    .line 26
    const/4 p0, 0x2

    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-static {v0, v1, p1, v2, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public final updateUserProfileUIWithCropImageURI(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->needUpdate:Landroidx/lifecycle/MutableLiveData;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final uploadImageToServer([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/storeapi/model/UserProfileImage;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    instance-of v0, p2, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;

    .line 7
    .line 8
    iget v1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;->d:I

    .line 9
    .line 10
    const/high16 v2, -0x80000000

    .line 11
    .line 12
    and-int v3, v1, v2

    .line 13
    .line 14
    if-eqz v3, :cond_0

    .line 15
    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;->d:I

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;

    .line 21
    .line 22
    invoke-direct {v0, p0, p2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;-><init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lkotlin/coroutines/Continuation;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    iget-object p2, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;->b:Ljava/lang/Object;

    .line 26
    .line 27
    sget-object v1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 28
    .line 29
    iget v2, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;->d:I

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    const/4 v4, 0x0

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    if-ne v2, v3, :cond_2

    .line 36
    .line 37
    iget-object p0, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 38
    .line 39
    :try_start_0
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 40
    .line 41
    .line 42
    :cond_1
    move-object v5, p0

    .line 43
    goto :goto_1

    .line 44
    :catch_0
    move-exception v0

    .line 45
    move-object p1, v0

    .line 46
    goto/16 :goto_3

    .line 47
    .line 48
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 49
    .line 50
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 51
    .line 52
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    throw p0

    .line 56
    :cond_3
    invoke-static {p2}, Lai/r;->b(Ljava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    :try_start_1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 60
    .line 61
    .line 62
    const-string p2, "photo_upload.png"

    .line 63
    .line 64
    iput-object p0, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;->a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 65
    .line 66
    iput v3, v0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$j;->d:I

    .line 67
    .line 68
    invoke-static {v0, p2, p1}, LMb/p;->m(Lgi/c;Ljava/lang/String;[B)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    if-ne p2, v1, :cond_1

    .line 73
    .line 74
    return-object v1

    .line 75
    :goto_1
    :try_start_2
    check-cast p2, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    .line 76
    .line 77
    const-string p0, "<this>"

    .line 78
    .line 79
    invoke-static {v5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->getToken()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    if-eqz p0, :cond_6

    .line 87
    .line 88
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 89
    .line 90
    .line 91
    move-result p0

    .line 92
    if-nez p0, :cond_4

    .line 93
    .line 94
    goto :goto_2

    .line 95
    :cond_4
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->getTokenType()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    if-eqz p0, :cond_6

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result p0

    .line 105
    if-nez p0, :cond_5

    .line 106
    .line 107
    goto :goto_2

    .line 108
    :cond_5
    invoke-direct {v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->updateSharedPreferencesForImage()V

    .line 109
    .line 110
    .line 111
    sget-object p0, Lcom/apple/android/music/storeapi/model/UserProfileImage;->Companion:Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;

    .line 112
    .line 113
    sget-object p1, Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;->ProfileImage:Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;

    .line 114
    .line 115
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->getToken()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->getTokenType()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object p2

    .line 123
    invoke-virtual {p0, p1, v0, p2}, Lcom/apple/android/music/storeapi/model/UserProfileImage$Companion;->fromUpdateUser(Lcom/apple/android/music/storeapi/model/UserProfileImage$ImageType;Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/storeapi/model/UserProfileImage;

    .line 124
    .line 125
    .line 126
    move-result-object p0

    .line 127
    return-object p0

    .line 128
    :cond_6
    :goto_2
    new-instance v6, Ljava/lang/IllegalStateException;

    .line 129
    .line 130
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->getToken()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-virtual {p2}, Lcom/apple/android/music/storeapi/model/responses/social/ProfileImageUpdateResponse;->getTokenType()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    const-string p2, "Invalid upload response - token: \'"

    .line 139
    .line 140
    const-string v0, "\', tokenType: \'"

    .line 141
    .line 142
    const-string v1, "\'"

    .line 143
    .line 144
    invoke-static {p2, p0, v0, p1, v1}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 145
    .line 146
    .line 147
    move-result-object p0

    .line 148
    invoke-direct {v6, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 149
    .line 150
    .line 151
    const-string v7, "Image upload validation failed"

    .line 152
    .line 153
    const/4 v8, 0x0

    .line 154
    const/4 v9, 0x4

    .line 155
    const/4 v10, 0x0

    .line 156
    invoke-static/range {v5 .. v10}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;ILjava/lang/Object;)V

    .line 157
    .line 158
    .line 159
    return-object v4

    .line 160
    :catch_1
    move-exception v0

    .line 161
    move-object p1, v0

    .line 162
    move-object p0, v5

    .line 163
    :goto_3
    instance-of p2, p1, Landroid/accounts/NetworkErrorException;

    .line 164
    .line 165
    if-nez p2, :cond_8

    .line 166
    .line 167
    instance-of p2, p1, Ljava/net/ConnectException;

    .line 168
    .line 169
    if-eqz p2, :cond_7

    .line 170
    .line 171
    goto :goto_4

    .line 172
    :cond_7
    sget-object p2, Lcom/apple/android/music/common/U0;->FAIL:Lcom/apple/android/music/common/U0;

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_8
    :goto_4
    sget-object p2, Lcom/apple/android/music/common/U0;->NETWORK_FAIL:Lcom/apple/android/music/common/U0;

    .line 176
    .line 177
    :goto_5
    const-string v0, "Image upload failed"

    .line 178
    .line 179
    invoke-direct {p0, p1, v0, p2}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError(Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;)V

    .line 180
    .line 181
    .line 182
    return-object v4
.end method

.method public final validateAndGetDsid()Ljava/lang/Long;
    .locals 14

    .line 1
    invoke-static {}, LD1/v;->e()Llb/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Llb/b;->a()Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-nez v0, :cond_0

    .line 11
    .line 12
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 13
    .line 14
    const-string v0, "AccountStore is null - cannot update profile"

    .line 15
    .line 16
    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const-string v4, "AccountStore validation failed"

    .line 20
    .line 21
    const/4 v5, 0x0

    .line 22
    const/4 v6, 0x4

    .line 23
    const/4 v7, 0x0

    .line 24
    move-object v2, p0

    .line 25
    invoke-static/range {v2 .. v7}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_0
    move-object v8, p0

    .line 30
    :try_start_0
    invoke-interface {v0}, Lcom/apple/android/music/storeapi/stores/interfaces/AccountStoreInterface;->dsid()J

    .line 31
    .line 32
    .line 33
    move-result-wide v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 34
    const-wide/16 v4, 0x0

    .line 35
    .line 36
    cmp-long p0, v2, v4

    .line 37
    .line 38
    if-nez p0, :cond_1

    .line 39
    .line 40
    new-instance v9, Ljava/lang/IllegalStateException;

    .line 41
    .line 42
    const-string p0, "Invalid DSID: "

    .line 43
    .line 44
    invoke-static {v2, v3, p0}, LC3/J;->b(JLjava/lang/String;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    invoke-direct {v9, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    const-string v10, "DSID validation failed"

    .line 52
    .line 53
    const/4 v11, 0x0

    .line 54
    const/4 v12, 0x4

    .line 55
    const/4 v13, 0x0

    .line 56
    invoke-static/range {v8 .. v13}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    return-object v1

    .line 60
    :cond_1
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :catch_0
    move-exception v0

    .line 66
    move-object p0, v0

    .line 67
    new-instance v0, LN5/P;

    .line 68
    .line 69
    const/16 v2, 0xa

    .line 70
    .line 71
    invoke-direct {v0, p0, v2}, LN5/P;-><init>(Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-static {v8, v0}, LC3/b;->i(Ljava/lang/Object;Loi/a;)V

    .line 75
    .line 76
    .line 77
    new-instance v9, Ljava/lang/IllegalStateException;

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    const-string v2, "Failed to get DSID: "

    .line 84
    .line 85
    invoke-static {v2, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-direct {v9, v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 90
    .line 91
    .line 92
    const-string v10, "DSID retrieval failed"

    .line 93
    .line 94
    const/4 v11, 0x0

    .line 95
    const/4 v12, 0x4

    .line 96
    const/4 v13, 0x0

    .line 97
    invoke-static/range {v8 .. v13}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->postError$default(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Ljava/lang/Exception;Ljava/lang/String;Lcom/apple/android/music/common/U0;ILjava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    return-object v1
.end method
