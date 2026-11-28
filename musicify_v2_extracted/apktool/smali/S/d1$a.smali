.class public final LS/d1$a;
.super LS/d1;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS/d1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public L:Lm1/o;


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
    new-instance p1, LS/a$a;

    .line 18
    .line 19
    iget-object p0, p0, LS/d1$a;->L:Lm1/o;

    .line 20
    .line 21
    invoke-direct {p1, p0}, LS/a$a;-><init>(Lm1/o;)V

    .line 22
    .line 23
    .line 24
    new-instance p0, LS/F$a;

    .line 25
    .line 26
    invoke-direct {p0, p1}, LS/F$a;-><init>(LS/a$a;)V

    .line 27
    .line 28
    .line 29
    iput-object p0, p2, LS/X0;->c:LS/F;

    .line 30
    .line 31
    return-object p2
.end method
