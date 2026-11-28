.class public final LH/w0;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LH/w0$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LH/m0;",
        "LV0/l0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LV0/l0;

.field public final synthetic b:LH/M0;

.field public final synthetic c:LH/O0;


# direct methods
.method public constructor <init>(LV0/l0;LH/M0;LH/O0;)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/w0;->a:LV0/l0;

    .line 2
    .line 3
    iput-object p2, p0, LH/w0;->b:LH/M0;

    .line 4
    .line 5
    iput-object p3, p0, LH/w0;->c:LH/O0;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LH/m0;

    .line 2
    .line 3
    sget-object v0, LH/w0$a;->a:[I

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    aget p1, v0, p1

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    if-eq p1, v0, :cond_4

    .line 13
    .line 14
    iget-object v0, p0, LH/w0;->b:LH/M0;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    const/4 v2, 0x0

    .line 18
    iget-object p0, p0, LH/w0;->c:LH/O0;

    .line 19
    .line 20
    if-eq p1, v1, :cond_2

    .line 21
    .line 22
    const/4 v1, 0x3

    .line 23
    if-ne p1, v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, LH/O0;->a()LH/f1;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    iget-object p0, p0, LH/f1;->d:LH/V0;

    .line 30
    .line 31
    if-eqz p0, :cond_0

    .line 32
    .line 33
    new-instance v2, LV0/l0;

    .line 34
    .line 35
    iget-wide p0, p0, LH/V0;->b:J

    .line 36
    .line 37
    invoke-direct {v2, p0, p1}, LV0/l0;-><init>(J)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-virtual {v0}, LH/M0;->a()LH/f1;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    iget-object p0, p0, LH/f1;->d:LH/V0;

    .line 46
    .line 47
    if-eqz p0, :cond_5

    .line 48
    .line 49
    new-instance v2, LV0/l0;

    .line 50
    .line 51
    iget-wide p0, p0, LH/V0;->b:J

    .line 52
    .line 53
    invoke-direct {v2, p0, p1}, LV0/l0;-><init>(J)V

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    new-instance p0, Lai/n;

    .line 58
    .line 59
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 60
    .line 61
    .line 62
    throw p0

    .line 63
    :cond_2
    invoke-virtual {v0}, LH/M0;->a()LH/f1;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    iget-object p1, p1, LH/f1;->d:LH/V0;

    .line 68
    .line 69
    if-eqz p1, :cond_3

    .line 70
    .line 71
    new-instance v2, LV0/l0;

    .line 72
    .line 73
    iget-wide p0, p1, LH/V0;->b:J

    .line 74
    .line 75
    invoke-direct {v2, p0, p1}, LV0/l0;-><init>(J)V

    .line 76
    .line 77
    .line 78
    goto :goto_0

    .line 79
    :cond_3
    invoke-virtual {p0}, LH/O0;->a()LH/f1;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    iget-object p0, p0, LH/f1;->d:LH/V0;

    .line 84
    .line 85
    if-eqz p0, :cond_5

    .line 86
    .line 87
    new-instance v2, LV0/l0;

    .line 88
    .line 89
    iget-wide p0, p0, LH/V0;->b:J

    .line 90
    .line 91
    invoke-direct {v2, p0, p1}, LV0/l0;-><init>(J)V

    .line 92
    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    iget-object v2, p0, LH/w0;->a:LV0/l0;

    .line 96
    .line 97
    :cond_5
    :goto_0
    if-eqz v2, :cond_6

    .line 98
    .line 99
    iget-wide p0, v2, LV0/l0;->a:J

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_6
    sget-wide p0, LV0/l0;->b:J

    .line 103
    .line 104
    :goto_1
    new-instance v0, LV0/l0;

    .line 105
    .line 106
    invoke-direct {v0, p0, p1}, LV0/l0;-><init>(J)V

    .line 107
    .line 108
    .line 109
    return-object v0
.end method
