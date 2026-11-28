.class Lcom/auraudio/music/ui/adapters/CursorBaseAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->jumpToCurrentSongPos()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->getGridViewScrollY()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, v0, Lcom/auraudio/music/ui/adapters/CursorBaseAdapter;->currentHeight:I

    .line 8
    .line 9
    return-void
.end method
