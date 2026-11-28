.class public final LFj/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFj/i;
.implements LFj/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LFj/i<",
        "TT;>;",
        "LFj/c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final a:LFj/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LFj/i<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:I


# direct methods
.method public constructor <init>(LFj/i;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LFj/i<",
            "+TT;>;I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LFj/b;->a:LFj/i;

    .line 5
    .line 6
    iput p2, p0, LFj/b;->b:I

    .line 7
    .line 8
    if-ltz p2, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    new-instance p0, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string p1, "count must be non-negative, but was "

    .line 14
    .line 15
    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    const/16 p1, 0x2e

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    .line 32
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    throw p1
.end method


# virtual methods
.method public final a(I)LFj/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, LFj/b;->b:I

    .line 2
    .line 3
    add-int/2addr v0, p1

    .line 4
    if-gez v0, :cond_0

    .line 5
    .line 6
    new-instance v0, LFj/b;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1}, LFj/b;-><init>(LFj/i;I)V

    .line 9
    .line 10
    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance p1, LFj/b;

    .line 13
    .line 14
    iget-object p0, p0, LFj/b;->a:LFj/i;

    .line 15
    .line 16
    invoke-direct {p1, p0, v0}, LFj/b;-><init>(LFj/i;I)V

    .line 17
    .line 18
    .line 19
    return-object p1
.end method

.method public final b(I)LFj/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "LFj/i<",
            "TT;>;"
        }
    .end annotation

    .line 1
    iget v0, p0, LFj/b;->b:I

    .line 2
    .line 3
    add-int v1, v0, p1

    .line 4
    .line 5
    if-gez v1, :cond_0

    .line 6
    .line 7
    new-instance v0, LFj/v;

    .line 8
    .line 9
    invoke-direct {v0, p0, p1}, LFj/v;-><init>(LFj/i;I)V

    .line 10
    .line 11
    .line 12
    return-object v0

    .line 13
    :cond_0
    new-instance p1, LFj/u;

    .line 14
    .line 15
    iget-object p0, p0, LFj/b;->a:LFj/i;

    .line 16
    .line 17
    invoke-direct {p1, p0, v0, v1}, LFj/u;-><init>(LFj/i;II)V

    .line 18
    .line 19
    .line 20
    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LFj/b$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LFj/b$a;-><init>(LFj/b;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
