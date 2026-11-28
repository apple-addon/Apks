.class Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ShowContextMenu"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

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
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$GetA_P;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$ShowContextMenu;->this$0:Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;

    .line 8
    .line 9
    iget p1, p1, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter$GetA_P;->pos:I

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/auraudio/music/ui/adapters/MyFavCursorAdapter;->showOptionMenu(I)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
