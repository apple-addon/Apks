.class public final synthetic LI/p0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/F;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:LI/h;

.field public final synthetic d:LI/s;

.field public final synthetic e:LI/n;

.field public final synthetic f:F

.field public final synthetic g:Loi/l;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/F;Ljava/lang/Object;LI/h;LI/s;LI/n;FLoi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI/p0;->a:Lkotlin/jvm/internal/F;

    .line 5
    .line 6
    iput-object p2, p0, LI/p0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    iput-object p3, p0, LI/p0;->c:LI/h;

    .line 9
    .line 10
    iput-object p4, p0, LI/p0;->d:LI/s;

    .line 11
    .line 12
    iput-object p5, p0, LI/p0;->e:LI/n;

    .line 13
    .line 14
    iput p6, p0, LI/p0;->f:F

    .line 15
    .line 16
    iput-object p7, p0, LI/p0;->g:Loi/l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    new-instance v0, LI/k;

    .line 8
    .line 9
    iget-object p1, p0, LI/p0;->c:LI/h;

    .line 10
    .line 11
    move-wide v4, v1

    .line 12
    invoke-interface {p1}, LI/h;->e()LI/S0;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-interface {p1}, LI/h;->g()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v6

    .line 20
    new-instance v9, LI/s0;

    .line 21
    .line 22
    iget-object v10, p0, LI/p0;->e:LI/n;

    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v9, v10, v1}, LI/s0;-><init>(Ljava/lang/Object;I)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, LI/p0;->b:Ljava/lang/Object;

    .line 29
    .line 30
    iget-object v3, p0, LI/p0;->d:LI/s;

    .line 31
    .line 32
    move-wide v7, v4

    .line 33
    invoke-direct/range {v0 .. v9}, LI/k;-><init>(Ljava/lang/Object;LI/S0;LI/s;JLjava/lang/Object;JLoi/a;)V

    .line 34
    .line 35
    .line 36
    iget v3, p0, LI/p0;->f:F

    .line 37
    .line 38
    iget-object v6, p0, LI/p0;->g:Loi/l;

    .line 39
    .line 40
    move-wide v1, v4

    .line 41
    move-object v5, v10

    .line 42
    move-object v4, p1

    .line 43
    invoke-static/range {v0 .. v6}, LI/v0;->g(LI/k;JFLI/h;LI/n;Loi/l;)V

    .line 44
    .line 45
    .line 46
    iget-object p0, p0, LI/p0;->a:Lkotlin/jvm/internal/F;

    .line 47
    .line 48
    iput-object v0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 49
    .line 50
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method
