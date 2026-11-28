.class public final synthetic Landroidx/transition/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY/e$a;


# instance fields
.field public final synthetic a:Ljava/lang/Runnable;

.field public final synthetic b:Landroidx/transition/F;

.field public final synthetic c:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Runnable;Landroidx/transition/F;Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/transition/m;->a:Ljava/lang/Runnable;

    iput-object p2, p0, Landroidx/transition/m;->b:Landroidx/transition/F;

    iput-object p3, p0, Landroidx/transition/m;->c:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public final onCancel()V
    .locals 3

    .line 1
    iget-object v0, p0, Landroidx/transition/m;->a:Ljava/lang/Runnable;

    iget-object v1, p0, Landroidx/transition/m;->b:Landroidx/transition/F;

    iget-object v2, p0, Landroidx/transition/m;->c:Ljava/lang/Runnable;

    invoke-static {v0, v1, v2}, Landroidx/transition/n;->x(Ljava/lang/Runnable;Landroidx/transition/F;Ljava/lang/Runnable;)V

    return-void
.end method
