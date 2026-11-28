.class public Lcom/auraudio/music/ui/fragment/P0$f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/P0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/P0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/P0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/P0$f;->a:Lcom/auraudio/music/ui/fragment/P0;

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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$f;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 2
    .line 3
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v1, v1, Lcom/hiby/music/sdk/util/DspUtil;->list:Ljava/util/List;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/P0;->t1(Lcom/auraudio/music/ui/fragment/P0;Ljava/util/List;)Ljava/util/List;

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$f;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->w1(Lcom/auraudio/music/ui/fragment/P0;)Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/P0$f;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 19
    .line 20
    invoke-static {v1}, Lcom/auraudio/music/ui/fragment/P0;->z1(Lcom/auraudio/music/ui/fragment/P0;)Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/auraudio/music/ui/adapters/DspPluginListAdapter;->setData(Ljava/util/List;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$f;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/P0;->s1(Lcom/auraudio/music/ui/fragment/P0;)Ljava/util/List;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-nez v0, :cond_0

    .line 38
    .line 39
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$f;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 40
    .line 41
    const/4 v1, 0x1

    .line 42
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/P0;->A1(Lcom/auraudio/music/ui/fragment/P0;Z)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/P0$f;->a:Lcom/auraudio/music/ui/fragment/P0;

    .line 47
    .line 48
    const/4 v1, 0x0

    .line 49
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/P0;->A1(Lcom/auraudio/music/ui/fragment/P0;Z)V

    .line 50
    .line 51
    .line 52
    :goto_0
    return-void
.end method
