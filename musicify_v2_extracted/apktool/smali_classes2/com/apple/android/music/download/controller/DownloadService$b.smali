.class public final Lcom/apple/android/music/download/controller/DownloadService$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/download/controller/DownloadService;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LDh/b<",
        "Lt8/c;",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/download/controller/DownloadService;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/download/controller/DownloadService;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/download/controller/DownloadService$b;->a:Lcom/apple/android/music/download/controller/DownloadService;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Ljava/io/Serializable;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Throwable;
        }
    .end annotation

    .line 1
    check-cast p2, Lt8/c;

    .line 2
    .line 3
    check-cast p1, Ljava/lang/Boolean;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService$b;->a:Lcom/apple/android/music/download/controller/DownloadService;

    .line 6
    .line 7
    iget-object p0, p0, Lcom/apple/android/music/download/controller/DownloadService;->a:Ls8/g;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p2}, Ls8/g;->g(Lt8/c;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
