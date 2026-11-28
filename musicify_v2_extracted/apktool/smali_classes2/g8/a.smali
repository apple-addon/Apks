.class public final Lg8/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final g:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "LD1/n;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:I

.field public final b:J

.field public final c:Z

.field public d:J

.field public e:Ljava/lang/String;

.field public f:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LD1/n;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LD1/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    new-instance v1, LD1/n;

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    invoke-direct {v1, v2}, LD1/n;-><init>(I)V

    .line 11
    .line 12
    .line 13
    filled-new-array {v0, v1}, [LD1/n;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-static {v0}, Lbi/n;->q0([Ljava/lang/Object;)Ljava/util/Set;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lg8/a;->g:Ljava/util/Set;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(IJZJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lg8/a;->a:I

    .line 2
    iput-wide p2, p0, Lg8/a;->b:J

    .line 3
    iput-boolean p4, p0, Lg8/a;->c:Z

    .line 4
    iput-wide p5, p0, Lg8/a;->d:J

    .line 5
    iput-object p7, p0, Lg8/a;->e:Ljava/lang/String;

    .line 6
    invoke-static {p2, p3}, LO1/p;->d(J)Z

    move-result p1

    if-eqz p1, :cond_2

    .line 7
    iget-wide p1, p0, Lg8/a;->d:J

    invoke-static {p1, p2}, LO1/p;->d(J)Z

    move-result p1

    if-nez p1, :cond_1

    iget-wide p1, p0, Lg8/a;->d:J

    .line 8
    sget-wide p3, LO1/p;->c:J

    .line 9
    invoke-static {p1, p2, p3, p4}, LO1/p;->a(JJ)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "leading argument must be SP unit type"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 10
    iput p1, p0, Lg8/a;->f:I

    return-void

    .line 11
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "fontSize argument must be SP unit type"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public constructor <init>(JIIJ)V
    .locals 9

    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    move v5, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :goto_1
    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_1

    .line 12
    sget-wide p5, LO1/p;->c:J

    :cond_1
    move-wide v6, p5

    const/4 v8, 0x0

    move-object v1, p0

    move-wide v3, p1

    move v2, p3

    .line 13
    invoke-direct/range {v1 .. v8}, Lg8/a;-><init>(IJZJLjava/lang/String;)V

    return-void
.end method

.method public static a(Lg8/a;JJI)Lg8/a;
    .locals 9

    .line 1
    and-int/lit8 v0, p5, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lg8/a;->a:I

    .line 6
    .line 7
    :goto_0
    move v2, v0

    .line 8
    goto :goto_1

    .line 9
    :cond_0
    const v0, 0x7f09000f

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :goto_1
    and-int/lit8 v0, p5, 0x2

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-wide p1, p0, Lg8/a;->b:J

    .line 18
    .line 19
    :cond_1
    move-wide v3, p1

    .line 20
    iget-boolean v5, p0, Lg8/a;->c:Z

    .line 21
    .line 22
    and-int/lit8 p1, p5, 0x8

    .line 23
    .line 24
    if-eqz p1, :cond_2

    .line 25
    .line 26
    iget-wide p3, p0, Lg8/a;->d:J

    .line 27
    .line 28
    :cond_2
    move-wide v6, p3

    .line 29
    iget-object v8, p0, Lg8/a;->e:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 32
    .line 33
    .line 34
    new-instance v1, Lg8/a;

    .line 35
    .line 36
    invoke-direct/range {v1 .. v8}, Lg8/a;-><init>(IJZJLjava/lang/String;)V

    .line 37
    .line 38
    .line 39
    return-object v1
.end method


# virtual methods
.method public final b(Landroid/content/Context;)Landroid/graphics/Typeface;
    .locals 3

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/utils/i1;->b:Lcom/apple/android/music/utils/i1;

    .line 7
    .line 8
    new-instance v1, LI/Q;

    .line 9
    .line 10
    const/16 v2, 0x8

    .line 11
    .line 12
    invoke-direct {v1, p0, v2}, LI/Q;-><init>(Ljava/lang/Object;I)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    invoke-static {p1, v0, p0, v1}, Lcom/apple/android/music/utils/i1;->B(Landroid/content/Context;Landroid/util/AttributeSet;Lg8/a;Loi/a;)Landroid/graphics/Typeface;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget p0, p0, Lg8/a;->a:I

    .line 30
    .line 31
    invoke-virtual {p1, p0}, Landroid/content/res/Resources;->getFont(I)Landroid/graphics/Typeface;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string p1, "getFont(...)"

    .line 36
    .line 37
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_0
    return-object v0
.end method

.method public final c(Lz0/n;)Lg8/a;
    .locals 7

    .line 1
    const v0, -0x57b6625

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    const-wide/16 v2, 0x0

    .line 8
    .line 9
    const-wide/16 v4, 0x0

    .line 10
    .line 11
    const/16 v6, 0x1f

    .line 12
    .line 13
    move-object v1, p0

    .line 14
    invoke-static/range {v1 .. v6}, Lg8/a;->a(Lg8/a;JJI)Lg8/a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    sget-object v0, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c:Lz0/J;

    .line 19
    .line 20
    invoke-interface {p1, v0}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Landroid/content/res/Resources;

    .line 25
    .line 26
    const v1, 0x7f0b001c

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getInteger(I)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    iput v0, p0, Lg8/a;->f:I

    .line 34
    .line 35
    invoke-interface {p1}, Lz0/n;->J()V

    .line 36
    .line 37
    .line 38
    return-object p0
.end method

.method public final d(Lz0/n;)Lz1/X;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const v2, 0x2c862028

    .line 6
    .line 7
    .line 8
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 9
    .line 10
    .line 11
    iget v2, v0, Lg8/a;->f:I

    .line 12
    .line 13
    new-instance v3, LD1/n;

    .line 14
    .line 15
    invoke-direct {v3, v2}, LD1/n;-><init>(I)V

    .line 16
    .line 17
    .line 18
    sget-object v2, Lg8/a;->g:Ljava/util/Set;

    .line 19
    .line 20
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eqz v2, :cond_0

    .line 26
    .line 27
    iget v2, v0, Lg8/a;->f:I

    .line 28
    .line 29
    new-instance v4, LD1/n;

    .line 30
    .line 31
    invoke-direct {v4, v2}, LD1/n;-><init>(I)V

    .line 32
    .line 33
    .line 34
    move-object v11, v4

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    move-object v11, v3

    .line 37
    :goto_0
    const v2, 0x3d4f67b3

    .line 38
    .line 39
    .line 40
    invoke-interface {v1, v2}, Lz0/n;->P(I)V

    .line 41
    .line 42
    .line 43
    sget-object v2, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->b:Lz0/E1;

    .line 44
    .line 45
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    check-cast v4, Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {v0, v4}, Lg8/a;->b(Landroid/content/Context;)Landroid/graphics/Typeface;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    invoke-interface {v1}, Lz0/n;->J()V

    .line 56
    .line 57
    .line 58
    invoke-static {v4}, LD1/b;->b(Landroid/graphics/Typeface;)LD1/s;

    .line 59
    .line 60
    .line 61
    move-result-object v12

    .line 62
    invoke-interface {v1, v2}, Lz0/n;->y(Lz0/C;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    check-cast v2, Landroid/content/Context;

    .line 67
    .line 68
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    const v5, 0x7f05001d

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    invoke-static {v2, v3, v0, v3, v4}, Lcom/apple/android/music/utils/i1;->A(Landroid/content/Context;Landroid/util/AttributeSet;Lg8/a;Ljava/lang/Float;Z)F

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    const-wide v3, 0x200000000L

    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    invoke-static {v3, v4, v2}, LO1/q;->p(JF)J

    .line 89
    .line 90
    .line 91
    move-result-wide v14

    .line 92
    iget-wide v2, v0, Lg8/a;->d:J

    .line 93
    .line 94
    iget-object v13, v0, Lg8/a;->e:Ljava/lang/String;

    .line 95
    .line 96
    new-instance v5, Lz1/X;

    .line 97
    .line 98
    const/16 v16, 0x0

    .line 99
    .line 100
    const/16 v17, 0x0

    .line 101
    .line 102
    const-wide/16 v6, 0x0

    .line 103
    .line 104
    iget-wide v8, v0, Lg8/a;->b:J

    .line 105
    .line 106
    const/4 v10, 0x0

    .line 107
    const v20, 0xbdff15

    .line 108
    .line 109
    .line 110
    move-wide/from16 v18, v2

    .line 111
    .line 112
    invoke-direct/range {v5 .. v20}, Lz1/X;-><init>(JJLD1/p;LD1/n;LD1/f;Ljava/lang/String;JIIJI)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v1}, Lz0/n;->J()V

    .line 116
    .line 117
    .line 118
    return-object v5
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lg8/a;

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
    check-cast p1, Lg8/a;

    .line 12
    .line 13
    iget v1, p1, Lg8/a;->a:I

    .line 14
    .line 15
    iget v3, p0, Lg8/a;->a:I

    .line 16
    .line 17
    if-eq v3, v1, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-wide v3, p0, Lg8/a;->b:J

    .line 21
    .line 22
    iget-wide v5, p1, Lg8/a;->b:J

    .line 23
    .line 24
    invoke-static {v3, v4, v5, v6}, LO1/p;->a(JJ)Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 29
    .line 30
    return v2

    .line 31
    :cond_3
    iget-boolean v1, p0, Lg8/a;->c:Z

    .line 32
    .line 33
    iget-boolean v3, p1, Lg8/a;->c:Z

    .line 34
    .line 35
    if-eq v1, v3, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget-wide v3, p0, Lg8/a;->d:J

    .line 39
    .line 40
    iget-wide v5, p1, Lg8/a;->d:J

    .line 41
    .line 42
    invoke-static {v3, v4, v5, v6}, LO1/p;->a(JJ)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-object p0, p0, Lg8/a;->e:Ljava/lang/String;

    .line 50
    .line 51
    iget-object p1, p1, Lg8/a;->e:Ljava/lang/String;

    .line 52
    .line 53
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-nez p0, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    return v0
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget v0, p0, Lg8/a;->a:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 8
    .line 9
    mul-int/2addr v0, v1

    .line 10
    sget-object v2, LO1/p;->b:[LO1/r;

    .line 11
    .line 12
    iget-wide v2, p0, Lg8/a;->b:J

    .line 13
    .line 14
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-boolean v2, p0, Lg8/a;->c:Z

    .line 19
    .line 20
    invoke-static {v0, v1, v2}, LF9/j;->b(IIZ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-wide v2, p0, Lg8/a;->d:J

    .line 25
    .line 26
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object p0, p0, Lg8/a;->e:Ljava/lang/String;

    .line 31
    .line 32
    if-nez p0, :cond_0

    .line 33
    .line 34
    const/4 p0, 0x0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result p0

    .line 40
    :goto_0
    add-int/2addr v0, p0

    .line 41
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    .line 1
    iget-wide v0, p0, Lg8/a;->b:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LO1/p;->e(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-wide v1, p0, Lg8/a;->d:J

    .line 8
    .line 9
    invoke-static {v1, v2}, LO1/p;->e(J)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, Lg8/a;->e:Ljava/lang/String;

    .line 14
    .line 15
    new-instance v3, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    const-string v4, "FontInfo(font="

    .line 18
    .line 19
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    iget v4, p0, Lg8/a;->a:I

    .line 23
    .line 24
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v4, ", fontSize="

    .line 28
    .line 29
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, ", isRounded="

    .line 36
    .line 37
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget-boolean p0, p0, Lg8/a;->c:Z

    .line 41
    .line 42
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string p0, ", leading="

    .line 46
    .line 47
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string p0, ", fontFeatureSettings="

    .line 54
    .line 55
    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string p0, ")"

    .line 59
    .line 60
    invoke-static {v3, v2, p0}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0
.end method
