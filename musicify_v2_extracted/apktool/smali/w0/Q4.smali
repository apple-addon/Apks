.class public final synthetic Lw0/Q4;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lw0/N4;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;Lw0/N4;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/Q4;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lw0/Q4;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lw0/Q4;->c:Lw0/N4;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Lw1/L;

    .line 2
    .line 3
    iget-boolean v0, p0, Lw0/Q4;->a:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {p1, v0}, Lw1/H;->k(Lw1/L;I)V

    .line 9
    .line 10
    .line 11
    :cond_0
    new-instance v0, LBa/J;

    .line 12
    .line 13
    iget-object v1, p0, Lw0/Q4;->c:Lw0/N4;

    .line 14
    .line 15
    const/16 v2, 0xc

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, LBa/J;-><init>(Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 21
    .line 22
    sget-object v1, Lw1/p;->v:Lw1/K;

    .line 23
    .line 24
    new-instance v2, Lw1/a;

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    invoke-direct {v2, v3, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {p1, v1, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    iget-object p0, p0, Lw0/Q4;->b:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static {p0, p1}, Lw1/H;->l(Ljava/lang/String;Lw1/L;)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
