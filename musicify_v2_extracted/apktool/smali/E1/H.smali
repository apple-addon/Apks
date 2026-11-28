.class public final LE1/H;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LE1/j;


# instance fields
.field public final a:Lz1/c;

.field public final b:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 1

    .line 1
    new-instance v0, Lz1/c;

    .line 2
    .line 3
    invoke-direct {v0, p1}, Lz1/c;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LE1/H;->a:Lz1/c;

    .line 10
    .line 11
    iput p2, p0, LE1/H;->b:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LE1/m;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, LE1/m;->e()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, LE1/H;->a:Lz1/c;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    iget v0, p1, LE1/m;->d:I

    .line 10
    .line 11
    iget v2, p1, LE1/m;->e:I

    .line 12
    .line 13
    iget-object v3, v1, Lz1/c;->b:Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {p1, v0, v2, v3}, LE1/m;->f(IILjava/lang/String;)V

    .line 16
    .line 17
    .line 18
    iget-object v2, v1, Lz1/c;->b:Ljava/lang/String;

    .line 19
    .line 20
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-lez v2, :cond_1

    .line 25
    .line 26
    iget-object v2, v1, Lz1/c;->b:Ljava/lang/String;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    add-int/2addr v2, v0

    .line 33
    invoke-virtual {p1, v0, v2}, LE1/m;->g(II)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget v0, p1, LE1/m;->b:I

    .line 38
    .line 39
    iget v2, p1, LE1/m;->c:I

    .line 40
    .line 41
    iget-object v3, v1, Lz1/c;->b:Ljava/lang/String;

    .line 42
    .line 43
    invoke-virtual {p1, v0, v2, v3}, LE1/m;->f(IILjava/lang/String;)V

    .line 44
    .line 45
    .line 46
    iget-object v2, v1, Lz1/c;->b:Ljava/lang/String;

    .line 47
    .line 48
    invoke-interface {v2}, Ljava/lang/CharSequence;->length()I

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-lez v2, :cond_1

    .line 53
    .line 54
    iget-object v2, v1, Lz1/c;->b:Ljava/lang/String;

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    add-int/2addr v2, v0

    .line 61
    invoke-virtual {p1, v0, v2}, LE1/m;->g(II)V

    .line 62
    .line 63
    .line 64
    :cond_1
    :goto_0
    invoke-virtual {p1}, LE1/m;->d()I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iget p0, p0, LE1/H;->b:I

    .line 69
    .line 70
    if-lez p0, :cond_2

    .line 71
    .line 72
    add-int/2addr v0, p0

    .line 73
    add-int/lit8 v0, v0, -0x1

    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_2
    add-int/2addr v0, p0

    .line 77
    iget-object p0, v1, Lz1/c;->b:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    sub-int/2addr v0, p0

    .line 84
    :goto_1
    iget-object p0, p1, LE1/m;->a:LE1/C;

    .line 85
    .line 86
    invoke-virtual {p0}, LE1/C;->a()I

    .line 87
    .line 88
    .line 89
    move-result p0

    .line 90
    const/4 v1, 0x0

    .line 91
    invoke-static {v0, v1, p0}, Lui/j;->h(III)I

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    invoke-virtual {p1, p0, p0}, LE1/m;->h(II)V

    .line 96
    .line 97
    .line 98
    return-void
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
    instance-of v1, p1, LE1/H;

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
    iget-object v1, p0, LE1/H;->a:Lz1/c;

    .line 12
    .line 13
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 14
    .line 15
    check-cast p1, LE1/H;

    .line 16
    .line 17
    iget-object v3, p1, LE1/H;->a:Lz1/c;

    .line 18
    .line 19
    iget-object v3, v3, Lz1/c;->b:Ljava/lang/String;

    .line 20
    .line 21
    invoke-static {v1, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    return v2

    .line 28
    :cond_2
    iget p0, p0, LE1/H;->b:I

    .line 29
    .line 30
    iget p1, p1, LE1/H;->b:I

    .line 31
    .line 32
    if-eq p0, p1, :cond_3

    .line 33
    .line 34
    return v2

    .line 35
    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, LE1/H;->a:Lz1/c;

    .line 2
    .line 3
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    .line 11
    iget p0, p0, LE1/H;->b:I

    .line 12
    .line 13
    add-int/2addr v0, p0

    .line 14
    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, "SetComposingTextCommand(text=\'"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, LE1/H;->a:Lz1/c;

    .line 9
    .line 10
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 11
    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v1, "\', newCursorPosition="

    .line 16
    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget p0, p0, LE1/H;->b:I

    .line 21
    .line 22
    const/16 v1, 0x29

    .line 23
    .line 24
    invoke-static {v0, p0, v1}, LJ3/x;->d(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
