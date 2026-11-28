.class public final LR7/g;
.super Lcom/apple/android/music/common/w0;
.source "MusicApp"

# interfaces
.implements LR7/f;


# instance fields
.field public final c:Lcom/apple/android/music/model/notifications/InappPayload;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/model/notifications/InappPayload;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/common/w0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR7/g;->c:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LR7/g;->c:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerSetId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final f(I)I
    .locals 0

    .line 1
    const/16 p0, 0x459

    .line 2
    .line 3
    return p0
.end method

.method public final getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;
    .locals 0

    .line 1
    iget-object p0, p0, LR7/g;->c:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getItemCount()I
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final getViewCount()I
    .locals 0

    .line 1
    iget-object p0, p0, LR7/g;->c:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getViewCount()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final j()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LR7/g;->c:Lcom/apple/android/music/model/notifications/InappPayload;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/apple/android/music/model/notifications/InappPayload;->getBannerId()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
