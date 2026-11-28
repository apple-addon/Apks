.class public final Lq0/O;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LI/R0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/R0<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field

.field public static final b:LI/R0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/R0<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field

.field public static final c:LI/R0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/R0<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, LI/R0;

    .line 2
    .line 3
    sget-object v1, LI/D;->a:LI/w;

    .line 4
    .line 5
    const/16 v2, 0x78

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-direct {v0, v2, v1, v3}, LI/R0;-><init>(ILI/B;I)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lq0/O;->a:LI/R0;

    .line 12
    .line 13
    new-instance v0, LI/R0;

    .line 14
    .line 15
    new-instance v1, LI/w;

    .line 16
    .line 17
    const v4, 0x3ecccccd    # 0.4f

    .line 18
    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    const v6, 0x3f19999a    # 0.6f

    .line 22
    .line 23
    .line 24
    const/high16 v7, 0x3f800000    # 1.0f

    .line 25
    .line 26
    invoke-direct {v1, v4, v5, v6, v7}, LI/w;-><init>(FFFF)V

    .line 27
    .line 28
    .line 29
    const/16 v8, 0x96

    .line 30
    .line 31
    invoke-direct {v0, v8, v1, v3}, LI/R0;-><init>(ILI/B;I)V

    .line 32
    .line 33
    .line 34
    sput-object v0, Lq0/O;->b:LI/R0;

    .line 35
    .line 36
    new-instance v0, LI/R0;

    .line 37
    .line 38
    new-instance v1, LI/w;

    .line 39
    .line 40
    invoke-direct {v1, v4, v5, v6, v7}, LI/w;-><init>(FFFF)V

    .line 41
    .line 42
    .line 43
    invoke-direct {v0, v2, v1, v3}, LI/R0;-><init>(ILI/B;I)V

    .line 44
    .line 45
    .line 46
    sput-object v0, Lq0/O;->c:LI/R0;

    .line 47
    .line 48
    return-void
.end method

.method public static final a(LI/c;FLQ/j;LQ/j;Lgi/c;)Ljava/lang/Object;
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p3, :cond_4

    .line 3
    .line 4
    instance-of p2, p3, LQ/m$b;

    .line 5
    .line 6
    sget-object v1, Lq0/O;->a:LI/R0;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    :goto_0
    move-object v0, v1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    instance-of p2, p3, LQ/b;

    .line 13
    .line 14
    if-eqz p2, :cond_1

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    instance-of p2, p3, LQ/g;

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    instance-of p2, p3, LQ/d;

    .line 23
    .line 24
    if-eqz p2, :cond_3

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_3
    :goto_1
    move-object v3, v0

    .line 28
    goto :goto_3

    .line 29
    :cond_4
    if-eqz p2, :cond_3

    .line 30
    .line 31
    instance-of p3, p2, LQ/m$b;

    .line 32
    .line 33
    sget-object v1, Lq0/O;->b:LI/R0;

    .line 34
    .line 35
    if-eqz p3, :cond_5

    .line 36
    .line 37
    :goto_2
    goto :goto_0

    .line 38
    :cond_5
    instance-of p3, p2, LQ/b;

    .line 39
    .line 40
    if-eqz p3, :cond_6

    .line 41
    .line 42
    goto :goto_2

    .line 43
    :cond_6
    instance-of p3, p2, LQ/g;

    .line 44
    .line 45
    if-eqz p3, :cond_7

    .line 46
    .line 47
    sget-object v0, Lq0/O;->c:LI/R0;

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_7
    instance-of p2, p2, LQ/d;

    .line 51
    .line 52
    if-eqz p2, :cond_3

    .line 53
    .line 54
    goto :goto_2

    .line 55
    :goto_3
    if-eqz v3, :cond_9

    .line 56
    .line 57
    new-instance v2, LO1/f;

    .line 58
    .line 59
    invoke-direct {v2, p1}, LO1/f;-><init>(F)V

    .line 60
    .line 61
    .line 62
    const/16 v6, 0xc

    .line 63
    .line 64
    const/4 v4, 0x0

    .line 65
    move-object v1, p0

    .line 66
    move-object v5, p4

    .line 67
    invoke-static/range {v1 .. v6}, LI/c;->c(LI/c;Ljava/lang/Object;LI/l;Loi/l;Lkotlin/coroutines/Continuation;I)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 72
    .line 73
    if-ne p0, p1, :cond_8

    .line 74
    .line 75
    return-object p0

    .line 76
    :cond_8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 77
    .line 78
    return-object p0

    .line 79
    :cond_9
    move-object v1, p0

    .line 80
    move-object v5, p4

    .line 81
    new-instance p0, LO1/f;

    .line 82
    .line 83
    invoke-direct {p0, p1}, LO1/f;-><init>(F)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v1, p0, v5}, LI/c;->e(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    sget-object p1, Lfi/a;->COROUTINE_SUSPENDED:Lfi/a;

    .line 91
    .line 92
    if-ne p0, p1, :cond_a

    .line 93
    .line 94
    return-object p0

    .line 95
    :cond_a
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 96
    .line 97
    return-object p0
.end method
