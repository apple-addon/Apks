.class public final Lp7/e;
.super Landroidx/paging/h$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/h$b<",
        "Ljava/lang/Integer;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lu3/a;

.field public c:Lp7/f;


# direct methods
.method public constructor <init>(Ljava/util/List;Lu3/a;)V
    .locals 1

    .line 1
    const-string v0, "entities"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Landroidx/paging/h$b;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lp7/e;->a:Ljava/util/List;

    .line 10
    .line 11
    iput-object p2, p0, Lp7/e;->b:Lu3/a;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/h<",
            "Ljava/lang/Integer;",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lp7/e;->c:Lp7/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Lp7/f;

    .line 7
    .line 8
    iget-object v1, p0, Lp7/e;->a:Ljava/util/List;

    .line 9
    .line 10
    iget-object v2, p0, Lp7/e;->b:Lu3/a;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, Lp7/f;-><init>(Ljava/util/List;Lu3/a;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lp7/e;->c:Lp7/f;

    .line 16
    .line 17
    return-object v0
.end method
