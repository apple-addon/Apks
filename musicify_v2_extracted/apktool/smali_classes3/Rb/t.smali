.class public final synthetic LRb/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Loi/a;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/a;

.field public final synthetic d:LN8/d;

.field public final synthetic e:Loi/a;


# direct methods
.method public synthetic constructor <init>(Loi/a;Ljava/lang/String;Loi/a;LN8/d;Loi/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LRb/t;->a:Loi/a;

    .line 5
    .line 6
    iput-object p2, p0, LRb/t;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LRb/t;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LRb/t;->d:LN8/d;

    .line 11
    .line 12
    iput-object p5, p0, LRb/t;->e:Loi/a;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    const-string v0, "$this$DisposableEffect"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, LRb/t;->c:Loi/a;

    .line 9
    .line 10
    invoke-interface {p1}, Loi/a;->invoke()Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, LRb/t;->d:LN8/d;

    .line 14
    .line 15
    iget-object v0, p0, LRb/t;->b:Ljava/lang/String;

    .line 16
    .line 17
    invoke-virtual {p1, v0}, LN8/d;->b(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance v1, LRb/v;

    .line 21
    .line 22
    iget-object v2, p0, LRb/t;->a:Loi/a;

    .line 23
    .line 24
    iget-object p0, p0, LRb/t;->e:Loi/a;

    .line 25
    .line 26
    invoke-direct {v1, v2, v0, p0, p1}, LRb/v;-><init>(Loi/a;Ljava/lang/String;Loi/a;LN8/d;)V

    .line 27
    .line 28
    .line 29
    return-object v1
.end method
