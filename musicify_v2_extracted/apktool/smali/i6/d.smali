.class public final Li6/d;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lj6/h;

.field public final b:Lj6/f;

.field public final c:Lm6/c$a;

.field public final d:Lj6/c;

.field public final e:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lj6/h;Lj6/f;Lm6/c$a;Lj6/c;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Li6/d;->a:Lj6/h;

    .line 5
    .line 6
    iput-object p2, p0, Li6/d;->b:Lj6/f;

    .line 7
    .line 8
    iput-object p3, p0, Li6/d;->c:Lm6/c$a;

    .line 9
    .line 10
    iput-object p4, p0, Li6/d;->d:Lj6/c;

    .line 11
    .line 12
    iput-object p5, p0, Li6/d;->e:Ljava/lang/Boolean;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Li6/d;

    .line 6
    .line 7
    if-eqz v1, :cond_1

    .line 8
    .line 9
    check-cast p1, Li6/d;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Li6/d;->a:Lj6/h;

    .line 15
    .line 16
    iget-object v2, p1, Li6/d;->a:Lj6/h;

    .line 17
    .line 18
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    iget-object v1, p0, Li6/d;->b:Lj6/f;

    .line 25
    .line 26
    iget-object v2, p1, Li6/d;->b:Lj6/f;

    .line 27
    .line 28
    if-ne v1, v2, :cond_1

    .line 29
    .line 30
    iget-object v1, p0, Li6/d;->c:Lm6/c$a;

    .line 31
    .line 32
    iget-object v2, p1, Li6/d;->c:Lm6/c$a;

    .line 33
    .line 34
    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    if-eqz v1, :cond_1

    .line 39
    .line 40
    iget-object v1, p0, Li6/d;->d:Lj6/c;

    .line 41
    .line 42
    iget-object v2, p1, Li6/d;->d:Lj6/c;

    .line 43
    .line 44
    if-ne v1, v2, :cond_1

    .line 45
    .line 46
    iget-object p0, p0, Li6/d;->e:Ljava/lang/Boolean;

    .line 47
    .line 48
    iget-object p1, p1, Li6/d;->e:Ljava/lang/Boolean;

    .line 49
    .line 50
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result p0

    .line 54
    if-eqz p0, :cond_1

    .line 55
    .line 56
    return v0

    .line 57
    :cond_1
    const/4 p0, 0x0

    .line 58
    return p0
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Li6/d;->a:Lj6/h;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v1, v0

    .line 12
    :goto_0
    mul-int/lit8 v1, v1, 0x1f

    .line 13
    .line 14
    iget-object v2, p0, Li6/d;->b:Lj6/f;

    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v2, v0

    .line 24
    :goto_1
    add-int/2addr v1, v2

    .line 25
    const v2, 0x1b4d89f

    .line 26
    .line 27
    .line 28
    mul-int/2addr v1, v2

    .line 29
    iget-object v2, p0, Li6/d;->c:Lm6/c$a;

    .line 30
    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v2, v0

    .line 39
    :goto_2
    add-int/2addr v1, v2

    .line 40
    mul-int/lit8 v1, v1, 0x1f

    .line 41
    .line 42
    iget-object v2, p0, Li6/d;->d:Lj6/c;

    .line 43
    .line 44
    if-eqz v2, :cond_3

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move v2, v0

    .line 52
    :goto_3
    add-int/2addr v1, v2

    .line 53
    mul-int/lit16 v1, v1, 0x3c1

    .line 54
    .line 55
    iget-object p0, p0, Li6/d;->e:Ljava/lang/Boolean;

    .line 56
    .line 57
    if-eqz p0, :cond_4

    .line 58
    .line 59
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    :cond_4
    add-int/2addr v1, v0

    .line 64
    const p0, 0xe1781

    .line 65
    .line 66
    .line 67
    mul-int/2addr v1, p0

    .line 68
    return v1
.end method
