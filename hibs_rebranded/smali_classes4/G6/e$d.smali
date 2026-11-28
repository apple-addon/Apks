.class public LG6/e$d;
.super LG6/i;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG6/e;->r(Lcom/auraudio/music/smartplayer/utils/CursorInfo;LG6/e$p;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

.field public final synthetic c:LG6/e$p;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Lcom/auraudio/music/smartplayer/utils/CursorInfo;LG6/e$p;)V
    .locals 0

    .line 1
    iput-object p2, p0, LG6/e$d;->b:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 2
    .line 3
    iput-object p3, p0, LG6/e$d;->c:LG6/e$p;

    .line 4
    .line 5
    invoke-direct {p0, p1}, LG6/i;-><init>(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, LG6/e$d;->b:Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 2
    .line 3
    iget-object v1, p0, LG6/e$d;->c:LG6/e$p;

    .line 4
    .line 5
    invoke-static {v0, v1}, LG6/e;->r(Lcom/auraudio/music/smartplayer/utils/CursorInfo;LG6/e$p;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
