.class public final Ldj/c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ldj/c$a;
    }
.end annotation


# static fields
.field public static final c:Ldj/c;


# instance fields
.field public final a:Ldj/d;

.field public transient b:Ldj/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ldj/c;

    .line 2
    .line 3
    const-string v1, ""

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ldj/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Ldj/c;->c:Ldj/c;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Ldj/d;)V
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Ldj/c;->a:Ldj/d;

    return-void
.end method

.method public constructor <init>(Ldj/d;Ldj/c;)V
    .locals 0

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object p1, p0, Ldj/c;->a:Ldj/d;

    .line 7
    iput-object p2, p0, Ldj/c;->b:Ldj/c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ldj/d;

    invoke-direct {v0, p0, p1}, Ldj/d;-><init>(Ldj/c;Ljava/lang/String;)V

    iput-object v0, p0, Ldj/c;->a:Ldj/d;

    return-void
.end method


# virtual methods
.method public final a(Ldj/f;)Ldj/c;
    .locals 2

    .line 1
    const-string v0, "name"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ldj/c;

    .line 7
    .line 8
    iget-object v1, p0, Ldj/c;->a:Ldj/d;

    .line 9
    .line 10
    invoke-virtual {v1, p1}, Ldj/d;->a(Ldj/f;)Ldj/d;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-direct {v0, p1, p0}, Ldj/c;-><init>(Ldj/d;Ldj/c;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public final b()Ldj/c;
    .locals 4

    .line 1
    iget-object v0, p0, Ldj/c;->b:Ldj/c;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    iget-object v0, p0, Ldj/c;->a:Ldj/d;

    .line 7
    .line 8
    invoke-virtual {v0}, Ldj/d;->c()Z

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const-string v2, "root"

    .line 13
    .line 14
    if-nez v1, :cond_3

    .line 15
    .line 16
    new-instance v1, Ldj/c;

    .line 17
    .line 18
    iget-object v3, v0, Ldj/d;->c:Ldj/d;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {v0}, Ldj/d;->c()Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-nez v3, :cond_2

    .line 28
    .line 29
    invoke-virtual {v0}, Ldj/d;->b()V

    .line 30
    .line 31
    .line 32
    iget-object v3, v0, Ldj/d;->c:Ldj/d;

    .line 33
    .line 34
    invoke-static {v3}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    :goto_0
    invoke-direct {v1, v3}, Ldj/c;-><init>(Ldj/d;)V

    .line 38
    .line 39
    .line 40
    iput-object v1, p0, Ldj/c;->b:Ldj/c;

    .line 41
    .line 42
    return-object v1

    .line 43
    :cond_2
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 44
    .line 45
    invoke-direct {p0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    invoke-direct {p0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    throw p0
.end method

.method public final c(Ldj/f;)Z
    .locals 8

    .line 1
    const-string v0, "segment"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Ldj/d;->c()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/16 v0, 0x2e

    .line 20
    .line 21
    const/4 v2, 0x6

    .line 22
    iget-object v3, p0, Ldj/d;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-static {v3, v0, v1, v2}, LGj/A;->N(Ljava/lang/CharSequence;CII)I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v2, -0x1

    .line 29
    if-ne v0, v2, :cond_1

    .line 30
    .line 31
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    :cond_1
    move v4, v0

    .line 36
    invoke-virtual {p1}, Ldj/f;->e()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const-string p1, "asString(...)"

    .line 41
    .line 42
    invoke-static {v6, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    if-ne v4, p1, :cond_2

    .line 50
    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    iget-object v5, p0, Ldj/d;->a:Ljava/lang/String;

    .line 54
    .line 55
    const/4 v7, 0x0

    .line 56
    invoke-static/range {v2 .. v7}, LGj/w;->z(IIILjava/lang/String;Ljava/lang/String;Z)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_2

    .line 61
    .line 62
    const/4 p0, 0x1

    .line 63
    return p0

    .line 64
    :cond_2
    :goto_0
    return v1
.end method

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
    instance-of v1, p1, Ldj/c;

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
    check-cast p1, Ldj/c;

    .line 12
    .line 13
    iget-object p1, p1, Ldj/c;->a:Ldj/d;

    .line 14
    .line 15
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 16
    .line 17
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-nez p0, :cond_2

    .line 22
    .line 23
    return v2

    .line 24
    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 2
    .line 3
    iget-object p0, p0, Ldj/d;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Ldj/c;->a:Ldj/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Ldj/d;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
