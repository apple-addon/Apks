.class public final synthetic Lb9/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Lb9/d0;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Loi/a;


# direct methods
.method public synthetic constructor <init>(Loi/a;Lb9/d0;Ljava/lang/String;ZLjava/lang/String;Loi/l;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/b0;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, Lb9/b0;->b:Lb9/d0;

    .line 7
    .line 8
    iput-object p3, p0, Lb9/b0;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, Lb9/b0;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lb9/b0;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lb9/b0;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, Lb9/b0;->g:Loi/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 9

    .line 1
    sget v0, Lb9/d0;->d:I

    .line 2
    .line 3
    iget-object v0, p0, Lb9/b0;->a:Loi/a;

    .line 4
    .line 5
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    iget-object v2, p0, Lb9/b0;->b:Lb9/d0;

    .line 9
    .line 10
    invoke-virtual {v2}, Landroidx/fragment/app/o;->getViewLifecycleOwner()Landroidx/lifecycle/C;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    const-string v1, "getViewLifecycleOwner(...)"

    .line 15
    .line 16
    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    invoke-static {v0}, LE/a;->g(Landroidx/lifecycle/C;)Landroidx/lifecycle/x;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    new-instance v1, Lb9/c0;

    .line 24
    .line 25
    iget-object v6, p0, Lb9/b0;->g:Loi/a;

    .line 26
    .line 27
    iget-object v7, p0, Lb9/b0;->f:Loi/l;

    .line 28
    .line 29
    iget-object v3, p0, Lb9/b0;->c:Ljava/lang/String;

    .line 30
    .line 31
    iget-boolean v4, p0, Lb9/b0;->d:Z

    .line 32
    .line 33
    iget-object v5, p0, Lb9/b0;->e:Ljava/lang/String;

    .line 34
    .line 35
    const/4 v8, 0x0

    .line 36
    invoke-direct/range {v1 .. v8}, Lb9/c0;-><init>(Lb9/d0;Ljava/lang/String;ZLjava/lang/String;Loi/a;Loi/l;Lkotlin/coroutines/Continuation;)V

    .line 37
    .line 38
    .line 39
    const/4 p0, 0x3

    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-static {v0, v2, v2, v1, p0}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
