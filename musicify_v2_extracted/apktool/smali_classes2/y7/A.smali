.class public final Ly7/A;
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
.field public final synthetic a:LD7/t;

.field public final synthetic b:LD7/n;

.field public final synthetic c:LD7/u;

.field public final synthetic d:LSb/z5;

.field public final synthetic e:Z

.field public final synthetic f:Z


# direct methods
.method public constructor <init>(LD7/t;LD7/n;LD7/u;LSb/z5;ZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/A;->a:LD7/t;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/A;->b:LD7/n;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/A;->c:LD7/u;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/A;->d:LSb/z5;

    .line 11
    .line 12
    iput-boolean p5, p0, Ly7/A;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Ly7/A;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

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
    invoke-interface {v7}, Lz0/n;->j()Z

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
    invoke-interface {v7}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_2

    .line 26
    :cond_1
    :goto_0
    iget-object v1, p0, Ly7/A;->a:LD7/t;

    .line 27
    .line 28
    instance-of p1, v1, LD7/t$a;

    .line 29
    .line 30
    iget-object v2, p0, Ly7/A;->b:LD7/n;

    .line 31
    .line 32
    if-eqz p1, :cond_2

    .line 33
    .line 34
    const p0, 0x7c96014a

    .line 35
    .line 36
    .line 37
    invoke-interface {v7, p0}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    check-cast v1, LD7/t$a;

    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    iget p1, v2, LD7/n;->e:I

    .line 44
    .line 45
    invoke-static {p1, v7, p0}, Ly7/E;->a(ILz0/n;I)V

    .line 46
    .line 47
    .line 48
    invoke-interface {v7}, Lz0/n;->J()V

    .line 49
    .line 50
    .line 51
    goto :goto_2

    .line 52
    :cond_2
    instance-of p1, v1, LD7/t$c;

    .line 53
    .line 54
    if-nez p1, :cond_4

    .line 55
    .line 56
    instance-of p1, v1, LD7/t$b;

    .line 57
    .line 58
    if-eqz p1, :cond_3

    .line 59
    .line 60
    goto :goto_1

    .line 61
    :cond_3
    const p0, 0x7c95fba7

    .line 62
    .line 63
    .line 64
    invoke-interface {v7, p0}, Lz0/n;->P(I)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v7}, Lz0/n;->J()V

    .line 68
    .line 69
    .line 70
    new-instance p0, Lai/n;

    .line 71
    .line 72
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 73
    .line 74
    .line 75
    throw p0

    .line 76
    :cond_4
    :goto_1
    const p1, 0x7c96202c

    .line 77
    .line 78
    .line 79
    invoke-interface {v7, p1}, Lz0/n;->P(I)V

    .line 80
    .line 81
    .line 82
    iget-boolean v5, p0, Ly7/A;->e:Z

    .line 83
    .line 84
    iget-boolean v6, p0, Ly7/A;->f:Z

    .line 85
    .line 86
    const/4 v0, 0x0

    .line 87
    iget-object v3, p0, Ly7/A;->c:LD7/u;

    .line 88
    .line 89
    iget-object v4, p0, Ly7/A;->d:LSb/z5;

    .line 90
    .line 91
    const/4 v8, 0x0

    .line 92
    invoke-static/range {v0 .. v8}, Ly7/E;->c(LO0/i;LD7/t;LD7/n;LD7/u;LSb/z5;ZZLz0/n;I)V

    .line 93
    .line 94
    .line 95
    invoke-interface {v7}, Lz0/n;->J()V

    .line 96
    .line 97
    .line 98
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    .line 100
    return-object p0
.end method
