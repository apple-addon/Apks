.class public final Lo6/d$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo6/d;->d(IILjava/lang/Object;)V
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
    iput-object p1, p0, Lo6/d$a;->a:Lo6/e;

    .line 2
    .line 3
    iput p2, p0, Lo6/d$a;->b:I

    .line 4
    .line 5
    iput p3, p0, Lo6/d$a;->c:I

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
    .locals 4

    .line 1
    iget-object v0, p0, Lo6/d$a;->a:Lo6/e;

    .line 2
    .line 3
    invoke-static {v0}, Lo6/e;->a(Lo6/e;)V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lo6/d$a;->c:I

    .line 7
    .line 8
    iget p0, p0, Lo6/d$a;->b:I

    .line 9
    .line 10
    add-int/2addr v1, p0

    .line 11
    invoke-static {p0, v1}, Lui/j;->n(II)Lui/f;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :goto_0
    move-object v1, p0

    .line 20
    check-cast v1, Lui/e;

    .line 21
    .line 22
    iget-boolean v1, v1, Lui/e;->c:Z

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    move-object v1, p0

    .line 27
    check-cast v1, Lbi/D;

    .line 28
    .line 29
    invoke-virtual {v1}, Lbi/D;->a()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    iget-object v2, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 34
    .line 35
    const/4 v3, 0x0

    .line 36
    invoke-virtual {v2, v1, v3}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_0
    iget-object p0, v0, Lo6/e;->b:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;->invoke()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0
.end method
