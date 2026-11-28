.class public final Lq0/i1;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lz1/X;

.field public static final b:Lz0/E1;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    .line 1
    new-instance v15, LK1/f;

    .line 2
    .line 3
    sget v0, LK1/f$a;->b:F

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v15, v0, v1, v1}, LK1/f;-><init>(FII)V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lz1/X;->d:Lz1/X;

    .line 10
    .line 11
    sget-object v14, Lq0/G;->a:Lz1/D;

    .line 12
    .line 13
    const-wide/16 v12, 0x0

    .line 14
    .line 15
    const/16 v16, 0x0

    .line 16
    .line 17
    const-wide/16 v2, 0x0

    .line 18
    .line 19
    const-wide/16 v4, 0x0

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    const/4 v7, 0x0

    .line 23
    const-wide/16 v8, 0x0

    .line 24
    .line 25
    const/4 v10, 0x0

    .line 26
    const/4 v11, 0x0

    .line 27
    const v17, 0xe7ffff

    .line 28
    .line 29
    .line 30
    invoke-static/range {v1 .. v17}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    sput-object v0, Lq0/i1;->a:Lz1/X;

    .line 35
    .line 36
    new-instance v0, LRb/g;

    .line 37
    .line 38
    const/4 v1, 0x7

    .line 39
    invoke-direct {v0, v1}, LRb/g;-><init>(I)V

    .line 40
    .line 41
    .line 42
    new-instance v1, Lz0/E1;

    .line 43
    .line 44
    invoke-direct {v1, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 45
    .line 46
    .line 47
    sput-object v1, Lq0/i1;->b:Lz0/E1;

    .line 48
    .line 49
    return-void
.end method

.method public static final a(Lz1/X;LD1/d;)Lz1/X;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v0, v1, Lz1/X;->a:Lz1/L;

    .line 4
    .line 5
    iget-object v0, v0, Lz1/L;->f:LD1/f;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object v1

    .line 10
    :cond_0
    const/16 v16, 0x0

    .line 11
    .line 12
    const v17, 0xffffdf

    .line 13
    .line 14
    .line 15
    const-wide/16 v2, 0x0

    .line 16
    .line 17
    const-wide/16 v4, 0x0

    .line 18
    .line 19
    const/4 v6, 0x0

    .line 20
    const-wide/16 v8, 0x0

    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    const-wide/16 v12, 0x0

    .line 25
    .line 26
    const/4 v14, 0x0

    .line 27
    const/4 v15, 0x0

    .line 28
    move-object/from16 v7, p1

    .line 29
    .line 30
    invoke-static/range {v1 .. v17}, Lz1/X;->a(Lz1/X;JJLD1/p;LD1/f;JLV0/e0;IJLz1/D;LK1/f;II)Lz1/X;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    return-object v0
.end method
