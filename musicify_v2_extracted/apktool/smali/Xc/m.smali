.class public final LXc/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:LXc/l$c$a;


# direct methods
.method public constructor <init>(LXc/l$c$a;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXc/m;->b:LXc/l$c$a;

    .line 5
    .line 6
    iput-boolean p2, p0, LXc/m;->a:Z

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LXc/m;->b:LXc/l$c$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    invoke-static {}, Led/l;->a()V

    .line 7
    .line 8
    .line 9
    iget-object v0, v0, LXc/l$c$a;->a:LXc/l$c;

    .line 10
    .line 11
    iget-boolean v1, v0, LXc/l$c;->a:Z

    .line 12
    .line 13
    iget-boolean p0, p0, LXc/m;->a:Z

    .line 14
    .line 15
    iput-boolean p0, v0, LXc/l$c;->a:Z

    .line 16
    .line 17
    if-eq v1, p0, :cond_0

    .line 18
    .line 19
    iget-object v0, v0, LXc/l$c;->b:LXc/l$b;

    .line 20
    .line 21
    invoke-virtual {v0, p0}, LXc/l$b;->a(Z)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method
