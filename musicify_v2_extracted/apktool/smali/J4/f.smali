.class public final LJ4/f;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ4/f$a;
    }
.end annotation


# static fields
.field public static final k:Ljava/lang/String;

.field public static final l:Ljava/lang/String;

.field public static final m:Ljava/lang/String;

.field public static final n:Ljava/lang/String;

.field public static final o:Ljava/lang/String;

.field public static final p:Ljava/lang/String;

.field public static final q:Ljava/lang/String;

.field public static final r:Ljava/lang/String;

.field public static final s:Ljava/lang/String;

.field public static final t:Ljava/lang/String;


# instance fields
.field public final a:LJ4/r4;

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:Landroid/net/Uri;

.field public final f:Ljava/lang/CharSequence;

.field public final g:Landroid/os/Bundle;

.field public final h:LYf/a;

.field public final i:Z

.field public final j:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, LC3/d0;->a:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/16 v1, 0x24

    .line 5
    .line 6
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    sput-object v0, LJ4/f;->k:Ljava/lang/String;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    sput-object v0, LJ4/f;->l:Ljava/lang/String;

    .line 18
    .line 19
    const/4 v0, 0x2

    .line 20
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sput-object v0, LJ4/f;->m:Ljava/lang/String;

    .line 25
    .line 26
    const/4 v0, 0x3

    .line 27
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, LJ4/f;->n:Ljava/lang/String;

    .line 32
    .line 33
    const/4 v0, 0x4

    .line 34
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    sput-object v0, LJ4/f;->o:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v0, 0x5

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LJ4/f;->p:Ljava/lang/String;

    .line 46
    .line 47
    const/4 v0, 0x6

    .line 48
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    sput-object v0, LJ4/f;->q:Ljava/lang/String;

    .line 53
    .line 54
    const/4 v0, 0x7

    .line 55
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, LJ4/f;->r:Ljava/lang/String;

    .line 60
    .line 61
    const/16 v0, 0x8

    .line 62
    .line 63
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, LJ4/f;->s:Ljava/lang/String;

    .line 68
    .line 69
    const/16 v0, 0x9

    .line 70
    .line 71
    invoke-static {v0, v1}, Ljava/lang/Integer;->toString(II)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, LJ4/f;->t:Ljava/lang/String;

    .line 76
    .line 77
    return-void
.end method

