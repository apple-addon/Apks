.class public final Lo6/d$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo6/d;->e(II)V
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
    iput-object p1, p0, Lo6/d$c;->a:Lo6/e;

    .line 2
    .line 3
    iput p2, p0, Lo6/d$c;->b:I

    .line 4
    .line 5
    iput p3, p0, Lo6/d$c;->c:I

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
    .locals 3

    .line 1
    iget-object v0, p0, Lo6/d$c;->a:Lo6/e;

    .line 2
    .line 3
    invoke-static {v0}, Lo6/e;->a(Lo6/e;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 7
    .line 8
    iget v2, p0, Lo6/d$c;->b:I

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Lcom/airbnb/epoxy/w;

    .line 15
    .line 16
    iget p0, p0, Lo6/d$c;->c:I

    .line 17
    .line 18
    invoke-virtual {v1, p0, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, v0, Lo6/e;->b:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;->invoke()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
