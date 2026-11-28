.class public final Lij/y;
.super Lij/b;
.source "MusicApp"


# instance fields
.field public final c:Luj/z;


# direct methods
.method public constructor <init>(Ljava/util/List;Luj/z;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lij/g<",
            "*>;>;",
            "Luj/z;",
            ")V"
        }
    .end annotation

    .line 1
    new-instance v0, LFi/l;

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, p2, v1}, LFi/l;-><init>(Ljava/lang/Object;I)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1, v0}, Lij/b;-><init>(Ljava/util/List;Loi/l;)V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, Lij/y;->c:Luj/z;

    .line 11
    .line 12
    return-void
.end method
