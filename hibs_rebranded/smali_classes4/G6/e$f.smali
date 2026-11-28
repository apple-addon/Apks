.class public LG6/e$f;
.super LG6/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/e;->j(Lcom/auraudio/music/smartplayer/meta/AudioItem;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Z


# direct methods
.method public constructor <init>(Ljava/lang/Object;Z)V
    .locals 0

    .line 1
    iput-boolean p2, p0, LG6/e$f;->b:Z

    .line 2
    .line 3
    invoke-direct {p0, p1}, LG6/i;-><init>(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-virtual {p0}, LG6/i;->b()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Lcom/auraudio/music/smartplayer/meta/AudioItem;

    .line 6
    .line 7
    iget-boolean v1, p0, LG6/e$f;->b:Z

    .line 8
    .line 9
    invoke-static {v0, v1}, LG6/e;->j(Lcom/auraudio/music/smartplayer/meta/AudioItem;Z)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
