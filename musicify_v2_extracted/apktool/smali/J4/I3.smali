.class public final synthetic LJ4/I3;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/i4$f;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lz3/G;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lz3/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/I3;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/I3;->b:Lz3/G;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final g(LJ4/G2;LJ4/q2$e;I)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object p3, p0, LJ4/I3;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, LJ4/I3;->b:Lz3/G;

    .line 4
    .line 5
    invoke-virtual {p1, p2}, LJ4/G2;->z(LJ4/q2$e;)LJ4/q2$e;

    .line 6
    .line 7
    .line 8
    move-result-object p2

    .line 9
    iget-object v0, p1, LJ4/G2;->e:LJ4/q2$b;

    .line 10
    .line 11
    iget-object p1, p1, LJ4/G2;->k:LJ4/q2;

    .line 12
    .line 13
    invoke-interface {v0, p1, p2, p3, p0}, LJ4/q2$b;->d(LJ4/q2;LJ4/q2$e;Ljava/lang/String;Lz3/G;)LZf/o;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
