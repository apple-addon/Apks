.class public final Lz0/J;
.super Lz0/O0;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lz0/O0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final b:Lz0/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/K<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/l;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "Lz0/D;",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, LM/b;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, LM/b;-><init>(I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, v0}, Lz0/C;-><init>(Loi/a;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lz0/K;

    .line 11
    .line 12
    invoke-direct {v0, p1}, Lz0/K;-><init>(Loi/l;)V

    .line 13
    .line 14
    .line 15
    iput-object v0, p0, Lz0/J;->b:Lz0/K;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()Lz0/I1;
    .locals 0

    .line 1
    iget-object p0, p0, Lz0/J;->b:Lz0/K;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Ljava/lang/Object;)Lz0/P0;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)",
            "Lz0/P0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lz0/P0;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    :goto_0
    move v3, v1

    .line 7
    goto :goto_1

    .line 8
    :cond_0
    const/4 v1, 0x0

    .line 9
    goto :goto_0

    .line 10
    :goto_1
    const/4 v5, 0x1

    .line 11
    const/4 v4, 0x0

    .line 12
    move-object v1, p0

    .line 13
    move-object v2, p1

    .line 14
    invoke-direct/range {v0 .. v5}, Lz0/P0;-><init>(Lz0/O0;Ljava/lang/Object;ZLz0/t1;Z)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
