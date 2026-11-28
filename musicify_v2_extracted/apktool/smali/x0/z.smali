.class public final synthetic Lx0/z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LNj/G;

.field public final synthetic c:Lw0/i6;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LNj/G;Lw0/i6;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx0/z;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lx0/z;->b:LNj/G;

    .line 7
    .line 8
    iput-object p3, p0, Lx0/z;->c:Lw0/i6;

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
    new-instance v0, LK/x;

    .line 4
    .line 5
    iget-object v1, p0, Lx0/z;->b:LNj/G;

    .line 6
    .line 7
    iget-object v2, p0, Lx0/z;->c:Lw0/i6;

    .line 8
    .line 9
    const/4 v3, 0x5

    .line 10
    invoke-direct {v0, v1, v3, v2}, LK/x;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lw1/H;->a:[Lvi/l;

    .line 14
    .line 15
    sget-object v1, Lw1/p;->c:Lw1/K;

    .line 16
    .line 17
    new-instance v2, Lw1/a;

    .line 18
    .line 19
    iget-object p0, p0, Lx0/z;->a:Ljava/lang/String;

    .line 20
    .line 21
    invoke-direct {v2, p0, v0}, Lw1/a;-><init>(Ljava/lang/String;Lai/f;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, v1, v2}, Lw1/L;->d(Lw1/K;Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
