.class public final LM3/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LM3/i;


# instance fields
.field public final a:LM3/a;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lz3/I;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LM3/a;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM3/c;->a:LM3/a;

    .line 5
    .line 6
    iput-object p2, p0, LM3/c;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LM3/f;LM3/d;)LV3/k$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM3/f;",
            "LM3/d;",
            ")",
            "LV3/k$a<",
            "LM3/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LQ3/b;

    .line 2
    .line 3
    iget-object v1, p0, LM3/c;->a:LM3/a;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    new-instance v1, LM3/h;

    .line 9
    .line 10
    invoke-direct {v1, p1, p2}, LM3/h;-><init>(LM3/f;LM3/d;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, LM3/c;->b:Ljava/util/List;

    .line 14
    .line 15
    invoke-direct {v0, v1, p0}, LQ3/b;-><init>(LV3/k$a;Ljava/util/List;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public final createPlaylistParser()LV3/k$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LV3/k$a<",
            "LM3/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LQ3/b;

    .line 2
    .line 3
    iget-object v1, p0, LM3/c;->a:LM3/a;

    .line 4
    .line 5
    invoke-virtual {v1}, LM3/a;->createPlaylistParser()LV3/k$a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, LM3/c;->b:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {v0, v1, p0}, LQ3/b;-><init>(LV3/k$a;Ljava/util/List;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
