.class public final synthetic Lla/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LY0/e;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LY0/e;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lla/n0;->a:LY0/e;

    .line 5
    .line 6
    iput-wide p2, p0, Lla/n0;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, LX0/c;

    .line 2
    .line 3
    const-string v0, "$this$onDrawWithContent"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, LSb/p5;

    .line 9
    .line 10
    const/4 v1, 0x6

    .line 11
    invoke-direct {v0, p1, v1}, LSb/p5;-><init>(Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    iget-wide v1, p0, Lla/n0;->b:J

    .line 15
    .line 16
    iget-object p0, p0, Lla/n0;->a:LY0/e;

    .line 17
    .line 18
    invoke-interface {p1, v1, v2, p0, v0}, LX0/e;->h1(JLY0/e;Loi/l;)V

    .line 19
    .line 20
    .line 21
    invoke-static {p1, p0}, LY0/g;->a(LX0/e;LY0/e;)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
