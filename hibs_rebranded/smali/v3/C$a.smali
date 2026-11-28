.class public Lv3/C$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lv3/b;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv3/C;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lv3/b<",
        "Lv3/C;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field public static final c:Lv3/C$a;

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field public final a:Lv3/K;

.field public final b:Lv3/K;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lv3/C$a;

    .line 2
    .line 3
    sget-object v1, Lv3/K;->e:Lv3/K;

    .line 4
    .line 5
    invoke-direct {v0, v1, v1}, Lv3/C$a;-><init>(Lv3/K;Lv3/K;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lv3/C$a;->c:Lv3/C$a;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Lv3/K;Lv3/K;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lv3/C$a;->a:Lv3/K;

    .line 5
    .line 6
    iput-object p2, p0, Lv3/C$a;->b:Lv3/K;

    .line 7
    .line 8
    return-void
.end method

.method public static b(Lv3/K;Lv3/K;)Z
    .locals 1

    .line 1
    sget-object v0, Lv3/K;->e:Lv3/K;

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    :goto_0
    return p0
.end method

.method public static c(Lv3/K;Lv3/K;)Lv3/C$a;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lv3/K;->e:Lv3/K;

    .line 4
    .line 5
    :cond_0
    if-nez p1, :cond_1

    .line 6
    .line 7
    sget-object p1, Lv3/K;->e:Lv3/K;

    .line 8
    .line 9
    :cond_1
    invoke-static {p0, p1}, Lv3/C$a;->b(Lv3/K;Lv3/K;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_2

    .line 14
    .line 15
    sget-object p0, Lv3/C$a;->c:Lv3/C$a;

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_2
    new-instance v0, Lv3/C$a;

    .line 19
    .line 20
    invoke-direct {v0, p0, p1}, Lv3/C$a;-><init>(Lv3/K;Lv3/K;)V

    .line 21
    .line 22
    .line 23
    return-object v0
.end method

.method public static d()Lv3/C$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/C$a;->c:Lv3/C$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static e(Lv3/K;)Lv3/C$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/K;->e:Lv3/K;

    .line 2
    .line 3
    invoke-static {v0, p0}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static f(Lv3/K;)Lv3/C$a;
    .locals 1

    .line 1
    sget-object v0, Lv3/K;->e:Lv3/K;

    .line 2
    .line 3
    invoke-static {p0, v0}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static g(Lv3/K;Lv3/K;)Lv3/C$a;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static h(Lv3/C;)Lv3/C$a;
    .locals 1

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    sget-object p0, Lv3/C$a;->c:Lv3/C$a;

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-interface {p0}, Lv3/C;->nulls()Lv3/K;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p0}, Lv3/C;->contentNulls()Lv3/K;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {v0, p0}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static k(Lv3/C$a;Lv3/C$a;)Lv3/C$a;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p0, p1}, Lv3/C$a;->o(Lv3/C$a;)Lv3/C$a;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    :goto_0
    return-object p1
.end method


# virtual methods
.method public a()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Lv3/C;",
            ">;"
        }
    .end annotation

    .line 1
    const-class v0, Lv3/C;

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
    if-ne v2, v3, :cond_3

    .line 18
    .line 19
    check-cast p1, Lv3/C$a;

    .line 20
    .line 21
    iget-object v2, p1, Lv3/C$a;->a:Lv3/K;

    .line 22
    .line 23
    iget-object v3, p0, Lv3/C$a;->a:Lv3/K;

    .line 24
    .line 25
    if-ne v2, v3, :cond_2

    .line 26
    .line 27
    iget-object p1, p1, Lv3/C$a;->b:Lv3/K;

    .line 28
    .line 29
    iget-object v2, p0, Lv3/C$a;->b:Lv3/K;

    .line 30
    .line 31
    if-ne p1, v2, :cond_2

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    const/4 v0, 0x0

    .line 35
    :goto_0
    return v0

    .line 36
    :cond_3
    return v1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lv3/C$a;->b:Lv3/K;

    .line 8
    .line 9
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    shl-int/lit8 v1, v1, 0x2

    .line 14
    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0
.end method

