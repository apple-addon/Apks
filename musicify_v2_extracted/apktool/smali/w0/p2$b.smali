.class public final Lw0/p2$b;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lw0/p2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final d:LNj/G;

.field public final e:LI/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/c<",
            "Ljava/lang/Float;",
            "LI/o;",
            ">;"
        }
    .end annotation
.end field

.field public final f:LO/l;


# direct methods
.method public constructor <init>(ZLNj/G;LI/c;LO/l;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Le/t;-><init>(Z)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lw0/p2$b;->d:LNj/G;

    .line 5
    .line 6
    iput-object p3, p0, Lw0/p2$b;->e:LI/c;

    .line 7
    .line 8
    iput-object p4, p0, Lw0/p2$b;->f:LO/l;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    new-instance v0, Lw0/p2$b$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lw0/p2$b$a;-><init>(Lw0/p2$b;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x3

    .line 8
    iget-object p0, p0, Lw0/p2$b;->d:LNj/G;

    .line 9
    .line 10
    invoke-static {p0, v1, v1, v0, v2}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final b()V
    .locals 0

    .line 1
    iget-object p0, p0, Lw0/p2$b;->f:LO/l;

    .line 2
    .line 3
    invoke-virtual {p0}, LO/l;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final c(Le/b;)V
    .locals 2

    .line 1
    new-instance v0, Lw0/p2$b$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lw0/p2$b$b;-><init>(Lw0/p2$b;Le/b;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    iget-object p0, p0, Lw0/p2$b;->d:LNj/G;

    .line 9
    .line 10
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public final d(Le/b;)V
    .locals 2

    .line 1
    new-instance v0, Lw0/p2$b$c;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lw0/p2$b$c;-><init>(Lw0/p2$b;Le/b;Lkotlin/coroutines/Continuation;)V

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x3

    .line 8
    iget-object p0, p0, Lw0/p2$b;->d:LNj/G;

    .line 9
    .line 10
    invoke-static {p0, v1, v1, v0, p1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 11
    .line 12
    .line 13
    return-void
.end method
