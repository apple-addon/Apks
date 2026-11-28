.class public final Lmh/x;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final f:Lmh/x;


# instance fields
.field public final a:J

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lmh/z;",
            ">;"
        }
    .end annotation
.end field

.field public final c:F

.field public final d:F

.field public final e:Lmh/z;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lmh/x;

    .line 2
    .line 3
    sget-object v5, Lbi/x;->a:Lbi/x;

    .line 4
    .line 5
    const-wide/16 v3, 0x0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/16 v2, 0x1d

    .line 9
    .line 10
    invoke-direct/range {v0 .. v5}, Lmh/x;-><init>(FIJLjava/util/List;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lmh/x;->f:Lmh/x;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(FIJLjava/util/List;)V
    .locals 7

    and-int/lit8 v0, p2, 0x1

    if-eqz v0, :cond_0

    .line 12
    sget-wide p3, LV0/y;->i:J

    :cond_0
    move-wide v1, p3

    and-int/lit8 p3, p2, 0x4

    if-eqz p3, :cond_1

    const/high16 p1, 0x7fc00000    # Float.NaN

    :cond_1
    move v4, p1

    and-int/lit8 p1, p2, 0x8

    if-eqz p1, :cond_2

    const/high16 p1, -0x40800000    # -1.0f

    :goto_0
    move v5, p1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    goto :goto_0

    .line 13
    :goto_1
    sget-object v6, Lmh/z;->d:Lmh/z;

    move-object v0, p0

    move-object v3, p5

    .line 14
    invoke-direct/range {v0 .. v6}, Lmh/x;-><init>(JLjava/util/List;FFLmh/z;)V

    return-void
.end method

.method public constructor <init>(JLjava/util/List;FFLmh/z;)V
    .locals 1

    .line 1
    const-string v0, "fallbackTint"

    invoke-static {p6, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lmh/x;->a:J

    .line 4
    iput-object p3, p0, Lmh/x;->b:Ljava/util/List;

    .line 5
    iput p4, p0, Lmh/x;->c:F

    .line 6
    iput p5, p0, Lmh/x;->d:F

    .line 7
    iput-object p6, p0, Lmh/x;->e:Lmh/z;

    return-void
.end method

.method public constructor <init>(JLmh/z;FFI)V
    .locals 7

    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_0

    const/high16 p5, -0x40800000    # -1.0f

    :cond_0
    move v5, p5

    .line 8
    sget-object v6, Lmh/z;->d:Lmh/z;

    .line 9
    const-string p5, "fallbackTint"

    invoke-static {v6, p5}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-static {p3}, Lbi/o;->u(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    move-object v0, p0

    move-wide v1, p1

    move v4, p4

    .line 11
    invoke-direct/range {v0 .. v6}, Lmh/x;-><init>(JLjava/util/List;FFLmh/z;)V

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, Lmh/x;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, Lmh/x;

    .line 10
    .line 11
    iget-wide v0, p1, Lmh/x;->a:J

    .line 12
    .line 13
    iget-wide v2, p0, Lmh/x;->a:J

    .line 14
    .line 15
    invoke-static {v2, v3, v0, v1}, LV0/y;->c(JJ)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget-object v0, p0, Lmh/x;->b:Ljava/util/List;

    .line 23
    .line 24
    iget-object v1, p1, Lmh/x;->b:Ljava/util/List;

    .line 25
    .line 26
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    iget v0, p0, Lmh/x;->c:F

    .line 34
    .line 35
    iget v1, p1, Lmh/x;->c:F

    .line 36
    .line 37
    invoke-static {v0, v1}, LO1/f;->e(FF)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_4

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    iget v0, p0, Lmh/x;->d:F

    .line 45
    .line 46
    iget v1, p1, Lmh/x;->d:F

    .line 47
    .line 48
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_5

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_5
    iget-object p0, p0, Lmh/x;->e:Lmh/z;

    .line 56
    .line 57
    iget-object p1, p1, Lmh/x;->e:Lmh/z;

    .line 58
    .line 59
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_6

    .line 64
    .line 65
    :goto_0
    const/4 p0, 0x0

    .line 66
    return p0

    .line 67
    :cond_6
    :goto_1
    const/4 p0, 0x1

    .line 68
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    sget v0, LV0/y;->j:I

    .line 2
    .line 3
    iget-wide v0, p0, Lmh/x;->a:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x1f

    .line 10
    .line 11
    mul-int/2addr v0, v1

    .line 12
    iget-object v2, p0, Lmh/x;->b:Ljava/util/List;

    .line 13
    .line 14
    invoke-static {v0, v1, v2}, LF9/i;->d(IILjava/util/List;)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget v2, p0, Lmh/x;->c:F

    .line 19
    .line 20
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget v2, p0, Lmh/x;->d:F

    .line 25
    .line 26
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    iget-object p0, p0, Lmh/x;->e:Lmh/z;

    .line 31
    .line 32
    invoke-virtual {p0}, Lmh/z;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    add-int/2addr p0, v0

    .line 37
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-wide v0, p0, Lmh/x;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LV0/y;->i(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lmh/x;->c:F

    .line 8
    .line 9
    invoke-static {v1}, LO1/f;->g(F)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "HazeStyle(backgroundColor="

    .line 14
    .line 15
    const-string v3, ", tints="

    .line 16
    .line 17
    invoke-static {v2, v0, v3}, LH/a;->h(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    iget-object v2, p0, Lmh/x;->b:Ljava/util/List;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v2, ", blurRadius="

    .line 27
    .line 28
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v1, ", noiseFactor="

    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    iget v1, p0, Lmh/x;->d:F

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v1, ", fallbackTint="

    .line 45
    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Lmh/x;->e:Lmh/z;

    .line 50
    .line 51
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p0, ")"

    .line 55
    .line 56
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method
