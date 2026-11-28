.class public final Lla/e2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/r<",
        "LX/K;",
        "Ljava/lang/Integer;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic b:LRb/A;

.field public final synthetic c:Lla/k2;

.field public final synthetic d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Lla/k2;Ljava/util/List;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/mediaapi/models/internals/Relationship;",
            "LRb/A;",
            "Lla/k2;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;II)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/e2;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 5
    .line 6
    iput-object p2, p0, Lla/e2;->b:LRb/A;

    .line 7
    .line 8
    iput-object p3, p0, Lla/e2;->c:Lla/k2;

    .line 9
    .line 10
    iput-object p4, p0, Lla/e2;->d:Ljava/util/List;

    .line 11
    .line 12
    iput p5, p0, Lla/e2;->e:I

    .line 13
    .line 14
    iput p6, p0, Lla/e2;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LX/K;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Number;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    move-object v6, p3

    .line 10
    check-cast v6, Lz0/n;

    .line 11
    .line 12
    check-cast p4, Ljava/lang/Number;

    .line 13
    .line 14
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 15
    .line 16
    .line 17
    const-string p3, "$this$HorizontalPager"

    .line 18
    .line 19
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, Lla/e2;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 23
    .line 24
    iget-object p3, p0, Lla/e2;->c:Lla/k2;

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    if-nez p2, :cond_0

    .line 29
    .line 30
    const p1, -0x1c9234e0

    .line 31
    .line 32
    .line 33
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 34
    .line 35
    .line 36
    iget-object v2, p3, Lla/k2;->c:La9/q;

    .line 37
    .line 38
    iget-object v3, p3, Lla/k2;->d:Lcb/b1;

    .line 39
    .line 40
    iget-object v4, p3, Lla/k2;->e:LU5/G;

    .line 41
    .line 42
    iget-object v5, p3, Lla/k2;->f:LF7/m;

    .line 43
    .line 44
    iget-object v0, p0, Lla/e2;->a:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 45
    .line 46
    iget-object v1, p0, Lla/e2;->b:LRb/A;

    .line 47
    .line 48
    const/4 v7, 0x0

    .line 49
    invoke-static/range {v0 .. v7}, Lla/f2;->d(Lcom/apple/android/music/mediaapi/models/internals/Relationship;LRb/A;Loi/p;Loi/p;Loi/l;Loi/a;Lz0/n;I)V

    .line 50
    .line 51
    .line 52
    invoke-interface {v6}, Lz0/n;->J()V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const p1, -0x1c8a7464

    .line 57
    .line 58
    .line 59
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 60
    .line 61
    .line 62
    iget p1, p0, Lla/e2;->e:I

    .line 63
    .line 64
    sub-int/2addr p2, p1

    .line 65
    iget v2, p0, Lla/e2;->f:I

    .line 66
    .line 67
    mul-int v1, p2, v2

    .line 68
    .line 69
    iget-object v3, p3, Lla/k2;->j:Ljava/lang/String;

    .line 70
    .line 71
    iget-object v0, p0, Lla/e2;->d:Ljava/util/List;

    .line 72
    .line 73
    iget-object v4, p3, Lla/k2;->g:LZ2/c;

    .line 74
    .line 75
    iget-object v5, p3, Lla/k2;->h:Lla/K;

    .line 76
    .line 77
    const/4 v7, 0x0

    .line 78
    invoke-static/range {v0 .. v7}, Lla/f2;->f(Ljava/util/List;IILjava/lang/String;LZ2/c;Lla/K;Lz0/n;I)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v6}, Lz0/n;->J()V

    .line 82
    .line 83
    .line 84
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 85
    .line 86
    return-object p0
.end method
