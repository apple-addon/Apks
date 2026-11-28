.class public final synthetic LO/G;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# instance fields
.field public final synthetic a:Loi/l;


# direct methods
.method public synthetic constructor <init>(Loi/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO/G;->a:Loi/l;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li1/x;

    .line 2
    .line 3
    check-cast p2, Li1/x;

    .line 4
    .line 5
    check-cast p3, LU0/c;

    .line 6
    .line 7
    iget-wide p1, p2, Li1/x;->c:J

    .line 8
    .line 9
    new-instance p3, LU0/c;

    .line 10
    .line 11
    invoke-direct {p3, p1, p2}, LU0/c;-><init>(J)V

    .line 12
    .line 13
    .line 14
    iget-object p0, p0, LO/G;->a:Loi/l;

    .line 15
    .line 16
    invoke-interface {p0, p3}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0
.end method
