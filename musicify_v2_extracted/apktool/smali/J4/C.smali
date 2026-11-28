.class public final synthetic LJ4/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LJ4/D;

.field public final synthetic b:LJ4/B;


# direct methods
.method public synthetic constructor <init>(LJ4/D;LJ4/B;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/C;->a:LJ4/D;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/C;->b:LJ4/B;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LJ4/C;->a:LJ4/D;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/C;->b:LJ4/B;

    .line 4
    .line 5
    iget-object v0, v0, LZf/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    instance-of v0, v0, LZf/b$b;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, LJ4/B;->release()V

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
.end method
