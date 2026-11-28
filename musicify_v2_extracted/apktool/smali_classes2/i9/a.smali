.class public final Li9/a;
.super Llc/h;
.source "MusicApp"


# instance fields
.field public c:I

.field public d:I

.field public e:Z


# virtual methods
.method public final b(I)I
    .locals 1

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    if-eq p1, v0, :cond_5

    .line 5
    .line 6
    const/16 v0, 0x11

    .line 7
    .line 8
    if-eq p1, v0, :cond_3

    .line 9
    .line 10
    const/16 v0, 0x27

    .line 11
    .line 12
    if-eq p1, v0, :cond_2

    .line 13
    .line 14
    const/16 v0, 0x2b

    .line 15
    .line 16
    if-eq p1, v0, :cond_1

    .line 17
    .line 18
    const/16 v0, 0x2f

    .line 19
    .line 20
    if-eq p1, v0, :cond_0

    .line 21
    .line 22
    invoke-super {p0, p1}, Llc/h;->b(I)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_0
    const p0, 0x7f0d03fb

    .line 28
    .line 29
    .line 30
    return p0

    .line 31
    :cond_1
    const p0, 0x7f0d0396

    .line 32
    .line 33
    .line 34
    return p0

    .line 35
    :cond_2
    iget p0, p0, Li9/a;->d:I

    .line 36
    .line 37
    if-eqz p0, :cond_4

    .line 38
    .line 39
    return p0

    .line 40
    :cond_3
    iget p0, p0, Li9/a;->c:I

    .line 41
    .line 42
    if-eqz p0, :cond_4

    .line 43
    .line 44
    return p0

    .line 45
    :cond_4
    const p0, 0x7f0d03bf

    .line 46
    .line 47
    .line 48
    return p0

    .line 49
    :cond_5
    iget-boolean v0, p0, Li9/a;->e:Z

    .line 50
    .line 51
    if-eqz v0, :cond_6

    .line 52
    .line 53
    const p0, 0x7f0d0440

    .line 54
    .line 55
    .line 56
    return p0

    .line 57
    :cond_6
    invoke-super {p0, p1}, Llc/h;->b(I)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    return p0

    .line 62
    :cond_7
    const p0, 0x7f0d03f4

    .line 63
    .line 64
    .line 65
    return p0
.end method
