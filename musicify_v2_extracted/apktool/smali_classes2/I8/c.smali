.class public final LI8/c;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/BasePlaybackItem;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IIIIILjava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIIII",
            "Ljava/util/List<",
            "Lcom/apple/android/music/model/BasePlaybackItem;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "itemsToBeRepaired"

    .line 2
    .line 3
    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, LI8/c;->a:I

    .line 10
    .line 11
    iput p2, p0, LI8/c;->b:I

    .line 12
    .line 13
    iput p3, p0, LI8/c;->c:I

    .line 14
    .line 15
    iput p4, p0, LI8/c;->d:I

    .line 16
    .line 17
    iput p5, p0, LI8/c;->e:I

    .line 18
    .line 19
    iput-object p6, p0, LI8/c;->f:Ljava/util/List;

    .line 20
    .line 21
    return-void
.end method
