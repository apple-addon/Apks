.class public final Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->executeProfileUpdate(JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.social.viewmodel.ProfileEditViewModel"
    f = "ProfileEditViewModel.kt"
    l = {
        0x210
    }
    m = "executeProfileUpdate"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

.field public b:Ljava/lang/String;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

.field public e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->e:I

    .line 9
    .line 10
    const/4 v3, 0x0

    .line 11
    const/4 v4, 0x0

    .line 12
    iget-object v0, p0, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel$c;->d:Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;

    .line 13
    .line 14
    const-wide/16 v1, 0x0

    .line 15
    .line 16
    move-object v5, p0

    .line 17
    invoke-static/range {v0 .. v5}, Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;->access$executeProfileUpdate(Lcom/apple/android/music/social/viewmodel/ProfileEditViewModel;JLcom/apple/android/music/storeapi/model/UserProfile;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
