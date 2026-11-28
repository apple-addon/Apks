.class public final LSb/u4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "LH/U;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LSb/m4;

.field public final synthetic b:LNj/G;

.field public final synthetic c:LO/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LO/p<",
            "LSb/C4;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LSb/m4;LNj/G;LO/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSb/m4;",
            "LNj/G;",
            "LO/p<",
            "LSb/C4;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/u4;->a:LSb/m4;

    .line 5
    .line 6
    iput-object p2, p0, LSb/u4;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, LSb/u4;->c:LO/p;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    check-cast p1, LH/U;

    .line 2
    .line 3
    move-object v6, p2

    .line 4
    check-cast v6, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$AnimatedVisibility"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 17
    .line 18
    iget-object p2, p0, LSb/u4;->a:LSb/m4;

    .line 19
    .line 20
    iget-wide v0, p2, LSb/m4;->c:J

    .line 21
    .line 22
    sget-object p3, LV0/a0;->a:LV0/a0$a;

    .line 23
    .line 24
    invoke-static {p1, v0, v1, p3}, LK/w;->b(LO0/i;JLV0/f0;)LO0/i;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    iget p3, p2, LSb/m4;->d:F

    .line 29
    .line 30
    invoke-static {p1, p3}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    const p1, 0x65c84609

    .line 35
    .line 36
    .line 37
    invoke-interface {v6, p1}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LSb/u4;->b:LNj/G;

    .line 41
    .line 42
    invoke-interface {v6, p1}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result p3

    .line 46
    iget-object p0, p0, LSb/u4;->c:LO/p;

    .line 47
    .line 48
    invoke-interface {v6, p0}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    or-int/2addr p3, v0

    .line 53
    invoke-interface {v6, p2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    or-int/2addr p3, v0

    .line 58
    invoke-interface {v6}, Lz0/n;->A()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-nez p3, :cond_0

    .line 63
    .line 64
    sget-object p3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 65
    .line 66
    if-ne v0, p3, :cond_1

    .line 67
    .line 68
    :cond_0
    new-instance v0, LSb/r4;

    .line 69
    .line 70
    const/4 p3, 0x0

    .line 71
    invoke-direct {v0, p1, p2, p0, p3}, LSb/r4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 72
    .line 73
    .line 74
    invoke-interface {v6, v0}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 75
    .line 76
    .line 77
    :cond_1
    check-cast v0, Loi/a;

    .line 78
    .line 79
    invoke-interface {v6}, Lz0/n;->J()V

    .line 80
    .line 81
    .line 82
    new-instance p0, LSb/t4;

    .line 83
    .line 84
    const/4 p1, 0x0

    .line 85
    invoke-direct {p0, p2, p1}, LSb/t4;-><init>(Ljava/lang/Object;I)V

    .line 86
    .line 87
    .line 88
    const p1, 0x34e668b5

    .line 89
    .line 90
    .line 91
    const/4 p2, 0x1

    .line 92
    invoke-static {p1, p2, p0, v6}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    const/high16 v7, 0x180000

    .line 97
    .line 98
    const/16 v8, 0x3c

    .line 99
    .line 100
    const/4 v2, 0x0

    .line 101
    const/4 v3, 0x0

    .line 102
    const/4 v4, 0x0

    .line 103
    invoke-static/range {v0 .. v8}, Lw0/N1;->b(Loi/a;LO0/i;ZLw0/H1;LV0/f0;LH0/h;Lz0/n;II)V

    .line 104
    .line 105
    .line 106
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    .line 108
    return-object p0
.end method
