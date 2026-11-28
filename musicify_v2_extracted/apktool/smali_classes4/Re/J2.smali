.class public final LRe/J2;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:LRe/F2;


# direct methods
.method public constructor <init>(LRe/F2;J)V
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
    iput-wide p2, p0, LRe/J2;->a:J

    .line 5
    .line 6
    iput-object p1, p0, LRe/J2;->b:LRe/F2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, LRe/J2;->b:LRe/F2;

    .line 2
    .line 3
    iget-object v1, v0, LRe/u1;->a:LRe/R0;

    .line 4
    .line 5
    iget-object v1, v1, LRe/R0;->Q:LRe/w;

    .line 6
    .line 7
    invoke-static {v1}, LRe/R0;->d(LRe/O;)V

    .line 8
    .line 9
    .line 10
    iget-wide v2, p0, LRe/J2;->a:J

    .line 11
    .line 12
    invoke-virtual {v1, v2, v3}, LRe/w;->m(J)V

    .line 13
    .line 14
    .line 15
    const/4 p0, 0x0

    .line 16
    iput-object p0, v0, LRe/F2;->e:LRe/D2;

    .line 17
    .line 18
    return-void
.end method