.method public i()Lv3/K;
    .locals 1

    .line 1
    iget-object v0, p0, Lv3/C$a;->b:Lv3/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public j()Lv3/K;
    .locals 1

    .line 1
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 2
    .line 3
    return-object v0
.end method

.method public l()Lv3/K;
    .locals 2

    .line 1
    iget-object v0, p0, Lv3/C$a;->b:Lv3/K;

    .line 2
    .line 3
    sget-object v1, Lv3/K;->e:Lv3/K;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :cond_0
    return-object v0
.end method

.method public m()Lv3/K;
    .locals 2

    .line 1
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 2
    .line 3
    sget-object v1, Lv3/K;->e:Lv3/K;

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :cond_0
    return-object v0
.end method

.method public n(Lv3/K;)Lv3/C$a;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lv3/K;->e:Lv3/K;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lv3/C$a;->b:Lv3/K;

    .line 6
    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_1
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 11
    .line 12
    invoke-static {v0, p1}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public o(Lv3/C$a;)Lv3/C$a;
    .locals 2

    .line 1
    if-eqz p1, :cond_4

    .line 2
    .line 3
    sget-object v0, Lv3/C$a;->c:Lv3/C$a;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p1, Lv3/C$a;->a:Lv3/K;

    .line 9
    .line 10
    iget-object p1, p1, Lv3/C$a;->b:Lv3/K;

    .line 11
    .line 12
    sget-object v1, Lv3/K;->e:Lv3/K;

    .line 13
    .line 14
    if-ne v0, v1, :cond_1

    .line 15
    .line 16
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 17
    .line 18
    :cond_1
    if-ne p1, v1, :cond_2

    .line 19
    .line 20
    iget-object p1, p0, Lv3/C$a;->b:Lv3/K;

    .line 21
    .line 22
    :cond_2
    iget-object v1, p0, Lv3/C$a;->a:Lv3/K;

    .line 23
    .line 24
    if-ne v0, v1, :cond_3

    .line 25
    .line 26
    iget-object v1, p0, Lv3/C$a;->b:Lv3/K;

    .line 27
    .line 28
    if-ne p1, v1, :cond_3

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_3
    invoke-static {v0, p1}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_4
    :goto_0
    return-object p0
.end method

.method public p(Lv3/K;)Lv3/C$a;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lv3/K;->e:Lv3/K;

    .line 4
    .line 5
    :cond_0
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 6
    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_1
    iget-object v0, p0, Lv3/C$a;->b:Lv3/K;

    .line 11
    .line 12
    invoke-static {p1, v0}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public q(Lv3/K;Lv3/K;)Lv3/C$a;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Lv3/K;->e:Lv3/K;

    .line 4
    .line 5
    :cond_0
    if-nez p2, :cond_1

    .line 6
    .line 7
    sget-object p2, Lv3/K;->e:Lv3/K;

    .line 8
    .line 9
    :cond_1
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 10
    .line 11
    if-ne p1, v0, :cond_2

    .line 12
    .line 13
    iget-object v0, p0, Lv3/C$a;->b:Lv3/K;

    .line 14
    .line 15
    if-ne p2, v0, :cond_2

    .line 16
    .line 17
    return-object p0

    .line 18
    :cond_2
    invoke-static {p1, p2}, Lv3/C$a;->c(Lv3/K;Lv3/K;)Lv3/C$a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public readResolve()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/C$a;->b:Lv3/K;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lv3/C$a;->b(Lv3/K;Lv3/K;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    sget-object v0, Lv3/C$a;->c:Lv3/C$a;

    .line 12
    .line 13
    return-object v0

    .line 14
    :cond_0
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lv3/C$a;->a:Lv3/K;

    .line 2
    .line 3
    iget-object v1, p0, Lv3/C$a;->b:Lv3/K;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    new-array v2, v2, [Ljava/lang/Object;

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput-object v0, v2, v3

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    aput-object v1, v2, v0

    .line 13
    .line 14
    const-string v0, "JsonSetter.Value(valueNulls=%s,contentNulls=%s)"

    .line 15
    .line 16
    invoke-static {v0, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method
