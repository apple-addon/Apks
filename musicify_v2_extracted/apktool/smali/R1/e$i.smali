.class public final LR1/e$i;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR1/e;->d(Loi/l;Lz0/n;I)Loi/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lo1/E;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Landroid/content/Context;",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic c:Lz0/x;

.field public final synthetic d:LL0/n;

.field public final synthetic e:I

.field public final synthetic f:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/content/Context;Loi/l;Lz0/x;LL0/n;ILandroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Loi/l<",
            "-",
            "Landroid/content/Context;",
            "+TT;>;",
            "Lz0/x;",
            "LL0/n;",
            "I",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LR1/e$i;->a:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, LR1/e$i;->b:Loi/l;

    .line 4
    .line 5
    iput-object p3, p0, LR1/e$i;->c:Lz0/x;

    .line 6
    .line 7
    iput-object p4, p0, LR1/e$i;->d:LL0/n;

    .line 8
    .line 9
    iput p5, p0, LR1/e$i;->e:I

    .line 10
    .line 11
    iput-object p6, p0, LR1/e$i;->f:Landroid/view/View;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 15
    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 7

    .line 1
    new-instance v0, LR1/s;

    .line 2
    .line 3
    const-string v1, "null cannot be cast to non-null type androidx.compose.ui.node.Owner"

    .line 4
    .line 5
    iget-object v2, p0, LR1/e$i;->f:Landroid/view/View;

    .line 6
    .line 7
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    move-object v6, v2

    .line 11
    check-cast v6, Lo1/q0;

    .line 12
    .line 13
    iget-object v2, p0, LR1/e$i;->b:Loi/l;

    .line 14
    .line 15
    iget-object v3, p0, LR1/e$i;->c:Lz0/x;

    .line 16
    .line 17
    iget-object v1, p0, LR1/e$i;->a:Landroid/content/Context;

    .line 18
    .line 19
    iget-object v4, p0, LR1/e$i;->d:LL0/n;

    .line 20
    .line 21
    iget v5, p0, LR1/e$i;->e:I

    .line 22
    .line 23
    invoke-direct/range {v0 .. v6}, LR1/s;-><init>(Landroid/content/Context;Loi/l;Lz0/x;LL0/n;ILo1/q0;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, LR1/b;->getLayoutNode()Lo1/E;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method
