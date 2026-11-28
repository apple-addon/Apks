.class public final LH/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LH/m;
.implements LH/U;


# instance fields
.field public final synthetic a:LH/U;


# direct methods
.method public constructor <init>(LH/U;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH/n;->a:LH/U;

    .line 5
    .line 6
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
    iget-object p0, p0, LH/n;->a:LH/U;

    .line 2
    .line 3
    invoke-interface {p0}, LH/U;->a()LI/C0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final b(LO0/i;LH/N0;LH/P0;)LO0/i;
    .locals 0

    .line 1
    iget-object p0, p0, LH/n;->a:LH/U;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2, p3}, LH/U;->b(LO0/i;LH/N0;LH/P0;)LO0/i;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
