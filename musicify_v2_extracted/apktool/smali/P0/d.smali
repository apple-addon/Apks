.class public final LP0/d;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/r;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/r<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LP0/b;

.field public final synthetic b:Lo1/E;


# direct methods
.method public constructor <init>(LP0/b;Lo1/E;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP0/d;->a:LP0/b;

    .line 2
    .line 3
    iput-object p2, p0, LP0/d;->b:Lo1/E;

    .line 4
    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    check-cast p3, Ljava/lang/Number;

    .line 14
    .line 15
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 16
    .line 17
    .line 18
    move-result p3

    .line 19
    check-cast p4, Ljava/lang/Number;

    .line 20
    .line 21
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 22
    .line 23
    .line 24
    move-result p4

    .line 25
    iget-object v0, p0, LP0/d;->a:LP0/b;

    .line 26
    .line 27
    iget-object v1, v0, LP0/b;->f:Landroid/graphics/Rect;

    .line 28
    .line 29
    invoke-virtual {v1, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p0, LP0/d;->b:Lo1/E;

    .line 33
    .line 34
    iget p0, p0, Lo1/E;->b:I

    .line 35
    .line 36
    iget-object p1, v0, LP0/b;->a:LP0/q;

    .line 37
    .line 38
    iget-object p2, v0, LP0/b;->f:Landroid/graphics/Rect;

    .line 39
    .line 40
    iget-object p1, p1, LP0/q;->a:Landroid/view/autofill/AutofillManager;

    .line 41
    .line 42
    iget-object p3, v0, LP0/b;->c:Landroidx/compose/ui/platform/a;

    .line 43
    .line 44
    invoke-virtual {p1, p3, p0, p2}, Landroid/view/autofill/AutofillManager;->requestAutofill(Landroid/view/View;ILandroid/graphics/Rect;)V

    .line 45
    .line 46
    .line 47
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 48
    .line 49
    return-object p0
.end method
