.class public Lcom/auraudio/music/ui/fragment/AppOlineListFragment$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/AppOlineListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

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
    .locals 1
    .param p1    # Landroid/os/Message;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget p1, p1, Landroid/os/Message;->what:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-ne p1, v0, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->u1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 13
    .line 14
    .line 15
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 16
    .line 17
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->x1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v0, 0x2

    .line 22
    if-ne p1, v0, :cond_1

    .line 23
    .line 24
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/AppOlineListFragment$b;->a:Lcom/auraudio/music/ui/fragment/AppOlineListFragment;

    .line 25
    .line 26
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/AppOlineListFragment;->A1(Lcom/auraudio/music/ui/fragment/AppOlineListFragment;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 30
    return p1
.end method
