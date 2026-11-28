.class public final Lyd/j;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Lod/g;

.field public final b:Ljd/e;

.field public final c:Lhd/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lhd/G<",
            "*>;"
        }
    .end annotation
.end field

.field public final d:Lod/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lod/l<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Z


# direct methods
.method public constructor <init>(Lod/g;Ljd/e;Lhd/G;Lod/l;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lyd/j;->a:Lod/g;

    .line 5
    .line 6
    iput-object p2, p0, Lyd/j;->b:Ljd/e;

    .line 7
    .line 8
    iput-object p3, p0, Lyd/j;->c:Lhd/G;

    .line 9
    .line 10
    iput-object p4, p0, Lyd/j;->d:Lod/l;

    .line 11
    .line 12
    iput-boolean p5, p0, Lyd/j;->e:Z

    .line 13
    .line 14
    return-void
.end method

.method public static a(Lod/g;Lod/r;Lhd/G;Z)Lyd/j;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lod/g;",
            "Lod/r;",
            "Lhd/G<",
            "*>;Z)",
            "Lyd/j;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    move-object p1, v0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object p1, p1, Lod/r;->a:Ljava/lang/String;

    .line 7
    .line 8
    :goto_0
    if-nez p1, :cond_1

    .line 9
    .line 10
    :goto_1
    move-object v3, v0

    .line 11
    goto :goto_2

    .line 12
    :cond_1
    new-instance v0, Ljd/e;

    .line 13
    .line 14
    invoke-direct {v0, p1}, Ljd/e;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :goto_2
    new-instance v1, Lyd/j;

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    move-object v2, p0

    .line 22
    move-object v4, p2

    .line 23
    move v6, p3

    .line 24
    invoke-direct/range {v1 .. v6}, Lyd/j;-><init>(Lod/g;Ljd/e;Lhd/G;Lod/l;Z)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method
