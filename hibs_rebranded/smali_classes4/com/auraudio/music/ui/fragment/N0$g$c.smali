.class public Lcom/auraudio/music/ui/fragment/N0$g$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/N0$g;->onCancelComplete()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/N0$g;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/N0$g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/N0$g$c;->a:Lcom/auraudio/music/ui/fragment/N0$g;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$g$c;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$g$c;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 12
    .line 13
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroid/app/Dialog;->isShowing()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/N0$g$c;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 26
    .line 27
    iget-object v0, v0, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/N0;->U1(Lcom/auraudio/music/ui/fragment/N0;)LP6/A;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v0, v0, LP6/A;->f:Landroid/widget/TextView;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/N0$g$c;->a:Lcom/auraudio/music/ui/fragment/N0$g;

    .line 36
    .line 37
    iget-object v1, v1, Lcom/auraudio/music/ui/fragment/N0$g;->a:Lcom/auraudio/music/ui/fragment/N0;

    .line 38
    .line 39
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/N0;->S1(Lcom/auraudio/music/ui/fragment/N0;)Landroid/app/Activity;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    const v2, 0x7f1305cf

    .line 44
    .line 45
    .line 46
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
.end method
