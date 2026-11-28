.class public final synthetic LMf/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/j;


# instance fields
.field public a:Ljava/lang/Object;

.field public b:Ljava/lang/Object;


# virtual methods
.method public a(Ljava/lang/Object;)LVe/k;
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    iget-object v0, p0, LMf/f;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, LMf/u;

    .line 6
    .line 7
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 8
    .line 9
    .line 10
    move-result-wide v5

    .line 11
    new-instance v1, LMf/s;

    .line 12
    .line 13
    iget-object p0, p0, LMf/f;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast p0, LMf/g;

    .line 16
    .line 17
    iget-object v2, p0, LMf/g;->b:LMf/t;

    .line 18
    .line 19
    iget-wide v3, v0, LMf/u;->a:J

    .line 20
    .line 21
    invoke-direct/range {v1 .. v6}, LMf/s;-><init>(LMf/t;JJ)V

    .line 22
    .line 23
    .line 24
    invoke-static {v1}, LVe/n;->e(Ljava/lang/Object;)LVe/F;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    return-object p0
.end method
