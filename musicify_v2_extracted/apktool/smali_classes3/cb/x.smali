.class public final Lcb/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Loi/p<",
        "-",
        "Lz0/n;",
        "-",
        "Ljava/lang/Integer;",
        "+",
        "Lkotlin/Unit;",
        ">;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LQ/k;

.field public final synthetic c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Lw0/u5;

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;LQ/k;Loi/p;Lw0/u5;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LQ/k;",
            "Loi/p<",
            "-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lw0/u5;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/x;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcb/x;->b:LQ/k;

    .line 7
    .line 8
    iput-object p3, p0, Lcb/x;->c:Loi/p;

    .line 9
    .line 10
    iput-object p4, p0, Lcb/x;->d:Lw0/u5;

    .line 11
    .line 12
    iput-object p5, p0, Lcb/x;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    check-cast v2, Loi/p;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v3, p3

    .line 12
    .line 13
    check-cast v3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result v3

    .line 19
    const-string v4, "innerTextField"

    .line 20
    .line 21
    invoke-static {v2, v4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    and-int/lit8 v4, v3, 0x6

    .line 25
    .line 26
    if-nez v4, :cond_1

    .line 27
    .line 28
    invoke-interface {v1, v2}, Lz0/n;->C(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_0

    .line 33
    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v3, v4

    .line 38
    :cond_1
    and-int/lit8 v4, v3, 0x13

    .line 39
    .line 40
    const/16 v5, 0x12

    .line 41
    .line 42
    if-ne v4, v5, :cond_3

    .line 43
    .line 44
    invoke-interface {v1}, Lz0/n;->j()Z

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    if-nez v4, :cond_2

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_2
    invoke-interface {v1}, Lz0/n;->I()V

    .line 52
    .line 53
    .line 54
    goto :goto_2

    .line 55
    :cond_3
    :goto_1
    sget-object v4, Lw0/B5;->a:Lw0/B5;

    .line 56
    .line 57
    sget-object v5, LE1/Z$a;->a:LA/c;

    .line 58
    .line 59
    new-instance v6, Lcb/w;

    .line 60
    .line 61
    iget-object v7, v0, Lcb/x;->e:Ljava/lang/String;

    .line 62
    .line 63
    const/4 v8, 0x0

    .line 64
    invoke-direct {v6, v7, v8}, Lcb/w;-><init>(Ljava/lang/Object;I)V

    .line 65
    .line 66
    .line 67
    const v7, 0x3b806193

    .line 68
    .line 69
    .line 70
    const/4 v8, 0x1

    .line 71
    invoke-static {v7, v8, v6, v1}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    sget v6, Lcb/z;->d:F

    .line 76
    .line 77
    sget v7, Lcb/z;->e:F

    .line 78
    .line 79
    sget v9, Lcb/z;->f:F

    .line 80
    .line 81
    new-instance v15, LS/T0;

    .line 82
    .line 83
    invoke-direct {v15, v6, v7, v6, v9}, LS/T0;-><init>(FFFF)V

    .line 84
    .line 85
    .line 86
    shl-int/lit8 v3, v3, 0x3

    .line 87
    .line 88
    and-int/lit8 v3, v3, 0x70

    .line 89
    .line 90
    const v6, 0xc36d80

    .line 91
    .line 92
    .line 93
    or-int v18, v3, v6

    .line 94
    .line 95
    iget-object v14, v0, Lcb/x;->d:Lw0/u5;

    .line 96
    .line 97
    const/high16 v19, 0x6000000

    .line 98
    .line 99
    const v20, 0x27740

    .line 100
    .line 101
    .line 102
    move-object/from16 v17, v1

    .line 103
    .line 104
    iget-object v1, v0, Lcb/x;->a:Ljava/lang/String;

    .line 105
    .line 106
    const/4 v3, 0x1

    .line 107
    move-object v6, v4

    .line 108
    const/4 v4, 0x1

    .line 109
    move-object v7, v6

    .line 110
    iget-object v6, v0, Lcb/x;->b:LQ/k;

    .line 111
    .line 112
    move-object v9, v7

    .line 113
    const/4 v7, 0x0

    .line 114
    move-object v10, v9

    .line 115
    const/4 v9, 0x0

    .line 116
    move-object v11, v10

    .line 117
    const/4 v10, 0x0

    .line 118
    move-object v12, v11

    .line 119
    const/4 v11, 0x0

    .line 120
    iget-object v0, v0, Lcb/x;->c:Loi/p;

    .line 121
    .line 122
    const/4 v13, 0x0

    .line 123
    const/16 v16, 0x0

    .line 124
    .line 125
    move-object/from16 v21, v12

    .line 126
    .line 127
    move-object v12, v0

    .line 128
    move-object/from16 v0, v21

    .line 129
    .line 130
    invoke-virtual/range {v0 .. v20}, Lw0/B5;->b(Ljava/lang/String;Loi/p;ZZLE1/Z;LQ/k;ZLH0/h;Loi/p;LH0/h;Loi/p;Loi/p;LV0/f0;Lw0/u5;LS/T0;LH0/h;Lz0/n;III)V

    .line 131
    .line 132
    .line 133
    :goto_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 134
    .line 135
    return-object v0
.end method
