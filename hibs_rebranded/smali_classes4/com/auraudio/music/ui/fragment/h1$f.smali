.class public Lcom/auraudio/music/ui/fragment/h1$f;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/fragment/h1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "f"
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/h1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/h1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/h1$f;->a:Lcom/auraudio/music/ui/fragment/h1;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/auraudio/music/ui/fragment/h1;Lcom/auraudio/music/ui/fragment/h1$a;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1}, Lcom/auraudio/music/ui/fragment/h1$f;-><init>(Lcom/auraudio/music/ui/fragment/h1;)V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/h1$f;->a:Lcom/auraudio/music/ui/fragment/h1;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/h1;->z1(Lcom/auraudio/music/ui/fragment/h1;)Landroid/widget/RelativeLayout;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    const-string p2, "update.songframent"

    .line 14
    .line 15
    if-ne p1, p2, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/h1$f;->a:Lcom/auraudio/music/ui/fragment/h1;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/ui/fragment/h1;->y1(Lcom/auraudio/music/ui/fragment/h1;)Lt5/Y;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Lt5/p;->updateDatas()V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method
