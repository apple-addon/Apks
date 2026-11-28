.class public final Lpc/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/z;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lmc/a;

.field public final synthetic c:F


# direct methods
.method public constructor <init>(FLmc/a;F)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lpc/t;->a:F

    .line 5
    .line 6
    iput-object p2, p0, Lpc/t;->b:Lmc/a;

    .line 7
    .line 8
    iput p3, p0, Lpc/t;->c:F

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, Lg3/z;

    .line 6
    .line 7
    move-object/from16 v5, p2

    .line 8
    .line 9
    check-cast v5, Lz0/n;

    .line 10
    .line 11
    move-object/from16 v2, p3

    .line 12
    .line 13
    check-cast v2, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    const-string v2, "$this$Row"

    .line 19
    .line 20
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sget-object v6, LX2/s$a;->a:LX2/s$a;

    .line 24
    .line 25
    sget v8, Loc/b;->m:F

    .line 26
    .line 27
    const/4 v9, 0x0

    .line 28
    const/4 v11, 0x5

    .line 29
    const/4 v7, 0x0

    .line 30
    move v10, v8

    .line 31
    invoke-static/range {v6 .. v11}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    move-object v8, v6

    .line 36
    new-instance v3, Lpc/r;

    .line 37
    .line 38
    iget v4, v0, Lpc/t;->a:F

    .line 39
    .line 40
    iget-object v9, v0, Lpc/t;->b:Lmc/a;

    .line 41
    .line 42
    invoke-direct {v3, v4, v9}, Lpc/r;-><init>(FLmc/a;)V

    .line 43
    .line 44
    .line 45
    const v4, -0x72d3173b

    .line 46
    .line 47
    .line 48
    const/4 v10, 0x1

    .line 49
    invoke-static {v4, v10, v3, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const/4 v3, 0x0

    .line 54
    const/16 v6, 0x180

    .line 55
    .line 56
    const/4 v7, 0x2

    .line 57
    invoke-static/range {v2 .. v7}, Lg3/f;->a(LX2/s;Lg3/a;LH0/h;Lz0/n;II)V

    .line 58
    .line 59
    .line 60
    invoke-static {v8}, Lg3/B;->g(LX2/s;)LX2/s;

    .line 61
    .line 62
    .line 63
    move-result-object v11

    .line 64
    sget v12, Loc/b;->l:F

    .line 65
    .line 66
    sget v14, Loc/b;->o:F

    .line 67
    .line 68
    const/4 v15, 0x0

    .line 69
    const/16 v16, 0xa

    .line 70
    .line 71
    const/4 v13, 0x0

    .line 72
    invoke-static/range {v11 .. v16}, Lg3/t;->d(LX2/s;FFFFI)LX2/s;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-interface {v1, v2}, Lg3/z;->a(LX2/s;)LX2/s;

    .line 77
    .line 78
    .line 79
    move-result-object v2

    .line 80
    new-instance v1, Lpc/s;

    .line 81
    .line 82
    iget v0, v0, Lpc/t;->c:F

    .line 83
    .line 84
    invoke-direct {v1, v0, v9}, Lpc/s;-><init>(FLmc/a;)V

    .line 85
    .line 86
    .line 87
    const v0, 0x4b9efbad    # 2.0838234E7f

    .line 88
    .line 89
    .line 90
    invoke-static {v0, v10, v1, v5}, LH0/i;->c(IZLai/f;Lz0/n;)LH0/h;

    .line 91
    .line 92
    .line 93
    move-result-object v0

    .line 94
    const/16 v7, 0xc00

    .line 95
    .line 96
    const/4 v8, 0x4

    .line 97
    const/4 v3, 0x1

    .line 98
    const/4 v4, 0x0

    .line 99
    move-object v6, v5

    .line 100
    move-object v5, v0

    .line 101
    invoke-static/range {v2 .. v8}, Lg3/j;->a(LX2/s;IILH0/h;Lz0/n;II)V

    .line 102
    .line 103
    .line 104
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 105
    .line 106
    return-object v0
.end method
