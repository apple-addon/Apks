.class public final Luj/J;
.super Luj/p;
.source "MusicApp"


# instance fields
.field public final c:Luj/W;


# direct methods
.method public constructor <init>(Luj/H;Luj/W;)V
    .locals 1

    .line 1
    const-string v0, "attributes"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Luj/p;-><init>(Luj/H;)V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Luj/J;->c:Luj/W;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final S0(Luj/H;)Luj/o;
    .locals 1

    .line 1
    new-instance v0, Luj/J;

    .line 2
    .line 3
    iget-object p0, p0, Luj/J;->c:Luj/W;

    .line 4
    .line 5
    invoke-direct {v0, p1, p0}, Luj/J;-><init>(Luj/H;Luj/W;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public final U()Luj/W;
    .locals 0

    .line 1
    iget-object p0, p0, Luj/J;->c:Luj/W;

    .line 2
    .line 3
    return-object p0
.end method
