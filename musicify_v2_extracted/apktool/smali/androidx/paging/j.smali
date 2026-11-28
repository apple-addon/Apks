.class public final Landroidx/paging/j;
.super Landroidx/paging/h$b;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/paging/h$b<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lxa/a;

.field public final synthetic b:LJ4/Y;


# direct methods
.method public constructor <init>(Lxa/a;LJ4/Y;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/paging/j;->a:Lxa/a;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/paging/j;->b:LJ4/Y;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/paging/h$b;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()Landroidx/paging/h;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/paging/h<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Landroidx/paging/j;->a:Lxa/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lxa/a;->a()Landroidx/paging/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Landroidx/paging/j;->b:LJ4/Y;

    .line 8
    .line 9
    check-cast v0, Landroidx/paging/e0;

    .line 10
    .line 11
    new-instance v1, Landroidx/paging/p0;

    .line 12
    .line 13
    invoke-direct {v1, v0, p0}, Landroidx/paging/p0;-><init>(Landroidx/paging/e0;LJ4/Y;)V

    .line 14
    .line 15
    .line 16
    return-object v1
.end method
