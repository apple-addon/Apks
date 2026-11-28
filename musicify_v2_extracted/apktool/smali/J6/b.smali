.class public final LJ6/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LJ6/r;

.field public f:J


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;LJ6/r;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/CollectionItemView;",
            ">;",
            "LJ6/r;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "storeIDsList"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "persistentIDs"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "playlistItemsPersistentIds"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "collectionItemViews"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "smartItemsDataResult"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LJ6/b;->a:Ljava/util/List;

    .line 30
    .line 31
    iput-object p2, p0, LJ6/b;->b:Ljava/util/List;

    .line 32
    .line 33
    iput-object p3, p0, LJ6/b;->c:Ljava/util/List;

    .line 34
    .line 35
    iput-object p4, p0, LJ6/b;->d:Ljava/util/List;

    .line 36
    .line 37
    iput-object p5, p0, LJ6/b;->e:LJ6/r;

    .line 38
    .line 39
    check-cast p3, Ljava/lang/Iterable;

    .line 40
    .line 41
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    .line 47
    .line 48
    move-result p2

    .line 49
    if-eqz p2, :cond_1

    .line 50
    .line 51
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    check-cast p2, Ljava/lang/Number;

    .line 56
    .line 57
    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    .line 58
    .line 59
    .line 60
    move-result-wide p2

    .line 61
    iget-wide p4, p0, LJ6/b;->f:J

    .line 62
    .line 63
    cmp-long p4, p2, p4

    .line 64
    .line 65
    if-lez p4, :cond_0

    .line 66
    .line 67
    iput-wide p2, p0, LJ6/b;->f:J

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_1
    iget-wide p1, p0, LJ6/b;->f:J

    .line 71
    .line 72
    const-wide/16 p3, 0x1

    .line 73
    .line 74
    add-long/2addr p1, p3

    .line 75
    iput-wide p1, p0, LJ6/b;->f:J

    .line 76
    .line 77
    return-void
.end method
