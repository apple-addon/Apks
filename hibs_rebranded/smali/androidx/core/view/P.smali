.class public final synthetic Landroidx/core/view/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/u;


# instance fields
.field public final synthetic a:Landroidx/core/view/Q;

.field public final synthetic b:Landroidx/core/view/V;


# direct methods
.method public synthetic constructor <init>(Landroidx/core/view/Q;Landroidx/core/view/V;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/core/view/P;->a:Landroidx/core/view/Q;

    iput-object p2, p0, Landroidx/core/view/P;->b:Landroidx/core/view/V;

    return-void
.end method


# virtual methods
.method public final c(Landroidx/lifecycle/y;Landroidx/lifecycle/p$a;)V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/core/view/P;->a:Landroidx/core/view/Q;

    iget-object v1, p0, Landroidx/core/view/P;->b:Landroidx/core/view/V;

    invoke-static {v0, v1, p1, p2}, Landroidx/core/view/Q;->b(Landroidx/core/view/Q;Landroidx/core/view/V;Landroidx/lifecycle/y;Landroidx/lifecycle/p$a;)V

    return-void
.end method
