.class public final Lhk/c;
.super Lde/f;
.source "MusicApp"


# instance fields
.field public final synthetic b:Lhk/e;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ldk/e;


# direct methods
.method public constructor <init>(Lhk/e;Ljava/lang/String;Ldk/e;)V
    .locals 1

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lde/f;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lhk/c;->b:Lhk/e;

    .line 7
    .line 8
    iput-object p2, p0, Lhk/c;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p3, p0, Lhk/c;->d:Ldk/e;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final D0(Ljava/lang/String;)V
    .locals 3

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lgk/t;

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    iget-object v2, p0, Lhk/c;->d:Ldk/e;

    .line 10
    .line 11
    invoke-direct {v0, p1, v1, v2}, Lgk/t;-><init>(Ljava/io/Serializable;ZLdk/e;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p0, Lhk/c;->b:Lhk/e;

    .line 15
    .line 16
    iget-object p0, p0, Lhk/c;->c:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p1, v0, p0}, Lhk/e;->F(Lgk/l;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public final a()Lde/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lhk/c;->b:Lhk/e;

    .line 2
    .line 3
    iget-object p0, p0, Lhk/e;->b:Lgk/c;

    .line 4
    .line 5
    iget-object p0, p0, Lgk/c;->b:Lik/c;

    .line 6
    .line 7
    return-object p0
.end method
