.class public final LS/s1;
.super LO0/i$c;
.source "MusicApp"

# interfaces
.implements Lo1/B0;


# instance fields
.field public L:LO0/e$b;


# virtual methods
.method public final q(LO1/c;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    instance-of p1, p2, LS/X0;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    check-cast p2, LS/X0;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p2, 0x0

    .line 9
    :goto_0
    if-nez p2, :cond_1

    .line 10
    .line 11
    new-instance p2, LS/X0;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p2, p1}, LS/X0;-><init>(I)V

    .line 15
    .line 16
    .line 17
    :cond_1
    iget-object p0, p0, LS/s1;->L:LO0/e$b;

    .line 18
    .line 19
    new-instance p1, LS/F$c;

    .line 20
    .line 21
    invoke-direct {p1, p0}, LS/F$c;-><init>(LO0/c$c;)V

    .line 22
    .line 23
    .line 24
    iput-object p1, p2, LS/X0;->c:LS/F;

    .line 25
    .line 26
    return-object p2
.end method
