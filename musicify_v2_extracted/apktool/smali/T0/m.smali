.class public final LT0/m;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LT0/s;

.field public final b:Landroidx/compose/ui/platform/a;

.field public final c:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "LT0/J;",
            ">;"
        }
    .end annotation
.end field

.field public final d:LF/L;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/L<",
            "LT0/j;",
            ">;"
        }
    .end annotation
.end field

.field public e:Z


# direct methods
.method public constructor <init>(LT0/s;Landroidx/compose/ui/platform/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT0/m;->a:LT0/s;

    .line 5
    .line 6
    iput-object p2, p0, LT0/m;->b:Landroidx/compose/ui/platform/a;

    .line 7
    .line 8
    invoke-static {}, LF/Y;->a()LF/L;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, LT0/m;->c:LF/L;

    .line 13
    .line 14
    invoke-static {}, LF/Y;->a()LF/L;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, LT0/m;->d:LF/L;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 8

    .line 1
    iget-boolean v0, p0, LT0/m;->e:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LT0/l;

    .line 6
    .line 7
    const-string v6, "invalidateNodes()V"

    .line 8
    .line 9
    const/4 v7, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    const-class v4, LT0/m;

    .line 12
    .line 13
    const-string v5, "invalidateNodes"

    .line 14
    .line 15
    move-object v3, p0

    .line 16
    invoke-direct/range {v1 .. v7}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    iget-object p0, v3, LT0/m;->b:Landroidx/compose/ui/platform/a;

    .line 20
    .line 21
    invoke-virtual {p0, v1}, Landroidx/compose/ui/platform/a;->I(Loi/a;)V

    .line 22
    .line 23
    .line 24
    const/4 p0, 0x1

    .line 25
    iput-boolean p0, v3, LT0/m;->e:Z

    .line 26
    .line 27
    :cond_0
    return-void
.end method
