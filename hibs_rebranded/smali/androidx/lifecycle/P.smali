.class public final synthetic Landroidx/lifecycle/P;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/savedstate/a$c;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/Q;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/Q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/P;->a:Landroidx/lifecycle/Q;

    return-void
.end method


# virtual methods
.method public final a()Landroid/os/Bundle;
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/P;->a:Landroidx/lifecycle/Q;

    invoke-static {v0}, Landroidx/lifecycle/Q;->a(Landroidx/lifecycle/Q;)Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method
