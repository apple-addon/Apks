.class public final Lt2/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lt2/k$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lt2/f;

.field public final synthetic d:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lt2/f;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt2/g;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lt2/g;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lt2/g;->c:Lt2/f;

    .line 9
    .line 10
    iput p4, p0, Lt2/g;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt2/g;->c:Lt2/f;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/List;->of(Ljava/lang/Object;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lt2/g;->a:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, Lt2/g;->b:Landroid/content/Context;

    .line 10
    .line 11
    iget p0, p0, Lt2/g;->d:I

    .line 12
    .line 13
    invoke-static {p0, v2, v1, v0}, Lt2/k;->b(ILandroid/content/Context;Ljava/lang/String;Ljava/util/List;)Lt2/k$a;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
