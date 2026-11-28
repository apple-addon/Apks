.class public final LS1/m;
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
.field public final synthetic a:LS1/L;

.field public final synthetic b:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:LS1/T;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:LO1/n;


# direct methods
.method public constructor <init>(LS1/L;Loi/a;LS1/T;Ljava/lang/String;LO1/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LS1/L;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "LS1/T;",
            "Ljava/lang/String;",
            "LO1/n;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LS1/m;->a:LS1/L;

    .line 2
    .line 3
    iput-object p2, p0, LS1/m;->b:Loi/a;

    .line 4
    .line 5
    iput-object p3, p0, LS1/m;->c:LS1/T;

    .line 6
    .line 7
    iput-object p4, p0, LS1/m;->d:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LS1/m;->e:LO1/n;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lz0/S;

    .line 2
    .line 3
    iget-object p1, p0, LS1/m;->a:LS1/L;

    .line 4
    .line 5
    iget-object v0, p1, LS1/L;->Q:Landroid/view/WindowManager$LayoutParams;

    .line 6
    .line 7
    iget-object v1, p1, LS1/L;->M:Landroid/view/WindowManager;

    .line 8
    .line 9
    invoke-interface {v1, p1, v0}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LS1/m;->d:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v1, p0, LS1/m;->e:LO1/n;

    .line 15
    .line 16
    iget-object v2, p0, LS1/m;->b:Loi/a;

    .line 17
    .line 18
    iget-object p0, p0, LS1/m;->c:LS1/T;

    .line 19
    .line 20
    invoke-virtual {p1, v2, p0, v0, v1}, LS1/L;->l(Loi/a;LS1/T;Ljava/lang/String;LO1/n;)V

    .line 21
    .line 22
    .line 23
    new-instance p0, LS1/l;

    .line 24
    .line 25
    invoke-direct {p0, p1}, LS1/l;-><init>(LS1/L;)V

    .line 26
    .line 27
    .line 28
    return-object p0
.end method
