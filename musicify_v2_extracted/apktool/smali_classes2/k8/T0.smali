.class public final Lk8/T0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LU/d;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LSb/B3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LSb/B3<",
            "Lj8/C;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Lj8/C;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

.field public final synthetic d:LN8/q;

.field public final synthetic e:F


# direct methods
.method public constructor <init>(LSb/B3;Loi/l;Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;LN8/q;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/T0;->a:LSb/B3;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/T0;->b:Loi/l;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/T0;->c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/T0;->d:LN8/q;

    .line 11
    .line 12
    iput p5, p0, Lk8/T0;->e:F

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LU/d;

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
    const-string p3, "$this$item"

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
    const p1, 0x165ad0fc

    .line 35
    .line 36
    .line 37
    invoke-interface {v4, p1}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, Lk8/T0;->c:Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$d;

    .line 41
    .line 42
    invoke-interface {v4, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p2

    .line 46
    iget-object p3, p0, Lk8/T0;->d:LN8/q;

    .line 47
    .line 48
    invoke-interface {v4, p3}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    or-int/2addr p2, v0

    .line 53
    invoke-interface {v4}, Lz0/n;->A()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    if-nez p2, :cond_2

    .line 58
    .line 59
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 60
    .line 61
    if-ne v0, p2, :cond_3

    .line 62
    .line 63
    :cond_2
    new-instance v0, Lc9/b;

    .line 64
    .line 65
    const/4 p2, 0x2

    .line 66
    invoke-direct {v0, p1, p2, p3}, Lc9/b;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 67
    .line 68
    .line 69
    invoke-interface {v4, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_3
    move-object v2, v0

    .line 73
    check-cast v2, Loi/a;

    .line 74
    .line 75
    invoke-interface {v4}, Lz0/n;->J()V

    .line 76
    .line 77
    .line 78
    iget v3, p0, Lk8/T0;->e:F

    .line 79
    .line 80
    const/4 v5, 0x0

    .line 81
    iget-object v0, p0, Lk8/T0;->a:LSb/B3;

    .line 82
    .line 83
    iget-object v1, p0, Lk8/T0;->b:Loi/l;

    .line 84
    .line 85
    invoke-static/range {v0 .. v5}, Lk8/n1;->a(LSb/B3;Loi/l;Loi/a;FLz0/n;I)V

    .line 86
    .line 87
    .line 88
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0
.end method
