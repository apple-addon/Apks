.class public final LC1/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly1/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC1/a$a;
    }
.end annotation


# static fields
.field public static final b:LC1/a$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final c:Ljava/lang/String; = "AliyunpanClient-kt"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field public final a:Ly1/n;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LC1/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LC1/a$a;-><init>(Lzc/w;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LC1/a;->b:LC1/a$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Ly1/n;)V
    .locals 1
    .param p1    # Ly1/n;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "client"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LC1/a;->a:Ly1/n;

    .line 10
    .line 11
    return-void
.end method

.method public static synthetic f(LC1/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljc/d;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    and-int/lit8 p5, p5, 0x4

    .line 2
    .line 3
    if-eqz p5, :cond_0

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, LC1/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljc/d;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public a()Lokhttp3/OkHttpClient;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LC1/a;->a:Ly1/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly1/n;->a()Lokhttp3/OkHttpClient;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public b(Landroid/app/Activity;)V
    .locals 1
    .param p1    # Landroid/app/Activity;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC1/a;->a:Ly1/n;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Ly1/n;->b(Landroid/app/Activity;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljc/d;)Ljava/lang/Object;
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/Integer;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            "Ljc/d<",
            "-",
            "LB1/j;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    new-instance v0, Ljc/k;

    .line 2
    .line 3
    invoke-static {p4}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljc/k;-><init>(Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, LC1/a;->a:Ly1/n;

    .line 11
    .line 12
    new-instance v6, LC1/a$b;

    .line 13
    .line 14
    invoke-direct {v6, v0}, LC1/a$b;-><init>(Ljc/d;)V

    .line 15
    .line 16
    .line 17
    new-instance v7, LC1/a$c;

    .line 18
    .line 19
    invoke-direct {v7, v0}, LC1/a$c;-><init>(Ljc/d;)V

    .line 20
    .line 21
    .line 22
    move-object v3, p1

    .line 23
    move-object v4, p2

    .line 24
    move-object v5, p3

    .line 25
    invoke-virtual/range {v2 .. v7}, Ly1/n;->q(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ly1/w;Ly1/w;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljc/k;->a()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    if-ne p1, p2, :cond_0

    .line 37
    .line 38
    invoke-static {p4}, Lmc/h;->c(Ljc/d;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    return-object p1
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, LC1/a;->a:Ly1/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly1/n;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public e()Z
    .locals 1

    .line 1
    iget-object v0, p0, LC1/a;->a:Ly1/n;

    .line 2
    .line 3
    invoke-virtual {v0}, Ly1/n;->e()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final g(Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/d<",
            "-",
            "Lac/T0;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    new-instance v0, Ljc/k;

    .line 2
    .line 3
    invoke-static {p1}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljc/k;-><init>(Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LC1/a;->a:Ly1/n;

    .line 11
    .line 12
    new-instance v2, LC1/a$d;

    .line 13
    .line 14
    invoke-direct {v2, v0}, LC1/a$d;-><init>(Ljc/d;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, LC1/a$e;

    .line 18
    .line 19
    invoke-direct {v3, v0}, LC1/a$e;-><init>(Ljc/d;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2, v3}, Ly1/n;->C(Ly1/w;Ly1/w;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljc/k;->a()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-ne v0, v1, :cond_0

    .line 34
    .line 35
    invoke-static {p1}, Lmc/h;->c(Ljc/d;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    if-ne v0, p1, :cond_1

    .line 43
    .line 44
    return-object v0

    .line 45
    :cond_1
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 46
    .line 47
    return-object p1
.end method

.method public final h(Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljc/d<",
            "-",
            "Lz1/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    new-instance v0, Ljc/k;

    .line 2
    .line 3
    invoke-static {p1}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljc/k;-><init>(Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LC1/a;->a:Ly1/n;

    .line 11
    .line 12
    new-instance v2, LC1/a$f;

    .line 13
    .line 14
    invoke-direct {v2, v0}, LC1/a$f;-><init>(Ljc/d;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, LC1/a$g;

    .line 18
    .line 19
    invoke-direct {v3, v0}, LC1/a$g;-><init>(Ljc/d;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, v2, v3}, Ly1/n;->G(Ly1/w;Ly1/w;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljc/k;->a()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    if-ne v0, v1, :cond_0

    .line 34
    .line 35
    invoke-static {p1}, Lmc/h;->c(Ljc/d;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object v0
.end method

.method public final i(Lokhttp3/Request;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p1    # Lokhttp3/Request;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokhttp3/Request;",
            "Ljc/d<",
            "-",
            "Ly1/z;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    new-instance v0, Ljc/k;

    .line 2
    .line 3
    invoke-static {p2}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljc/k;-><init>(Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LC1/a;->a:Ly1/n;

    .line 11
    .line 12
    new-instance v2, LC1/a$j;

    .line 13
    .line 14
    invoke-direct {v2, v0}, LC1/a$j;-><init>(Ljc/d;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, LC1/a$k;

    .line 18
    .line 19
    invoke-direct {v3, v0}, LC1/a$k;-><init>(Ljc/d;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p1, v2, v3}, Ly1/n;->M(Lokhttp3/Request;Ly1/w;Ly1/w;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljc/k;->a()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-ne p1, v0, :cond_0

    .line 34
    .line 35
    invoke-static {p2}, Lmc/h;->c(Ljc/d;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object p1
.end method

.method public final j(Ly1/s;Ljc/d;)Ljava/lang/Object;
    .locals 4
    .param p1    # Ly1/s;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljc/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly1/s;",
            "Ljc/d<",
            "-",
            "Ly1/z;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    new-instance v0, Ljc/k;

    .line 2
    .line 3
    invoke-static {p2}, Llc/b;->d(Ljc/d;)Ljc/d;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Ljc/k;-><init>(Ljc/d;)V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LC1/a;->a:Ly1/n;

    .line 11
    .line 12
    new-instance v2, LC1/a$h;

    .line 13
    .line 14
    invoke-direct {v2, v0}, LC1/a$h;-><init>(Ljc/d;)V

    .line 15
    .line 16
    .line 17
    new-instance v3, LC1/a$i;

    .line 18
    .line 19
    invoke-direct {v3, v0}, LC1/a$i;-><init>(Ljc/d;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v1, p1, v2, v3}, Ly1/n;->N(Ly1/s;Ly1/w;Ly1/w;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Ljc/k;->a()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {}, Llc/b;->h()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-ne p1, v0, :cond_0

    .line 34
    .line 35
    invoke-static {p2}, Lmc/h;->c(Ljc/d;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    return-object p1
.end method
