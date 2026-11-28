.class public final synthetic Landroidx/lifecycle/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/lifecycle/M;


# direct methods
.method public synthetic constructor <init>(Landroidx/lifecycle/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/L;->a:Landroidx/lifecycle/M;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/lifecycle/L;->a:Landroidx/lifecycle/M;

    invoke-static {v0}, Landroidx/lifecycle/M;->a(Landroidx/lifecycle/M;)V

    return-void
.end method
