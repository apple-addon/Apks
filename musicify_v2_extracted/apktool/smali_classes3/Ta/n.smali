.class public final LTa/n;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final g:F

.field public static final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO1/f;",
            ">;"
        }
    .end annotation
.end field

.field public static final i:LI/w;

.field public static final j:LI/w;

.field public static final k:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LV0/y;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:LV0/n;

.field public final f:LV0/j0;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const/16 v0, 0x3c

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LTa/n;->g:F

    .line 5
    .line 6
    const-wide/high16 v0, 0x4002000000000000L    # 2.25

    .line 7
    .line 8
    double-to-float v0, v0

    .line 9
    const/4 v1, 0x1

    .line 10
    int-to-float v1, v1

    .line 11
    const/16 v2, 0x15

    .line 12
    .line 13
    int-to-float v2, v2

    .line 14
    const/16 v3, 0x38

    .line 15
    .line 16
    int-to-float v3, v3

    .line 17
    new-instance v4, LO1/f;

    .line 18
    .line 19
    invoke-direct {v4, v0}, LO1/f;-><init>(F)V

    .line 20
    .line 21
    .line 22
    new-instance v0, LO1/f;

    .line 23
    .line 24
    invoke-direct {v0, v1}, LO1/f;-><init>(F)V

    .line 25
    .line 26
    .line 27
    new-instance v1, LO1/f;

    .line 28
    .line 29
    invoke-direct {v1, v2}, LO1/f;-><init>(F)V

    .line 30
    .line 31
    .line 32
    new-instance v2, LO1/f;

    .line 33
    .line 34
    invoke-direct {v2, v3}, LO1/f;-><init>(F)V

    .line 35
    .line 36
    .line 37
    filled-new-array {v4, v0, v1, v2}, [LO1/f;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LTa/n;->h:Ljava/util/List;

    .line 46
    .line 47
    new-instance v0, LI/w;

    .line 48
    .line 49
    const/high16 v1, 0x3f000000    # 0.5f

    .line 50
    .line 51
    const v2, 0x3dcccccd    # 0.1f

    .line 52
    .line 53
    .line 54
    const v3, 0x3f333333    # 0.7f

    .line 55
    .line 56
    .line 57
    const v4, 0x3f4ccccd    # 0.8f

    .line 58
    .line 59
    .line 60
    invoke-direct {v0, v1, v2, v3, v4}, LI/w;-><init>(FFFF)V

    .line 61
    .line 62
    .line 63
    sput-object v0, LTa/n;->i:LI/w;

    .line 64
    .line 65
    new-instance v0, LI/w;

    .line 66
    .line 67
    const v1, 0x3de147ae    # 0.11f

    .line 68
    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    const v3, 0x3e99999a    # 0.3f

    .line 72
    .line 73
    .line 74
    const v4, 0x3f266666    # 0.65f

    .line 75
    .line 76
    .line 77
    invoke-direct {v0, v1, v2, v3, v4}, LI/w;-><init>(FFFF)V

    .line 78
    .line 79
    .line 80
    sput-object v0, LTa/n;->j:LI/w;

    .line 81
    .line 82
    sget-wide v0, LV0/y;->e:J

    .line 83
    .line 84
    new-instance v2, LV0/y;

    .line 85
    .line 86
    invoke-direct {v2, v0, v1}, LV0/y;-><init>(J)V

    .line 87
    .line 88
    .line 89
    new-instance v3, LV0/y;

    .line 90
    .line 91
    invoke-direct {v3, v0, v1}, LV0/y;-><init>(J)V

    .line 92
    .line 93
    .line 94
    new-instance v4, LV0/y;

    .line 95
    .line 96
    invoke-direct {v4, v0, v1}, LV0/y;-><init>(J)V

    .line 97
    .line 98
    .line 99
    filled-new-array {v2, v3, v4}, [LV0/y;

    .line 100
    .line 101
    .line 102
    move-result-object v0

    .line 103
    invoke-static {v0}, Lbi/o;->t([Ljava/lang/Object;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    sput-object v0, LTa/n;->k:Ljava/util/List;

    .line 108
    .line 109
    return-void
.end method

.method public constructor <init>(FFFFLV0/n;LV0/j0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LTa/n;->a:F

    .line 5
    .line 6
    iput p2, p0, LTa/n;->b:F

    .line 7
    .line 8
    iput p3, p0, LTa/n;->c:F

    .line 9
    .line 10
    iput p4, p0, LTa/n;->d:F

    .line 11
    .line 12
    iput-object p5, p0, LTa/n;->e:LV0/n;

    .line 13
    .line 14
    iput-object p6, p0, LTa/n;->f:LV0/j0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p1, LTa/n;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_1
    check-cast p1, LTa/n;

    .line 10
    .line 11
    iget v0, p1, LTa/n;->a:F

    .line 12
    .line 13
    iget v1, p0, LTa/n;->a:F

    .line 14
    .line 15
    invoke-static {v1, v0}, Ljava/lang/Float;->compare(FF)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_2
    iget v0, p0, LTa/n;->b:F

    .line 23
    .line 24
    iget v1, p1, LTa/n;->b:F

    .line 25
    .line 26
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_3

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_3
    iget v0, p0, LTa/n;->c:F

    .line 34
    .line 35
    iget v1, p1, LTa/n;->c:F

    .line 36
    .line 37
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_4
    iget v0, p0, LTa/n;->d:F

    .line 45
    .line 46
    iget v1, p1, LTa/n;->d:F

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
    iget-object v0, p0, LTa/n;->e:LV0/n;

    .line 56
    .line 57
    iget-object v1, p1, LTa/n;->e:LV0/n;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_6

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_6
    iget-object p0, p0, LTa/n;->f:LV0/j0;

    .line 67
    .line 68
    iget-object p1, p1, LTa/n;->f:LV0/j0;

    .line 69
    .line 70
    invoke-virtual {p0, p1}, LV0/j0;->equals(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-nez p0, :cond_7

    .line 75
    .line 76
    :goto_0
    const/4 p0, 0x0

    .line 77
    return p0

    .line 78
    :cond_7
    :goto_1
    const/4 p0, 0x1

    .line 79
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget v0, p0, LTa/n;->a:F

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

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
    iget v2, p0, LTa/n;->b:F

    .line 11
    .line 12
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget v2, p0, LTa/n;->c:F

    .line 17
    .line 18
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget v2, p0, LTa/n;->d:F

    .line 23
    .line 24
    invoke-static {v2, v0, v1}, LF9/g;->b(FII)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    iget-object v2, p0, LTa/n;->e:LV0/n;

    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    add-int/2addr v2, v0

    .line 35
    mul-int/2addr v2, v1

    .line 36
    iget-object p0, p0, LTa/n;->f:LV0/j0;

    .line 37
    .line 38
    invoke-virtual {p0}, LV0/j0;->hashCode()I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    add-int/2addr p0, v2

    .line 43
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "GenerationBubbleParams(screenWidth="

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget v1, p0, LTa/n;->a:F

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    const-string v1, ", screenHeight="

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    .line 17
    .line 18
    iget v1, p0, LTa/n;->b:F

    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    const-string v1, ", bubbleSize="

    .line 24
    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    iget v1, p0, LTa/n;->c:F

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    const-string v1, ", yPosition="

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    iget v1, p0, LTa/n;->d:F

    .line 39
    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v1, ", overlayBlur="

    .line 44
    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    iget-object v1, p0, LTa/n;->e:LV0/n;

    .line 49
    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 51
    .line 52
    .line 53
    const-string v1, ", overlayBrush="

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    iget-object p0, p0, LTa/n;->f:LV0/j0;

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    const-string p0, ")"

    .line 64
    .line 65
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    return-object p0
.end method
