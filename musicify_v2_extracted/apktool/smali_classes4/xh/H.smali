.class public final Lxh/H;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Lz0/S;",
        "Lz0/Q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lxh/Q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/Q<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ljava/lang/Integer;",
            "Lxh/Y<",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic c:LNj/G;


# direct methods
.method public constructor <init>(LNj/G;Loi/l;Lxh/Q;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lxh/H;->a:Lxh/Q;

    .line 2
    .line 3
    iput-object p2, p0, Lxh/H;->b:Loi/l;

    .line 4
    .line 5
    iput-object p1, p0, Lxh/H;->c:LNj/G;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    const-string v0, "$this$DisposableEffect"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance p1, Lxh/G;

    .line 9
    .line 10
    iget-object v0, p0, Lxh/H;->c:LNj/G;

    .line 11
    .line 12
    iget-object v1, p0, Lxh/H;->b:Loi/l;

    .line 13
    .line 14
    iget-object p0, p0, Lxh/H;->a:Lxh/Q;

    .line 15
    .line 16
    invoke-direct {p1, v0, v1, p0}, Lxh/G;-><init>(LNj/G;Loi/l;Lxh/Q;)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lxh/Q;->d:Ljava/util/LinkedHashSet;

    .line 20
    .line 21
    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    new-instance v0, Lxh/F;

    .line 25
    .line 26
    invoke-direct {v0, p0, p1}, Lxh/F;-><init>(Lxh/Q;Lxh/G;)V

    .line 27
    .line 28
    .line 29
    return-object v0
.end method
