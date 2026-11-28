.class public final LE1/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LE1/j;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(LE1/m;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, LE1/m;->e()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    iget p0, p1, LE1/m;->d:I

    .line 8
    .line 9
    iget v0, p1, LE1/m;->e:I

    .line 10
    .line 11
    invoke-virtual {p1, p0, v0}, LE1/m;->a(II)V

    .line 12
    .line 13
    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p1}, LE1/m;->d()I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    const/4 v0, -0x1

    .line 20
    if-ne p0, v0, :cond_1

    .line 21
    .line 22
    iget p0, p1, LE1/m;->b:I

    .line 23
    .line 24
    iget v0, p1, LE1/m;->c:I

    .line 25
    .line 26
    invoke-virtual {p1, p0, p0}, LE1/m;->h(II)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p0, v0}, LE1/m;->a(II)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {p1}, LE1/m;->d()I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    if-nez p0, :cond_2

    .line 38
    .line 39
    return-void

    .line 40
    :cond_2
    iget-object p0, p1, LE1/m;->a:LE1/C;

    .line 41
    .line 42
    invoke-virtual {p0}, LE1/C;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p1}, LE1/m;->d()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    invoke-static {}, Ljava/text/BreakIterator;->getCharacterInstance()Ljava/text/BreakIterator;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v1, p0}, Ljava/text/BreakIterator;->setText(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v0}, Ljava/text/BreakIterator;->preceding(I)I

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    invoke-virtual {p1}, LE1/m;->d()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {p1, p0, v0}, LE1/m;->a(II)V

    .line 66
    .line 67
    .line 68
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    instance-of p0, p1, LE1/a;

    .line 2
    .line 3
    return p0
.end method

.method public final hashCode()I
    .locals 1

    .line 1
    sget-object p0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 2
    .line 3
    const-class v0, LE1/a;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-interface {p0}, Lvi/d;->hashCode()I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "BackspaceCommand()"

    .line 2
    .line 3
    return-object p0
.end method
