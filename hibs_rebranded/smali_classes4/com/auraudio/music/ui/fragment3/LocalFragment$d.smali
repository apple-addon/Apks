.class public Lcom/auraudio/music/ui/fragment3/LocalFragment$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment3/LocalFragment;->N1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment3/LocalFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment3/LocalFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$d;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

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
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$d;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->C1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Lcom/auraudio/music/widget/t;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p1, p1, Lcom/auraudio/music/widget/t;->c:Landroid/widget/PopupWindow;

    .line 8
    .line 9
    invoke-virtual {p1}, Landroid/widget/PopupWindow;->dismiss()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
