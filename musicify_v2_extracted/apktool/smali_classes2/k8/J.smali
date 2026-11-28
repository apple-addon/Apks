.class public final Lk8/J;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LS/A;",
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
            "Lcom/apple/android/music/mediaapi/models/Ticket;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Lcom/apple/android/music/concerts/l;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:LN8/q;


# direct methods
.method public constructor <init>(Ljava/util/List;Lcom/apple/android/music/concerts/l;Loi/l;Lz0/t0;LN8/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/apple/android/music/mediaapi/models/Ticket;",
            ">;",
            "Lcom/apple/android/music/concerts/l;",
            "Loi/l<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;",
            "Lz0/t0<",
            "Ljava/lang/Boolean;",
            ">;",
            "LN8/q;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/J;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/J;->b:Lcom/apple/android/music/concerts/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/J;->c:Loi/l;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/J;->d:Lz0/t0;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/J;->e:LN8/q;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LS/A;

    .line 2
    .line 3
    move-object v4, p2

    .line 4
    check-cast v4, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string p3, "$this$ModalBottomSheet"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p1, p2, 0x11

    .line 18
    .line 19
    const/16 p2, 0x10

    .line 20
    .line 21
    if-ne p1, p2, :cond_1

    .line 22
    .line 23
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :cond_1
    :goto_0
    iget-object p1, p0, Lk8/J;->b:Lcom/apple/android/music/concerts/l;

    .line 35
    .line 36
    check-cast p1, Lcom/apple/android/music/concerts/l$c;

    .line 37
    .line 38
    iget-object v1, p1, Lcom/apple/android/music/concerts/l$c;->j:Lcom/apple/android/music/mediaapi/models/DataProvider;

    .line 39
    .line 40
    const p1, 0x43594bee

    .line 41
    .line 42
    .line 43
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 44
    .line 45
    .line 46
    iget-object p1, p0, Lk8/J;->c:Loi/l;

    .line 47
    .line 48
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iget-object p3, p0, Lk8/J;->d:Lz0/t0;

    .line 53
    .line 54
    invoke-interface {v4, p3}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    or-int/2addr p2, v0

    .line 59
    iget-object v0, p0, Lk8/J;->e:LN8/q;

    .line 60
    .line 61
    invoke-interface {v4, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    or-int/2addr p2, v2

    .line 66
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v2

    .line 70
    if-nez p2, :cond_2

    .line 71
    .line 72
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 73
    .line 74
    if-ne v2, p2, :cond_3

    .line 75
    .line 76
    :cond_2
    new-instance v2, Lk8/I;

    .line 77
    .line 78
    const/4 p2, 0x0

    .line 79
    invoke-direct {v2, p1, p3, v0, p2}, Lk8/I;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 80
    .line 81
    .line 82
    invoke-interface {v4, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    :cond_3
    check-cast v2, Loi/l;

    .line 86
    .line 87
    invoke-interface {v4}, Lz0/n;->J()V

    .line 88
    .line 89
    .line 90
    iget-object v0, p0, Lk8/J;->a:Ljava/util/List;

    .line 91
    .line 92
    iget-object v3, p0, Lk8/J;->c:Loi/l;

    .line 93
    .line 94
    const/4 v5, 0x0

    .line 95
    invoke-static/range {v0 .. v5}, Lk8/j2;->a(Ljava/util/List;Lcom/apple/android/music/mediaapi/models/DataProvider;Loi/l;Loi/l;Lz0/n;I)V

    .line 96
    .line 97
    .line 98
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0
.end method
