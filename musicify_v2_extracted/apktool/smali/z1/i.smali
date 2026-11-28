.class public final Lz1/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz1/c$a;


# static fields
.field public static final g:J

.field public static final h:Lz1/i;


# instance fields
.field public final a:Lz1/l;

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:F

.field public final f:LX0/f;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const/4 v0, 0x1

    .line 2
    int-to-float v0, v0

    .line 3
    const-wide v1, 0x200000000L

    .line 4
    .line 5
    .line 6
    .line 7
    .line 8
    invoke-static {v1, v2, v0}, LO1/q;->p(JF)J

    .line 9
    .line 10
    .line 11
    move-result-wide v3

    .line 12
    sput-wide v3, Lz1/i;->g:J

    .line 13
    .line 14
    const-wide/high16 v3, 0x3fd0000000000000L    # 0.25

    .line 15
    .line 16
    double-to-float v0, v3

    .line 17
    invoke-static {v1, v2, v0}, LO1/q;->p(JF)J

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    invoke-static {v1, v2, v0}, LO1/q;->p(JF)J

    .line 22
    .line 23
    .line 24
    move-result-wide v8

    .line 25
    new-instance v3, Lz1/i;

    .line 26
    .line 27
    move-wide v6, v4

    .line 28
    invoke-direct/range {v3 .. v9}, Lz1/i;-><init>(JJJ)V

    .line 29
    .line 30
    .line 31
    sput-object v3, Lz1/i;->h:Lz1/i;

    .line 32
    .line 33
    return-void
.end method

.method public constructor <init>(JJJ)V
    .locals 2

    .line 1
    sget-object v0, Lz1/l;->a:Lz1/l;

    .line 2
    .line 3
    sget-object v1, LX0/i;->a:LX0/i;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lz1/i;->a:Lz1/l;

    .line 9
    .line 10
    iput-wide p1, p0, Lz1/i;->b:J

    .line 11
    .line 12
    iput-wide p3, p0, Lz1/i;->c:J

    .line 13
    .line 14
    iput-wide p5, p0, Lz1/i;->d:J

    .line 15
    .line 16
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 17
    .line 18
    iput p1, p0, Lz1/i;->e:F

    .line 19
    .line 20
    iput-object v1, p0, Lz1/i;->f:LX0/f;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    if-eqz p1, :cond_7

    .line 5
    .line 6
    instance-of v0, p1, Lz1/i;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_1
    check-cast p1, Lz1/i;

    .line 12
    .line 13
    iget-object v0, p1, Lz1/i;->a:Lz1/l;

    .line 14
    .line 15
    iget-object v1, p0, Lz1/i;->a:Lz1/l;

    .line 16
    .line 17
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_2

    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_2
    iget-wide v0, p0, Lz1/i;->b:J

    .line 25
    .line 26
    iget-wide v2, p1, Lz1/i;->b:J

    .line 27
    .line 28
    invoke-static {v0, v1, v2, v3}, LO1/p;->a(JJ)Z

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    if-nez v0, :cond_3

    .line 33
    .line 34
    goto :goto_1

    .line 35
    :cond_3
    iget-wide v0, p0, Lz1/i;->c:J

    .line 36
    .line 37
    iget-wide v2, p1, Lz1/i;->c:J

    .line 38
    .line 39
    invoke-static {v0, v1, v2, v3}, LO1/p;->a(JJ)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_4

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_4
    iget-wide v0, p0, Lz1/i;->d:J

    .line 47
    .line 48
    iget-wide v2, p1, Lz1/i;->d:J

    .line 49
    .line 50
    invoke-static {v0, v1, v2, v3}, LO1/p;->a(JJ)Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_5

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_5
    iget v0, p0, Lz1/i;->e:F

    .line 58
    .line 59
    iget v1, p1, Lz1/i;->e:F

    .line 60
    .line 61
    cmpg-float v0, v0, v1

    .line 62
    .line 63
    if-nez v0, :cond_7

    .line 64
    .line 65
    iget-object p0, p0, Lz1/i;->f:LX0/f;

    .line 66
    .line 67
    iget-object p1, p1, Lz1/i;->f:LX0/f;

    .line 68
    .line 69
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    if-nez p0, :cond_6

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_6
    :goto_0
    const/4 p0, 0x1

    .line 77
    return p0

    .line 78
    :cond_7
    :goto_1
    const/4 p0, 0x0

    .line 79
    return p0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lz1/i;->a:Lz1/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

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
    iget-wide v2, p0, Lz1/i;->b:J

    .line 13
    .line 14
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-wide v2, p0, Lz1/i;->c:J

    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LF9/h;->b(IIJ)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-wide v2, p0, Lz1/i;->d:J

    .line 25
    .line 26
    const/16 v4, 0x3c1

    .line 27
    .line 28
    invoke-static {v0, v4, v2, v3}, LF9/h;->b(IIJ)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    iget v2, p0, Lz1/i;->e:F

    .line 33
    .line 34
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    iget-object p0, p0, Lz1/i;->f:LX0/f;

    .line 39
    .line 40
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 41
    .line 42
    .line 43
    move-result p0

    .line 44
    add-int/2addr p0, v0

    .line 45
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "Bullet(shape="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lz1/i;->a:Lz1/l;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", size=("

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget-wide v1, p0, Lz1/i;->b:J

    .line 19
    .line 20
    invoke-static {v1, v2}, LO1/p;->e(J)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    const-string v1, ", "

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    iget-wide v1, p0, Lz1/i;->c:J

    .line 33
    .line 34
    invoke-static {v1, v2}, LO1/p;->e(J)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    const-string v1, "), padding="

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    iget-wide v1, p0, Lz1/i;->d:J

    .line 47
    .line 48
    invoke-static {v1, v2}, LO1/p;->e(J)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    const-string v1, ", brush=null, alpha="

    .line 56
    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    iget v1, p0, Lz1/i;->e:F

    .line 61
    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    const-string v1, ", drawStyle="

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    iget-object p0, p0, Lz1/i;->f:LX0/f;

    .line 71
    .line 72
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    const/16 p0, 0x29

    .line 76
    .line 77
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    return-object p0
.end method
