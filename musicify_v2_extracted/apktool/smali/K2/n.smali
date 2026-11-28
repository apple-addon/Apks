.class public final LK2/n;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "LK2/Y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LK2/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LK2/m<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LK2/m;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK2/m<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK2/n;->a:LK2/m;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LK2/n;->a:LK2/m;

    .line 2
    .line 3
    iget-object p0, p0, LK2/m;->j:Lai/t;

    .line 4
    .line 5
    invoke-virtual {p0}, Lai/t;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LK2/l0;

    .line 10
    .line 11
    invoke-interface {p0}, LK2/l0;->e()LK2/Y;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
