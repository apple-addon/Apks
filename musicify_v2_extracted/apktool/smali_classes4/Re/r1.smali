.class public final LRe/r1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LRe/G;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LRe/V0;


# direct methods
.method public constructor <init>(LRe/V0;LRe/G;Ljava/lang/String;)V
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
    iput-object p2, p0, LRe/r1;->a:LRe/G;

    .line 5
    .line 6
    iput-object p3, p0, LRe/r1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p1, p0, LRe/r1;->c:LRe/V0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LRe/r1;->c:LRe/V0;

    .line 2
    .line 3
    iget-object v1, v0, LRe/V0;->f:LRe/c4;

    .line 4
    .line 5
    invoke-virtual {v1}, LRe/c4;->i0()V

    .line 6
    .line 7
    .line 8
    iget-object v0, v0, LRe/V0;->f:LRe/c4;

    .line 9
    .line 10
    iget-object v1, p0, LRe/r1;->a:LRe/G;

    .line 11
    .line 12
    iget-object p0, p0, LRe/r1;->b:Ljava/lang/String;

    .line 13
    .line 14
    invoke-virtual {v0, v1, p0}, LRe/c4;->r(LRe/G;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
