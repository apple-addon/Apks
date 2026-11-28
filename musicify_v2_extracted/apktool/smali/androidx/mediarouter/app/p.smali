.class public final Landroidx/mediarouter/app/p;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LN4/m$g;

.field public final synthetic b:Landroidx/mediarouter/app/o$d$c;


# direct methods
.method public constructor <init>(Landroidx/mediarouter/app/o$d$c;LN4/m$g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/mediarouter/app/p;->b:Landroidx/mediarouter/app/o$d$c;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/mediarouter/app/p;->a:LN4/m$g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Landroidx/mediarouter/app/p;->b:Landroidx/mediarouter/app/o$d$c;

    .line 2
    .line 3
    iget-object v0, p1, Landroidx/mediarouter/app/o$d$c;->y:Landroidx/mediarouter/app/o$d;

    .line 4
    .line 5
    iget-object v0, v0, Landroidx/mediarouter/app/o$d;->j:Landroidx/mediarouter/app/o;

    .line 6
    .line 7
    iget-object p0, p0, Landroidx/mediarouter/app/p;->a:LN4/m$g;

    .line 8
    .line 9
    iput-object p0, v0, Landroidx/mediarouter/app/o;->H:LN4/m$g;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p0, v0}, LN4/m$g;->l(Z)V

    .line 13
    .line 14
    .line 15
    iget-object p0, p1, Landroidx/mediarouter/app/o$d$c;->v:Landroid/widget/ImageView;

    .line 16
    .line 17
    const/4 v0, 0x4

    .line 18
    invoke-virtual {p0, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p1, Landroidx/mediarouter/app/o$d$c;->w:Landroid/widget/ProgressBar;

    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    invoke-virtual {p0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
