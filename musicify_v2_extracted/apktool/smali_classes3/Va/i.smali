.class public final synthetic LVa/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:LV0/j0;

.field public final synthetic c:LTa/m0;


# direct methods
.method public synthetic constructor <init>(FLV0/j0;LTa/m0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LVa/i;->a:F

    .line 5
    .line 6
    iput-object p2, p0, LVa/i;->b:LV0/j0;

    .line 7
    .line 8
    iput-object p3, p0, LVa/i;->c:LTa/m0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    check-cast v1, LS0/f;

    .line 6
    .line 7
    const-string v2, "$this$drawWithCache"

    .line 8
    .line 9
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    iget v2, v0, LVa/i;->a:F

    .line 13
    .line 14
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    int-to-long v3, v3

    .line 19
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 20
    .line 21
    .line 22
    move-result v5

    .line 23
    int-to-long v5, v5

    .line 24
    const/16 v7, 0x20

    .line 25
    .line 26
    shl-long/2addr v3, v7

    .line 27
    const-wide v8, 0xffffffffL

    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    and-long/2addr v5, v8

    .line 33
    or-long v14, v3, v5

    .line 34
    .line 35
    const v3, 0x3e99999a    # 0.3f

    .line 36
    .line 37
    .line 38
    mul-float v19, v2, v3

    .line 39
    .line 40
    new-instance v16, LX0/j;

    .line 41
    .line 42
    const/16 v17, 0x1

    .line 43
    .line 44
    const/16 v18, 0x0

    .line 45
    .line 46
    const/16 v20, 0x0

    .line 47
    .line 48
    const/16 v21, 0x1a

    .line 49
    .line 50
    invoke-direct/range {v16 .. v21}, LX0/j;-><init>(IIFFI)V

    .line 51
    .line 52
    .line 53
    const/4 v3, 0x2

    .line 54
    int-to-float v3, v3

    .line 55
    div-float/2addr v2, v3

    .line 56
    iget-object v4, v1, LS0/f;->a:LS0/b;

    .line 57
    .line 58
    invoke-interface {v4}, LS0/b;->c()J

    .line 59
    .line 60
    .line 61
    move-result-wide v4

    .line 62
    shr-long/2addr v4, v7

    .line 63
    long-to-int v4, v4

    .line 64
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    div-float/2addr v4, v3

    .line 69
    sub-float/2addr v4, v2

    .line 70
    iget-object v5, v1, LS0/f;->a:LS0/b;

    .line 71
    .line 72
    invoke-interface {v5}, LS0/b;->c()J

    .line 73
    .line 74
    .line 75
    move-result-wide v5

    .line 76
    and-long/2addr v5, v8

    .line 77
    long-to-int v5, v5

    .line 78
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    div-float/2addr v5, v3

    .line 83
    sub-float/2addr v5, v2

    .line 84
    invoke-static {v4}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    int-to-long v2, v2

    .line 89
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    int-to-long v4, v4

    .line 94
    shl-long/2addr v2, v7

    .line 95
    and-long/2addr v4, v8

    .line 96
    or-long v12, v2, v4

    .line 97
    .line 98
    new-instance v10, LVa/b;

    .line 99
    .line 100
    iget-object v11, v0, LVa/i;->b:LV0/j0;

    .line 101
    .line 102
    iget-object v0, v0, LVa/i;->c:LTa/m0;

    .line 103
    .line 104
    move-object/from16 v17, v0

    .line 105
    .line 106
    invoke-direct/range {v10 .. v17}, LVa/b;-><init>(LV0/j0;JJLX0/j;LTa/m0;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v1, v10}, LS0/f;->d(Loi/l;)Llh/f;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    return-object v0
.end method
