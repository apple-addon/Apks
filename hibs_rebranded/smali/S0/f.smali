.class public final LS0/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY0/f$c;


# instance fields
.field public final a:LY0/f$c;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:LS0/d;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LY0/f$c;LS0/d;)V
    .locals 1
    .param p1    # LY0/f$c;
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
    iput-object p1, p0, LS0/f;->a:LY0/f$c;

    .line 15
    .line 16
    iput-object p2, p0, LS0/f;->b:LS0/d;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LY0/f$b;)LY0/f;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LS0/f;->b(LY0/f$b;)LS0/e;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(LY0/f$b;)LS0/e;
    .locals 2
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
    new-instance v0, LS0/e;

    .line 7
    .line 8
    iget-object v1, p0, LS0/f;->a:LY0/f$c;

    .line 9
    .line 10
    invoke-interface {v1, p1}, LY0/f$c;->a(LY0/f$b;)LY0/f;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, LS0/f;->b:LS0/d;

    .line 15
    .line 16
    invoke-direct {v0, p1, v1}, LS0/e;-><init>(LY0/f;LS0/d;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
