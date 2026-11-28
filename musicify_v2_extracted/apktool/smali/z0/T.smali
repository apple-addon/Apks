.class public final Lz0/T;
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
.field public final b:Lz0/t1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t1<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Loi/a;)V
    .locals 1

    .line 1
    sget-object v0, Lz0/G1;->a:Lz0/G1;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lz0/C;-><init>(Loi/a;)V

    .line 4
    .line 5
    .line 6
    iput-object v0, p0, Lz0/T;->b:Lz0/t1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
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
    iget-object v4, p0, Lz0/T;->b:Lz0/t1;

    .line 12
    .line 13
    move-object v1, p0

    .line 14
    move-object v2, p1

    .line 15
    invoke-direct/range {v0 .. v5}, Lz0/P0;-><init>(Lz0/O0;Ljava/lang/Object;ZLz0/t1;Z)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
