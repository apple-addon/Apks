.class public Landroidx/transition/T$a$a;
.super Landroidx/transition/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/T$a;->onPreDraw()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lw/a;

.field public final synthetic b:Landroidx/transition/T$a;


# direct methods
.method public constructor <init>(Landroidx/transition/T$a;Lw/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/T$a$a;->b:Landroidx/transition/T$a;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/transition/T$a$a;->a:Lw/a;

    .line 4
    .line 5
    invoke-direct {p0}, Landroidx/transition/S;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onTransitionEnd(Landroidx/transition/F;)V
    .locals 2
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/transition/T$a$a;->a:Lw/a;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/transition/T$a$a;->b:Landroidx/transition/T$a;

    .line 4
    .line 5
    iget-object v1, v1, Landroidx/transition/T$a;->b:Landroid/view/ViewGroup;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lw/i;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1, p0}, Landroidx/transition/F;->removeListener(Landroidx/transition/F$j;)Landroidx/transition/F;

    .line 17
    .line 18
    .line 19
    return-void
.end method
