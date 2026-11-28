.class public final Lzb/p;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.UserProfileRequestKt"
    f = "UserProfileRequest.kt"
    l = {
        0x47
    }
    m = "updateUserProfileRequest"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/storeapi/model/UpdateProfileStatus$Companion;

.field public synthetic b:Ljava/lang/Object;

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iput-object p1, p0, Lzb/p;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lzb/p;->c:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lzb/p;->c:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const-wide/16 v0, 0x0

    .line 12
    .line 13
    invoke-static {v0, v1, p1, p0}, Lzb/q;->b(JLcom/apple/android/music/storeapi/model/UserProfile;Lgi/c;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
