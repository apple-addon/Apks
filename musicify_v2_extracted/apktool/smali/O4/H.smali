.class public final LO4/H;
.super LO4/G;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Iterable;
.implements Lpi/a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LO4/H$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LO4/G;",
        "Ljava/lang/Iterable<",
        "LO4/G;",
        ">;",
        "Lpi/a;"
    }
.end annotation


# static fields
.field public static final synthetic h:I


# instance fields
.field public final g:LR4/q;


# direct methods
.method public constructor <init>(LO4/I;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LO4/G;-><init>(LO4/S;)V

    .line 2
    .line 3
    .line 4
    new-instance p1, LR4/q;

    .line 5
    .line 6
    invoke-direct {p1, p0}, LR4/q;-><init>(LO4/H;)V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LO4/H;->g:LR4/q;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final A(LEi/S;LO4/G;)LO4/G$b;
    .locals 2

    .line 1
    const-string v0, "lastVisited"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, LO4/G;->q(LEi/S;)LO4/G$b;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-virtual {p0, v0, p1, v1, p2}, LR4/q;->c(LO4/G$b;LEi/S;ZLO4/G;)LO4/G$b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    if-eqz p1, :cond_4

    .line 5
    .line 6
    instance-of v0, p1, LO4/H;

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_1
    invoke-super {p0, p1}, LO4/G;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_4

    .line 16
    .line 17
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 18
    .line 19
    iget-object v0, p0, LR4/q;->b:LF/c0;

    .line 20
    .line 21
    invoke-virtual {v0}, LF/c0;->h()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    check-cast p1, LO4/H;

    .line 26
    .line 27
    iget-object p1, p1, LO4/H;->g:LR4/q;

    .line 28
    .line 29
    iget-object v1, p1, LR4/q;->b:LF/c0;

    .line 30
    .line 31
    invoke-virtual {v1}, LF/c0;->h()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-ne v0, v1, :cond_4

    .line 36
    .line 37
    iget v0, p0, LR4/q;->c:I

    .line 38
    .line 39
    iget v1, p1, LR4/q;->c:I

    .line 40
    .line 41
    if-ne v0, v1, :cond_4

    .line 42
    .line 43
    const-string v0, "<this>"

    .line 44
    .line 45
    iget-object p0, p0, LR4/q;->b:LF/c0;

    .line 46
    .line 47
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    new-instance v0, LF/f0;

    .line 51
    .line 52
    invoke-direct {v0, p0}, LF/f0;-><init>(LF/c0;)V

    .line 53
    .line 54
    .line 55
    invoke-static {v0}, LFj/p;->t(Ljava/util/Iterator;)LFj/i;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, LFj/a;

    .line 60
    .line 61
    invoke-virtual {p0}, LFj/a;->iterator()Ljava/util/Iterator;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, LO4/G;

    .line 76
    .line 77
    iget-object v1, v0, LO4/G;->b:LR4/o;

    .line 78
    .line 79
    iget v1, v1, LR4/o;->e:I

    .line 80
    .line 81
    iget-object v2, p1, LR4/q;->b:LF/c0;

    .line 82
    .line 83
    invoke-virtual {v2, v1}, LF/c0;->e(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-virtual {v0, v1}, LO4/G;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    if-nez v0, :cond_2

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_3
    :goto_0
    const/4 p0, 0x1

    .line 95
    return p0

    .line 96
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 97
    return p0
.end method

.method public final hashCode()I
    .locals 7

    .line 1
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 2
    .line 3
    iget v0, p0, LR4/q;->c:I

    .line 4
    .line 5
    iget-object p0, p0, LR4/q;->b:LF/c0;

    .line 6
    .line 7
    invoke-virtual {p0}, LF/c0;->h()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v2}, LF/c0;->f(I)I

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    invoke-virtual {p0, v2}, LF/c0;->i(I)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    check-cast v4, LO4/G;

    .line 23
    .line 24
    const/16 v5, 0x1f

    .line 25
    .line 26
    const/16 v6, 0x1f

    .line 27
    .line 28
    invoke-static {v0, v5, v3, v6}, LH4/b;->a(IIII)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    invoke-virtual {v4}, LO4/G;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    add-int/2addr v0, v3

    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "LO4/G;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v0, LR4/p;

    .line 7
    .line 8
    invoke-direct {v0, p0}, LR4/p;-><init>(LR4/q;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public final q(LEi/S;)LO4/G$b;
    .locals 3

    .line 1
    invoke-super {p0, p1}, LO4/G;->q(LEi/S;)LO4/G$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LR4/q;->a:LO4/H;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    invoke-virtual {p0, v0, p1, v2, v1}, LR4/q;->c(LO4/G$b;LEi/S;ZLO4/G;)LO4/G$b;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public final s(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    .line 1
    invoke-super {p0, p1, p2}, LO4/G;->s(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    sget-object v1, LP4/a;->d:[I

    .line 9
    .line 10
    invoke-virtual {v0, p2, v1}, Landroid/content/res/Resources;->obtainAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-string v0, "obtainAttributes(...)"

    .line 15
    .line 16
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-virtual {p2, v0, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 25
    .line 26
    invoke-virtual {p0, v0}, LR4/q;->d(I)V

    .line 27
    .line 28
    .line 29
    iget v0, p0, LR4/q;->c:I

    .line 30
    .line 31
    const v1, 0xffffff

    .line 32
    .line 33
    .line 34
    if-gt v0, v1, :cond_0

    .line 35
    .line 36
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :catch_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :goto_0
    iput-object p1, p0, LR4/q;->d:Ljava/lang/String;

    .line 58
    .line 59
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 60
    .line 61
    invoke-virtual {p2}, Landroid/content/res/TypedArray;->recycle()V

    .line 62
    .line 63
    .line 64
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, LO4/G;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    iget-object v1, p0, LO4/H;->g:LR4/q;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    iget v2, v1, LR4/q;->c:I

    .line 22
    .line 23
    invoke-virtual {p0, v2}, LO4/H;->y(I)LO4/G;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string v2, " startDestination="

    .line 28
    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    if-nez p0, :cond_1

    .line 33
    .line 34
    iget-object p0, v1, LR4/q;->d:Ljava/lang/String;

    .line 35
    .line 36
    if-eqz p0, :cond_0

    .line 37
    .line 38
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 43
    .line 44
    const-string v2, "0x"

    .line 45
    .line 46
    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    iget v1, v1, LR4/q;->c:I

    .line 50
    .line 51
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const-string v1, "{"

    .line 67
    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, LO4/G;->toString()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string p0, "}"

    .line 79
    .line 80
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object p0

    .line 87
    const-string v0, "toString(...)"

    .line 88
    .line 89
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    .line 91
    .line 92
    return-object p0
.end method

.method public final u(LO4/H;)V
    .locals 2

    .line 1
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LO4/H;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    move-object v0, p1

    .line 11
    check-cast v0, LR4/p;

    .line 12
    .line 13
    invoke-virtual {v0}, LR4/p;->hasNext()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    invoke-virtual {v0}, LR4/p;->next()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, LO4/G;

    .line 24
    .line 25
    invoke-virtual {v0}, LR4/p;->remove()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v1}, LR4/q;->a(LO4/G;)V

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
.end method

.method public final y(I)LO4/G;
    .locals 3

    .line 1
    iget-object p0, p0, LO4/H;->g:LR4/q;

    .line 2
    .line 3
    iget-object v0, p0, LR4/q;->a:LO4/H;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x0

    .line 7
    invoke-virtual {p0, p1, v0, v2, v1}, LR4/q;->b(ILO4/G;LO4/G;Z)LO4/G;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
