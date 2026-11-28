.class public final Landroidx/paging/u$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/u;-><init>(Lei/e;Landroidx/paging/h;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/paging/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/u<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/paging/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/u<",
            "TKey;TValue;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Landroidx/paging/u$b;->a:Landroidx/paging/u;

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
    .locals 2

    .line 1
    iget-object p0, p0, Landroidx/paging/u$b;->a:Landroidx/paging/u;

    .line 2
    .line 3
    iget-object v0, p0, Landroidx/paging/u;->c:Landroidx/paging/h;

    .line 4
    .line 5
    new-instance v1, Landroidx/paging/v;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Landroidx/paging/v;-><init>(Landroidx/paging/u;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, v1}, Landroidx/paging/h;->f(Landroidx/paging/v;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Landroidx/paging/u;->c:Landroidx/paging/h;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/paging/h;->c()V

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
