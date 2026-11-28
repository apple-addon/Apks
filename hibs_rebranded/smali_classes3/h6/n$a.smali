.class public Lh6/n$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$DownloadTaskListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh6/n;->w1()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lh6/n;


# direct methods
.method public constructor <init>(Lh6/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lh6/n$a;->a:Lh6/n;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public updateAllDownload(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/auraudio/music/smartplayer/online/sony/SonyDownManager$SonyDownloadTask;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lh6/n$a;->a:Lh6/n;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lh6/n;->t1(Lh6/n;Ljava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
