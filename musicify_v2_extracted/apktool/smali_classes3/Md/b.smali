.class public final synthetic LMd/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPd/b$a;


# instance fields
.field public final synthetic a:LMd/c;

.field public final synthetic b:LHd/l;

.field public final synthetic c:LHd/p;


# direct methods
.method public synthetic constructor <init>(LMd/c;LHd/l;LHd/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LMd/b;->a:LMd/c;

    .line 5
    .line 6
    iput-object p2, p0, LMd/b;->b:LHd/l;

    .line 7
    .line 8
    iput-object p3, p0, LMd/b;->c:LHd/p;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LMd/b;->a:LMd/c;

    .line 2
    .line 3
    iget-object v1, v0, LMd/c;->d:LOd/d;

    .line 4
    .line 5
    iget-object v2, p0, LMd/b;->b:LHd/l;

    .line 6
    .line 7
    iget-object p0, p0, LMd/b;->c:LHd/p;

    .line 8
    .line 9
    invoke-interface {v1, v2, p0}, LOd/d;->u0(LHd/l;LHd/p;)LOd/b;

    .line 10
    .line 11
    .line 12
    iget-object p0, v0, LMd/c;->a:LNd/q;

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    invoke-interface {p0, v2, v0}, LNd/q;->b(LHd/u;I)V

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x0

    .line 19
    return-object p0
.end method
