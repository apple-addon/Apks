.class public abstract Lfb/a;
.super Ljava/lang/Thread;
.source "SourceFile"

# interfaces
.implements Ldb/d;


# static fields
.field public static final b:Lorg/slf4j/Logger;


# instance fields
.field public a:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lfb/a;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/slf4j/LoggerFactory;->getLogger(Ljava/lang/Class;)Lorg/slf4j/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lfb/a;->b:Lorg/slf4j/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0, p0}, Ljava/lang/Runtime;->addShutdownHook(Ljava/lang/Thread;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract a()Ldb/j;
.end method

.method public c()Ldb/d;
    .locals 1

    .line 1
    new-instance v0, LLb/z;

    .line 2
    .line 3
    invoke-direct {v0}, LLb/z;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lfb/a;->d(Ldb/j;)Ldb/d;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    return-object v0
.end method

.method public close()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ldb/e;
        }
    .end annotation

    .line 1
    iget-boolean v0, p0, Lfb/a;->a:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p0}, Ljava/lang/Runtime;->removeShutdownHook(Ljava/lang/Thread;)Z

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    return v0
.end method

.method public d(Ldb/j;)Ldb/d;
    .locals 1

    .line 1
    new-instance v0, Lfb/c;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lfb/c;-><init>(Lfb/a;Ldb/j;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public e()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lfb/a;->a()Ldb/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lfb/a;->a()Ldb/j;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ldb/j;->c()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    return v0
.end method

.method public getCredentials()Ldb/j;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lfb/a;->a()Ldb/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public h(Ljava/lang/String;Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public k()Ldb/d;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lfb/a;->a()Ldb/j;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lfb/a;->d(Ldb/j;)Ldb/d;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public o()Ldb/d;
    .locals 3

    .line 1
    new-instance v0, LLb/z;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, LLb/z$a;->b:LLb/z$a;

    .line 5
    .line 6
    invoke-direct {v0, v1, v1, v1, v2}, LLb/z;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LLb/z$a;)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lfb/a;->d(Ldb/j;)Ldb/d;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public run()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    iput-boolean v0, p0, Lfb/a;->a:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Lfb/a;->close()Z
    :try_end_0
    .catch Ldb/e; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catch_0
    move-exception v0

    .line 9
    sget-object v1, Lfb/a;->b:Lorg/slf4j/Logger;

    .line 10
    .line 11
    const-string v2, "Failed to close context on shutdown"

    .line 12
    .line 13
    invoke-interface {v1, v2, v0}, Lorg/slf4j/Logger;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 14
    .line 15
    .line 16
    :goto_0
    return-void
.end method
