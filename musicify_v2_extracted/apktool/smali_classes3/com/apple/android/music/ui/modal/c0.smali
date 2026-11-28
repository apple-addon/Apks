.class public final Lcom/apple/android/music/ui/modal/c0;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LO0/i;

.field public final b:Ljava/lang/String;

.field public final c:J

.field public final d:Lz1/X;

.field public final e:I

.field public final f:I


# direct methods
.method public constructor <init>(LO0/i;Ljava/lang/String;JLz1/X;II)V
    .locals 1

    .line 1
    and-int/lit8 v0, p7, 0x1

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object p1, LO0/i$a;->a:LO0/i$a;

    .line 6
    .line 7
    :cond_0
    and-int/lit8 v0, p7, 0x4

    .line 8
    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    sget-wide p3, LV0/y;->i:J

    .line 12
    .line 13
    :cond_1
    and-int/lit8 v0, p7, 0x8

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const/4 p5, 0x0

    .line 18
    :cond_2
    and-int/lit8 p7, p7, 0x20

    .line 19
    .line 20
    if-eqz p7, :cond_3

    .line 21
    .line 22
    const p6, 0x7fffffff

    .line 23
    .line 24
    .line 25
    :cond_3
    const-string p7, "modifier"

    .line 26
    .line 27
    invoke-static {p1, p7}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/apple/android/music/ui/modal/c0;->a:LO0/i;

    .line 34
    .line 35
    iput-object p2, p0, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

    .line 36
    .line 37
    iput-wide p3, p0, Lcom/apple/android/music/ui/modal/c0;->c:J

    .line 38
    .line 39
    iput-object p5, p0, Lcom/apple/android/music/ui/modal/c0;->d:Lz1/X;

    .line 40
    .line 41
    iput p6, p0, Lcom/apple/android/music/ui/modal/c0;->e:I

    .line 42
    .line 43
    const/4 p1, 0x2

    .line 44
    iput p1, p0, Lcom/apple/android/music/ui/modal/c0;->f:I

    .line 45
    .line 46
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
    instance-of v0, p1, Lcom/apple/android/music/ui/modal/c0;

    .line 5
    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Lcom/apple/android/music/ui/modal/c0;

    .line 10
    .line 11
    iget-object v0, p1, Lcom/apple/android/music/ui/modal/c0;->a:LO0/i;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/ui/modal/c0;->a:LO0/i;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    goto :goto_1

    .line 22
    :cond_2
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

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
    goto :goto_1

    .line 33
    :cond_3
    iget-wide v0, p0, Lcom/apple/android/music/ui/modal/c0;->c:J

    .line 34
    .line 35
    iget-wide v2, p1, Lcom/apple/android/music/ui/modal/c0;->c:J

    .line 36
    .line 37
    invoke-static {v0, v1, v2, v3}, LV0/y;->c(JJ)Z

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-nez v0, :cond_4

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :cond_4
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/c0;->d:Lz1/X;

    .line 45
    .line 46
    iget-object v1, p1, Lcom/apple/android/music/ui/modal/c0;->d:Lz1/X;

    .line 47
    .line 48
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-nez v0, :cond_5

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_5
    iget v0, p0, Lcom/apple/android/music/ui/modal/c0;->e:I

    .line 56
    .line 57
    iget v1, p1, Lcom/apple/android/music/ui/modal/c0;->e:I

    .line 58
    .line 59
    if-eq v0, v1, :cond_6

    .line 60
    .line 61
    goto :goto_1

    .line 62
    :cond_6
    iget p0, p0, Lcom/apple/android/music/ui/modal/c0;->f:I

    .line 63
    .line 64
    iget p1, p1, Lcom/apple/android/music/ui/modal/c0;->f:I

    .line 65
    .line 66
    if-ne p0, p1, :cond_7

    .line 67
    .line 68
    :goto_0
    const/4 p0, 0x1

    .line 69
    return p0

    .line 70
    :cond_7
    :goto_1
    const/4 p0, 0x0

    .line 71
    return p0
.end method

.method public final hashCode()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/c0;->a:LO0/i;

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
    const/4 v2, 0x0

    .line 11
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

    .line 12
    .line 13
    if-nez v3, :cond_0

    .line 14
    .line 15
    move v3, v2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    :goto_0
    add-int/2addr v0, v3

    .line 22
    mul-int/2addr v0, v1

    .line 23
    sget v3, LV0/y;->j:I

    .line 24
    .line 25
    iget-wide v3, p0, Lcom/apple/android/music/ui/modal/c0;->c:J

    .line 26
    .line 27
    invoke-static {v0, v1, v3, v4}, LF9/h;->b(IIJ)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/c0;->d:Lz1/X;

    .line 32
    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    invoke-virtual {v3}, Lz1/X;->hashCode()I

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    :goto_1
    add-int/2addr v0, v2

    .line 41
    mul-int/lit16 v0, v0, 0x3c1

    .line 42
    .line 43
    iget v2, p0, Lcom/apple/android/music/ui/modal/c0;->e:I

    .line 44
    .line 45
    invoke-static {v2, v0, v1}, LI/W;->a(III)I

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    iget p0, p0, Lcom/apple/android/music/ui/modal/c0;->f:I

    .line 50
    .line 51
    invoke-static {p0}, Ljava/lang/Integer;->hashCode(I)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    add-int/2addr p0, v0

    .line 56
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 6

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/ui/modal/c0;->c:J

    .line 2
    .line 3
    invoke-static {v0, v1}, LV0/y;->i(J)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/apple/android/music/ui/modal/c0;->f:I

    .line 8
    .line 9
    invoke-static {v1}, LK1/o;->a(I)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    const-string v3, "ContextMenuTextState(modifier="

    .line 16
    .line 17
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/c0;->a:LO0/i;

    .line 21
    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v3, ", text="

    .line 26
    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v3, p0, Lcom/apple/android/music/ui/modal/c0;->b:Ljava/lang/String;

    .line 31
    .line 32
    const-string v4, ", color="

    .line 33
    .line 34
    const-string v5, ", textStyle="

    .line 35
    .line 36
    invoke-static {v2, v3, v4, v0, v5}, LG4/A;->c(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/apple/android/music/ui/modal/c0;->d:Lz1/X;

    .line 40
    .line 41
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    const-string v0, ", textAlign=null, maxLines="

    .line 45
    .line 46
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 47
    .line 48
    .line 49
    iget p0, p0, Lcom/apple/android/music/ui/modal/c0;->e:I

    .line 50
    .line 51
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    const-string p0, ", overflow="

    .line 55
    .line 56
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    const-string p0, ")"

    .line 63
    .line 64
    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
.end method
