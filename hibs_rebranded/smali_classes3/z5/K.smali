.class public final synthetic Lz5/K;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lz5/P;

.field public final synthetic b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lz5/P;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz5/K;->a:Lz5/P;

    .line 5
    .line 6
    iput-object p2, p0, Lz5/K;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 7
    .line 8
    iput p3, p0, Lz5/K;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lz5/K;->a:Lz5/P;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/K;->b:Lcom/auraudio/music/smartplayer/medialist/MediaList;

    .line 4
    .line 5
    iget v2, p0, Lz5/K;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lz5/P;->A(Lz5/P;Lcom/auraudio/music/smartplayer/medialist/MediaList;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
