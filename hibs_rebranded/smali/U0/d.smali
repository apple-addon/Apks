.class public final LU0/d;
.super LU0/c;
.source "SourceFile"


# instance fields
.field public final c:Lyc/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lyc/l<",
            "LY0/e;",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(IILyc/l;)V
    .locals 1
    .param p3    # Lyc/l;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II",
            "Lyc/l<",
            "-",
            "LY0/e;",
            "Lac/T0;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "migrateCallback"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1, p2}, LU0/c;-><init>(II)V

    .line 7
    .line 8
    .line 9
    iput-object p3, p0, LU0/d;->c:Lyc/l;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(LY0/e;)V
    .locals 1
    .param p1    # LY0/e;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .line 1
    const-string v0, "database"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LU0/d;->c:Lyc/l;

    .line 7
    .line 8
    invoke-interface {v0, p1}, Lyc/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b()Lyc/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lyc/l<",
            "LY0/e;",
            "Lac/T0;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    iget-object v0, p0, LU0/d;->c:Lyc/l;

    .line 2
    .line 3
    return-object v0
.end method
