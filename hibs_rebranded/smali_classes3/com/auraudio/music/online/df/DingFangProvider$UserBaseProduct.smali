.class public Lcom/auraudio/music/online/df/DingFangProvider$UserBaseProduct;
.super Lcom/auraudio/music/online/p;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/online/df/DingFangProvider;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "UserBaseProduct"
.end annotation


# instance fields
.field protected userId:J


# direct methods
.method public constructor <init>(J)V
    .locals 1

    .line 1
    const-string v0, "www.dfim.com"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/auraudio/music/online/p;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-wide p1, p0, Lcom/auraudio/music/online/df/DingFangProvider$UserBaseProduct;->userId:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getLong(Ljava/lang/String;)J
    .locals 2

    .line 1
    const-string v0, "userId"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    iget-wide v0, p0, Lcom/auraudio/music/online/df/DingFangProvider$UserBaseProduct;->userId:J

    .line 10
    .line 11
    return-wide v0

    .line 12
    :cond_0
    const-wide/16 v0, -0x1

    .line 13
    .line 14
    return-wide v0
.end method
