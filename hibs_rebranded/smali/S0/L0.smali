.class public final LS0/L0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/f$c;


# instance fields
.field public final a:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final b:Ljava/io/File;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final c:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field public final d:LY0/f$c;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;LY0/f$c;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Ljava/io/File;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Callable;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p4    # LY0/f$c;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/io/File;",
            "Ljava/util/concurrent/Callable<",
            "Ljava/io/InputStream;",
            ">;",
            "LY0/f$c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "mDelegate"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LS0/L0;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, LS0/L0;->b:Ljava/io/File;

    .line 12
    .line 13
    iput-object p3, p0, LS0/L0;->c:Ljava/util/concurrent/Callable;

    .line 14
    .line 15
    iput-object p4, p0, LS0/L0;->d:LY0/f$c;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a(LY0/f$b;)LY0/f;
    .locals 8
    .param p1    # LY0/f$b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LS0/K0;

    .line 7
    .line 8
    iget-object v2, p1, LY0/f$b;->a:Landroid/content/Context;

    .line 9
    .line 10
    iget-object v3, p0, LS0/L0;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v4, p0, LS0/L0;->b:Ljava/io/File;

    .line 13
    .line 14
    iget-object v5, p0, LS0/L0;->c:Ljava/util/concurrent/Callable;

    .line 15
    .line 16
    iget-object v1, p1, LY0/f$b;->c:LY0/f$a;

    .line 17
    .line 18
    iget v6, v1, LY0/f$a;->a:I

    .line 19
    .line 20
    iget-object v1, p0, LS0/L0;->d:LY0/f$c;

    .line 21
    .line 22
    invoke-interface {v1, p1}, LY0/f$c;->a(LY0/f$b;)LY0/f;

    .line 23
    .line 24
    .line 25
    move-result-object v7

    .line 26
    move-object v1, v0

    .line 27
    invoke-direct/range {v1 .. v7}, LS0/K0;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/io/File;Ljava/util/concurrent/Callable;ILY0/f;)V

    .line 28
    .line 29
    .line 30
    return-object v0
.end method
