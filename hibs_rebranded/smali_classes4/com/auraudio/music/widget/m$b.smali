.class public Lcom/auraudio/music/widget/m$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/widget/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$b;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)Z
    .locals 3
    .param p1    # Landroid/os/Message;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/widget/m$b;->a:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/widget/m;->B(Lcom/auraudio/music/widget/m;)Landroid/widget/ImageButton;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, Lcom/auraudio/music/widget/m$b;->a:Lcom/auraudio/music/widget/m;

    .line 15
    .line 16
    invoke-static {v1}, Lcom/auraudio/music/widget/m;->B(Lcom/auraudio/music/widget/m;)Landroid/widget/ImageButton;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget-object v2, p0, Lcom/auraudio/music/widget/m$b;->a:Lcom/auraudio/music/widget/m;

    .line 21
    .line 22
    invoke-static {v2}, Lcom/auraudio/music/widget/m;->C(Lcom/auraudio/music/widget/m;)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    if-ne v2, v0, :cond_0

    .line 27
    .line 28
    const v2, 0x7f0804b3

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const v2, 0x7f0804b4

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-virtual {p1, v1, v2}, Lcom/auraudio/music/skinloader/a;->c0(Landroid/view/View;I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return v0
.end method
