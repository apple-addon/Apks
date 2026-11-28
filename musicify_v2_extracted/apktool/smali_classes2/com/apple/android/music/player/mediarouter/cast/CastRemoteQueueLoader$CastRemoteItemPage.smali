.class final Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "CastRemoteItemPage"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0008\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000bJ\u0013\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n\u00a2\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0003J\u0006\u0010\u0016\u001a\u00020\u0003J\u0006\u0010\u0017\u001a\u00020\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u000c\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;",
        "",
        "startIndex",
        "",
        "size",
        "type",
        "Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;",
        "<init>",
        "(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V",
        "page",
        "",
        "Lorg/json/JSONObject;",
        "[Lorg/json/JSONObject;",
        "addJSONAtIndex",
        "",
        "index",
        "jsonObject",
        "getPageData",
        "()[Lorg/json/JSONObject;",
        "isPageComplete",
        "",
        "getStartIndex",
        "getSize",
        "getType",
        "Reason",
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


# instance fields
.field private page:[Lorg/json/JSONObject;

.field private final size:I

.field private final startIndex:I

.field private final type:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;


# direct methods
.method public constructor <init>(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V
    .locals 1

    const-string v0, "type"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->startIndex:I

    .line 2
    iput p2, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->size:I

    .line 3
    iput-object p3, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->type:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;

    .line 4
    new-array p1, p2, [Lorg/json/JSONObject;

    iput-object p1, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->page:[Lorg/json/JSONObject;

    return-void
.end method

.method public synthetic constructor <init>(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    sget-object p3, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;->RemoteQueueLoad:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;-><init>(IILcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;)V

    return-void
.end method


# virtual methods
.method public final addJSONAtIndex(ILorg/json/JSONObject;)V
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->page:[Lorg/json/JSONObject;

    .line 2
    .line 3
    array-length v0, p0

    .line 4
    if-ge p1, v0, :cond_0

    .line 5
    .line 6
    aput-object p2, p0, p1

    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final getPageData()[Lorg/json/JSONObject;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->page:[Lorg/json/JSONObject;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getSize()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->size:I

    .line 2
    .line 3
    return p0
.end method

.method public final getStartIndex()I
    .locals 0

    .line 1
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->startIndex:I

    .line 2
    .line 3
    return p0
.end method

.method public final getType()Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->type:Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage$Reason;

    .line 2
    .line 3
    return-object p0
.end method

.method public final isPageComplete()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->page:[Lorg/json/JSONObject;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lbi/n;->N([Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->page:[Lorg/json/JSONObject;

    .line 11
    .line 12
    array-length v0, v0

    .line 13
    iget p0, p0, Lcom/apple/android/music/player/mediarouter/cast/CastRemoteQueueLoader$CastRemoteItemPage;->size:I

    .line 14
    .line 15
    if-ne v0, p0, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0

    .line 19
    :cond_0
    const/4 p0, 0x0

    .line 20
    return p0
.end method
