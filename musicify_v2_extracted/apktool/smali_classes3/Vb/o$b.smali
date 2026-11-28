.class public final LVb/o$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LVb/o;->d(ILoi/a;LO0/i;FLoi/a;Lz0/n;II)V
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
.field public final synthetic a:LVb/s;


# direct methods
.method public constructor <init>(LVb/s;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LVb/o$b;->a:LVb/s;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v1, p1

    .line 2
    check-cast v1, LO0/i;

    .line 3
    .line 4
    move-object v9, p2

    .line 5
    check-cast v9, Lz0/n;

    .line 6
    .line 7
    check-cast p3, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    const-string p2, "it"

    .line 14
    .line 15
    invoke-static {v1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    and-int/lit8 p2, p1, 0x6

    .line 19
    .line 20
    if-nez p2, :cond_1

    .line 21
    .line 22
    invoke-interface {v9, v1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    if-eqz p2, :cond_0

    .line 27
    .line 28
    const/4 p2, 0x4

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/4 p2, 0x2

    .line 31
    :goto_0
    or-int/2addr p1, p2

    .line 32
    :cond_1
    and-int/lit8 p2, p1, 0x13

    .line 33
    .line 34
    const/16 p3, 0x12

    .line 35
    .line 36
    if-ne p2, p3, :cond_3

    .line 37
    .line 38
    invoke-interface {v9}, Lz0/n;->j()Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-nez p2, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    invoke-interface {v9}, Lz0/n;->I()V

    .line 46
    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_3
    :goto_1
    invoke-static {v9}, LRb/a;->f(Lz0/n;)J

    .line 50
    .line 51
    .line 52
    move-result-wide v2

    .line 53
    const-wide/16 p2, 0x0

    .line 54
    .line 55
    const/4 v0, 0x1

    .line 56
    invoke-static {p2, p3, v9, v0}, LRb/a;->h(JLz0/n;I)J

    .line 57
    .line 58
    .line 59
    move-result-wide v5

    .line 60
    sget v4, LVb/p;->h:F

    .line 61
    .line 62
    const/4 p2, 0x0

    .line 63
    int-to-float v8, p2

    .line 64
    const p2, 0x500c8c42

    .line 65
    .line 66
    .line 67
    invoke-interface {v9, p2}, Lz0/n;->P(I)V

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, LVb/o$b;->a:LVb/s;

    .line 71
    .line 72
    invoke-interface {v9, p0}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    invoke-interface {v9}, Lz0/n;->A()Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object p3

    .line 80
    if-nez p2, :cond_4

    .line 81
    .line 82
    sget-object p2, Lz0/n$a;->a:Lz0/n$a$a;

    .line 83
    .line 84
    if-ne p3, p2, :cond_5

    .line 85
    .line 86
    :cond_4
    new-instance p3, LN5/Q;

    .line 87
    .line 88
    const/4 p2, 0x2

    .line 89
    invoke-direct {p3, p0, p2}, LN5/Q;-><init>(Ljava/lang/Object;I)V

    .line 90
    .line 91
    .line 92
    invoke-interface {v9, p3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 93
    .line 94
    .line 95
    :cond_5
    move-object v0, p3

    .line 96
    check-cast v0, Loi/a;

    .line 97
    .line 98
    invoke-interface {v9}, Lz0/n;->J()V

    .line 99
    .line 100
    .line 101
    shl-int/lit8 p0, p1, 0x3

    .line 102
    .line 103
    and-int/lit8 p0, p0, 0x70

    .line 104
    .line 105
    const p1, 0x180c00

    .line 106
    .line 107
    .line 108
    or-int v10, p0, p1

    .line 109
    .line 110
    const/4 v11, 0x0

    .line 111
    const/4 v7, 0x1

    .line 112
    invoke-static/range {v0 .. v11}, Lw0/w3;->b(Loi/a;LO0/i;JFJIFLz0/n;II)V

    .line 113
    .line 114
    .line 115
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 116
    .line 117
    return-object p0
.end method
