.class public final synthetic LW/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LW/H;

.field public final synthetic b:LW/V;


# direct methods
.method public synthetic constructor <init>(LW/H;LW/V;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LW/S;->a:LW/H;

    .line 5
    .line 6
    iput-object p2, p0, LW/S;->b:LW/V;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lm1/N0;

    .line 2
    .line 3
    check-cast p2, LO1/a;

    .line 4
    .line 5
    new-instance v0, LW/X;

    .line 6
    .line 7
    iget-object v1, p0, LW/S;->a:LW/H;

    .line 8
    .line 9
    invoke-direct {v0, v1, p1}, LW/X;-><init>(LW/H;Lm1/N0;)V

    .line 10
    .line 11
    .line 12
    iget-wide p1, p2, LO1/a;->a:J

    .line 13
    .line 14
    iget-object p0, p0, LW/S;->b:LW/V;

    .line 15
    .line 16
    invoke-interface {p0, v0, p1, p2}, LW/V;->a(LW/X;J)Lm1/b0;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method
