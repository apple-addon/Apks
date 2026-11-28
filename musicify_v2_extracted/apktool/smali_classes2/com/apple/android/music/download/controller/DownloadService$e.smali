.class public final Lcom/apple/android/music/download/controller/DownloadService$e;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/download/controller/DownloadService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "e"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lcom/apple/android/music/download/controller/DownloadService;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/controller/DownloadService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService$e;->b:Lcom/apple/android/music/download/controller/DownloadService;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 0

    .line 1
    iget-boolean p1, p0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lcom/apple/android/music/download/controller/DownloadService$e;->a:Z

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-static {}, Lcom/apple/android/music/download/controller/a;->k()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$e;->b:Lcom/apple/android/music/download/controller/DownloadService;

    .line 16
    .line 17
    iget-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 18
    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    iget-object p1, p1, LE8/e;->b:Ls8/g;

    .line 22
    .line 23
    invoke-virtual {p1}, Ls8/g;->b()I

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-lez p1, :cond_1

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->c:LE8/e;

    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-virtual {p0, p1}, LE8/e;->g(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    return-void
.end method
