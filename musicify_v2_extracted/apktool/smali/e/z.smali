.class public final Le/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# instance fields
.field public final synthetic a:LH/f0;

.field public final synthetic b:LY0/b;

.field public final synthetic c:Le/u;

.field public final synthetic d:Le/v;


# direct methods
.method public constructor <init>(LH/f0;LY0/b;Le/u;Le/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le/z;->a:LH/f0;

    .line 5
    .line 6
    iput-object p2, p0, Le/z;->b:LY0/b;

    .line 7
    .line 8
    iput-object p3, p0, Le/z;->c:Le/u;

    .line 9
    .line 10
    iput-object p4, p0, Le/z;->d:Le/v;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onBackCancelled()V
    .locals 0

    .line 1
    iget-object p0, p0, Le/z;->d:Le/v;

    .line 2
    .line 3
    invoke-virtual {p0}, Le/v;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onBackInvoked()V
    .locals 0

    .line 1
    iget-object p0, p0, Le/z;->c:Le/u;

    .line 2
    .line 3
    invoke-virtual {p0}, Le/u;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onBackProgressed(Landroid/window/BackEvent;)V
    .locals 1

    .line 1
    const-string v0, "backEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Le/z;->b:LY0/b;

    .line 7
    .line 8
    new-instance v0, Le/b;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Le/b;-><init>(Landroid/window/BackEvent;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, LY0/b;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method

.method public final onBackStarted(Landroid/window/BackEvent;)V
    .locals 1

    .line 1
    const-string v0, "backEvent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Le/z;->a:LH/f0;

    .line 7
    .line 8
    new-instance v0, Le/b;

    .line 9
    .line 10
    invoke-direct {v0, p1}, Le/b;-><init>(Landroid/window/BackEvent;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, LH/f0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-void
.end method
