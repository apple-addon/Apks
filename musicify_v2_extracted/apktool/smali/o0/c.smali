.class public final Lo0/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lo0/c$a;
    }
.end annotation


# static fields
.field public static h:Lo0/c;


# instance fields
.field public final a:LO1/n;

.field public final b:Lz1/X;

.field public final c:LO1/d;

.field public final d:LD1/f$a;

.field public final e:Lz1/X;

.field public f:F

.field public g:F


# direct methods
.method public constructor <init>(LO1/n;Lz1/X;LO1/d;LD1/f$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo0/c;->a:LO1/n;

    .line 5
    .line 6
    iput-object p2, p0, Lo0/c;->b:Lz1/X;

    .line 7
    .line 8
    iput-object p3, p0, Lo0/c;->c:LO1/d;

    .line 9
    .line 10
    iput-object p4, p0, Lo0/c;->d:LD1/f$a;

    .line 11
    .line 12
    invoke-static {p2, p1}, Lz1/Y;->a(Lz1/X;LO1/n;)Lz1/X;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    iput-object p1, p0, Lo0/c;->e:Lz1/X;

    .line 17
    .line 18
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 19
    .line 20
    iput p1, p0, Lo0/c;->f:F

    .line 21
    .line 22
    iput p1, p0, Lo0/c;->g:F

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(IJ)J
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget v2, v0, Lo0/c;->g:F

    .line 6
    .line 7
    iget v3, v0, Lo0/c;->f:F

    .line 8
    .line 9
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 10
    .line 11
    .line 12
    move-result v4

    .line 13
    const/4 v5, 0x0

    .line 14
    if-nez v4, :cond_0

    .line 15
    .line 16
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    :cond_0
    sget-object v6, Lo0/d;->a:Ljava/lang/String;

    .line 23
    .line 24
    const/16 v2, 0xf

    .line 25
    .line 26
    invoke-static {v5, v5, v2}, LO1/b;->b(III)J

    .line 27
    .line 28
    .line 29
    move-result-wide v8

    .line 30
    iget-object v14, v0, Lo0/c;->c:LO1/d;

    .line 31
    .line 32
    iget-object v11, v0, Lo0/c;->d:LD1/f$a;

    .line 33
    .line 34
    const/4 v12, 0x1

    .line 35
    iget-object v7, v0, Lo0/c;->e:Lz1/X;

    .line 36
    .line 37
    const/16 v13, 0x60

    .line 38
    .line 39
    move-object v10, v14

    .line 40
    invoke-static/range {v6 .. v13}, Lz1/x;->a(Ljava/lang/String;Lz1/X;JLO1/c;LD1/f$a;II)Lz1/b;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v3}, Lz1/b;->d()F

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    sget-object v10, Lo0/d;->b:Ljava/lang/String;

    .line 49
    .line 50
    invoke-static {v5, v5, v2}, LO1/b;->b(III)J

    .line 51
    .line 52
    .line 53
    move-result-wide v12

    .line 54
    iget-object v15, v0, Lo0/c;->d:LD1/f$a;

    .line 55
    .line 56
    const/16 v16, 0x2

    .line 57
    .line 58
    iget-object v11, v0, Lo0/c;->e:Lz1/X;

    .line 59
    .line 60
    const/16 v17, 0x60

    .line 61
    .line 62
    invoke-static/range {v10 .. v17}, Lz1/x;->a(Ljava/lang/String;Lz1/X;JLO1/c;LD1/f$a;II)Lz1/b;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    invoke-virtual {v2}, Lz1/b;->d()F

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    sub-float/2addr v2, v3

    .line 71
    iput v3, v0, Lo0/c;->g:F

    .line 72
    .line 73
    iput v2, v0, Lo0/c;->f:F

    .line 74
    .line 75
    move/from16 v18, v3

    .line 76
    .line 77
    move v3, v2

    .line 78
    move/from16 v2, v18

    .line 79
    .line 80
    :cond_1
    const/4 v0, 0x1

    .line 81
    if-eq v1, v0, :cond_3

    .line 82
    .line 83
    add-int/lit8 v0, v1, -0x1

    .line 84
    .line 85
    int-to-float v0, v0

    .line 86
    mul-float/2addr v3, v0

    .line 87
    add-float/2addr v3, v2

    .line 88
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 89
    .line 90
    .line 91
    move-result v0

    .line 92
    if-gez v0, :cond_2

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_2
    move v5, v0

    .line 96
    :goto_0
    invoke-static/range {p2 .. p3}, LO1/a;->g(J)I

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-le v5, v0, :cond_4

    .line 101
    .line 102
    move v5, v0

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    invoke-static/range {p2 .. p3}, LO1/a;->i(J)I

    .line 105
    .line 106
    .line 107
    move-result v5

    .line 108
    :cond_4
    :goto_1
    invoke-static/range {p2 .. p3}, LO1/a;->g(J)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    invoke-static/range {p2 .. p3}, LO1/a;->j(J)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    invoke-static/range {p2 .. p3}, LO1/a;->h(J)I

    .line 117
    .line 118
    .line 119
    move-result v2

    .line 120
    invoke-static {v1, v2, v5, v0}, LO1/b;->a(IIII)J

    .line 121
    .line 122
    .line 123
    move-result-wide v0

    .line 124
    return-wide v0
.end method
