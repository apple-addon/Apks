.class public final LRe/E2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/os/Bundle;

.field public final synthetic b:LRe/D2;

.field public final synthetic c:LRe/D2;

.field public final synthetic d:J

.field public final synthetic e:LRe/F2;


# direct methods
.method public constructor <init>(LRe/F2;Landroid/os/Bundle;LRe/D2;LRe/D2;J)V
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
    iput-object p2, p0, LRe/E2;->a:Landroid/os/Bundle;

    .line 5
    .line 6
    iput-object p3, p0, LRe/E2;->b:LRe/D2;

    .line 7
    .line 8
    iput-object p4, p0, LRe/E2;->c:LRe/D2;

    .line 9
    .line 10
    iput-wide p5, p0, LRe/E2;->d:J

    .line 11
    .line 12
    iput-object p1, p0, LRe/E2;->e:LRe/F2;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, LRe/E2;->a:Landroid/os/Bundle;

    .line 2
    .line 3
    const-string v1, "screen_name"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string v1, "screen_class"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v2, p0, LRe/E2;->e:LRe/F2;

    .line 14
    .line 15
    invoke-virtual {v2}, LRe/u1;->e()LRe/o4;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v3, 0x0

    .line 20
    const/4 v4, 0x0

    .line 21
    const-string v5, "screen_view"

    .line 22
    .line 23
    invoke-virtual {v1, v5, v0, v3, v4}, LRe/o4;->u(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/List;Z)Landroid/os/Bundle;

    .line 24
    .line 25
    .line 26
    move-result-object v8

    .line 27
    iget-object v3, p0, LRe/E2;->b:LRe/D2;

    .line 28
    .line 29
    iget-object v4, p0, LRe/E2;->c:LRe/D2;

    .line 30
    .line 31
    iget-wide v5, p0, LRe/E2;->d:J

    .line 32
    .line 33
    const/4 v7, 0x1

    .line 34
    invoke-virtual/range {v2 .. v8}, LRe/F2;->q(LRe/D2;LRe/D2;JZLandroid/os/Bundle;)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
