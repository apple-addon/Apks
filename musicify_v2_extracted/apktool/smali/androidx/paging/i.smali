.class public final Landroidx/paging/i;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Landroidx/paging/b0<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LNj/C;

.field public final synthetic b:Landroidx/paging/h$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/h$b<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LNj/C;Landroidx/paging/h$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LNj/C;",
            "Landroidx/paging/h$b<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/i;->a:LNj/C;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/i;->b:Landroidx/paging/h$b;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Landroidx/paging/u;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/paging/i;->b:Landroidx/paging/h$b;

    .line 4
    .line 5
    invoke-virtual {v1}, Landroidx/paging/h$b;->a()Landroidx/paging/h;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, Landroidx/paging/i;->a:LNj/C;

    .line 10
    .line 11
    invoke-direct {v0, p0, v1}, Landroidx/paging/u;-><init>(Lei/e;Landroidx/paging/h;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method
