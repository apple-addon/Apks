.class public Landroidx/transition/W$a;
.super Landroidx/transition/S;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/transition/W;->runAnimators()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/transition/F;

.field public final synthetic b:Landroidx/transition/W;


# direct methods
.method public constructor <init>(Landroidx/transition/W;Landroidx/transition/F;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/transition/W$a;->b:Landroidx/transition/W;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/transition/W$a;->a:Landroidx/transition/F;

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
    .locals 1
    .param p1    # Landroidx/transition/F;
        .annotation build Lf/O;
        .end annotation
    .end param

    .line 1
    iget-object v0, p0, Landroidx/transition/W$a;->a:Landroidx/transition/F;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/transition/F;->runAnimators()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, p0}, Landroidx/transition/F;->removeListener(Landroidx/transition/F$j;)Landroidx/transition/F;

    .line 7
    .line 8
    .line 9
    return-void
.end method
