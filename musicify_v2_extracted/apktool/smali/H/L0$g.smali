.class public final LH/L0$g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/L0;->o(Lm1/d0;Lm1/Z;J)Lm1/b0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "LH/m0;",
        "LO1/j;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LH/L0;

.field public final synthetic b:J


# direct methods
.method public constructor <init>(LH/L0;J)V
    .locals 0

    .line 1
    iput-object p1, p0, LH/L0$g;->a:LH/L0;

    .line 2
    .line 3
    iput-wide p2, p0, LH/L0$g;->b:J

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, LH/m0;

    .line 2
    .line 3
    iget-object v0, p0, LH/L0$g;->a:LH/L0;

    .line 4
    .line 5
    iget-object v1, v0, LH/L0;->Z:LO0/c;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, LH/L0;->r2()LO0/c;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    if-nez v1, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-object v1, v0, LH/L0;->Z:LO0/c;

    .line 18
    .line 19
    invoke-virtual {v0}, LH/L0;->r2()LO0/c;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    sget-object v1, LH/L0$a;->a:[I

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    aget p1, v1, p1

    .line 37
    .line 38
    const/4 v1, 0x1

    .line 39
    if-eq p1, v1, :cond_4

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    if-eq p1, v1, :cond_4

    .line 43
    .line 44
    const/4 v1, 0x3

    .line 45
    if-ne p1, v1, :cond_3

    .line 46
    .line 47
    iget-object p1, v0, LH/L0;->V:LH/O0;

    .line 48
    .line 49
    invoke-virtual {p1}, LH/O0;->a()LH/f1;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iget-object p1, p1, LH/f1;->c:LH/X;

    .line 54
    .line 55
    if-eqz p1, :cond_4

    .line 56
    .line 57
    new-instance v1, LO1/l;

    .line 58
    .line 59
    iget-wide v3, p0, LH/L0$g;->b:J

    .line 60
    .line 61
    invoke-direct {v1, v3, v4}, LO1/l;-><init>(J)V

    .line 62
    .line 63
    .line 64
    iget-object p0, p1, LH/X;->b:Loi/l;

    .line 65
    .line 66
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    check-cast p0, LO1/l;

    .line 71
    .line 72
    iget-wide v5, p0, LO1/l;->a:J

    .line 73
    .line 74
    invoke-virtual {v0}, LH/L0;->r2()LO0/c;

    .line 75
    .line 76
    .line 77
    move-result-object v2

    .line 78
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    sget-object v7, LO1/n;->Ltr:LO1/n;

    .line 82
    .line 83
    invoke-interface/range {v2 .. v7}, LO0/c;->a(JJLO1/n;)J

    .line 84
    .line 85
    .line 86
    move-result-wide p0

    .line 87
    iget-object v2, v0, LH/L0;->Z:LO0/c;

    .line 88
    .line 89
    invoke-static {v2}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    invoke-interface/range {v2 .. v7}, LO0/c;->a(JJLO1/n;)J

    .line 93
    .line 94
    .line 95
    move-result-wide v0

    .line 96
    invoke-static {p0, p1, v0, v1}, LO1/j;->c(JJ)J

    .line 97
    .line 98
    .line 99
    move-result-wide p0

    .line 100
    goto :goto_1

    .line 101
    :cond_3
    new-instance p0, Lai/n;

    .line 102
    .line 103
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 104
    .line 105
    .line 106
    throw p0

    .line 107
    :cond_4
    :goto_0
    const-wide/16 p0, 0x0

    .line 108
    .line 109
    :goto_1
    new-instance v0, LO1/j;

    .line 110
    .line 111
    invoke-direct {v0, p0, p1}, LO1/j;-><init>(J)V

    .line 112
    .line 113
    .line 114
    return-object v0
.end method
