.class public final LEa/e;
.super Lja/J;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LEa/e$a;
    }
.end annotation


# static fields
.field public static final b:Lja/J;

.field public static final c:Lja/J$c;

.field public static final d:Loa/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LEa/e;

    .line 2
    .line 3
    invoke-direct {v0}, LEa/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEa/e;->b:Lja/J;

    .line 7
    .line 8
    new-instance v0, LEa/e$a;

    .line 9
    .line 10
    invoke-direct {v0}, LEa/e$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LEa/e;->c:Lja/J$c;

    .line 14
    .line 15
    invoke-static {}, Loa/d;->b()Loa/c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LEa/e;->d:Loa/c;

    .line 20
    .line 21
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 22
    .line 23
    .line 24
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lja/J;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public c()Lja/J$c;
    .locals 1
    .annotation build Lna/f;
    .end annotation

    .line 1
    sget-object v0, LEa/e;->c:Lja/J$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Ljava/lang/Runnable;)Loa/c;
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 2
    .line 3
    .line 4
    sget-object p1, LEa/e;->d:Loa/c;

    .line 5
    .line 6
    return-object p1
.end method

.method public f(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Loa/c;
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "This scheduler doesn\'t support delayed execution"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method

.method public g(Ljava/lang/Runnable;JJLjava/util/concurrent/TimeUnit;)Loa/c;
    .locals 0
    .param p1    # Ljava/lang/Runnable;
        .annotation build Lna/f;
        .end annotation
    .end param
    .annotation build Lna/f;
    .end annotation

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    .line 3
    const-string p2, "This scheduler doesn\'t support periodic execution"

    .line 4
    .line 5
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p1
.end method
