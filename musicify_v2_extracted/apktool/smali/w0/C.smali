.class public final Lw0/C;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LS/T0;

.field public static final b:LS/T0;

.field public static final c:F

.field public static final d:F


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    sget v0, Ly0/g;->a:F

    .line 2
    .line 3
    sget v1, Ly0/g;->b:F

    .line 4
    .line 5
    const/16 v2, 0x10

    .line 6
    .line 7
    int-to-float v2, v2

    .line 8
    sget v3, Ly0/h;->a:F

    .line 9
    .line 10
    const/16 v3, 0x8

    .line 11
    .line 12
    int-to-float v3, v3

    .line 13
    new-instance v4, LS/T0;

    .line 14
    .line 15
    invoke-direct {v4, v0, v3, v1, v3}, LS/T0;-><init>(FFFF)V

    .line 16
    .line 17
    .line 18
    sput-object v4, Lw0/C;->a:LS/T0;

    .line 19
    .line 20
    new-instance v0, LS/T0;

    .line 21
    .line 22
    invoke-direct {v0, v2, v3, v1, v3}, LS/T0;-><init>(FFFF)V

    .line 23
    .line 24
    .line 25
    const/16 v0, 0xc

    .line 26
    .line 27
    int-to-float v0, v0

    .line 28
    new-instance v1, LS/T0;

    .line 29
    .line 30
    invoke-direct {v1, v0, v3, v0, v3}, LS/T0;-><init>(FFFF)V

    .line 31
    .line 32
    .line 33
    sput-object v1, Lw0/C;->b:LS/T0;

    .line 34
    .line 35
    new-instance v1, LS/T0;

    .line 36
    .line 37
    invoke-direct {v1, v0, v3, v2, v3}, LS/T0;-><init>(FFFF)V

    .line 38
    .line 39
    .line 40
    const/16 v0, 0x3a

    .line 41
    .line 42
    int-to-float v0, v0

    .line 43
    sput v0, Lw0/C;->c:F

    .line 44
    .line 45
    sget v0, Ly0/h;->a:F

    .line 46
    .line 47
    sput v0, Lw0/C;->d:F

    .line 48
    .line 49
    return-void
.end method

.method public static a(JJJJLz0/n;I)Lw0/B;
    .locals 9

    .line 1
    and-int/lit8 v0, p9, 0x2

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-wide p2, LV0/y;->i:J

    .line 6
    .line 7
    :cond_0
    move-wide v3, p2

    .line 8
    and-int/lit8 p2, p9, 0x4

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    sget-wide p2, LV0/y;->i:J

    .line 13
    .line 14
    move-wide v5, p2

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-wide v5, p4

    .line 17
    :goto_0
    and-int/lit8 p2, p9, 0x8

    .line 18
    .line 19
    if-eqz p2, :cond_2

    .line 20
    .line 21
    sget-wide p2, LV0/y;->i:J

    .line 22
    .line 23
    move-wide v7, p2

    .line 24
    goto :goto_1

    .line 25
    :cond_2
    move-wide v7, p6

    .line 26
    :goto_1
    sget-object p2, Lw0/q0;->a:Lz0/E1;

    .line 27
    .line 28
    move-object/from16 p3, p8

    .line 29
    .line 30
    invoke-interface {p3, p2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Lw0/o0;

    .line 35
    .line 36
    invoke-static {p2}, Lw0/C;->c(Lw0/o0;)Lw0/B;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    move-wide v1, p0

    .line 41
    invoke-virtual/range {v0 .. v8}, Lw0/B;->a(JJJJ)Lw0/B;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method public static b(FI)Lw0/F;
    .locals 6

    .line 1
    and-int/lit8 p1, p1, 0x1

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    sget p0, Ly0/r;->b:F

    .line 6
    .line 7
    :cond_0
    move v1, p0

    .line 8
    sget v2, Ly0/r;->k:F

    .line 9
    .line 10
    sget v3, Ly0/r;->h:F

    .line 11
    .line 12
    sget v4, Ly0/r;->i:F

    .line 13
    .line 14
    sget v5, Ly0/r;->d:F

    .line 15
    .line 16
    new-instance v0, Lw0/F;

    .line 17
    .line 18
    invoke-direct/range {v0 .. v5}, Lw0/F;-><init>(FFFFF)V

    .line 19
    .line 20
    .line 21
    return-object v0
.end method

.method public static c(Lw0/o0;)Lw0/B;
    .locals 10

    .line 1
    iget-object v0, p0, Lw0/o0;->W:Lw0/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lw0/B;

    .line 6
    .line 7
    sget-object v0, Ly0/r;->a:Ly0/m;

    .line 8
    .line 9
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 10
    .line 11
    .line 12
    move-result-wide v2

    .line 13
    sget-object v0, Ly0/r;->j:Ly0/m;

    .line 14
    .line 15
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v4

    .line 19
    sget-object v0, Ly0/r;->c:Ly0/m;

    .line 20
    .line 21
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 22
    .line 23
    .line 24
    move-result-wide v6

    .line 25
    sget v0, Ly0/r;->e:F

    .line 26
    .line 27
    invoke-static {v6, v7, v0}, LV0/y;->b(JF)J

    .line 28
    .line 29
    .line 30
    move-result-wide v6

    .line 31
    sget-object v0, Ly0/r;->f:Ly0/m;

    .line 32
    .line 33
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 34
    .line 35
    .line 36
    move-result-wide v8

    .line 37
    sget v0, Ly0/r;->g:F

    .line 38
    .line 39
    invoke-static {v8, v9, v0}, LV0/y;->b(JF)J

    .line 40
    .line 41
    .line 42
    move-result-wide v8

    .line 43
    invoke-direct/range {v1 .. v9}, Lw0/B;-><init>(JJJJ)V

    .line 44
    .line 45
    .line 46
    iput-object v1, p0, Lw0/o0;->W:Lw0/B;

    .line 47
    .line 48
    return-object v1

    .line 49
    :cond_0
    return-object v0
.end method

.method public static d(Lw0/o0;)Lw0/B;
    .locals 10

    .line 1
    iget-object v0, p0, Lw0/o0;->Z:Lw0/B;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, Lw0/B;

    .line 6
    .line 7
    sget-wide v2, LV0/y;->h:J

    .line 8
    .line 9
    sget-object v0, Ly0/m;->Primary:Ly0/m;

    .line 10
    .line 11
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 12
    .line 13
    .line 14
    move-result-wide v4

    .line 15
    sget-object v0, Ly0/S;->a:Ly0/m;

    .line 16
    .line 17
    invoke-static {p0, v0}, Lw0/q0;->d(Lw0/o0;Ly0/m;)J

    .line 18
    .line 19
    .line 20
    move-result-wide v6

    .line 21
    sget v0, Ly0/S;->b:F

    .line 22
    .line 23
    invoke-static {v6, v7, v0}, LV0/y;->b(JF)J

    .line 24
    .line 25
    .line 26
    move-result-wide v8

    .line 27
    move-wide v6, v2

    .line 28
    invoke-direct/range {v1 .. v9}, Lw0/B;-><init>(JJJJ)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lw0/o0;->Z:Lw0/B;

    .line 32
    .line 33
    return-object v1

    .line 34
    :cond_0
    return-object v0
.end method
