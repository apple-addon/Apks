.class public final LH/L0$e;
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
        "LO1/l;",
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
    iput-object p1, p0, LH/L0$e;->a:LH/L0;

    .line 2
    .line 3
    iput-wide p2, p0, LH/L0$e;->b:J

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
    .locals 4

    .line 1
    check-cast p1, LH/m0;

    .line 2
    .line 3
    iget-object v0, p0, LH/L0$e;->a:LH/L0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v1, LH/L0$a;->a:[I

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    aget p1, v1, p1

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    iget-wide v2, p0, LH/L0$e;->b:J

    .line 18
    .line 19
    if-eq p1, v1, :cond_2

    .line 20
    .line 21
    const/4 p0, 0x2

    .line 22
    if-eq p1, p0, :cond_1

    .line 23
    .line 24
    const/4 p0, 0x3

    .line 25
    if-ne p1, p0, :cond_0

    .line 26
    .line 27
    iget-object p0, v0, LH/L0;->V:LH/O0;

    .line 28
    .line 29
    invoke-virtual {p0}, LH/O0;->a()LH/f1;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iget-object p0, p0, LH/f1;->c:LH/X;

    .line 34
    .line 35
    if-eqz p0, :cond_2

    .line 36
    .line 37
    iget-object p0, p0, LH/X;->b:Loi/l;

    .line 38
    .line 39
    if-eqz p0, :cond_2

    .line 40
    .line 41
    new-instance p1, LO1/l;

    .line 42
    .line 43
    invoke-direct {p1, v2, v3}, LO1/l;-><init>(J)V

    .line 44
    .line 45
    .line 46
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    check-cast p0, LO1/l;

    .line 51
    .line 52
    iget-wide v2, p0, LO1/l;->a:J

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    new-instance p0, Lai/n;

    .line 56
    .line 57
    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    .line 58
    .line 59
    .line 60
    throw p0

    .line 61
    :cond_1
    iget-object p0, v0, LH/L0;->U:LH/M0;

    .line 62
    .line 63
    invoke-virtual {p0}, LH/M0;->a()LH/f1;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    iget-object p0, p0, LH/f1;->c:LH/X;

    .line 68
    .line 69
    if-eqz p0, :cond_2

    .line 70
    .line 71
    iget-object p0, p0, LH/X;->b:Loi/l;

    .line 72
    .line 73
    if-eqz p0, :cond_2

    .line 74
    .line 75
    new-instance p1, LO1/l;

    .line 76
    .line 77
    invoke-direct {p1, v2, v3}, LO1/l;-><init>(J)V

    .line 78
    .line 79
    .line 80
    invoke-interface {p0, p1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, LO1/l;

    .line 85
    .line 86
    iget-wide v2, p0, LO1/l;->a:J

    .line 87
    .line 88
    :cond_2
    :goto_0
    new-instance p0, LO1/l;

    .line 89
    .line 90
    invoke-direct {p0, v2, v3}, LO1/l;-><init>(J)V

    .line 91
    .line 92
    .line 93
    return-object p0
.end method
