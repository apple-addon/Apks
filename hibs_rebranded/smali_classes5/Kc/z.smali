.class public final LKc/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LKc/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LKc/m<",
        "TR;>;"
    }
.end annotation


# instance fields
.field public final a:LKc/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LKc/m<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public final b:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "TT;TR;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LKc/m;Lyc/l;)V
    .locals 1
    .param p1    # LKc/m;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/m<",
            "+TT;>;",
            "Lyc/l<",
            "-TT;+TR;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "sequence"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "transformer"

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
    iput-object p1, p0, LKc/z;->a:LKc/m;

    .line 15
    .line 16
    iput-object p2, p0, LKc/z;->b:Lyc/l;

    .line 17
    .line 18
    return-void
.end method

.method public static final synthetic c(LKc/z;)LKc/m;
    .locals 0

    .line 1
    iget-object p0, p0, LKc/z;->a:LKc/m;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic d(LKc/z;)Lyc/l;
    .locals 0

    .line 1
    iget-object p0, p0, LKc/z;->b:Lyc/l;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final e(Lyc/l;)LKc/m;
    .locals 3
    .param p1    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Lyc/l<",
            "-TR;+",
            "Ljava/util/Iterator<",
            "+TE;>;>;)",
            "LKc/m<",
            "TE;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "iterator"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LKc/i;

    .line 7
    .line 8
    iget-object v1, p0, LKc/z;->a:LKc/m;

    .line 9
    .line 10
    iget-object v2, p0, LKc/z;->b:Lyc/l;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2, p1}, LKc/i;-><init>(LKc/m;Lyc/l;Lyc/l;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TR;>;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    new-instance v0, LKc/z$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LKc/z$a;-><init>(LKc/z;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
