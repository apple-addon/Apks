.class public Li6/f$c;
.super Lcom/auraudio/music/tools/OnMultiClickListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Li6/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:Li6/f$d;

.field public final synthetic b:Li6/f;


# direct methods
.method public constructor <init>(Li6/f;Li6/f$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Li6/f$c;->b:Li6/f;

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/auraudio/music/tools/OnMultiClickListener;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Li6/f$c;->a:Li6/f$d;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Li6/f$c;)Li6/f$d;
    .locals 0

    .line 1
    iget-object p0, p0, Li6/f$c;->a:Li6/f$d;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onMultiClick(Landroid/view/View;)V
    .locals 4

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
    iget-object v0, p0, Li6/f$c;->b:Li6/f;

    .line 12
    .line 13
    invoke-static {v0}, Li6/f;->d(Li6/f;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;

    .line 22
    .line 23
    iget-object v1, p0, Li6/f$c;->b:Li6/f;

    .line 24
    .line 25
    invoke-static {v1, v0}, Li6/f;->e(Li6/f;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-nez v1, :cond_1

    .line 30
    .line 31
    iget-object v1, p0, Li6/f$c;->b:Li6/f;

    .line 32
    .line 33
    invoke-static {v1, v0}, Li6/f;->f(Li6/f;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;)Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    invoke-static {}, Lcom/auraudio/music/onlinesource/sonyhires/c;->z()Lcom/auraudio/music/onlinesource/sonyhires/c;

    .line 41
    .line 42
    .line 43
    move-result-object v1

    .line 44
    iget-object v2, p0, Li6/f$c;->b:Li6/f;

    .line 45
    .line 46
    invoke-static {v2}, Li6/f;->c(Li6/f;)Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Landroid/app/Activity;

    .line 51
    .line 52
    new-instance v3, Li6/f$c$a;

    .line 53
    .line 54
    invoke-direct {v3, p0, v0, p1}, Li6/f$c$a;-><init>(Li6/f$c;Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;I)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v2, v3}, Lcom/auraudio/music/onlinesource/sonyhires/c;->t(Landroid/app/Activity;Lcom/auraudio/music/onlinesource/sonyhires/c$l;)V

    .line 58
    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    :goto_0
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->getInstance()Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {v0}, Lcom/auraudio/music/smartplayer/online/sony/bean/SonyChannelResourceBean;->getId()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {p1, v0}, Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager;->removeTask(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    return-void
.end method
