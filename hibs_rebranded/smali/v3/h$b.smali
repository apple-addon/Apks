.class public Lv3/h$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv3/b;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv3/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lv3/b<",
        "Lv3/h;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final f:Lv3/h$c;

.field public static final g:Lv3/h$b;

.field public static final h:Lv3/h$b;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lv3/h$c;

.field public final b:Lv3/h$c;

.field public final c:Lv3/h$c;

.field public final d:Lv3/h$c;

.field public final e:Lv3/h$c;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .line 1
    sget-object v5, Lv3/h$c;->d:Lv3/h$c;

    .line 2
    .line 3
    sput-object v5, Lv3/h$b;->f:Lv3/h$c;

    .line 4
    .line 5
    new-instance v6, Lv3/h$b;

    .line 6
    .line 7
    sget-object v4, Lv3/h$c;->a:Lv3/h$c;

    .line 8
    .line 9
    move-object v0, v6

    .line 10
    move-object v1, v5

    .line 11
    move-object v2, v5

    .line 12
    move-object v3, v5

    .line 13
    invoke-direct/range {v0 .. v5}, Lv3/h$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 14
    .line 15
    .line 16
    sput-object v6, Lv3/h$b;->g:Lv3/h$b;

    .line 17
    .line 18
    new-instance v0, Lv3/h$b;

    .line 19
    .line 20
    sget-object v12, Lv3/h$c;->f:Lv3/h$c;

    .line 21
    .line 22
    move-object v7, v0

    .line 23
    move-object v8, v12

    .line 24
    move-object v9, v12

    .line 25
    move-object v10, v12

    .line 26
    move-object v11, v12

    .line 27
    invoke-direct/range {v7 .. v12}, Lv3/h$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, Lv3/h$b;->h:Lv3/h$b;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 5
    .line 6
    iput-object p2, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 7
    .line 8
    iput-object p3, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 9
    .line 10
    iput-object p4, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 11
    .line 12
    iput-object p5, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 13
    .line 14
    return-void
.end method

