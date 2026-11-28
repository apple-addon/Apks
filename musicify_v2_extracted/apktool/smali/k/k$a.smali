.class public final Lk/k$a;
.super LP0/o;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk/k;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:Lk/k;


# direct methods
.method public constructor <init>(Lk/k;)V
    .locals 1

    .line 1
    const/16 v0, 0xb

    .line 2
    .line 3
    invoke-direct {p0, v0}, LP0/o;-><init>(I)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lk/k$a;->b:Lk/k;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 2

    .line 1
    iget-object p0, p0, Lk/k$a;->b:Lk/k;

    .line 2
    .line 3
    iget-object p0, p0, Lk/k;->a:Lk/h;

    .line 4
    .line 5
    iget-object v0, p0, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 6
    .line 7
    const/high16 v1, 0x3f800000    # 1.0f

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lk/h;->a0:Lx2/Q;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Lx2/Q;->d(Lx2/S;)V

    .line 16
    .line 17
    .line 18
    iput-object v1, p0, Lk/h;->a0:Lx2/Q;

    .line 19
    .line 20
    return-void
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object p0, p0, Lk/k$a;->b:Lk/k;

    .line 2
    .line 3
    iget-object p0, p0, Lk/k;->a:Lk/h;

    .line 4
    .line 5
    iget-object p0, p0, Lk/h;->X:Landroidx/appcompat/widget/ActionBarContextView;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Landroidx/appcompat/widget/ActionBarContextView;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
