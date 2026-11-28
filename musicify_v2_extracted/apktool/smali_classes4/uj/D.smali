.class public final Luj/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final a:Lvj/g;

.field public final b:Luj/E;


# direct methods
.method public constructor <init>(Lvj/g;Luj/E;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Luj/D;->a:Lvj/g;

    .line 5
    .line 6
    iput-object p2, p0, Luj/D;->b:Luj/E;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Luj/D;->b:Luj/E;

    .line 2
    .line 3
    iget-object v0, v0, Luj/E;->c:Loi/a;

    .line 4
    .line 5
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lxj/f;

    .line 10
    .line 11
    iget-object p0, p0, Luj/D;->a:Lvj/g;

    .line 12
    .line 13
    invoke-virtual {p0, v0}, Lvj/g;->h(Lxj/f;)Luj/z;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
