.class public final synthetic LL1/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:[Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LL1/e;->a:[Ljava/lang/Object;

    .line 5
    .line 6
    iput-object p1, p0, LL1/e;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p2, p0, LL1/e;->c:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, Lz0/n;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    sget v4, Landroidx/compose/ui/tooling/PreviewActivity;->W:I

    .line 17
    .line 18
    and-int/lit8 v4, v3, 0x3

    .line 19
    .line 20
    const/4 v5, 0x2

    .line 21
    const/4 v6, 0x1

    .line 22
    if-eq v4, v5, :cond_0

    .line 23
    .line 24
    move v4, v6

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    move v4, v1

    .line 27
    :goto_0
    and-int/2addr v3, v6

    .line 28
    invoke-interface {v2, v3, v4}, Lz0/n;->s(IZ)Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    invoke-interface {v2}, Lz0/n;->A()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v3

    .line 38
    sget-object v4, Lz0/n$a;->a:Lz0/n$a$a;

    .line 39
    .line 40
    if-ne v3, v4, :cond_1

    .line 41
    .line 42
    new-instance v3, Lz0/A0;

    .line 43
    .line 44
    invoke-direct {v3, v1}, Lz0/A0;-><init>(I)V

    .line 45
    .line 46
    .line 47
    invoke-interface {v2, v3}, Lz0/n;->t(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    check-cast v3, Lz0/r0;

    .line 51
    .line 52
    new-instance v4, LL1/g;

    .line 53
    .line 54
    iget-object v5, v0, LL1/e;->a:[Ljava/lang/Object;

    .line 55
    .line 56
    invoke-direct {v4, v5, v1, v3}, LL1/g;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    const v1, 0x392326a5

    .line 60
    .line 61
    .line 62
    invoke-static {v1, v6, v4, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 63
    .line 64
    .line 65
    move-result-object v7

    .line 66
    new-instance v1, LL1/h;

    .line 67
    .line 68
    iget-object v4, v0, LL1/e;->b:Ljava/lang/String;

    .line 69
    .line 70
    iget-object v0, v0, LL1/e;->c:Ljava/lang/String;

    .line 71
    .line 72
    invoke-direct {v1, v4, v0, v5, v3}, LL1/h;-><init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;Lz0/r0;)V

    .line 73
    .line 74
    .line 75
    const v0, 0x36a7e9b

    .line 76
    .line 77
    .line 78
    invoke-static {v0, v6, v1, v2}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 79
    .line 80
    .line 81
    move-result-object v22

    .line 82
    const-wide/16 v20, 0x0

    .line 83
    .line 84
    const/high16 v24, 0x30000

    .line 85
    .line 86
    move-object/from16 v23, v2

    .line 87
    .line 88
    const/4 v2, 0x0

    .line 89
    const/4 v3, 0x0

    .line 90
    const/4 v4, 0x0

    .line 91
    const/4 v5, 0x0

    .line 92
    const/4 v6, 0x0

    .line 93
    const/4 v8, 0x0

    .line 94
    const/4 v9, 0x0

    .line 95
    const/4 v10, 0x0

    .line 96
    const/4 v11, 0x0

    .line 97
    const-wide/16 v12, 0x0

    .line 98
    .line 99
    const-wide/16 v14, 0x0

    .line 100
    .line 101
    const-wide/16 v16, 0x0

    .line 102
    .line 103
    const-wide/16 v18, 0x0

    .line 104
    .line 105
    invoke-static/range {v2 .. v24}, Lq0/z0;->a(LO0/i$a;Lq0/B0;LH0/h;LH0/h;LH0/h;LH0/h;IZLa0/a;FJJJJJLH0/h;Lz0/n;I)V

    .line 106
    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_2
    move-object/from16 v23, v2

    .line 110
    .line 111
    invoke-interface/range {v23 .. v23}, Lz0/n;->I()V

    .line 112
    .line 113
    .line 114
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    .line 116
    return-object v0
.end method
