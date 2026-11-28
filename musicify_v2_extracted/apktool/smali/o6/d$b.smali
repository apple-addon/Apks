.class public final Lo6/d$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo6/d;->a(II)V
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
.field public final synthetic a:Lo6/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo6/e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public constructor <init>(Lo6/e;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo6/e<",
            "Ljava/lang/Object;",
            ">;II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo6/d$b;->a:Lo6/e;

    .line 2
    .line 3
    iput p2, p0, Lo6/d$b;->b:I

    .line 4
    .line 5
    iput p3, p0, Lo6/d$b;->c:I

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, Lo6/d$b;->a:Lo6/e;

    .line 2
    .line 3
    invoke-static {v0}, Lo6/e;->a(Lo6/e;)V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iget v2, p0, Lo6/d$b;->b:I

    .line 8
    .line 9
    invoke-static {v1, v2}, Lui/j;->n(II)Lui/f;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    :goto_0
    move-object v2, v1

    .line 18
    check-cast v2, Lui/e;

    .line 19
    .line 20
    iget-boolean v2, v2, Lui/e;->c:Z

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    move-object v2, v1

    .line 25
    check-cast v2, Lbi/D;

    .line 26
    .line 27
    invoke-virtual {v2}, Lbi/D;->a()I

    .line 28
    .line 29
    .line 30
    iget-object v2, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    iget v4, p0, Lo6/d$b;->c:I

    .line 34
    .line 35
    invoke-virtual {v2, v4, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    iget-object p0, v0, Lo6/e;->b:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;->invoke()Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 45
    .line 46
    return-object p0
.end method
