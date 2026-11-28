.class public final synthetic LW/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LW/s;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LW/s;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/w;->a:LW/s;

    .line 5
    .line 6
    iput-wide p2, p0, LW/w;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, LI/c;

    .line 2
    .line 3
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LO1/j;

    .line 8
    .line 9
    iget-wide v0, p1, LO1/j;->a:J

    .line 10
    .line 11
    iget-wide v2, p0, LW/w;->b:J

    .line 12
    .line 13
    invoke-static {v0, v1, v2, v3}, LO1/j;->c(JJ)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    sget p1, LW/s;->t:I

    .line 18
    .line 19
    iget-object p0, p0, LW/w;->a:LW/s;

    .line 20
    .line 21
    invoke-virtual {p0, v0, v1}, LW/s;->g(J)V

    .line 22
    .line 23
    .line 24
    iget-object p0, p0, LW/s;->c:LN5/P;

    .line 25
    .line 26
    invoke-virtual {p0}, LN5/P;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0
.end method
