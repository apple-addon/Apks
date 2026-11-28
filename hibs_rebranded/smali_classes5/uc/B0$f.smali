.class public final Luc/B0$f;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Luc/B0;->K(Ljava/nio/file/Path;Ljava/nio/file/Path;Lyc/q;ZLyc/q;)Ljava/nio/file/Path;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "Luc/t;",
        "Lac/T0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lyc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/q<",
            "Luc/a;",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Luc/b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/nio/file/Path;

.field public final synthetic c:Ljava/nio/file/Path;

.field public final synthetic d:Lyc/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/q<",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Ljava/lang/Exception;",
            "Luc/z;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lyc/q;Ljava/nio/file/Path;Ljava/nio/file/Path;Lyc/q;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lyc/q<",
            "-",
            "Luc/a;",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/Path;",
            "+",
            "Luc/b;",
            ">;",
            "Ljava/nio/file/Path;",
            "Ljava/nio/file/Path;",
            "Lyc/q<",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/nio/file/Path;",
            "-",
            "Ljava/lang/Exception;",
            "+",
            "Luc/z;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Luc/B0$f;->a:Lyc/q;

    .line 2
    .line 3
    iput-object p2, p0, Luc/B0$f;->b:Ljava/nio/file/Path;

    .line 4
    .line 5
    iput-object p3, p0, Luc/B0$f;->c:Ljava/nio/file/Path;

    .line 6
    .line 7
    iput-object p4, p0, Luc/B0$f;->d:Lyc/q;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final c(Luc/t;)V
    .locals 5
    .param p1    # Luc/t;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "$this$visitFileTree"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Luc/B0$f$a;

    .line 7
    .line 8
    iget-object v1, p0, Luc/B0$f;->a:Lyc/q;

    .line 9
    .line 10
    iget-object v2, p0, Luc/B0$f;->b:Ljava/nio/file/Path;

    .line 11
    .line 12
    iget-object v3, p0, Luc/B0$f;->c:Ljava/nio/file/Path;

    .line 13
    .line 14
    iget-object v4, p0, Luc/B0$f;->d:Lyc/q;

    .line 15
    .line 16
    invoke-direct {v0, v1, v2, v3, v4}, Luc/B0$f$a;-><init>(Lyc/q;Ljava/nio/file/Path;Ljava/nio/file/Path;Lyc/q;)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1, v0}, Luc/t;->a(Lyc/p;)V

    .line 20
    .line 21
    .line 22
    new-instance v0, Luc/B0$f$b;

    .line 23
    .line 24
    iget-object v1, p0, Luc/B0$f;->a:Lyc/q;

    .line 25
    .line 26
    iget-object v2, p0, Luc/B0$f;->b:Ljava/nio/file/Path;

    .line 27
    .line 28
    iget-object v3, p0, Luc/B0$f;->c:Ljava/nio/file/Path;

    .line 29
    .line 30
    iget-object v4, p0, Luc/B0$f;->d:Lyc/q;

    .line 31
    .line 32
    invoke-direct {v0, v1, v2, v3, v4}, Luc/B0$f$b;-><init>(Lyc/q;Ljava/nio/file/Path;Ljava/nio/file/Path;Lyc/q;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {p1, v0}, Luc/t;->d(Lyc/p;)V

    .line 36
    .line 37
    .line 38
    new-instance v0, Luc/B0$f$c;

    .line 39
    .line 40
    iget-object v1, p0, Luc/B0$f;->d:Lyc/q;

    .line 41
    .line 42
    iget-object v2, p0, Luc/B0$f;->b:Ljava/nio/file/Path;

    .line 43
    .line 44
    iget-object v3, p0, Luc/B0$f;->c:Ljava/nio/file/Path;

    .line 45
    .line 46
    invoke-direct {v0, v1, v2, v3}, Luc/B0$f$c;-><init>(Lyc/q;Ljava/nio/file/Path;Ljava/nio/file/Path;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {p1, v0}, Luc/t;->b(Lyc/p;)V

    .line 50
    .line 51
    .line 52
    new-instance v0, Luc/B0$f$d;

    .line 53
    .line 54
    iget-object v1, p0, Luc/B0$f;->d:Lyc/q;

    .line 55
    .line 56
    iget-object v2, p0, Luc/B0$f;->b:Ljava/nio/file/Path;

    .line 57
    .line 58
    iget-object v3, p0, Luc/B0$f;->c:Ljava/nio/file/Path;

    .line 59
    .line 60
    invoke-direct {v0, v1, v2, v3}, Luc/B0$f$d;-><init>(Lyc/q;Ljava/nio/file/Path;Ljava/nio/file/Path;)V

    .line 61
    .line 62
    .line 63
    invoke-interface {p1, v0}, Luc/t;->c(Lyc/p;)V

    .line 64
    .line 65
    .line 66
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Luc/t;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Luc/B0$f;->c(Luc/t;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lac/T0;->a:Lac/T0;

    .line 7
    .line 8
    return-object p1
.end method
