.class public Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/StreamMediaAppActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;->a:Lcom/auraudio/music/Cayin/StreamMediaAppActivity;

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
    iget-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;->a:Lcom/auraudio/music/Cayin/StreamMediaAppActivity;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->u3(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)Landroid/widget/FrameLayout;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    const/16 v0, 0x8

    .line 12
    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;->a:Lcom/auraudio/music/Cayin/StreamMediaAppActivity;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->v3(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)Landroid/widget/FrameLayout;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-ne p1, v0, :cond_0

    .line 26
    .line 27
    iget-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;->a:Lcom/auraudio/music/Cayin/StreamMediaAppActivity;

    .line 28
    .line 29
    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;->a:Lcom/auraudio/music/Cayin/StreamMediaAppActivity;

    .line 34
    .line 35
    invoke-static {p1}, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->u3(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)Landroid/widget/FrameLayout;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lcom/auraudio/music/Cayin/StreamMediaAppActivity$a;->a:Lcom/auraudio/music/Cayin/StreamMediaAppActivity;

    .line 44
    .line 45
    invoke-static {p1}, Lcom/auraudio/music/Cayin/StreamMediaAppActivity;->v3(Lcom/auraudio/music/Cayin/StreamMediaAppActivity;)Landroid/widget/FrameLayout;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method
