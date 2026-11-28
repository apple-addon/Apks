.class public Li6/c$b;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final synthetic a:Li6/c;


# direct methods
.method public constructor <init>(Li6/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li6/c$b;->a:Li6/c;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object v0, p0, Li6/c$b;->a:Li6/c;

    .line 12
    .line 13
    invoke-static {v0}, Li6/c;->c(Li6/c;)Li6/c$c;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Li6/c$b;->a:Li6/c;

    .line 20
    .line 21
    invoke-static {v0}, Li6/c;->c(Li6/c;)Li6/c$c;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Li6/c$b;->a:Li6/c;

    .line 26
    .line 27
    invoke-static {v1}, Li6/c;->d(Li6/c;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 36
    .line 37
    invoke-interface {v0, p1}, Li6/c$c;->d1(Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method
