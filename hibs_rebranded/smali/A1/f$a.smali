.class public final LA1/f$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lokhttp3/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA1/f;->e(Lokhttp3/OkHttpClient;Lokhttp3/Request;Landroid/os/Handler;Ly1/w;Ly1/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/os/Handler;

.field public final synthetic b:Ly1/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Ly1/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ly1/w<",
            "Ly1/z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/os/Handler;Ly1/w;Ly1/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Handler;",
            "Ly1/w<",
            "Ljava/lang/Exception;",
            ">;",
            "Ly1/w<",
            "Ly1/z;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LA1/f$a;->a:Landroid/os/Handler;

    .line 2
    .line 3
    iput-object p2, p0, LA1/f$a;->b:Ly1/w;

    .line 4
    .line 5
    iput-object p3, p0, LA1/f$a;->c:Ly1/w;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static synthetic a(Ly1/w;Ljava/io/IOException;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LA1/f$a;->d(Ly1/w;Ljava/io/IOException;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Ly1/w;Ljava/lang/Exception;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LA1/f$a;->f(Ly1/w;Ljava/lang/Exception;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Ly1/w;Ly1/z;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, LA1/f$a;->e(Ly1/w;Ly1/z;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(Ly1/w;Ljava/io/IOException;)V
    .locals 1

    .line 1
    const-string v0, "$onFailure"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$e"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final e(Ly1/w;Ly1/z;)V
    .locals 1

    .line 1
    const-string v0, "$onSuccess"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$resultResponse"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public static final f(Ly1/w;Ljava/lang/Exception;)V
    .locals 1

    .line 1
    const-string v0, "$onFailure"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$e"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Ly1/w;->accept(Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 2
    .param p1    # Lokhttp3/Call;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/io/IOException;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "e"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p1, p0, LA1/f$a;->a:Landroid/os/Handler;

    .line 12
    .line 13
    iget-object v0, p0, LA1/f$a;->b:Ly1/w;

    .line 14
    .line 15
    new-instance v1, LA1/e;

    .line 16
    .line 17
    invoke-direct {v1, v0, p2}, LA1/e;-><init>(Ly1/w;Ljava/io/IOException;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 2
    .param p1    # Lokhttp3/Call;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lokhttp3/Response;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "call"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "response"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    sget-object p1, LA1/f;->a:LA1/f;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LA1/f;->c(Lokhttp3/Response;)Ly1/z;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iget-object p2, p0, LA1/f$a;->a:Landroid/os/Handler;

    .line 18
    .line 19
    iget-object v0, p0, LA1/f$a;->c:Ly1/w;

    .line 20
    .line 21
    new-instance v1, LA1/c;

    .line 22
    .line 23
    invoke-direct {v1, v0, p1}, LA1/c;-><init>(Ly1/w;Ly1/z;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :catch_0
    move-exception p1

    .line 31
    iget-object p2, p0, LA1/f$a;->a:Landroid/os/Handler;

    .line 32
    .line 33
    iget-object v0, p0, LA1/f$a;->b:Ly1/w;

    .line 34
    .line 35
    new-instance v1, LA1/d;

    .line 36
    .line 37
    invoke-direct {v1, v0, p1}, LA1/d;-><init>(Ly1/w;Ljava/lang/Exception;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 41
    .line 42
    .line 43
    :goto_0
    return-void
.end method
