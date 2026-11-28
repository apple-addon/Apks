.class public final Lw0/h5;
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
.field public final synthetic a:J

.field public final synthetic b:Lw0/N4;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public constructor <init>(JLw0/N4;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lw0/h5;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lw0/h5;->b:Lw0/N4;

    .line 7
    .line 8
    iput-object p4, p0, Lw0/h5;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    check-cast v7, Lz0/n;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v2, v1, 0x3

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    const/4 v4, 0x1

    .line 19
    if-eq v2, v3, :cond_0

    .line 20
    .line 21
    move v2, v4

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v2, 0x0

    .line 24
    :goto_0
    and-int/2addr v1, v4

    .line 25
    invoke-interface {v7, v1, v2}, Lz0/n;->s(IZ)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_3

    .line 30
    .line 31
    sget-object v1, Lw0/C;->a:LS/T0;

    .line 32
    .line 33
    sget-wide v9, LV0/y;->i:J

    .line 34
    .line 35
    sget-object v1, Lw0/q0;->a:Lz0/E1;

    .line 36
    .line 37
    invoke-interface {v7, v1}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Lw0/o0;

    .line 42
    .line 43
    invoke-static {v1}, Lw0/C;->d(Lw0/o0;)Lw0/B;

    .line 44
    .line 45
    .line 46
    move-result-object v8

    .line 47
    iget-wide v11, v0, Lw0/h5;->a:J

    .line 48
    .line 49
    move-wide v13, v9

    .line 50
    move-wide v15, v9

    .line 51
    invoke-virtual/range {v8 .. v16}, Lw0/B;->a(JJJJ)Lw0/B;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    iget-object v2, v0, Lw0/h5;->b:Lw0/N4;

    .line 56
    .line 57
    invoke-interface {v7, v2}, Lz0/n;->O(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    invoke-interface {v7}, Lz0/n;->A()Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    if-nez v3, :cond_1

    .line 66
    .line 67
    sget-object v3, Lz0/n$a;->a:Lz0/n$a$a;

    .line 68
    .line 69
    if-ne v5, v3, :cond_2

    .line 70
    .line 71
    :cond_1
    new-instance v5, LE5/a;

    .line 72
    .line 73
    const/16 v3, 0x9

    .line 74
    .line 75
    invoke-direct {v5, v2, v3}, LE5/a;-><init>(Ljava/lang/Object;I)V

    .line 76
    .line 77
    .line 78
    invoke-interface {v7, v5}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    :cond_2
    check-cast v5, Loi/a;

    .line 82
    .line 83
    new-instance v2, Lw0/g5;

    .line 84
    .line 85
    iget-object v0, v0, Lw0/h5;->c:Ljava/lang/String;

    .line 86
    .line 87
    invoke-direct {v2, v0}, Lw0/g5;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    const v0, 0x1f0f8424

    .line 91
    .line 92
    .line 93
    invoke-static {v0, v4, v2, v7}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 94
    .line 95
    .line 96
    move-result-object v6

    .line 97
    const/high16 v8, 0x30000000

    .line 98
    .line 99
    const/16 v9, 0x1ee

    .line 100
    .line 101
    move-object v4, v1

    .line 102
    const/4 v1, 0x0

    .line 103
    const/4 v2, 0x0

    .line 104
    const/4 v3, 0x0

    .line 105
    move-object v0, v5

    .line 106
    const/4 v5, 0x0

    .line 107
    invoke-static/range {v0 .. v9}, Lw0/L;->c(Loi/a;LO0/i;ZLV0/f0;Lw0/B;LS/T0;Loi/q;Lz0/n;II)V

    .line 108
    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_3
    invoke-interface {v7}, Lz0/n;->I()V

    .line 112
    .line 113
    .line 114
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object v0
.end method