.method public static b(Lv3/h$b;Lv3/h$b;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p1, Lv3/h$b;->a:Lv3/h$c;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 8
    .line 9
    iget-object v1, p1, Lv3/h$b;->b:Lv3/h$c;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 14
    .line 15
    iget-object v1, p1, Lv3/h$b;->c:Lv3/h$c;

    .line 16
    .line 17
    if-ne v0, v1, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 20
    .line 21
    iget-object v1, p1, Lv3/h$b;->d:Lv3/h$c;

    .line 22
    .line 23
    if-ne v0, v1, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 26
    .line 27
    iget-object p1, p1, Lv3/h$b;->e:Lv3/h$c;

    .line 28
    .line 29
    if-ne p0, p1, :cond_0

    .line 30
    .line 31
    const/4 p0, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    const/4 p0, 0x0

    .line 34
    :goto_0
    return p0
.end method

.method public static c(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;
    .locals 1

    .line 1
    sget-object v0, Lv3/h$b;->f:Lv3/h$c;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget-object p0, Lv3/h$b;->g:Lv3/h$b;

    .line 6
    .line 7
    iget-object v0, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 8
    .line 9
    if-ne p1, v0, :cond_1

    .line 10
    .line 11
    iget-object p1, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 12
    .line 13
    if-ne p2, p1, :cond_1

    .line 14
    .line 15
    iget-object p1, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 16
    .line 17
    if-ne p3, p1, :cond_1

    .line 18
    .line 19
    iget-object p1, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 20
    .line 21
    if-ne p4, p1, :cond_1

    .line 22
    .line 23
    return-object p0

    .line 24
    :cond_0
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 25
    .line 26
    if-ne p0, v0, :cond_1

    .line 27
    .line 28
    if-ne p1, v0, :cond_1

    .line 29
    .line 30
    if-ne p2, v0, :cond_1

    .line 31
    .line 32
    if-ne p3, v0, :cond_1

    .line 33
    .line 34
    if-ne p4, v0, :cond_1

    .line 35
    .line 36
    sget-object p0, Lv3/h$b;->h:Lv3/h$b;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_1
    const/4 p0, 0x0

    .line 40
    return-object p0
.end method

.method public static d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;
    .locals 7

    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Lv3/h$b;->c(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Lv3/h$b;

    .line 8
    .line 9
    move-object v1, v0

    .line 10
    move-object v2, p0

    .line 11
    move-object v3, p1

    .line 12
    move-object v4, p2

    .line 13
    move-object v5, p3

    .line 14
    move-object v6, p4

    .line 15
    invoke-direct/range {v1 .. v6}, Lv3/h$b;-><init>(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)V

    .line 16
    .line 17
    .line 18
    :cond_0
    return-object v0
.end method

.method public static e(Lv3/P;Lv3/h$c;)Lv3/h$b;
    .locals 3

    .line 1
    sget-object v0, Lv3/h$c;->f:Lv3/h$c;

    .line 2
    .line 3
    sget-object v1, Lv3/h$a;->b:[I

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    aget p0, v1, p0

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq p0, v1, :cond_5

    .line 13
    .line 14
    const/4 v1, 0x2

    .line 15
    if-eq p0, v1, :cond_4

    .line 16
    .line 17
    const/4 v1, 0x3

    .line 18
    if-eq p0, v1, :cond_3

    .line 19
    .line 20
    const/4 v1, 0x4

    .line 21
    if-eq p0, v1, :cond_2

    .line 22
    .line 23
    const/4 v1, 0x6

    .line 24
    if-eq p0, v1, :cond_1

    .line 25
    .line 26
    const/4 v1, 0x7

    .line 27
    if-eq p0, v1, :cond_0

    .line 28
    .line 29
    move-object p0, v0

    .line 30
    move-object p1, p0

    .line 31
    :goto_0
    move-object v1, p1

    .line 32
    :goto_1
    move-object v2, v1

    .line 33
    goto :goto_2

    .line 34
    :cond_0
    move-object p0, p1

    .line 35
    move-object v0, p0

    .line 36
    move-object v1, v0

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    move-object v1, p1

    .line 39
    move-object p0, v0

    .line 40
    move-object p1, p0

    .line 41
    move-object v2, p1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    move-object p0, p1

    .line 44
    move-object p1, v0

    .line 45
    goto :goto_0

    .line 46
    :cond_3
    move-object p0, v0

    .line 47
    move-object v1, p0

    .line 48
    move-object v2, v1

    .line 49
    move-object v0, p1

    .line 50
    move-object p1, v2

    .line 51
    goto :goto_2

    .line 52
    :cond_4
    move-object p0, v0

    .line 53
    move-object v1, p0

    .line 54
    goto :goto_1

    .line 55
    :cond_5
    move-object v2, p1

    .line 56
    move-object p0, v0

    .line 57
    move-object p1, p0

    .line 58
    move-object v1, p1

    .line 59
    :goto_2
    invoke-static {p1, v0, p0, v1, v2}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static f()Lv3/h$b;
    .locals 1

    .line 1
    sget-object v0, Lv3/h$b;->g:Lv3/h$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public static g(Lv3/h;)Lv3/h$b;
    .locals 4

    .line 1
    invoke-interface {p0}, Lv3/h;->fieldVisibility()Lv3/h$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0}, Lv3/h;->getterVisibility()Lv3/h$c;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {p0}, Lv3/h;->isGetterVisibility()Lv3/h$c;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-interface {p0}, Lv3/h;->setterVisibility()Lv3/h$c;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {p0}, Lv3/h;->creatorVisibility()Lv3/h$c;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    invoke-static {v0, v1, v2, v3, p0}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static m(Lv3/h$b;Lv3/h$b;)Lv3/h$b;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lv3/h$b;->s(Lv3/h$b;)Lv3/h$b;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    :goto_0
    return-object p1
.end method

.method public static n()Lv3/h$b;
    .locals 1

    .line 1
    sget-object v0, Lv3/h$b;->h:Lv3/h$b;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lv3/h;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lv3/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    return v1

    .line 9
    :cond_1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    if-ne v2, v3, :cond_2

    .line 18
    .line 19
    check-cast p1, Lv3/h$b;

    .line 20
    .line 21
    invoke-static {p0, p1}, Lv3/h$b;->b(Lv3/h$b;Lv3/h$b;)Z

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    const/4 v0, 0x0

    .line 29
    :goto_0
    return v0
.end method

.method public h()Lv3/h$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, 0x1

    .line 8
    .line 9
    iget-object v1, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    mul-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    iget-object v2, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    mul-int/lit8 v2, v2, 0x7

    .line 24
    .line 25
    sub-int/2addr v1, v2

    .line 26
    iget-object v2, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 27
    .line 28
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    mul-int/lit8 v2, v2, 0xb

    .line 33
    .line 34
    add-int/2addr v1, v2

    .line 35
    xor-int/2addr v0, v1

    .line 36
    iget-object v1, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 37
    .line 38
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    mul-int/lit8 v1, v1, 0xd

    .line 43
    .line 44
    xor-int/2addr v0, v1

    .line 45
    return v0
.end method

.method public i()Lv3/h$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Lv3/h$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public k()Lv3/h$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lv3/h$c;
    .locals 1

    .line 1
    iget-object v0, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public o(Lv3/h$c;)Lv3/h$b;
    .locals 4

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public p(Lv3/h$c;)Lv3/h$b;
    .locals 4

    .line 1
    iget-object v0, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 8
    .line 9
    invoke-static {p1, v0, v1, v2, v3}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public q(Lv3/h$c;)Lv3/h$b;
    .locals 4

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 8
    .line 9
    invoke-static {v0, p1, v1, v2, v3}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public r(Lv3/h$c;)Lv3/h$b;
    .locals 4

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 8
    .line 9
    invoke-static {v0, v1, p1, v2, v3}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 8
    .line 9
    iget-object v4, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 10
    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Lv3/h$b;->c(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    move-object v0, p0

    .line 18
    :cond_0
    return-object v0
.end method

.method public s(Lv3/h$b;)Lv3/h$b;
    .locals 5

    .line 1
    if-eqz p1, :cond_7

    .line 2
    .line 3
    sget-object v0, Lv3/h$b;->h:Lv3/h$b;

    .line 4
    .line 5
    if-eq p1, v0, :cond_7

    .line 6
    .line 7
    if-ne p1, p0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {p0, p1}, Lv3/h$b;->b(Lv3/h$b;Lv3/h$b;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_1
    iget-object v0, p1, Lv3/h$b;->a:Lv3/h$c;

    .line 18
    .line 19
    sget-object v1, Lv3/h$c;->f:Lv3/h$c;

    .line 20
    .line 21
    if-ne v0, v1, :cond_2

    .line 22
    .line 23
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 24
    .line 25
    :cond_2
    iget-object v2, p1, Lv3/h$b;->b:Lv3/h$c;

    .line 26
    .line 27
    if-ne v2, v1, :cond_3

    .line 28
    .line 29
    iget-object v2, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 30
    .line 31
    :cond_3
    iget-object v3, p1, Lv3/h$b;->c:Lv3/h$c;

    .line 32
    .line 33
    if-ne v3, v1, :cond_4

    .line 34
    .line 35
    iget-object v3, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 36
    .line 37
    :cond_4
    iget-object v4, p1, Lv3/h$b;->d:Lv3/h$c;

    .line 38
    .line 39
    if-ne v4, v1, :cond_5

    .line 40
    .line 41
    iget-object v4, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 42
    .line 43
    :cond_5
    iget-object p1, p1, Lv3/h$b;->e:Lv3/h$c;

    .line 44
    .line 45
    if-ne p1, v1, :cond_6

    .line 46
    .line 47
    iget-object p1, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 48
    .line 49
    :cond_6
    invoke-static {v0, v2, v3, v4, p1}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    return-object p1

    .line 54
    :cond_7
    :goto_0
    return-object p0
.end method

.method public t(Lv3/h$c;)Lv3/h$b;
    .locals 4

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 8
    .line 9
    invoke-static {v0, v1, v2, p1, v3}, Lv3/h$b;->d(Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;Lv3/h$c;)Lv3/h$b;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    .line 1
    iget-object v0, p0, Lv3/h$b;->a:Lv3/h$c;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/h$b;->b:Lv3/h$c;

    .line 4
    .line 5
    iget-object v2, p0, Lv3/h$b;->c:Lv3/h$c;

    .line 6
    .line 7
    iget-object v3, p0, Lv3/h$b;->d:Lv3/h$c;

    .line 8
    .line 9
    iget-object v4, p0, Lv3/h$b;->e:Lv3/h$c;

    .line 10
    .line 11
    const/4 v5, 0x5

    .line 12
    new-array v5, v5, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    aput-object v0, v5, v6

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    aput-object v1, v5, v0

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    aput-object v2, v5, v0

    .line 22
    .line 23
    const/4 v0, 0x3

    .line 24
    aput-object v3, v5, v0

    .line 25
    .line 26
    const/4 v0, 0x4

    .line 27
    aput-object v4, v5, v0

    .line 28
    .line 29
    const-string v0, "JsonAutoDetect.Value(fields=%s,getters=%s,isGetters=%s,setters=%s,creators=%s)"

    .line 30
    .line 31
    invoke-static {v0, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
