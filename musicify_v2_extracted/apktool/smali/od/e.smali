.class public final Lod/e;
.super Lqd/g;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lqd/g<",
        "Lod/f;",
        "Lod/e;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x2L


# instance fields
.field public final x:I


# direct methods
.method public constructor <init>(Lod/e;II)V
    .locals 0

    .line 3
    invoke-direct {p0, p1, p2}, Lqd/g;-><init>(Lqd/g;I)V

    .line 4
    iput p3, p0, Lod/e;->x:I

    return-void
.end method

.method public constructor <init>(Lqd/a;Lwd/h;Lud/C;LBd/p;Lqd/d;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lqd/g;-><init>(Lqd/a;Lwd/h;Lud/C;LBd/p;Lqd/d;)V

    .line 2
    const-class p1, Lod/f;

    invoke-static {p1}, Lqd/f;->a(Ljava/lang/Class;)I

    move-result p1

    iput p1, p0, Lod/e;->x:I

    return-void
.end method
