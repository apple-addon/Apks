.class public final Lzd/H;
.super Lzd/U;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzd/U<",
        "Lod/k;",
        ">;"
    }
.end annotation

.annotation runtime Lpd/a;
.end annotation


# static fields
.field public static final c:Lzd/H;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lzd/H;

    .line 2
    .line 3
    const-class v1, Lod/k;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lzd/U;-><init>(Ljava/lang/Class;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lzd/H;->c:Lzd/H;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Object;Lod/w;)Z
    .locals 0

    .line 1
    check-cast p1, Lod/k;

    .line 2
    .line 3
    instance-of p0, p1, Lod/k$a;

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0
.end method

.method public final f(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lod/k;

    .line 2
    .line 3
    invoke-interface {p1, p2, p3}, Lod/k;->F(Lcom/fasterxml/jackson/core/f;Lod/w;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final g(Ljava/lang/Object;Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, Lod/k;

    .line 2
    .line 3
    invoke-interface {p1, p2, p3, p4}, Lod/k;->q0(Lcom/fasterxml/jackson/core/f;Lod/w;Lvd/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
