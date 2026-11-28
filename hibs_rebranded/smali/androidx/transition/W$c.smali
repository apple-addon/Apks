.class public Landroidx/transition/W$c;
.super Landroidx/transition/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/transition/W;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:Landroidx/transition/W;


# direct methods
.method public constructor <init>(Landroidx/transition/W;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroidx/transition/S;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/transition/W$c;->a:Landroidx/transition/W;

    .line 5
    .line 6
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
    iget-object v0, p0, Landroidx/transition/W$c;->a:Landroidx/transition/W;

    .line 2
    .line 3
    iget v1, v0, Landroidx/transition/W;->c:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    iput v1, v0, Landroidx/transition/W;->c:I

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Landroidx/transition/W;->d:Z

    .line 13
    .line 14
    invoke-virtual {v0}, Landroidx/transition/F;->end()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1, p0}, Landroidx/transition/F;->removeListener(Landroidx/transition/F$j;)Landroidx/transition/F;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onTransitionStart(Landroidx/transition/F;)V
    .locals 1
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object p1, p0, Landroidx/transition/W$c;->a:Landroidx/transition/W;

    .line 2
    .line 3
    iget-boolean v0, p1, Landroidx/transition/W;->d:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroidx/transition/F;->start()V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Landroidx/transition/W$c;->a:Landroidx/transition/W;

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    iput-boolean v0, p1, Landroidx/transition/W;->d:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method
