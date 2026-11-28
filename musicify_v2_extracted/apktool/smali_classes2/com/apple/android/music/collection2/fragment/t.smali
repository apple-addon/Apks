.class public final Lcom/apple/android/music/collection2/fragment/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LA7/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lm7/d$a;

.field public final synthetic c:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;


# direct methods
.method public constructor <init>(Ljava/util/List;Lm7/d$a;Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LA7/b;",
            ">;",
            "Lm7/d$a;",
            "Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/collection2/fragment/t;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/collection2/fragment/t;->b:Lm7/d$a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/collection2/fragment/t;->c:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/t;->b:Lm7/d$a;

    .line 27
    .line 28
    iget p1, p1, Lm7/d$a;->b:I

    .line 29
    .line 30
    invoke-static {p1}, LF3/m;->c(I)J

    .line 31
    .line 32
    .line 33
    move-result-wide v1

    .line 34
    const p1, -0x2843b8e7

    .line 35
    .line 36
    .line 37
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lcom/apple/android/music/collection2/fragment/t;->c:Lcom/apple/android/music/collection2/fragment/AlbumPageFragment;

    .line 41
    .line 42
    invoke-interface {v4, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez p2, :cond_2

    .line 51
    .line 52
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 53
    .line 54
    if-ne v0, p2, :cond_3

    .line 55
    .line 56
    :cond_2
    new-instance v0, LCk/l0;

    .line 57
    .line 58
    const/4 p2, 0x3

    .line 59
    invoke-direct {v0, p1, p2}, LCk/l0;-><init>(Ljava/lang/Object;I)V

    .line 60
    .line 61
    .line 62
    invoke-interface {v4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :cond_3
    move-object v3, v0

    .line 66
    check-cast v3, Loi/l;

    .line 67
    .line 68
    invoke-interface {v4}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/apple/android/music/collection2/fragment/t;->a:Ljava/util/List;

    .line 72
    .line 73
    const/4 v5, 0x0

    .line 74
    invoke-static/range {v0 .. v5}, LSb/H2;->a(Ljava/util/List;JLoi/l;Lz0/n;I)V

    .line 75
    .line 76
    .line 77
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0
.end method
