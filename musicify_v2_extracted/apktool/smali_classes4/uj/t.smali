.class public abstract Luj/t;
.super Luj/o0;
.source "MusicApp"

# interfaces
.implements Lxj/d;


# instance fields
.field public final b:Luj/H;

.field public final c:Luj/H;


# direct methods
.method public constructor <init>(Luj/H;Luj/H;)V
    .locals 1

    .line 1
    const-string v0, "lowerBound"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "upperBound"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Luj/o0;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Luj/t;->b:Luj/H;

    .line 15
    .line 16
    iput-object p2, p0, Luj/t;->c:Luj/H;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public I0()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Luj/t;->O0()Luj/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Luj/z;->I0()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public abstract O0()Luj/H;
.end method

.method public abstract P0(Lfj/q;Lfj/q;)Ljava/lang/String;
.end method

.method public U()Luj/W;
    .locals 0

    .line 1
    invoke-virtual {p0}, Luj/t;->O0()Luj/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Luj/z;->U()Luj/W;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public l()Lnj/l;
    .locals 0

    .line 1
    invoke-virtual {p0}, Luj/t;->O0()Luj/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Luj/z;->l()Lnj/l;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public final n0()Luj/Y;
    .locals 0

    .line 1
    invoke-virtual {p0}, Luj/t;->O0()Luj/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Luj/z;->n0()Luj/Y;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lfj/n;->c:Lfj/q;

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Lfj/q;->Y(Luj/z;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final y()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Luj/d0;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Luj/t;->O0()Luj/H;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Luj/z;->y()Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
