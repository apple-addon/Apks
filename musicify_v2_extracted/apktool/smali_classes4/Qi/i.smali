.class public final LQi/i;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LQi/c;

.field public final b:LQi/k;

.field public final c:Ljava/lang/Object;

.field public final d:LSi/d;


# direct methods
.method public constructor <init>(LQi/c;LQi/k;Lai/k;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LQi/c;",
            "LQi/k;",
            "Lai/k<",
            "LNi/x;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "typeParameterResolver"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LQi/i;->a:LQi/c;

    .line 10
    .line 11
    iput-object p2, p0, LQi/i;->b:LQi/k;

    .line 12
    .line 13
    iput-object p3, p0, LQi/i;->c:Ljava/lang/Object;

    .line 14
    .line 15
    new-instance p1, LSi/d;

    .line 16
    .line 17
    invoke-direct {p1, p0, p2}, LSi/d;-><init>(LQi/i;LQi/k;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, LQi/i;->d:LSi/d;

    .line 21
    .line 22
    return-void
.end method
