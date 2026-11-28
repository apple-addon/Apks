.class public Lcom/auraudio/music/widget/m$d;
.super Ljava/lang/Thread;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/widget/m;->u0(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/widget/m;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/widget/m;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/widget/m$d;->b:Lcom/auraudio/music/widget/m;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/widget/m$d;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/widget/m$d;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/auraudio/music/widget/m$d;->b(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final synthetic b(Ljava/lang/String;)V
    .locals 4

    .line 1
    invoke-static {}, LS7/e;->y()LS7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/auraudio/music/widget/m$d;->b:Lcom/auraudio/music/widget/m;

    .line 6
    .line 7
    invoke-static {v1}, Lcom/auraudio/music/widget/m;->E(Lcom/auraudio/music/widget/m;)Landroid/widget/ImageView;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    iget-object v2, p0, Lcom/auraudio/music/widget/m$d;->b:Lcom/auraudio/music/widget/m;

    .line 12
    .line 13
    invoke-static {v2}, Lcom/auraudio/music/widget/m;->F(Lcom/auraudio/music/widget/m;)LS7/c;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iget-object v3, p0, Lcom/auraudio/music/widget/m$d;->b:Lcom/auraudio/music/widget/m;

    .line 18
    .line 19
    invoke-static {v3}, Lcom/auraudio/music/widget/m;->G(Lcom/auraudio/music/widget/m;)LY7/a;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v0, p1, v1, v2, v3}, LS7/e;->t(Ljava/lang/String;Landroid/widget/ImageView;LS7/c;LY7/a;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public run()V
    .locals 3

    .line 1
    invoke-super {p0}, Ljava/lang/Thread;->run()V

    .line 2
    .line 3
    .line 4
    const-wide/16 v0, 0x32

    .line 5
    .line 6
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    invoke-static {v0}, Lcom/hiby/music/sdk/HibyMusicSdk;->printStackTrace(Ljava/lang/Throwable;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    iget-object v0, p0, Lcom/auraudio/music/widget/m$d;->b:Lcom/auraudio/music/widget/m;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/auraudio/music/widget/m;->k(Lcom/auraudio/music/widget/m;)Landroid/app/Activity;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v1, p0, Lcom/auraudio/music/widget/m$d;->a:Ljava/lang/String;

    .line 21
    .line 22
    new-instance v2, Lcom/auraudio/music/widget/n;

    .line 23
    .line 24
    invoke-direct {v2, p0, v1}, Lcom/auraudio/music/widget/n;-><init>(Lcom/auraudio/music/widget/m$d;Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method
