.class public final Lcom/auraudio/music/database/entity/jellyfin/c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ9/d;


# annotations
.annotation build LV9/c;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/database/entity/jellyfin/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZ9/d<",
        "Lcom/auraudio/music/database/entity/jellyfin/ArtistsItem;",
        ">;"
    }
.end annotation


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
.method public bridge synthetic a(Ljava/lang/Object;)J
    .locals 2

    .line 1
    check-cast p1, Lcom/auraudio/music/database/entity/jellyfin/ArtistsItem;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/database/entity/jellyfin/c$a;->b(Lcom/auraudio/music/database/entity/jellyfin/ArtistsItem;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public b(Lcom/auraudio/music/database/entity/jellyfin/ArtistsItem;)J
    .locals 2

    .line 1
    iget-wide v0, p1, Lcom/auraudio/music/database/entity/jellyfin/ArtistsItem;->objId:J

    .line 2
    .line 3
    return-wide v0
.end method
