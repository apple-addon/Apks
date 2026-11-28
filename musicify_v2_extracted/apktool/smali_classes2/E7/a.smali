.class public final LE7/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lia/a$a;"
    }
.end annotation


# instance fields
.field public final a:LQ9/f;

.field public final b:LSa/J;

.field public final c:LO4/z;


# direct methods
.method public constructor <init>(LQ9/f;LSa/J;LO4/z;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LE7/a;->a:LQ9/f;

    .line 5
    .line 6
    iput-object p2, p0, LE7/a;->b:LSa/J;

    .line 7
    .line 8
    iput-object p3, p0, LE7/a;->c:LO4/z;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, LE7/a;->a:LQ9/f;

    .line 2
    .line 3
    invoke-virtual {v0}, LQ9/f;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    sget-object v1, Lia/a;->a:Lia/a;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object v1, Lia/a;->f:LJ4/x;

    .line 16
    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object v1, p0, LE7/a;->c:LO4/z;

    .line 21
    .line 22
    invoke-virtual {v1}, LO4/z;->invoke()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    :try_start_0
    iget-object p0, p0, LE7/a;->b:LSa/J;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LSa/J;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    :catch_0
    :goto_0
    return-void
.end method

.method public final onBrowserConnected(LJ4/x;)V
    .locals 1

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, LE7/a;->a()V

    .line 7
    .line 8
    .line 9
    return-void
.end method
