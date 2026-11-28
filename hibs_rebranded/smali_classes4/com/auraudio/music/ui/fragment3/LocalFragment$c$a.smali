.class public Lcom/auraudio/music/ui/fragment3/LocalFragment$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment3/LocalFragment$c;->onClick(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment3/LocalFragment$c;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment3/LocalFragment$c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p3}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/16 p2, 0x17

    .line 6
    .line 7
    if-eq p1, p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c$a;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment$c;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/ui/fragment3/LocalFragment$c;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->B1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/widget/ImageView;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    const p2, 0x7f0a0a39

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p2}, Landroid/view/View;->requestFocus(I)Z

    .line 22
    .line 23
    .line 24
    :goto_0
    const/4 p1, 0x0

    .line 25
    return p1
.end method
