.class public final LO0/h$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO0/h;->b(LO0/i;Lz0/n;)LO0/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "LO0/i;",
        "LO0/i$b;",
        "LO0/i;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lz0/n;


# direct methods
.method public constructor <init>(Lz0/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO0/h$b;->a:Lz0/n;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, LO0/i;

    .line 2
    .line 3
    check-cast p2, LO0/i$b;

    .line 4
    .line 5
    instance-of v0, p2, LO0/g;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    check-cast p2, LO0/g;

    .line 10
    .line 11
    iget-object p2, p2, LO0/g;->b:Loi/q;

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    invoke-static {v0, p2}, Lkotlin/jvm/internal/J;->d(ILjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    sget-object v0, LO0/i$a;->a:LO0/i$a;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    iget-object p0, p0, LO0/h$b;->a:Lz0/n;

    .line 25
    .line 26
    invoke-interface {p2, v0, p0, v1}, Loi/q;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p2

    .line 30
    check-cast p2, LO0/i;

    .line 31
    .line 32
    invoke-static {p2, p0}, LO0/h;->b(LO0/i;Lz0/n;)LO0/i;

    .line 33
    .line 34
    .line 35
    move-result-object p2

    .line 36
    :cond_0
    invoke-interface {p1, p2}, LO0/i;->d1(LO0/i;)LO0/i;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method
