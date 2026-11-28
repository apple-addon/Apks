.class public final Lo1/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lo1/e$b;

.field public static final b:Lo1/e$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lo1/e$b;->a:Lo1/e$b;

    .line 2
    .line 3
    sput-object v0, Lo1/e;->a:Lo1/e$b;

    .line 4
    .line 5
    sget-object v0, Lo1/e$c;->a:Lo1/e$c;

    .line 6
    .line 7
    sput-object v0, Lo1/e;->b:Lo1/e$c;

    .line 8
    .line 9
    return-void
.end method

.method public static final a(Lo1/c;)Z
    .locals 1

    .line 1
    invoke-static {p0}, Lo1/k;->g(Lo1/j;)Lo1/E;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    iget-object p0, p0, Lo1/E;->i0:Lo1/b0;

    .line 6
    .line 7
    iget-object p0, p0, Lo1/b0;->e:Lo1/I0;

    .line 8
    .line 9
    const-string v0, "null cannot be cast to non-null type androidx.compose.ui.node.TailModifierNode"

    .line 10
    .line 11
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    iget-boolean p0, p0, Lo1/I0;->L:Z

    .line 15
    .line 16
    return p0
.end method
