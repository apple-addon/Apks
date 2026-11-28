.class public final Lo1/I;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LO1/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Lg1/c;->b()LO1/d;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Lo1/I;->a:LO1/d;

    .line 6
    .line 7
    return-void
.end method

.method public static final a(Lo1/E;)Lo1/q0;
    .locals 0

    .line 1
    iget-object p0, p0, Lo1/E;->L:Landroidx/compose/ui/platform/a;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    const-string p0, "LayoutNode should be attached to an owner"

    .line 7
    .line 8
    invoke-static {p0}, LJ3/f;->a(Ljava/lang/String;)Lai/h;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    throw p0
.end method
