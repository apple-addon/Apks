.class public abstract Landroidx/lifecycle/u;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/u$a;,
        Landroidx/lifecycle/u$b;
    }
.end annotation


# instance fields
.field public final a:LDi/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LDi/s;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LDi/s;

    .line 5
    .line 6
    invoke-direct {v0}, LDi/s;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/lifecycle/u;->a:LDi/s;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public abstract a(Landroidx/lifecycle/B;)V
.end method

.method public abstract b()Landroidx/lifecycle/u$b;
.end method

.method public c()LQj/l0;
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/u;->b()Landroidx/lifecycle/u$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, LQj/z0;->a(Ljava/lang/Object;)LQj/y0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroidx/lifecycle/t;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Landroidx/lifecycle/t;-><init>(LQj/y0;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, Landroidx/lifecycle/u;->a(Landroidx/lifecycle/B;)V

    .line 15
    .line 16
    .line 17
    invoke-static {v0}, Lcom/apple/android/music/library3/Q0;->f(LQj/j0;)LQj/l0;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method public abstract d(Landroidx/lifecycle/B;)V
.end method
