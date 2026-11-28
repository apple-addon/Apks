.class public final Lj8/h$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj8/h;->a(LO0/i;ILjava/util/List;LW8/d;ZLjava/lang/String;Loi/q;Loi/p;ZLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LO0/i;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/time/LocalDateTime;


# direct methods
.method public constructor <init>(Ljava/time/LocalDateTime;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lj8/h$b;->a:Ljava/time/LocalDateTime;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, Lz0/n;

    .line 4
    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 6
    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 8
    .line 9
    .line 10
    move-result p3

    .line 11
    const-string v0, "modifier"

    .line 12
    .line 13
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    and-int/lit8 v0, p3, 0x6

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-interface {p2, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v0, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v0, v1

    .line 30
    :goto_0
    or-int/2addr p3, v0

    .line 31
    :cond_1
    and-int/lit8 p3, p3, 0x13

    .line 32
    .line 33
    const/16 v0, 0x12

    .line 34
    .line 35
    if-ne p3, v0, :cond_3

    .line 36
    .line 37
    invoke-interface {p2}, Lz0/n;->j()Z

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    if-nez p3, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-interface {p2}, Lz0/n;->I()V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    :goto_1
    sget p3, Lj8/a;->a:F

    .line 49
    .line 50
    invoke-static {p1, p3}, LS/O0;->f(LO0/i;F)LO0/i;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    new-instance v2, LSb/V$a;

    .line 55
    .line 56
    const/16 p3, 0x20

    .line 57
    .line 58
    int-to-float v3, p3

    .line 59
    new-instance v4, Lg8/a;

    .line 60
    .line 61
    const/4 p3, 0x7

    .line 62
    invoke-static {p3}, LO1/q;->k(I)J

    .line 63
    .line 64
    .line 65
    move-result-wide v5

    .line 66
    invoke-static {p3}, LO1/q;->k(I)J

    .line 67
    .line 68
    .line 69
    move-result-wide v9

    .line 70
    const/16 v8, 0x14

    .line 71
    .line 72
    const v7, 0x7f090041

    .line 73
    .line 74
    .line 75
    invoke-direct/range {v4 .. v10}, Lg8/a;-><init>(JIIJ)V

    .line 76
    .line 77
    .line 78
    new-instance v5, Lg8/a;

    .line 79
    .line 80
    invoke-static {v0}, LO1/q;->k(I)J

    .line 81
    .line 82
    .line 83
    move-result-wide v6

    .line 84
    const/16 p3, 0x14

    .line 85
    .line 86
    invoke-static {p3}, LO1/q;->k(I)J

    .line 87
    .line 88
    .line 89
    move-result-wide v10

    .line 90
    const/16 v9, 0x14

    .line 91
    .line 92
    const v8, 0x7f09001f

    .line 93
    .line 94
    .line 95
    invoke-direct/range {v5 .. v11}, Lg8/a;-><init>(JIIJ)V

    .line 96
    .line 97
    .line 98
    const/4 p3, 0x5

    .line 99
    int-to-float v6, p3

    .line 100
    const/4 p3, 0x3

    .line 101
    int-to-float v7, p3

    .line 102
    int-to-float v8, v1

    .line 103
    invoke-direct/range {v2 .. v8}, LSb/V$a;-><init>(FLg8/a;Lg8/a;FFF)V

    .line 104
    .line 105
    .line 106
    iget-object p0, p0, Lj8/h$b;->a:Ljava/time/LocalDateTime;

    .line 107
    .line 108
    const/4 p3, 0x0

    .line 109
    invoke-static {p1, v2, p0, p2, p3}, LSb/U;->b(LO0/i;LSb/V$a;Ljava/time/LocalDateTime;Lz0/n;I)V

    .line 110
    .line 111
    .line 112
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 113
    .line 114
    return-object p0
.end method
