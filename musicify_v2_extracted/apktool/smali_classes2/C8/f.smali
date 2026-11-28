.class public final LC8/f;
.super LC8/c;
.source "MusicApp"


# instance fields
.field public final c:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(LH8/b;Ljava/util/ArrayList;)V
    .locals 1

    .line 1
    const-string v0, "downloadQueueItem"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LC8/c$a;->DOWNLOAD_PREPARED:LC8/c$a;

    .line 7
    .line 8
    invoke-direct {p0, v0, p1}, LC8/c;-><init>(LC8/c$a;LH8/b;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, LC8/f;->c:Ljava/util/ArrayList;

    .line 12
    .line 13
    return-void
.end method
