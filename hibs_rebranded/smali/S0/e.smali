.class public final LS0/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/f;
.implements LS0/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LS0/e$a;,
        LS0/e$c;,
        LS0/e$b;
    }
.end annotation


# instance fields
.field public final a:LY0/f;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:LS0/d;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .annotation build Lxc/e;
    .end annotation
.end field

.field public final c:LS0/e$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LY0/f;LS0/d;)V
    .locals 1
    .param p1    # LY0/f;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # LS0/d;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "autoCloser"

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
    iput-object p1, p0, LS0/e;->a:LY0/f;

    .line 15
    .line 16
    iput-object p2, p0, LS0/e;->b:LS0/d;

    .line 17
    .line 18
    invoke-virtual {p0}, LS0/e;->g()LY0/f;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2, p1}, LS0/d;->o(LY0/f;)V

    .line 23
    .line 24
    .line 25
    new-instance p1, LS0/e$a;

    .line 26
    .line 27
    invoke-direct {p1, p2}, LS0/e$a;-><init>(LS0/d;)V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LS0/e;->c:LS0/e$a;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, LS0/e;->c:LS0/e$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/e$a;->close()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public g()LY0/f;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e;->a:LY0/f;

    .line 2
    .line 3
    return-object v0
.end method

.method public g2()LY0/e;
    .locals 1
    .annotation build Lf/X;
        api = 0x18
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e;->c:LS0/e$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/e$a;->c()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e;->c:LS0/e$a;

    .line 7
    .line 8
    return-object v0
.end method

.method public getDatabaseName()Ljava/lang/String;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e;->a:LY0/f;

    .line 2
    .line 3
    invoke-interface {v0}, LY0/f;->getDatabaseName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public l2()LY0/e;
    .locals 1
    .annotation build Lf/X;
        api = 0x18
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e;->c:LS0/e$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LS0/e$a;->c()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS0/e;->c:LS0/e$a;

    .line 7
    .line 8
    return-object v0
.end method

.method public setWriteAheadLoggingEnabled(Z)V
    .locals 1
    .annotation build Lf/X;
        api = 0x10
    .end annotation

    .line 1
    iget-object v0, p0, LS0/e;->a:LY0/f;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LY0/f;->setWriteAheadLoggingEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
