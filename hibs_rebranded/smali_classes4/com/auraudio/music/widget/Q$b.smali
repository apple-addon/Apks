.class public Lcom/auraudio/music/widget/Q$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnKeyListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/Q;->D()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/Q;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/Q;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/Q$b;->a:Lcom/auraudio/music/widget/Q;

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
    const/16 p2, 0x13

    .line 6
    .line 7
    if-eq p1, p2, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/widget/Q$b;->a:Lcom/auraudio/music/widget/Q;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/auraudio/music/widget/Q;->e:Lcom/auraudio/music/ui/widgets/UserInfoItem3;

    .line 13
    .line 14
    const p2, 0x7f0a03e9

    .line 15
    .line 16
    .line 17
    invoke-virtual {p1, p2}, Landroid/view/View;->requestFocus(I)Z

    .line 18
    .line 19
    .line 20
    :goto_0
    const/4 p1, 0x0

    .line 21
    return p1
.end method
