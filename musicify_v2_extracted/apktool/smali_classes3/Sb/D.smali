.class public final LSb/D;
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
.field public final synthetic a:Z

.field public final synthetic b:J


# direct methods
.method public constructor <init>(JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p3, p0, LSb/D;->a:Z

    .line 5
    .line 6
    iput-wide p1, p0, LSb/D;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lz0/n;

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
    invoke-interface {v5}, Lz0/n;->j()Z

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
    invoke-interface {v5}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_4

    .line 26
    :cond_1
    :goto_0
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 27
    .line 28
    sget-object v0, LO0/c$a;->e:LO0/e;

    .line 29
    .line 30
    invoke-static {p1, v0, p2}, LS/f1;->w(LO0/i;LO0/e;I)LO0/i;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const p2, 0x4e6c3274    # 9.906824E8f

    .line 35
    .line 36
    .line 37
    invoke-interface {v5, p2}, Lz0/n;->P(I)V

    .line 38
    .line 39
    .line 40
    iget-boolean p2, p0, LSb/D;->a:Z

    .line 41
    .line 42
    if-eqz p2, :cond_2

    .line 43
    .line 44
    const v0, 0x7f080757

    .line 45
    .line 46
    .line 47
    const/16 v1, 0x36

    .line 48
    .line 49
    invoke-static {v0, v5, v1}, Lu1/f;->b(ILz0/n;I)Lb1/d;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-static {}, Lr0/a;->a()Lb1/d;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    :goto_1
    invoke-interface {v5}, Lz0/n;->J()V

    .line 59
    .line 60
    .line 61
    if-eqz p2, :cond_3

    .line 62
    .line 63
    const p2, 0x7f1e6a02

    .line 64
    .line 65
    .line 66
    const v1, 0x7f140231

    .line 67
    .line 68
    .line 69
    invoke-static {v5, p2, v1, v5}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object p2

    .line 73
    :goto_2
    move-object v1, p2

    .line 74
    goto :goto_3

    .line 75
    :cond_3
    const p2, 0x7f1fb5ed

    .line 76
    .line 77
    .line 78
    const v1, 0x7f140261

    .line 79
    .line 80
    .line 81
    invoke-static {v5, p2, v1, v5}, LC3/k;->b(Lz0/n;IILz0/n;)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object p2

    .line 85
    goto :goto_2

    .line 86
    :goto_3
    iget-wide v3, p0, LSb/D;->b:J

    .line 87
    .line 88
    const/16 v6, 0x180

    .line 89
    .line 90
    const/4 v7, 0x0

    .line 91
    invoke-static/range {v0 .. v7}, Lw0/R1;->c(Lb1/d;Ljava/lang/String;LO0/i;JLz0/n;II)V

    .line 92
    .line 93
    .line 94
    const/16 p0, 0x19

    .line 95
    .line 96
    int-to-float p0, p0

    .line 97
    invoke-static {p1, p0}, LS/f1;->s(LO0/i;F)LO0/i;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-static {p0, v5}, LE1/M;->c(LO0/i;Lz0/n;)V

    .line 102
    .line 103
    .line 104
    :goto_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object p0
.end method