.method public constructor <init>(LJ4/r4;IIILandroid/net/Uri;Ljava/lang/CharSequence;Landroid/os/Bundle;ZLYf/a;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/f;->a:LJ4/r4;

    .line 5
    .line 6
    iput p2, p0, LJ4/f;->b:I

    .line 7
    .line 8
    iput p3, p0, LJ4/f;->c:I

    .line 9
    .line 10
    iput p4, p0, LJ4/f;->d:I

    .line 11
    .line 12
    iput-object p5, p0, LJ4/f;->e:Landroid/net/Uri;

    .line 13
    .line 14
    iput-object p6, p0, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 15
    .line 16
    new-instance p1, Landroid/os/Bundle;

    .line 17
    .line 18
    invoke-direct {p1, p7}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, LJ4/f;->g:Landroid/os/Bundle;

    .line 22
    .line 23
    iput-boolean p8, p0, LJ4/f;->i:Z

    .line 24
    .line 25
    iput-object p9, p0, LJ4/f;->h:LYf/a;

    .line 26
    .line 27
    iput-object p10, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 28
    .line 29
    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    const-string v0, "Parameter has incorrect type."

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    :goto_0
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :pswitch_0
    instance-of p0, p1, Lz3/P;

    .line 12
    .line 13
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 14
    .line 15
    .line 16
    return-object p1

    .line 17
    :pswitch_1
    instance-of p0, p1, Lz3/y;

    .line 18
    .line 19
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 20
    .line 21
    .line 22
    return-object p1

    .line 23
    :pswitch_2
    instance-of p0, p1, Lz3/w;

    .line 24
    .line 25
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    return-object p1

    .line 29
    :pswitch_3
    instance-of p0, p1, Lz3/G;

    .line 30
    .line 31
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 32
    .line 33
    .line 34
    return-object p1

    .line 35
    :pswitch_4
    instance-of p0, p1, Ljava/lang/Double;

    .line 36
    .line 37
    if-eqz p0, :cond_1

    .line 38
    .line 39
    check-cast p1, Ljava/lang/Double;

    .line 40
    .line 41
    invoke-virtual {p1}, Ljava/lang/Double;->floatValue()F

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    :cond_1
    instance-of p0, p1, Ljava/lang/Float;

    .line 50
    .line 51
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 52
    .line 53
    .line 54
    return-object p1

    .line 55
    :pswitch_5
    instance-of p0, p1, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 58
    .line 59
    .line 60
    return-object p1

    .line 61
    :pswitch_6
    instance-of p0, p1, Ljava/lang/Integer;

    .line 62
    .line 63
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 64
    .line 65
    .line 66
    return-object p1

    .line 67
    :pswitch_7
    instance-of p0, p1, Ljava/lang/Integer;

    .line 68
    .line 69
    if-eqz p0, :cond_2

    .line 70
    .line 71
    check-cast p1, Ljava/lang/Integer;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Integer;->longValue()J

    .line 74
    .line 75
    .line 76
    move-result-wide p0

    .line 77
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    :cond_2
    instance-of p0, p1, Ljava/lang/Long;

    .line 82
    .line 83
    invoke-static {v0, p0}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 84
    .line 85
    .line 86
    return-object p1

    .line 87
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static c(ILjava/util/List;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_1

    .line 8
    .line 9
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, LJ4/f;

    .line 14
    .line 15
    iget-object v2, v2, LJ4/f;->h:LYf/a;

    .line 16
    .line 17
    invoke-virtual {v2, v0}, LYf/a;->a(I)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    if-ne v2, p0, :cond_0

    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    return p0

    .line 25
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    return v0
.end method

.method public static d(LJ4/r4;)LJ4/f;
    .locals 5

    .line 1
    const-string v0, "androidx.media3.session.PLAYER_COMMAND_"

    .line 2
    .line 3
    iget-object v1, p0, LJ4/r4;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v2, 0x0

    .line 10
    const/16 v3, 0x9

    .line 11
    .line 12
    const-string v4, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER"

    .line 13
    .line 14
    iget-object p0, p0, LJ4/r4;->c:Landroid/os/Bundle;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    const/16 v0, 0x27

    .line 19
    .line 20
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    invoke-static {v0}, LJ4/f;->m(I)I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    invoke-static {v1, v3, p0, v4}, LJ4/f;->l(IILandroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    new-instance v1, LJ4/f$a;

    .line 37
    .line 38
    invoke-direct {v1, v2}, LJ4/f$a;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iget-object v3, v1, LJ4/f$a;->b:LJ4/r4;

    .line 42
    .line 43
    if-nez v3, :cond_0

    .line 44
    .line 45
    const/4 v2, 0x1

    .line 46
    :cond_0
    const-string v3, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set."

    .line 47
    .line 48
    invoke-static {v3, v2}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 49
    .line 50
    .line 51
    iput v0, v1, LJ4/f$a;->c:I

    .line 52
    .line 53
    invoke-static {v0}, LJ4/f;->m(I)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    invoke-static {v0, p0}, LJ4/f;->a(ILjava/lang/Object;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    iput-object p0, v1, LJ4/f$a;->j:Ljava/lang/Object;

    .line 62
    .line 63
    invoke-virtual {v1}, LJ4/f$a;->a()LJ4/f;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_1
    const/16 v0, 0x28

    .line 69
    .line 70
    invoke-virtual {v1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    const v1, 0x9c4a

    .line 79
    .line 80
    .line 81
    if-ne v0, v1, :cond_2

    .line 82
    .line 83
    const/4 v1, 0x5

    .line 84
    goto :goto_0

    .line 85
    :cond_2
    move v1, v2

    .line 86
    :goto_0
    invoke-static {v1, v3, p0, v4}, LJ4/f;->l(IILandroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object p0

    .line 90
    new-instance v1, LJ4/f$a;

    .line 91
    .line 92
    invoke-direct {v1, v2}, LJ4/f$a;-><init>(I)V

    .line 93
    .line 94
    .line 95
    new-instance v2, LJ4/r4;

    .line 96
    .line 97
    invoke-direct {v2, v0}, LJ4/r4;-><init>(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {v1, v2, p0}, LJ4/f$a;->e(LJ4/r4;Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1}, LJ4/f$a;->a()LJ4/f;

    .line 104
    .line 105
    .line 106
    move-result-object p0

    .line 107
    return-object p0
.end method

.method public static g(Ljava/util/List;LJ4/s4;Lz3/F$a;)LUf/l0;
    .locals 18

    .line 1
    new-instance v0, LUf/E$a;

    .line 2
    .line 3
    invoke-direct {v0}, LUf/E$a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    invoke-interface/range {p0 .. p0}, Ljava/util/List;->size()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-ge v1, v2, :cond_5

    .line 12
    .line 13
    move-object/from16 v2, p0

    .line 14
    .line 15
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, LJ4/f;

    .line 20
    .line 21
    iget-object v4, v3, LJ4/f;->a:LJ4/r4;

    .line 22
    .line 23
    if-eqz v4, :cond_1

    .line 24
    .line 25
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-object/from16 v5, p1

    .line 29
    .line 30
    iget-object v6, v5, LJ4/s4;->a:LUf/L;

    .line 31
    .line 32
    invoke-virtual {v6, v4}, LUf/C;->contains(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-nez v4, :cond_0

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_0
    move-object/from16 v4, p2

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    move-object/from16 v5, p1

    .line 43
    .line 44
    :goto_1
    const/4 v4, -0x1

    .line 45
    iget v6, v3, LJ4/f;->b:I

    .line 46
    .line 47
    if-eq v6, v4, :cond_2

    .line 48
    .line 49
    move-object/from16 v4, p2

    .line 50
    .line 51
    invoke-virtual {v4, v6}, Lz3/F$a;->a(I)Z

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-eqz v6, :cond_3

    .line 56
    .line 57
    :goto_2
    invoke-virtual {v0, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 58
    .line 59
    .line 60
    goto :goto_4

    .line 61
    :cond_2
    move-object/from16 v4, p2

    .line 62
    .line 63
    :cond_3
    iget-boolean v6, v3, LJ4/f;->i:Z

    .line 64
    .line 65
    if-nez v6, :cond_4

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_4
    new-instance v7, LJ4/f;

    .line 69
    .line 70
    new-instance v14, Landroid/os/Bundle;

    .line 71
    .line 72
    iget-object v6, v3, LJ4/f;->g:Landroid/os/Bundle;

    .line 73
    .line 74
    invoke-direct {v14, v6}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 75
    .line 76
    .line 77
    iget-object v6, v3, LJ4/f;->h:LYf/a;

    .line 78
    .line 79
    iget-object v8, v3, LJ4/f;->j:Ljava/lang/Object;

    .line 80
    .line 81
    move-object/from16 v17, v8

    .line 82
    .line 83
    iget-object v8, v3, LJ4/f;->a:LJ4/r4;

    .line 84
    .line 85
    iget v9, v3, LJ4/f;->b:I

    .line 86
    .line 87
    iget v10, v3, LJ4/f;->c:I

    .line 88
    .line 89
    iget v11, v3, LJ4/f;->d:I

    .line 90
    .line 91
    iget-object v12, v3, LJ4/f;->e:Landroid/net/Uri;

    .line 92
    .line 93
    iget-object v13, v3, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 94
    .line 95
    const/4 v15, 0x0

    .line 96
    move-object/from16 v16, v6

    .line 97
    .line 98
    invoke-direct/range {v7 .. v17}, LJ4/f;-><init>(LJ4/r4;IIILandroid/net/Uri;Ljava/lang/CharSequence;Landroid/os/Bundle;ZLYf/a;Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    move-object v3, v7

    .line 102
    :goto_3
    invoke-virtual {v0, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 103
    .line 104
    .line 105
    :goto_4
    add-int/lit8 v1, v1, 0x1

    .line 106
    .line 107
    goto :goto_0

    .line 108
    :cond_5
    invoke-virtual {v0}, LUf/E$a;->g()LUf/l0;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    return-object v0
.end method

.method public static i(ILandroid/os/Bundle;)LJ4/f;
    .locals 14

    .line 1
    sget-object v0, LJ4/f;->k:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-static {v0}, LJ4/r4;->a(Landroid/os/Bundle;)LJ4/r4;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :goto_0
    sget-object v1, LJ4/f;->l:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v2, -0x1

    .line 18
    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    sget-object v3, LJ4/f;->m:Ljava/lang/String;

    .line 23
    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-virtual {p1, v3, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    sget-object v5, LJ4/f;->n:Ljava/lang/String;

    .line 30
    .line 31
    const-string v6, ""

    .line 32
    .line 33
    invoke-virtual {p1, v5, v6}, Landroid/os/Bundle;->getCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    sget-object v6, LJ4/f;->o:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {p1, v6}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-static {v6}, LC3/d0;->n(Landroid/os/Bundle;)Landroid/os/Bundle;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    const/4 v7, 0x3

    .line 48
    const/4 v8, 0x1

    .line 49
    if-lt p0, v7, :cond_2

    .line 50
    .line 51
    sget-object v7, LJ4/f;->p:Ljava/lang/String;

    .line 52
    .line 53
    invoke-virtual {p1, v7, v8}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 54
    .line 55
    .line 56
    move-result v7

    .line 57
    if-eqz v7, :cond_1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_1
    move v7, v4

    .line 61
    goto :goto_2

    .line 62
    :cond_2
    :goto_1
    move v7, v8

    .line 63
    :goto_2
    sget-object v9, LJ4/f;->q:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {p1, v9}, Landroid/os/Bundle;->getParcelable(Ljava/lang/String;)Landroid/os/Parcelable;

    .line 66
    .line 67
    .line 68
    move-result-object v9

    .line 69
    check-cast v9, Landroid/net/Uri;

    .line 70
    .line 71
    sget-object v10, LJ4/f;->r:Ljava/lang/String;

    .line 72
    .line 73
    invoke-virtual {p1, v10, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    sget-object v11, LJ4/f;->s:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p1, v11}, Landroid/os/BaseBundle;->getIntArray(Ljava/lang/String;)[I

    .line 80
    .line 81
    .line 82
    move-result-object v11

    .line 83
    new-instance v12, LJ4/f$a;

    .line 84
    .line 85
    invoke-direct {v12, v10, v3}, LJ4/f$a;-><init>(II)V

    .line 86
    .line 87
    .line 88
    sget-object v3, LJ4/f;->t:Ljava/lang/String;

    .line 89
    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    const v10, 0x9c4a

    .line 93
    .line 94
    .line 95
    iget v13, v0, LJ4/r4;->a:I

    .line 96
    .line 97
    if-ne v13, v10, :cond_3

    .line 98
    .line 99
    const/4 v10, 0x5

    .line 100
    goto :goto_3

    .line 101
    :cond_3
    move v10, v4

    .line 102
    :goto_3
    invoke-static {v10, p0, p1, v3}, LJ4/f;->l(IILandroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v10

    .line 106
    invoke-virtual {v12, v0, v10}, LJ4/f$a;->e(LJ4/r4;Ljava/lang/Object;)V

    .line 107
    .line 108
    .line 109
    :cond_4
    if-eq v1, v2, :cond_6

    .line 110
    .line 111
    invoke-static {v1}, LJ4/f;->m(I)I

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    invoke-static {v0, p0, p1, v3}, LJ4/f;->l(IILandroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;

    .line 116
    .line 117
    .line 118
    move-result-object p0

    .line 119
    iget-object p1, v12, LJ4/f$a;->b:LJ4/r4;

    .line 120
    .line 121
    if-nez p1, :cond_5

    .line 122
    .line 123
    move p1, v8

    .line 124
    goto :goto_4

    .line 125
    :cond_5
    move p1, v4

    .line 126
    :goto_4
    const-string v0, "sessionCommand is already set. Only one of sessionCommand and playerCommand should be set."

    .line 127
    .line 128
    invoke-static {v0, p1}, LF3/m;->m(Ljava/lang/String;Z)V

    .line 129
    .line 130
    .line 131
    iput v1, v12, LJ4/f$a;->c:I

    .line 132
    .line 133
    invoke-static {v1}, LJ4/f;->m(I)I

    .line 134
    .line 135
    .line 136
    move-result p1

    .line 137
    invoke-static {p1, p0}, LJ4/f;->a(ILjava/lang/Object;)Ljava/lang/Object;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    iput-object p0, v12, LJ4/f$a;->j:Ljava/lang/Object;

    .line 142
    .line 143
    :cond_6
    if-eqz v9, :cond_8

    .line 144
    .line 145
    invoke-virtual {v9}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    const-string p1, "content"

    .line 150
    .line 151
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    move-result p0

    .line 155
    if-nez p0, :cond_7

    .line 156
    .line 157
    invoke-virtual {v9}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 158
    .line 159
    .line 160
    move-result-object p0

    .line 161
    const-string p1, "android.resource"

    .line 162
    .line 163
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    .line 165
    .line 166
    move-result p0

    .line 167
    if-eqz p0, :cond_8

    .line 168
    .line 169
    :cond_7
    invoke-virtual {v12, v9}, LJ4/f$a;->b(Landroid/net/Uri;)V

    .line 170
    .line 171
    .line 172
    :cond_8
    iput-object v5, v12, LJ4/f$a;->f:Ljava/lang/CharSequence;

    .line 173
    .line 174
    if-nez v6, :cond_9

    .line 175
    .line 176
    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 177
    .line 178
    :cond_9
    new-instance p0, Landroid/os/Bundle;

    .line 179
    .line 180
    invoke-direct {p0, v6}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 181
    .line 182
    .line 183
    iput-object p0, v12, LJ4/f$a;->g:Landroid/os/Bundle;

    .line 184
    .line 185
    iput-boolean v7, v12, LJ4/f$a;->h:Z

    .line 186
    .line 187
    if-nez v11, :cond_a

    .line 188
    .line 189
    new-array v11, v8, [I

    .line 190
    .line 191
    const/4 p0, 0x6

    .line 192
    aput p0, v11, v4

    .line 193
    .line 194
    :cond_a
    array-length p0, v11

    .line 195
    if-eqz p0, :cond_b

    .line 196
    .line 197
    move v4, v8

    .line 198
    :cond_b
    invoke-static {v4}, LF3/m;->n(Z)V

    .line 199
    .line 200
    .line 201
    sget-object p0, LYf/a;->c:LYf/a;

    .line 202
    .line 203
    array-length p0, v11

    .line 204
    if-nez p0, :cond_c

    .line 205
    .line 206
    sget-object p0, LYf/a;->c:LYf/a;

    .line 207
    .line 208
    goto :goto_5

    .line 209
    :cond_c
    new-instance p0, LYf/a;

    .line 210
    .line 211
    array-length p1, v11

    .line 212
    invoke-static {v11, p1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    invoke-direct {p0, p1}, LYf/a;-><init>([I)V

    .line 217
    .line 218
    .line 219
    :goto_5
    iput-object p0, v12, LJ4/f$a;->i:LYf/a;

    .line 220
    .line 221
    invoke-virtual {v12}, LJ4/f$a;->a()LJ4/f;

    .line 222
    .line 223
    .line 224
    move-result-object p0

    .line 225
    return-object p0
.end method

.method public static j(Ljava/util/List;ZZI)LUf/l0;
    .locals 14

    .line 1
    move/from16 v0, p3

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v2

    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    sget-object p0, LUf/E;->b:LUf/E$b;

    .line 11
    .line 12
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    const/4 v2, -0x1

    .line 16
    const/4 v3, 0x0

    .line 17
    move v5, v2

    .line 18
    move v6, v5

    .line 19
    move v4, v3

    .line 20
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 21
    .line 22
    .line 23
    move-result v7

    .line 24
    const/4 v8, 0x3

    .line 25
    const/4 v9, 0x2

    .line 26
    const/4 v10, 0x6

    .line 27
    if-ge v4, v7, :cond_6

    .line 28
    .line 29
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    check-cast v7, LJ4/f;

    .line 34
    .line 35
    iget-boolean v11, v7, LJ4/f;->i:Z

    .line 36
    .line 37
    if-eqz v11, :cond_5

    .line 38
    .line 39
    invoke-virtual {v7}, LJ4/f;->b()Z

    .line 40
    .line 41
    .line 42
    move-result v11

    .line 43
    if-nez v11, :cond_1

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_1
    move v11, v3

    .line 47
    :goto_1
    iget-object v12, v7, LJ4/f;->h:LYf/a;

    .line 48
    .line 49
    iget v13, v12, LYf/a;->b:I

    .line 50
    .line 51
    if-ge v11, v13, :cond_5

    .line 52
    .line 53
    invoke-virtual {v12, v11}, LYf/a;->a(I)I

    .line 54
    .line 55
    .line 56
    move-result v12

    .line 57
    if-ne v12, v10, :cond_2

    .line 58
    .line 59
    goto :goto_2

    .line 60
    :cond_2
    if-eqz p1, :cond_3

    .line 61
    .line 62
    if-ne v5, v2, :cond_3

    .line 63
    .line 64
    if-ne v12, v9, :cond_3

    .line 65
    .line 66
    move v5, v4

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    if-eqz p2, :cond_4

    .line 69
    .line 70
    if-ne v6, v2, :cond_4

    .line 71
    .line 72
    if-ne v12, v8, :cond_4

    .line 73
    .line 74
    move v6, v4

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    add-int/2addr v11, v1

    .line 77
    goto :goto_1

    .line 78
    :cond_5
    :goto_2
    add-int/2addr v4, v1

    .line 79
    goto :goto_0

    .line 80
    :cond_6
    sget-object v4, LUf/E;->b:LUf/E$b;

    .line 81
    .line 82
    new-instance v4, LUf/E$a;

    .line 83
    .line 84
    invoke-direct {v4}, LUf/E$a;-><init>()V

    .line 85
    .line 86
    .line 87
    if-eq v5, v2, :cond_7

    .line 88
    .line 89
    invoke-interface {p0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    check-cast v7, LJ4/f;

    .line 94
    .line 95
    invoke-virtual {v7, v9, v0}, LJ4/f;->e(II)LJ4/f;

    .line 96
    .line 97
    .line 98
    move-result-object v7

    .line 99
    invoke-virtual {v4, v7}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 100
    .line 101
    .line 102
    :cond_7
    if-eq v6, v2, :cond_8

    .line 103
    .line 104
    invoke-interface {p0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v7

    .line 108
    check-cast v7, LJ4/f;

    .line 109
    .line 110
    invoke-virtual {v7, v8, v0}, LJ4/f;->e(II)LJ4/f;

    .line 111
    .line 112
    .line 113
    move-result-object v7

    .line 114
    invoke-virtual {v4, v7}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    :cond_8
    move v7, v3

    .line 118
    :goto_3
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 119
    .line 120
    .line 121
    move-result v8

    .line 122
    if-ge v7, v8, :cond_e

    .line 123
    .line 124
    invoke-interface {p0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v8

    .line 128
    check-cast v8, LJ4/f;

    .line 129
    .line 130
    iget-boolean v9, v8, LJ4/f;->i:Z

    .line 131
    .line 132
    if-eqz v9, :cond_d

    .line 133
    .line 134
    invoke-virtual {v8}, LJ4/f;->b()Z

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    if-nez v9, :cond_9

    .line 139
    .line 140
    goto :goto_7

    .line 141
    :cond_9
    if-eq v7, v5, :cond_d

    .line 142
    .line 143
    if-eq v7, v6, :cond_d

    .line 144
    .line 145
    move v9, v3

    .line 146
    :goto_4
    iget-object v11, v8, LJ4/f;->h:LYf/a;

    .line 147
    .line 148
    iget v12, v11, LYf/a;->b:I

    .line 149
    .line 150
    if-ge v9, v12, :cond_b

    .line 151
    .line 152
    iget-object v11, v11, LYf/a;->a:[I

    .line 153
    .line 154
    aget v11, v11, v9

    .line 155
    .line 156
    if-ne v11, v10, :cond_a

    .line 157
    .line 158
    goto :goto_5

    .line 159
    :cond_a
    add-int/2addr v9, v1

    .line 160
    goto :goto_4

    .line 161
    :cond_b
    move v9, v2

    .line 162
    :goto_5
    if-ltz v9, :cond_c

    .line 163
    .line 164
    move v9, v1

    .line 165
    goto :goto_6

    .line 166
    :cond_c
    move v9, v3

    .line 167
    :goto_6
    if-eqz v9, :cond_d

    .line 168
    .line 169
    invoke-virtual {v8, v10, v0}, LJ4/f;->e(II)LJ4/f;

    .line 170
    .line 171
    .line 172
    move-result-object v8

    .line 173
    invoke-virtual {v4, v8}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    :cond_d
    :goto_7
    add-int/2addr v7, v1

    .line 177
    goto :goto_3

    .line 178
    :cond_e
    invoke-virtual {v4}, LUf/E$a;->g()LUf/l0;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    return-object p0
.end method

.method public static k(Ljava/util/List;Lz3/F$a;Landroid/os/Bundle;)LUf/l0;
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    sget-object p0, LUf/E;->b:LUf/E$b;

    .line 9
    .line 10
    sget-object p0, LUf/l0;->e:LUf/l0;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    const/4 v1, 0x7

    .line 14
    const/4 v2, 0x6

    .line 15
    filled-new-array {v1, v2}, [I

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v3, p1, Lz3/F$a;->a:Lz3/q;

    .line 20
    .line 21
    invoke-virtual {v3, v1}, Lz3/q;->a([I)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/16 v3, 0x9

    .line 26
    .line 27
    const/16 v4, 0x8

    .line 28
    .line 29
    filled-new-array {v3, v4}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iget-object p1, p1, Lz3/F$a;->a:Lz3/q;

    .line 34
    .line 35
    invoke-virtual {p1, v3}, Lz3/q;->a([I)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const-string v3, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_PREVIOUS"

    .line 40
    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-virtual {p2, v3, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    const-string v5, "android.media.playback.ALWAYS_RESERVE_SPACE_FOR.ACTION_SKIP_TO_NEXT"

    .line 47
    .line 48
    invoke-virtual {p2, v5, v4}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    const/4 v5, -0x1

    .line 53
    if-nez v1, :cond_2

    .line 54
    .line 55
    if-eqz v3, :cond_1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_1
    move v1, v4

    .line 59
    goto :goto_1

    .line 60
    :cond_2
    :goto_0
    move v1, v5

    .line 61
    :goto_1
    if-nez p1, :cond_5

    .line 62
    .line 63
    if-eqz p2, :cond_3

    .line 64
    .line 65
    goto :goto_2

    .line 66
    :cond_3
    if-nez v1, :cond_4

    .line 67
    .line 68
    move p1, v0

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    move p1, v4

    .line 71
    goto :goto_3

    .line 72
    :cond_5
    :goto_2
    move p1, v5

    .line 73
    :goto_3
    sget-object p2, LUf/E;->b:LUf/E$b;

    .line 74
    .line 75
    new-instance p2, LUf/E$a;

    .line 76
    .line 77
    invoke-direct {p2}, LUf/E$a;-><init>()V

    .line 78
    .line 79
    .line 80
    :goto_4
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    if-ge v4, v3, :cond_9

    .line 85
    .line 86
    invoke-interface {p0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    check-cast v3, LJ4/f;

    .line 91
    .line 92
    const/4 v6, 0x3

    .line 93
    if-ne v4, v1, :cond_7

    .line 94
    .line 95
    const/4 v7, 0x2

    .line 96
    if-ne p1, v5, :cond_6

    .line 97
    .line 98
    new-instance v6, LYf/a;

    .line 99
    .line 100
    filled-new-array {v7, v2}, [I

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    invoke-direct {v6, v7}, LYf/a;-><init>([I)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v3, v6}, LJ4/f;->f(LYf/a;)LJ4/f;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    invoke-virtual {p2, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    goto :goto_5

    .line 115
    :cond_6
    new-instance v8, LYf/a;

    .line 116
    .line 117
    filled-new-array {v7, v6, v2}, [I

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    invoke-direct {v8, v6}, LYf/a;-><init>([I)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v3, v8}, LJ4/f;->f(LYf/a;)LJ4/f;

    .line 125
    .line 126
    .line 127
    move-result-object v3

    .line 128
    invoke-virtual {p2, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    goto :goto_5

    .line 132
    :cond_7
    if-ne v4, p1, :cond_8

    .line 133
    .line 134
    new-instance v7, LYf/a;

    .line 135
    .line 136
    filled-new-array {v6, v2}, [I

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-direct {v7, v6}, LYf/a;-><init>([I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v3, v7}, LJ4/f;->f(LYf/a;)LJ4/f;

    .line 144
    .line 145
    .line 146
    move-result-object v3

    .line 147
    invoke-virtual {p2, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 148
    .line 149
    .line 150
    goto :goto_5

    .line 151
    :cond_8
    new-instance v6, LYf/a;

    .line 152
    .line 153
    filled-new-array {v2}, [I

    .line 154
    .line 155
    .line 156
    move-result-object v7

    .line 157
    invoke-direct {v6, v7}, LYf/a;-><init>([I)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v3, v6}, LJ4/f;->f(LYf/a;)LJ4/f;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {p2, v3}, LUf/C$a;->c(Ljava/lang/Object;)V

    .line 165
    .line 166
    .line 167
    :goto_5
    add-int/2addr v4, v0

    .line 168
    goto :goto_4

    .line 169
    :cond_9
    invoke-virtual {p2}, LUf/E$a;->g()LUf/l0;

    .line 170
    .line 171
    .line 172
    move-result-object p0

    .line 173
    return-object p0
.end method

.method public static l(IILandroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;
    .locals 2

    .line 1
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return-object v1

    .line 9
    :cond_0
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    return-object v1

    .line 13
    :pswitch_0
    invoke-virtual {p2, p3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    invoke-static {p0}, Lz3/P;->b(Landroid/os/Bundle;)Lz3/P;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_1
    invoke-virtual {p2, p3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    .line 31
    .line 32
    invoke-static {p1, p0}, Lz3/y;->b(ILandroid/os/Bundle;)Lz3/y;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_2
    invoke-virtual {p2, p3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    invoke-static {p1, p0}, Lz3/w;->b(ILandroid/os/Bundle;)Lz3/w;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    return-object p0

    .line 49
    :pswitch_3
    invoke-virtual {p2, p3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    .line 55
    .line 56
    invoke-static {p0}, Lz3/G;->a(Landroid/os/Bundle;)Lz3/G;

    .line 57
    .line 58
    .line 59
    move-result-object p0

    .line 60
    return-object p0

    .line 61
    :pswitch_4
    invoke-virtual {p2, p3}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    .line 62
    .line 63
    .line 64
    move-result p0

    .line 65
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    return-object p0

    .line 70
    :pswitch_5
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :pswitch_6
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    return-object p0

    .line 88
    :pswitch_7
    invoke-virtual {p2, p3}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    .line 89
    .line 90
    .line 91
    move-result-wide p0

    .line 92
    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 93
    .line 94
    .line 95
    move-result-object p0

    .line 96
    return-object p0

    .line 97
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static m(I)I
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p0, v0, :cond_6

    .line 3
    .line 4
    const/4 v1, 0x5

    .line 5
    if-eq p0, v1, :cond_5

    .line 6
    .line 7
    const/16 v0, 0xa

    .line 8
    .line 9
    if-eq p0, v0, :cond_4

    .line 10
    .line 11
    const/16 v0, 0x13

    .line 12
    .line 13
    if-eq p0, v0, :cond_3

    .line 14
    .line 15
    const/16 v0, 0x18

    .line 16
    .line 17
    if-eq p0, v0, :cond_2

    .line 18
    .line 19
    const/16 v0, 0x1d

    .line 20
    .line 21
    if-eq p0, v0, :cond_1

    .line 22
    .line 23
    const/16 v0, 0x1f

    .line 24
    .line 25
    if-eq p0, v0, :cond_0

    .line 26
    .line 27
    packed-switch p0, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    return p0

    .line 32
    :cond_0
    const/4 p0, 0x6

    .line 33
    return p0

    .line 34
    :cond_1
    const/16 p0, 0x8

    .line 35
    .line 36
    return p0

    .line 37
    :cond_2
    :pswitch_0
    const/4 p0, 0x4

    .line 38
    return p0

    .line 39
    :cond_3
    const/4 p0, 0x7

    .line 40
    return p0

    .line 41
    :cond_4
    :pswitch_1
    const/4 p0, 0x2

    .line 42
    return p0

    .line 43
    :cond_5
    return v0

    .line 44
    :cond_6
    :pswitch_2
    const/4 p0, 0x3

    .line 45
    return p0

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_0
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static n(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "androidx.media3.session.PLAYER_COMMAND_"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    const-string v0, "androidx.media3.session.SESSION_COMMAND_"

    .line 10
    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p0, 0x0

    .line 19
    return p0

    .line 20
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 21
    return p0
.end method


# virtual methods
.method public final b()Z
    .locals 4

    .line 1
    iget-object v0, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget-object v3, p0, LJ4/f;->a:LJ4/r4;

    .line 6
    .line 7
    if-eqz v3, :cond_3

    .line 8
    .line 9
    iget p0, v3, LJ4/r4;->a:I

    .line 10
    .line 11
    if-eqz p0, :cond_2

    .line 12
    .line 13
    const v3, 0x9c4a

    .line 14
    .line 15
    .line 16
    if-eq p0, v3, :cond_0

    .line 17
    .line 18
    return v2

    .line 19
    :cond_0
    if-eqz v0, :cond_1

    .line 20
    .line 21
    return v1

    .line 22
    :cond_1
    return v2

    .line 23
    :cond_2
    return v1

    .line 24
    :cond_3
    const/16 v3, 0x13

    .line 25
    .line 26
    iget p0, p0, LJ4/f;->b:I

    .line 27
    .line 28
    if-eq p0, v3, :cond_5

    .line 29
    .line 30
    const/16 v3, 0x18

    .line 31
    .line 32
    if-eq p0, v3, :cond_4

    .line 33
    .line 34
    const/16 v3, 0x1d

    .line 35
    .line 36
    if-eq p0, v3, :cond_5

    .line 37
    .line 38
    const/16 v3, 0x1f

    .line 39
    .line 40
    if-eq p0, v3, :cond_5

    .line 41
    .line 42
    packed-switch p0, :pswitch_data_0

    .line 43
    .line 44
    .line 45
    return v2

    .line 46
    :cond_4
    :pswitch_0
    return v1

    .line 47
    :cond_5
    :pswitch_1
    if-eqz v0, :cond_6

    .line 48
    .line 49
    return v1

    .line 50
    :cond_6
    return v2

    .line 51
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public final e(II)LJ4/f;
    .locals 13

    .line 1
    iget-object v0, p0, LJ4/f;->a:LJ4/r4;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v1, v0, LJ4/r4;->a:I

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    new-instance p2, LYf/a;

    .line 10
    .line 11
    filled-new-array {p1}, [I

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    invoke-direct {p2, p1}, LYf/a;-><init>([I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, LJ4/f;->f(LYf/a;)LJ4/f;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_0
    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 24
    .line 25
    iget-object v2, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 26
    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    new-instance v1, Landroid/os/Bundle;

    .line 30
    .line 31
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    .line 32
    .line 33
    .line 34
    const-string v2, "androidx.media3.session.CUSTOM_COMMAND_PARAMETER"

    .line 35
    .line 36
    invoke-virtual {p0, v2, p2, v1}, LJ4/f;->p(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 37
    .line 38
    .line 39
    :cond_1
    if-eqz v0, :cond_2

    .line 40
    .line 41
    new-instance p2, Ljava/lang/StringBuilder;

    .line 42
    .line 43
    const-string v2, "androidx.media3.session.SESSION_COMMAND_"

    .line 44
    .line 45
    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget v0, v0, LJ4/r4;->a:I

    .line 49
    .line 50
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    new-instance p2, Ljava/lang/StringBuilder;

    .line 59
    .line 60
    const-string v0, "androidx.media3.session.PLAYER_COMMAND_"

    .line 61
    .line 62
    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    iget v0, p0, LJ4/f;->b:I

    .line 66
    .line 67
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    :goto_0
    new-instance v3, LJ4/r4;

    .line 75
    .line 76
    invoke-direct {v3, p2, v1}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 77
    .line 78
    .line 79
    new-instance v2, LJ4/f;

    .line 80
    .line 81
    new-instance v11, LYf/a;

    .line 82
    .line 83
    filled-new-array {p1}, [I

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    invoke-direct {v11, p1}, LYf/a;-><init>([I)V

    .line 88
    .line 89
    .line 90
    iget-object v9, p0, LJ4/f;->g:Landroid/os/Bundle;

    .line 91
    .line 92
    iget-boolean v10, p0, LJ4/f;->i:Z

    .line 93
    .line 94
    const/4 v4, -0x1

    .line 95
    iget v5, p0, LJ4/f;->c:I

    .line 96
    .line 97
    iget v6, p0, LJ4/f;->d:I

    .line 98
    .line 99
    iget-object v7, p0, LJ4/f;->e:Landroid/net/Uri;

    .line 100
    .line 101
    iget-object v8, p0, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 102
    .line 103
    const/4 v12, 0x0

    .line 104
    invoke-direct/range {v2 .. v12}, LJ4/f;-><init>(LJ4/r4;IIILandroid/net/Uri;Ljava/lang/CharSequence;Landroid/os/Bundle;ZLYf/a;Ljava/lang/Object;)V

    .line 105
    .line 106
    .line 107
    return-object v2
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LJ4/f;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, LJ4/f;

    .line 12
    .line 13
    iget-object v1, p1, LJ4/f;->a:LJ4/r4;

    .line 14
    .line 15
    iget-object v3, p0, LJ4/f;->a:LJ4/r4;

    .line 16
    .line 17
    invoke-static {v3, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 22
    .line 23
    iget v1, p0, LJ4/f;->b:I

    .line 24
    .line 25
    iget v3, p1, LJ4/f;->b:I

    .line 26
    .line 27
    if-ne v1, v3, :cond_2

    .line 28
    .line 29
    iget v1, p0, LJ4/f;->c:I

    .line 30
    .line 31
    iget v3, p1, LJ4/f;->c:I

    .line 32
    .line 33
    if-ne v1, v3, :cond_2

    .line 34
    .line 35
    iget v1, p0, LJ4/f;->d:I

    .line 36
    .line 37
    iget v3, p1, LJ4/f;->d:I

    .line 38
    .line 39
    if-ne v1, v3, :cond_2

    .line 40
    .line 41
    iget-object v1, p0, LJ4/f;->e:Landroid/net/Uri;

    .line 42
    .line 43
    iget-object v3, p1, LJ4/f;->e:Landroid/net/Uri;

    .line 44
    .line 45
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_2

    .line 50
    .line 51
    iget-object v1, p0, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 52
    .line 53
    iget-object v3, p1, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 54
    .line 55
    invoke-static {v1, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 60
    .line 61
    iget-boolean v1, p0, LJ4/f;->i:Z

    .line 62
    .line 63
    iget-boolean v3, p1, LJ4/f;->i:Z

    .line 64
    .line 65
    if-ne v1, v3, :cond_2

    .line 66
    .line 67
    iget-object v1, p0, LJ4/f;->h:LYf/a;

    .line 68
    .line 69
    iget-object v3, p1, LJ4/f;->h:LYf/a;

    .line 70
    .line 71
    invoke-virtual {v1, v3}, LYf/a;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    iget-object p0, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 78
    .line 79
    iget-object p1, p1, LJ4/f;->j:Ljava/lang/Object;

    .line 80
    .line 81
    invoke-static {p0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    if-eqz p0, :cond_2

    .line 86
    .line 87
    return v0

    .line 88
    :cond_2
    return v2
.end method

.method public final f(LYf/a;)LJ4/f;
    .locals 12

    .line 1
    iget-object v0, p0, LJ4/f;->h:LYf/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, LYf/a;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v1, LJ4/f;

    .line 11
    .line 12
    new-instance v8, Landroid/os/Bundle;

    .line 13
    .line 14
    iget-object v0, p0, LJ4/f;->g:Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-direct {v8, v0}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    iget-object v6, p0, LJ4/f;->e:Landroid/net/Uri;

    .line 20
    .line 21
    iget-object v7, p0, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 22
    .line 23
    iget-object v2, p0, LJ4/f;->a:LJ4/r4;

    .line 24
    .line 25
    iget v3, p0, LJ4/f;->b:I

    .line 26
    .line 27
    iget v4, p0, LJ4/f;->c:I

    .line 28
    .line 29
    iget v5, p0, LJ4/f;->d:I

    .line 30
    .line 31
    iget-boolean v9, p0, LJ4/f;->i:Z

    .line 32
    .line 33
    iget-object v11, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 34
    .line 35
    move-object v10, p1

    .line 36
    invoke-direct/range {v1 .. v11}, LJ4/f;-><init>(LJ4/r4;IIILandroid/net/Uri;Ljava/lang/CharSequence;Landroid/os/Bundle;ZLYf/a;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-object v1
.end method

.method public final h(Lz3/F;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, LJ4/f;->i:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    const/16 v0, 0x13

    .line 8
    .line 9
    iget-object v1, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 10
    .line 11
    iget p0, p0, LJ4/f;->b:I

    .line 12
    .line 13
    if-eq p0, v0, :cond_8

    .line 14
    .line 15
    const/16 v0, 0x18

    .line 16
    .line 17
    if-eq p0, v0, :cond_5

    .line 18
    .line 19
    const/16 v0, 0x1d

    .line 20
    .line 21
    if-eq p0, v0, :cond_4

    .line 22
    .line 23
    const/16 v0, 0x1f

    .line 24
    .line 25
    if-eq p0, v0, :cond_3

    .line 26
    .line 27
    packed-switch p0, :pswitch_data_0

    .line 28
    .line 29
    .line 30
    goto/16 :goto_0

    .line 31
    .line 32
    :pswitch_0
    if-eqz v1, :cond_9

    .line 33
    .line 34
    check-cast v1, Ljava/lang/Integer;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    invoke-interface {p1, p0}, Lz3/F;->setRepeatMode(I)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :pswitch_1
    if-eqz v1, :cond_1

    .line 45
    .line 46
    check-cast v1, Ljava/lang/Boolean;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    invoke-interface {p1, p0}, Lz3/F;->setShuffleModeEnabled(Z)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    invoke-interface {p1}, Lz3/F;->getShuffleModeEnabled()Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    xor-int/lit8 p0, p0, 0x1

    .line 61
    .line 62
    invoke-interface {p1, p0}, Lz3/F;->setShuffleModeEnabled(Z)V

    .line 63
    .line 64
    .line 65
    return-void

    .line 66
    :pswitch_2
    if-eqz v1, :cond_9

    .line 67
    .line 68
    check-cast v1, Ljava/lang/Float;

    .line 69
    .line 70
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    invoke-interface {p1, p0}, Lz3/F;->j(F)V

    .line 75
    .line 76
    .line 77
    return-void

    .line 78
    :pswitch_3
    invoke-interface {p1}, Lz3/F;->g0()V

    .line 79
    .line 80
    .line 81
    return-void

    .line 82
    :pswitch_4
    invoke-interface {p1}, Lz3/F;->h0()V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :pswitch_5
    if-eqz v1, :cond_9

    .line 87
    .line 88
    check-cast v1, Ljava/lang/Integer;

    .line 89
    .line 90
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 91
    .line 92
    .line 93
    move-result p0

    .line 94
    invoke-interface {p1, p0}, Lz3/F;->seekToDefaultPosition(I)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    :pswitch_6
    invoke-interface {p1}, Lz3/F;->I()V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :pswitch_7
    invoke-interface {p1}, Lz3/F;->y()V

    .line 103
    .line 104
    .line 105
    return-void

    .line 106
    :pswitch_8
    invoke-interface {p1}, Lz3/F;->w()V

    .line 107
    .line 108
    .line 109
    return-void

    .line 110
    :pswitch_9
    invoke-interface {p1}, Lz3/F;->n()V

    .line 111
    .line 112
    .line 113
    return-void

    .line 114
    :pswitch_a
    if-eqz v1, :cond_9

    .line 115
    .line 116
    check-cast v1, Ljava/lang/Long;

    .line 117
    .line 118
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 119
    .line 120
    .line 121
    move-result-wide v0

    .line 122
    invoke-interface {p1, v0, v1}, Lz3/F;->seekTo(J)V

    .line 123
    .line 124
    .line 125
    return-void

    .line 126
    :pswitch_b
    invoke-interface {p1}, Lz3/F;->seekToDefaultPosition()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_c
    invoke-interface {p1}, Lz3/F;->stop()V

    .line 131
    .line 132
    .line 133
    return-void

    .line 134
    :pswitch_d
    invoke-interface {p1}, Lz3/F;->prepare()V

    .line 135
    .line 136
    .line 137
    return-void

    .line 138
    :pswitch_e
    if-eqz v1, :cond_2

    .line 139
    .line 140
    check-cast v1, Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 143
    .line 144
    .line 145
    move-result p0

    .line 146
    invoke-interface {p1, p0}, Lz3/F;->setPlayWhenReady(Z)V

    .line 147
    .line 148
    .line 149
    return-void

    .line 150
    :cond_2
    invoke-interface {p1}, Lz3/F;->getPlayWhenReady()Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    xor-int/lit8 p0, p0, 0x1

    .line 155
    .line 156
    invoke-interface {p1, p0}, Lz3/F;->setPlayWhenReady(Z)V

    .line 157
    .line 158
    .line 159
    return-void

    .line 160
    :cond_3
    if-eqz v1, :cond_9

    .line 161
    .line 162
    check-cast v1, Lz3/w;

    .line 163
    .line 164
    invoke-interface {p1, v1}, Lz3/F;->r(Lz3/w;)V

    .line 165
    .line 166
    .line 167
    return-void

    .line 168
    :cond_4
    if-eqz v1, :cond_9

    .line 169
    .line 170
    check-cast v1, Lz3/P;

    .line 171
    .line 172
    invoke-interface {p1, v1}, Lz3/F;->M(Lz3/P;)V

    .line 173
    .line 174
    .line 175
    return-void

    .line 176
    :cond_5
    if-eqz v1, :cond_6

    .line 177
    .line 178
    check-cast v1, Ljava/lang/Float;

    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    .line 181
    .line 182
    .line 183
    move-result p0

    .line 184
    invoke-interface {p1, p0}, Lz3/F;->setVolume(F)V

    .line 185
    .line 186
    .line 187
    return-void

    .line 188
    :cond_6
    invoke-interface {p1}, Lz3/F;->getVolume()F

    .line 189
    .line 190
    .line 191
    move-result p0

    .line 192
    const/4 v0, 0x0

    .line 193
    cmpl-float p0, p0, v0

    .line 194
    .line 195
    if-nez p0, :cond_7

    .line 196
    .line 197
    invoke-interface {p1}, Lz3/F;->x()V

    .line 198
    .line 199
    .line 200
    return-void

    .line 201
    :cond_7
    invoke-interface {p1}, Lz3/F;->F()V

    .line 202
    .line 203
    .line 204
    return-void

    .line 205
    :cond_8
    if-eqz v1, :cond_9

    .line 206
    .line 207
    check-cast v1, Lz3/y;

    .line 208
    .line 209
    invoke-interface {p1, v1}, Lz3/F;->E(Lz3/y;)V

    .line 210
    .line 211
    .line 212
    :cond_9
    :goto_0
    return-void

    .line 213
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final hashCode()I
    .locals 10

    .line 1
    iget v0, p0, LJ4/f;->b:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v2

    .line 7
    iget v0, p0, LJ4/f;->c:I

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iget v0, p0, LJ4/f;->d:I

    .line 14
    .line 15
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    iget-boolean v0, p0, LJ4/f;->i:Z

    .line 20
    .line 21
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object v6

    .line 25
    iget-object v8, p0, LJ4/f;->h:LYf/a;

    .line 26
    .line 27
    iget-object v9, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 28
    .line 29
    iget-object v1, p0, LJ4/f;->a:LJ4/r4;

    .line 30
    .line 31
    iget-object v5, p0, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 32
    .line 33
    iget-object v7, p0, LJ4/f;->e:Landroid/net/Uri;

    .line 34
    .line 35
    filled-new-array/range {v1 .. v9}, [Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 40
    .line 41
    .line 42
    move-result p0

    .line 43
    return p0
.end method

.method public final o(I)Landroid/os/Bundle;
    .locals 5

    .line 1
    new-instance v0, Landroid/os/Bundle;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LJ4/f;->a:LJ4/r4;

    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v1}, LJ4/r4;->b()Landroid/os/Bundle;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sget-object v2, LJ4/f;->k:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v1, -0x1

    .line 20
    iget v2, p0, LJ4/f;->b:I

    .line 21
    .line 22
    if-eq v2, v1, :cond_1

    .line 23
    .line 24
    sget-object v1, LJ4/f;->l:Ljava/lang/String;

    .line 25
    .line 26
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget v1, p0, LJ4/f;->c:I

    .line 30
    .line 31
    if-eqz v1, :cond_2

    .line 32
    .line 33
    sget-object v2, LJ4/f;->r:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iget v1, p0, LJ4/f;->d:I

    .line 39
    .line 40
    if-eqz v1, :cond_3

    .line 41
    .line 42
    sget-object v2, LJ4/f;->m:Ljava/lang/String;

    .line 43
    .line 44
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 45
    .line 46
    .line 47
    :cond_3
    const-string v1, ""

    .line 48
    .line 49
    iget-object v2, p0, LJ4/f;->f:Ljava/lang/CharSequence;

    .line 50
    .line 51
    if-eq v2, v1, :cond_4

    .line 52
    .line 53
    sget-object v1, LJ4/f;->n:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    .line 56
    .line 57
    .line 58
    :cond_4
    iget-object v1, p0, LJ4/f;->g:Landroid/os/Bundle;

    .line 59
    .line 60
    invoke-virtual {v1}, Landroid/os/BaseBundle;->isEmpty()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_5

    .line 65
    .line 66
    sget-object v2, LJ4/f;->o:Ljava/lang/String;

    .line 67
    .line 68
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 69
    .line 70
    .line 71
    :cond_5
    iget-object v1, p0, LJ4/f;->e:Landroid/net/Uri;

    .line 72
    .line 73
    if-eqz v1, :cond_6

    .line 74
    .line 75
    sget-object v2, LJ4/f;->q:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    .line 78
    .line 79
    .line 80
    :cond_6
    iget-boolean v1, p0, LJ4/f;->i:Z

    .line 81
    .line 82
    if-nez v1, :cond_7

    .line 83
    .line 84
    sget-object v2, LJ4/f;->p:Ljava/lang/String;

    .line 85
    .line 86
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 87
    .line 88
    .line 89
    :cond_7
    iget-object v1, p0, LJ4/f;->h:LYf/a;

    .line 90
    .line 91
    iget v2, v1, LYf/a;->b:I

    .line 92
    .line 93
    const/4 v3, 0x1

    .line 94
    const/4 v4, 0x0

    .line 95
    if-ne v2, v3, :cond_8

    .line 96
    .line 97
    invoke-virtual {v1, v4}, LYf/a;->a(I)I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    const/4 v3, 0x6

    .line 102
    if-eq v2, v3, :cond_9

    .line 103
    .line 104
    :cond_8
    iget v2, v1, LYf/a;->b:I

    .line 105
    .line 106
    iget-object v1, v1, LYf/a;->a:[I

    .line 107
    .line 108
    invoke-static {v1, v4, v2}, Ljava/util/Arrays;->copyOfRange([III)[I

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    sget-object v2, LJ4/f;->s:Ljava/lang/String;

    .line 113
    .line 114
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putIntArray(Ljava/lang/String;[I)V

    .line 115
    .line 116
    .line 117
    :cond_9
    iget-object v1, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 118
    .line 119
    if-eqz v1, :cond_a

    .line 120
    .line 121
    sget-object v1, LJ4/f;->t:Ljava/lang/String;

    .line 122
    .line 123
    invoke-virtual {p0, v1, p1, v0}, LJ4/f;->p(Ljava/lang/String;ILandroid/os/Bundle;)V

    .line 124
    .line 125
    .line 126
    :cond_a
    return-object v0
.end method

.method public final p(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LJ4/f;->a:LJ4/r4;

    .line 3
    .line 4
    if-eqz v1, :cond_1

    .line 5
    .line 6
    const v2, 0x9c4a

    .line 7
    .line 8
    .line 9
    iget v1, v1, LJ4/r4;->a:I

    .line 10
    .line 11
    if-ne v1, v2, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x5

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v1, v0

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget v1, p0, LJ4/f;->b:I

    .line 18
    .line 19
    invoke-static {v1}, LJ4/f;->m(I)I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    :goto_0
    iget-object p0, p0, LJ4/f;->j:Ljava/lang/Object;

    .line 24
    .line 25
    packed-switch v1, :pswitch_data_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :pswitch_0
    check-cast p0, Lz3/P;

    .line 30
    .line 31
    invoke-virtual {p0}, Lz3/P;->c()Landroid/os/Bundle;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p3, p1, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :pswitch_1
    check-cast p0, Lz3/y;

    .line 40
    .line 41
    invoke-virtual {p0, p2}, Lz3/y;->c(I)Landroid/os/Bundle;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    invoke-virtual {p3, p1, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_2
    check-cast p0, Lz3/w;

    .line 50
    .line 51
    invoke-virtual {p0, p2, v0}, Lz3/w;->d(IZ)Landroid/os/Bundle;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {p3, p1, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :pswitch_3
    check-cast p0, Lz3/G;

    .line 60
    .line 61
    invoke-virtual {p0}, Lz3/G;->c()Landroid/os/Bundle;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    invoke-virtual {p3, p1, p0}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :pswitch_4
    check-cast p0, Ljava/lang/Float;

    .line 70
    .line 71
    invoke-virtual {p0}, Ljava/lang/Float;->floatValue()F

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    invoke-virtual {p3, p1, p0}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :pswitch_5
    check-cast p0, Ljava/lang/Boolean;

    .line 80
    .line 81
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    invoke-virtual {p3, p1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    return-void

    .line 89
    :pswitch_6
    check-cast p0, Ljava/lang/Integer;

    .line 90
    .line 91
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-virtual {p3, p1, p0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :pswitch_7
    check-cast p0, Ljava/lang/Long;

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 102
    .line 103
    .line 104
    move-result-wide v0

    .line 105
    invoke-virtual {p3, p1, v0, v1}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
