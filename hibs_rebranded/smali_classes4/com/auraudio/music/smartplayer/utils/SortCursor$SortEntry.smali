.class public Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/smartplayer/utils/SortCursor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "SortEntry"
.end annotation


# instance fields
.field public key:Ljava/lang/String;

.field public order:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    .line 2
    .line 3
    check-cast p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;

    .line 4
    .line 5
    iget-object v1, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->key:Ljava/lang/String;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget v0, p0, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->order:I

    .line 14
    .line 15
    iget p1, p1, Lcom/auraudio/music/smartplayer/utils/SortCursor$SortEntry;->order:I

    .line 16
    .line 17
    if-ne v0, p1, :cond_0

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :cond_0
    const/4 p1, 0x0

    .line 22
    return p1
.end method
