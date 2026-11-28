.class public final synthetic LJ4/c4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/k$a;


# instance fields
.field public final synthetic a:LJ4/i4$f;

.field public final synthetic b:LJ4/G2;

.field public final synthetic c:LJ4/q2$e;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(LJ4/i4$f;LJ4/G2;LJ4/q2$e;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/c4;->a:LJ4/i4$f;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/c4;->b:LJ4/G2;

    .line 7
    .line 8
    iput-object p3, p0, LJ4/c4;->c:LJ4/q2$e;

    .line 9
    .line 10
    iput p4, p0, LJ4/c4;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()LZf/q;
    .locals 3

    .line 1
    iget-object v0, p0, LJ4/c4;->a:LJ4/i4$f;

    .line 2
    .line 3
    iget-object v1, p0, LJ4/c4;->b:LJ4/G2;

    .line 4
    .line 5
    iget-object v2, p0, LJ4/c4;->c:LJ4/q2$e;

    .line 6
    .line 7
    iget p0, p0, LJ4/c4;->d:I

    .line 8
    .line 9
    invoke-interface {v0, v1, v2, p0}, LJ4/i4$f;->g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    check-cast p0, LZf/q;

    .line 14
    .line 15
    return-object p0
.end method
