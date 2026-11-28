.class public final synthetic LNd/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LPd/b$a;


# instance fields
.field public final synthetic a:LNd/l;

.field public final synthetic b:LHd/l;


# direct methods
.method public synthetic constructor <init>(LNd/l;LHd/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LNd/h;->a:LNd/l;

    .line 5
    .line 6
    iput-object p2, p0, LNd/h;->b:LHd/l;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LNd/h;->a:LNd/l;

    .line 2
    .line 3
    iget-object v0, v0, LNd/l;->c:LOd/d;

    .line 4
    .line 5
    iget-object p0, p0, LNd/h;->b:LHd/l;

    .line 6
    .line 7
    invoke-interface {v0, p0}, LOd/d;->U(LHd/l;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
