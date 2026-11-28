.class public final LFb/b;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.storeapi.requests.icloud.ICloudRequests"
    f = "ICloudRequests.kt"
    l = {
        0xca,
        0xd0
    }
    m = "addMemberToFamily"
.end annotation


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/String;

.field public c:Ljava/util/LinkedHashMap;

.field public d:Lcom/apple/android/music/storeapi/model/responses/icloud/FamilyMemberDetailsResponse$Companion;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:LFb/v;

.field public g:I


# direct methods
.method public constructor <init>(LFb/v;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LFb/b;->f:LFb/v;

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
    .locals 9

    .line 1
    iput-object p1, p0, LFb/b;->e:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LFb/b;->g:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LFb/b;->g:I

    .line 9
    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    iget-object v0, p0, LFb/b;->f:LFb/v;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    move-object v8, p0

    .line 20
    invoke-virtual/range {v0 .. v8}, LFb/v;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lgi/c;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method
