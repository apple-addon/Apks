.class public final LRb/v;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/a;

.field public final synthetic d:LN8/d;


# direct methods
.method public constructor <init>(Loi/a;Ljava/lang/String;Loi/a;LN8/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/v;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, LRb/v;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LRb/v;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LRb/v;->d:LN8/d;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 2

    .line 1
    iget-object v0, p0, LRb/v;->b:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, LRb/v;->d:LN8/d;

    .line 4
    .line 5
    :try_start_0
    iget-object p0, p0, LRb/v;->c:Loi/a;

    .line 6
    .line 7
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {v1, v0}, LN8/d;->l(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p0

    .line 15
    invoke-virtual {v1, v0}, LN8/d;->l(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    throw p0
.end method
