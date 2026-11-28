.class public final LFb/a;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests"
    f = "ICloudRequests.kt"
    l = {
        0x1f1,
        0x1f7
    }
    m = "acceptInvitation"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/Object;

.field public d:Lcom/apple/android/music/storeapi/model/responses/icloud/AcceptFamilyInvitationResponse$Companion;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LFb/v;

.field public g:I


# direct methods
.method public constructor <init>(LFb/v;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LFb/a;->f:LFb/v;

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
    iput-object p1, p0, LFb/a;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LFb/a;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LFb/a;->g:I

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    iget-object v0, p0, LFb/a;->f:LFb/v;

    .line 13
    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v5, p0

    .line 17
    invoke-virtual/range {v0 .. v5}, LFb/v;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgi/c;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
