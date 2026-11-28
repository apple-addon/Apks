.class public final Lz1/b;
.super Ly1/q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lz1/b$a;
    }
.end annotation


# static fields
.field public static final f:Lz1/b$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final g:Ljava/lang/String; = "PKCECredentials"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final h:Ljava/lang/String; = "S256"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final i:Ljava/lang/String; = "plain"
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# instance fields
.field public final c:LE1/a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public d:Lz1/f;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public e:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lz1/b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lz1/b$a;-><init>(Lzc/w;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lz1/b;->f:Lz1/b$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "appId"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "identifier"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p1, p2}, Ly1/q;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    new-instance p2, LE1/a;

    .line 20
    .line 21
    const-string v0, "PKCE"

    .line 22
    .line 23
    invoke-direct {p2, p1, v0, p3}, LE1/a;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lz1/b;->c:LE1/a;

    .line 27
    .line 28
    sget-object p1, Lz1/b;->f:Lz1/b$a;

    .line 29
    .line 30
    invoke-static {p1}, Lz1/b$a;->b(Lz1/b$a;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iput-object p1, p0, Lz1/b;->e:Ljava/lang/String;

    .line 35
    .line 36
    sget-object p1, Lz1/f;->d:Lz1/f$a;

    .line 37
    .line 38
    invoke-virtual {p1, p2}, Lz1/f$a;->a(LE1/a;)Lz1/f;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iput-object p1, p0, Lz1/b;->d:Lz1/f;

    .line 43
    .line 44
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 6
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "authCode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lorg/json/JSONObject;

    .line 7
    .line 8
    const-string v1, "client_id"

    .line 9
    .line 10
    invoke-virtual {p0}, Ly1/q;->g()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-static {v1, v2}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    const-string v2, "grant_type"

    .line 19
    .line 20
    const-string v3, "authorization_code"

    .line 21
    .line 22
    invoke-static {v2, v3}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    const-string v3, "code"

    .line 27
    .line 28
    invoke-static {v3, p1}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    const-string v3, "code_verifier"

    .line 33
    .line 34
    invoke-virtual {p0}, Lz1/b;->n()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-static {v3, v4}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    const/4 v4, 0x4

    .line 43
    new-array v4, v4, [Lac/V;

    .line 44
    .line 45
    const/4 v5, 0x0

    .line 46
    aput-object v1, v4, v5

    .line 47
    .line 48
    const/4 v1, 0x1

    .line 49
    aput-object v2, v4, v1

    .line 50
    .line 51
    const/4 v1, 0x2

    .line 52
    aput-object p1, v4, v1

    .line 53
    .line 54
    const/4 p1, 0x3

    .line 55
    aput-object v3, v4, p1

    .line 56
    .line 57
    invoke-static {v4}, Lcc/Y;->W([Lac/V;)Ljava/util/Map;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 62
    .line 63
    .line 64
    return-object v0
.end method

.method public b(Ljava/util/List;)Lorg/json/JSONObject;
    .locals 8
    .param p1    # Ljava/util/List;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lorg/json/JSONObject;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    const-string v0, "scopes"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lorg/json/JSONObject;

    .line 7
    .line 8
    const-string v2, "client_id"

    .line 9
    .line 10
    invoke-virtual {p0}, Ly1/q;->g()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-static {v2, v3}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {p0}, Ly1/q;->h()Landroid/content/Context;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-string v4, "bundle_id"

    .line 27
    .line 28
    invoke-static {v4, v3}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    invoke-static {v0, p1}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    const-string v0, "source"

    .line 37
    .line 38
    const-string v4, "app"

    .line 39
    .line 40
    invoke-static {v0, v4}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    const-string v4, "code_challenge"

    .line 45
    .line 46
    invoke-virtual {p0}, Lz1/b;->l()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    invoke-static {v4, v5}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    const-string v5, "code_challenge_method"

    .line 55
    .line 56
    invoke-virtual {p0}, Lz1/b;->m()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    invoke-static {v5, v6}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 61
    .line 62
    .line 63
    move-result-object v5

    .line 64
    const/4 v6, 0x6

    .line 65
    new-array v6, v6, [Lac/V;

    .line 66
    .line 67
    const/4 v7, 0x0

    .line 68
    aput-object v2, v6, v7

    .line 69
    .line 70
    const/4 v2, 0x1

    .line 71
    aput-object v3, v6, v2

    .line 72
    .line 73
    const/4 v2, 0x2

    .line 74
    aput-object p1, v6, v2

    .line 75
    .line 76
    const/4 p1, 0x3

    .line 77
    aput-object v0, v6, p1

    .line 78
    .line 79
    const/4 p1, 0x4

    .line 80
    aput-object v4, v6, p1

    .line 81
    .line 82
    const/4 p1, 0x5

    .line 83
    aput-object v5, v6, p1

    .line 84
    .line 85
    invoke-static {v6}, Lcc/Y;->W([Lac/V;)Ljava/util/Map;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 90
    .line 91
    .line 92
    return-object v1
.end method

.method public e()V
    .locals 2

    .line 1
    iget-object v0, p0, Lz1/b;->d:Lz1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Lz1/b;->c:LE1/a;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lz1/f;->a(LE1/a;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    iput-object v0, p0, Lz1/b;->d:Lz1/f;

    .line 12
    .line 13
    return-void
.end method

.method public f()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, Lz1/b;->d:Lz1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lz1/f;->g()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return-object v0
.end method

.method public i(Ljava/lang/String;)Ljava/util/Map;
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "scope"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v1, "client_id"

    .line 7
    .line 8
    invoke-virtual {p0}, Ly1/q;->g()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-static {v1, v2}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {p0}, Ly1/q;->h()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    const-string v3, "bundle_id"

    .line 25
    .line 26
    invoke-static {v3, v2}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {v0, p1}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    const-string v0, "redirect_uri"

    .line 35
    .line 36
    const-string v3, "oob"

    .line 37
    .line 38
    invoke-static {v0, v3}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    const-string v3, "response_type"

    .line 43
    .line 44
    const-string v4, "code"

    .line 45
    .line 46
    invoke-static {v3, v4}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    const-string v4, "source"

    .line 51
    .line 52
    const-string v5, "app"

    .line 53
    .line 54
    invoke-static {v4, v5}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    const-string v5, "code_challenge"

    .line 59
    .line 60
    invoke-virtual {p0}, Lz1/b;->l()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v6

    .line 64
    invoke-static {v5, v6}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 65
    .line 66
    .line 67
    move-result-object v5

    .line 68
    const-string v6, "code_challenge_method"

    .line 69
    .line 70
    invoke-virtual {p0}, Lz1/b;->m()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    invoke-static {v6, v7}, Lac/r0;->a(Ljava/lang/Object;Ljava/lang/Object;)Lac/V;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    const/16 v7, 0x8

    .line 79
    .line 80
    new-array v7, v7, [Lac/V;

    .line 81
    .line 82
    const/4 v8, 0x0

    .line 83
    aput-object v1, v7, v8

    .line 84
    .line 85
    const/4 v1, 0x1

    .line 86
    aput-object v2, v7, v1

    .line 87
    .line 88
    const/4 v1, 0x2

    .line 89
    aput-object p1, v7, v1

    .line 90
    .line 91
    const/4 p1, 0x3

    .line 92
    aput-object v0, v7, p1

    .line 93
    .line 94
    const/4 p1, 0x4

    .line 95
    aput-object v3, v7, p1

    .line 96
    .line 97
    const/4 p1, 0x5

    .line 98
    aput-object v4, v7, p1

    .line 99
    .line 100
    const/4 p1, 0x6

    .line 101
    aput-object v5, v7, p1

    .line 102
    .line 103
    const/4 p1, 0x7

    .line 104
    aput-object v6, v7, p1

    .line 105
    .line 106
    invoke-static {v7}, Lcc/Y;->W([Lac/V;)Ljava/util/Map;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    return-object p1
.end method

.method public j()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lz1/b;->d:Lz1/f;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lz1/f;->j()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    return v0
.end method

.method public k(Lorg/json/JSONObject;)V
    .locals 1
    .param p1    # Lorg/json/JSONObject;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "jsonObject"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lz1/f;->d:Lz1/f$a;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Lz1/f$a;->b(Lorg/json/JSONObject;)Lz1/f;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iget-object v0, p0, Lz1/b;->c:LE1/a;

    .line 13
    .line 14
    invoke-virtual {p1, v0}, Lz1/f;->k(LE1/a;)V

    .line 15
    .line 16
    .line 17
    iput-object p1, p0, Lz1/b;->d:Lz1/f;

    .line 18
    .line 19
    return-void
.end method

.method public final l()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lz1/b;->m()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-string v1, "plain"

    .line 6
    .line 7
    invoke-static {v1, v0}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lz1/b;->n()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :cond_0
    const-string v1, "S256"

    .line 19
    .line 20
    invoke-static {v1, v0}, Lzc/L;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    sget-object v0, Lz1/b;->f:Lz1/b$a;

    .line 27
    .line 28
    invoke-virtual {p0}, Lz1/b;->n()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    sget-object v2, LNc/f;->b:Ljava/nio/charset/Charset;

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    const-string v2, "this as java.lang.String).getBytes(charset)"

    .line 39
    .line 40
    invoke-static {v1, v2}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-static {v0, v1}, Lz1/b$a;->c(Lz1/b$a;[B)[B

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    invoke-static {v0, v1}, Lz1/b$a;->a(Lz1/b$a;[B)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    return-object v0

    .line 52
    :cond_1
    const-string v0, ""

    .line 53
    .line 54
    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "S256"

    .line 2
    .line 3
    return-object v0
.end method

.method public final n()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lz1/b;->e:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method
