.class public final LH/V;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LH/U;


# instance fields
.field public final a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "LH/m0;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lz0/C0;


# direct methods
.method public constructor <init>(LI/C0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "LH/m0;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/V;->a:LI/C0;

    .line 5
    .line 6
    new-instance p1, LO1/l;

    .line 7
    .line 8
    const-wide/16 v0, 0x0

    .line 9
    .line 10
    invoke-direct {p1, v0, v1}, LO1/l;-><init>(J)V

    .line 11
    .line 12
    .line 13
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, LH/V;->b:Lz0/C0;

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final a()LI/C0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LI/C0<",
            "LH/m0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LH/V;->a:LI/C0;

    .line 2
    .line 3
    return-object p0
.end method
