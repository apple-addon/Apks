.class public final Lcb/I0;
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
.field public final synthetic a:Lab/c;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lab/c;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lab/c;Loi/l;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lab/c;",
            "Loi/l<",
            "-",
            "Lab/c;",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/I0;->a:Lab/c;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/I0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/I0;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object v0, LBa/C;->a:LBa/C;

    .line 27
    .line 28
    const p1, -0xc9498d9

    .line 29
    .line 30
    .line 31
    invoke-interface {v5, p1}, Lz0/n;->P(I)V

    .line 32
    .line 33
    .line 34
    iget-object p1, p0, Lcb/I0;->a:Lab/c;

    .line 35
    .line 36
    invoke-interface {v5, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iget-object v1, p0, Lcb/I0;->b:Loi/l;

    .line 41
    .line 42
    invoke-interface {v5, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    or-int/2addr p2, v2

    .line 47
    invoke-interface {v5}, Lz0/n;->A()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v2

    .line 51
    if-nez p2, :cond_2

    .line 52
    .line 53
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 54
    .line 55
    if-ne v2, p2, :cond_3

    .line 56
    .line 57
    :cond_2
    new-instance v2, Lcb/H0;

    .line 58
    .line 59
    const/4 p2, 0x0

    .line 60
    invoke-direct {v2, p1, p2, v1}, Lcb/H0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {v5, v2}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    :cond_3
    check-cast v2, Loi/a;

    .line 67
    .line 68
    invoke-interface {v5}, Lz0/n;->J()V

    .line 69
    .line 70
    .line 71
    const/16 v6, 0x6000

    .line 72
    .line 73
    const/4 v7, 0x5

    .line 74
    const/4 v1, 0x0

    .line 75
    const/4 v3, 0x0

    .line 76
    iget-object v4, p0, Lcb/I0;->c:Loi/a;

    .line 77
    .line 78
    invoke-virtual/range {v0 .. v7}, LBa/C;->a(Ljava/util/List;Loi/a;Lb1/d;Loi/a;Lz0/n;II)V

    .line 79
    .line 80
    .line 81
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 82
    .line 83
    return-object p0
.end method
