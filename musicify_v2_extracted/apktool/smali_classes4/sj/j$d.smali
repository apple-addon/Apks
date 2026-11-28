.class public final synthetic Lsj/j$d;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsj/j;-><init>(Lqj/n;LYi/b;Laj/c;Laj/a;LEi/b0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lvj/g;",
        "Lsj/j$a;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lvj/g;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lsj/j$a;

    .line 9
    .line 10
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lsj/j;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Lsj/j$a;-><init>(Lsj/j;Lvj/g;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method
