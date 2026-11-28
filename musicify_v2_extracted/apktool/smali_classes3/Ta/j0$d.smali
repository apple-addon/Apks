.class public final LTa/j0$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTa/j0;->e(FLoi/a;LTa/q;LTa/r;LTa/n;LTa/m;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LTa/j0$d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LTa/e;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LTa/q;

.field public final synthetic b:LTa/m;


# direct methods
.method public constructor <init>(LTa/q;LTa/m;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LTa/j0$d;->a:LTa/q;

    .line 5
    .line 6
    iput-object p2, p0, LTa/j0$d;->b:LTa/m;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    check-cast p1, LTa/e;

    .line 2
    .line 3
    move-object v3, p2

    .line 4
    check-cast v3, Lz0/n;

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
    const-string p3, "backgroundType"

    .line 13
    .line 14
    invoke-static {p1, p3}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    and-int/lit8 p3, p2, 0x6

    .line 18
    .line 19
    if-nez p3, :cond_1

    .line 20
    .line 21
    invoke-interface {v3, p1}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result p3

    .line 25
    if-eqz p3, :cond_0

    .line 26
    .line 27
    const/4 p3, 0x4

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    const/4 p3, 0x2

    .line 30
    :goto_0
    or-int/2addr p2, p3

    .line 31
    :cond_1
    and-int/lit8 p2, p2, 0x13

    .line 32
    .line 33
    const/16 p3, 0x12

    .line 34
    .line 35
    if-ne p2, p3, :cond_3

    .line 36
    .line 37
    invoke-interface {v3}, Lz0/n;->j()Z

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    if-nez p2, :cond_2

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-interface {v3}, Lz0/n;->I()V

    .line 45
    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_3
    :goto_1
    sget-object p2, LTa/j0$d$a;->a:[I

    .line 49
    .line 50
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    aget p1, p2, p1

    .line 55
    .line 56
    const/4 p2, 0x1

    .line 57
    if-ne p1, p2, :cond_4

    .line 58
    .line 59
    const p0, -0x6b0b1d22

    .line 60
    .line 61
    .line 62
    invoke-interface {v3, p0}, Lz0/n;->P(I)V

    .line 63
    .line 64
    .line 65
    sget-object p0, LUa/X;->a:Lz0/T;

    .line 66
    .line 67
    invoke-interface {v3, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, LUa/c;

    .line 72
    .line 73
    iget-object v0, p1, LUa/c;->b:Loi/a;

    .line 74
    .line 75
    invoke-interface {v3, p0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p0

    .line 79
    check-cast p0, LUa/c;

    .line 80
    .line 81
    iget-object v1, p0, LUa/c;->c:Loi/a;

    .line 82
    .line 83
    const/4 v2, 0x0

    .line 84
    const/4 v4, 0x0

    .line 85
    const/4 v5, 0x4

    .line 86
    invoke-static/range {v0 .. v5}, LUa/X;->c(Loi/a;Loi/a;ZLz0/n;II)V

    .line 87
    .line 88
    .line 89
    invoke-interface {v3}, Lz0/n;->J()V

    .line 90
    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_4
    const p1, -0x6b06f3fe

    .line 94
    .line 95
    .line 96
    invoke-interface {v3, p1}, Lz0/n;->P(I)V

    .line 97
    .line 98
    .line 99
    const/4 p1, 0x0

    .line 100
    iget-object p2, p0, LTa/j0$d;->a:LTa/q;

    .line 101
    .line 102
    iget-object p0, p0, LTa/j0$d;->b:LTa/m;

    .line 103
    .line 104
    invoke-static {p2, p0, v3, p1}, LTa/j0;->f(LTa/q;LTa/m;Lz0/n;I)V

    .line 105
    .line 106
    .line 107
    invoke-interface {v3}, Lz0/n;->J()V

    .line 108
    .line 109
    .line 110
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 111
    .line 112
    return-object p0
.end method
