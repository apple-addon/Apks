.class public final Lpc/b0;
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
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/q<",
            "Ljava/lang/Object;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LO1/f;


# direct methods
.method public constructor <init>(Ljava/util/List;Loi/q;LO1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpc/b0;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lpc/b0;->b:Loi/q;

    .line 7
    .line 8
    iput-object p3, p0, Lpc/b0;->c:LO1/f;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lz0/n;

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
    and-int/lit8 p2, p2, 0x3

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    if-ne p2, v0, :cond_1

    .line 13
    .line 14
    invoke-interface {p1}, Lz0/n;->j()Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-nez p2, :cond_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-interface {p1}, Lz0/n;->I()V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    :goto_0
    sget-object p2, LX2/s$a;->a:LX2/s$a;

    .line 26
    .line 27
    const v0, -0x7364be55

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lpc/b0;->a:Ljava/util/List;

    .line 34
    .line 35
    invoke-interface {p1, v0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    iget-object v2, p0, Lpc/b0;->b:Loi/q;

    .line 40
    .line 41
    invoke-interface {p1, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    or-int/2addr v1, v3

    .line 46
    iget-object p0, p0, Lpc/b0;->c:LO1/f;

    .line 47
    .line 48
    invoke-interface {p1, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    or-int/2addr v1, v3

    .line 53
    invoke-interface {p1}, Lz0/n;->A()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-nez v1, :cond_2

    .line 58
    .line 59
    sget-object v1, Lz0/n$a;->a:Lz0/n$a$a;

    .line 60
    .line 61
    if-ne v3, v1, :cond_3

    .line 62
    .line 63
    :cond_2
    new-instance v3, Lpc/Y;

    .line 64
    .line 65
    invoke-direct {v3, v0, v2, p0}, Lpc/Y;-><init>(Ljava/util/List;Loi/q;LO1/f;)V

    .line 66
    .line 67
    .line 68
    invoke-interface {p1, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    :cond_3
    check-cast v3, Loi/l;

    .line 72
    .line 73
    invoke-interface {p1}, Lz0/n;->J()V

    .line 74
    .line 75
    .line 76
    const/4 p0, 0x0

    .line 77
    const/4 v0, 0x6

    .line 78
    invoke-static {p2, p0, v3, p1, v0}, Lb3/t;->a(LX2/s;ILoi/l;Lz0/n;I)V

    .line 79
    .line 80
    .line 81
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
