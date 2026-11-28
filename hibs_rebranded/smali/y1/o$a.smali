.class public final Ly1/o$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly1/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAliyunpanClientConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AliyunpanClientConfig.kt\ncom/alicloud/databox/opensdk/AliyunpanClientConfig$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"
.end annotation


# instance fields
.field public final a:Landroid/content/Context;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public c:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public d:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final e:Ly1/u;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public f:Ly1/t;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public g:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 1
    .param p1    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v0, "sdk_user"

    .line 15
    .line 16
    iput-object v0, p0, Ly1/o$a;->c:Ljava/lang/String;

    .line 17
    .line 18
    const-string v0, "user:base,file:all:read"

    .line 19
    .line 20
    iput-object v0, p0, Ly1/o$a;->d:Ljava/lang/String;

    .line 21
    .line 22
    sget-object v0, Ly1/u;->a:Ly1/u$a;

    .line 23
    .line 24
    invoke-virtual {v0}, Ly1/u$a;->a()Ly1/u;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iput-object v0, p0, Ly1/o$a;->e:Ly1/u;

    .line 29
    .line 30
    const-string v0, ""

    .line 31
    .line 32
    iput-object v0, p0, Ly1/o$a;->g:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const-string v0, "context.applicationContext"

    .line 39
    .line 40
    invoke-static {p1, v0}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    iput-object p1, p0, Ly1/o$a;->a:Landroid/content/Context;

    .line 44
    .line 45
    iput-object p2, p0, Ly1/o$a;->b:Ljava/lang/String;

    .line 46
    .line 47
    return-void
.end method


# virtual methods
.method public final a()Ly1/o;
    .locals 12
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, Ly1/o$a;->f:Ly1/t;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Lz1/b;

    .line 6
    .line 7
    iget-object v1, p0, Ly1/o$a;->a:Landroid/content/Context;

    .line 8
    .line 9
    iget-object v2, p0, Ly1/o$a;->b:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v3, p0, Ly1/o$a;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, v3}, Lz1/b;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    move-object v9, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance v1, Lz1/e;

    .line 19
    .line 20
    iget-object v2, p0, Ly1/o$a;->a:Landroid/content/Context;

    .line 21
    .line 22
    iget-object v3, p0, Ly1/o$a;->b:Ljava/lang/String;

    .line 23
    .line 24
    iget-object v4, p0, Ly1/o$a;->c:Ljava/lang/String;

    .line 25
    .line 26
    invoke-direct {v1, v2, v3, v4, v0}, Lz1/e;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ly1/t;)V

    .line 27
    .line 28
    .line 29
    move-object v9, v1

    .line 30
    :goto_0
    new-instance v0, Ly1/o;

    .line 31
    .line 32
    iget-object v6, p0, Ly1/o$a;->a:Landroid/content/Context;

    .line 33
    .line 34
    iget-object v7, p0, Ly1/o$a;->d:Ljava/lang/String;

    .line 35
    .line 36
    iget-object v8, p0, Ly1/o$a;->e:Ly1/u;

    .line 37
    .line 38
    iget-object v10, p0, Ly1/o$a;->g:Ljava/lang/String;

    .line 39
    .line 40
    const/4 v11, 0x0

    .line 41
    move-object v5, v0

    .line 42
    invoke-direct/range {v5 .. v11}, Ly1/o;-><init>(Landroid/content/Context;Ljava/lang/String;Ly1/u;Ly1/q;Ljava/lang/String;Lzc/w;)V

    .line 43
    .line 44
    .line 45
    return-object v0
.end method

.method public final b(Ljava/io/File;)Ly1/o$a;
    .locals 1
    .param p1    # Ljava/io/File;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "downloadFolder"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "downloadFolder.absolutePath"

    .line 11
    .line 12
    invoke-static {p1, v0}, Lzc/L;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Ly1/o$a;->g:Ljava/lang/String;

    .line 16
    .line 17
    return-object p0
.end method

.method public final c(Ljava/lang/String;)Ly1/o$a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "downloadFolderPath"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ly1/o$a;->g:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public final d(Ljava/lang/String;)Ly1/o$a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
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
    iput-object p1, p0, Ly1/o$a;->d:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public final e(Ljava/lang/String;)Ly1/o$a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "identifier"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ly1/o$a;->c:Ljava/lang/String;

    .line 7
    .line 8
    return-object p0
.end method

.method public final f(Ly1/t;)Ly1/o$a;
    .locals 1
    .param p1    # Ly1/t;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "tokenServer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ly1/o$a;->f:Ly1/t;

    .line 7
    .line 8
    return-object p0
.end method
