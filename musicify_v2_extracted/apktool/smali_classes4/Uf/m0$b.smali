.class public final LUf/m0$b;
.super LUf/L;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LUf/m0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        ">",
        "LUf/L<",
        "TK;>;"
    }
.end annotation


# instance fields
.field public final transient d:LUf/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/G<",
            "TK;*>;"
        }
    .end annotation
.end field

.field public final transient e:LUf/m0$c;


# direct methods
.method public constructor <init>(LUf/G;LUf/m0$c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LUf/L;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUf/m0$b;->d:LUf/G;

    .line 5
    .line 6
    iput-object p2, p0, LUf/m0$b;->e:LUf/m0$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LUf/m0$b;->d:LUf/G;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LUf/G;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public final d()LUf/E;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/E<",
            "TK;>;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LUf/m0$b;->e:LUf/m0$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e(I[Ljava/lang/Object;)I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/m0$b;->e:LUf/m0$c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LUf/E;->e(I[Ljava/lang/Object;)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public final bridge synthetic iterator()Ljava/util/Iterator;
    .locals 0

    .line 1
    invoke-virtual {p0}, LUf/m0$b;->r()LUf/z0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public final q()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final r()LUf/z0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LUf/z0<",
            "TK;>;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, LUf/m0$b;->e:LUf/m0$c;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, LUf/E;->B(I)LUf/E$b;

    .line 5
    .line 6
    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public final size()I
    .locals 0

    .line 1
    iget-object p0, p0, LUf/m0$b;->d:LUf/G;

    .line 2
    .line 3
    invoke-interface {p0}, Ljava/util/Map;->size()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
