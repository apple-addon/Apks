.class Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ShowContextMenu"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/ui/adapters/AudioListPlaylistAdapter$GetA_P;

    .line 6
    .line 7
    return-void
.end method
