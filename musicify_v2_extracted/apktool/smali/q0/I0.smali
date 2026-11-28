.class public final synthetic Lq0/I0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lq0/E0;


# direct methods
.method public synthetic constructor <init>(ZLjava/lang/String;Lq0/E0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lq0/I0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lq0/I0;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lq0/I0;->c:Lq0/E0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lw1/L;

    .line 2
    .line 3
    iget-boolean v0, p0, Lq0/I0;->a:Z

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
    iget-object v0, p0, Lq0/I0;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lw1/H;->l(Ljava/lang/String;Lw1/L;)V

    .line 14
    .line 15
    .line 16
    new-instance v0, LAa/f;

    .line 17
    .line 18
    iget-object p0, p0, Lq0/I0;->c:Lq0/E0;

    .line 19
    .line 20
    const/16 v1, 0xf

    .line 21
    .line 22
    invoke-direct {v0, p0, v1}, LAa/f;-><init>(Ljava/lang/Object;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lw1/p;->v:Lw1/K;

    .line 26
    .line 27
    new-instance v1, Lw1/a;

    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-direct {v1, v2, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p1, p0, v1}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
