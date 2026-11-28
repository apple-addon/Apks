.class public Lcom/auraudio/music/ui/fragment3/LocalFragment$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment3/LocalFragment;->initUI(Landroid/view/View;)V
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
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->A1(Lcom/auraudio/music/ui/fragment3/LocalFragment;Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Lcom/auraudio/music/smartplayer/utils/Util;->checkAppIsProductTV()Z

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 13
    .line 14
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->B1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/widget/ImageView;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {p1, v0, v1}, LM6/y;->setFoucsMove(Landroid/view/View;I)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c;->a:Lcom/auraudio/music/ui/fragment3/LocalFragment;

    .line 23
    .line 24
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment3/LocalFragment;->B1(Lcom/auraudio/music/ui/fragment3/LocalFragment;)Landroid/widget/ImageView;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    new-instance v0, Lcom/auraudio/music/ui/fragment3/LocalFragment$c$a;

    .line 29
    .line 30
    invoke-direct {v0, p0}, Lcom/auraudio/music/ui/fragment3/LocalFragment$c$a;-><init>(Lcom/auraudio/music/ui/fragment3/LocalFragment$c;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    return-void
.end method
