.class public final synthetic Landroidx/core/view/I0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lyc/a;


# direct methods
.method public synthetic constructor <init>(Lyc/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/core/view/I0;->a:Lyc/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/core/view/I0;->a:Lyc/a;

    invoke-static {v0}, Landroidx/core/view/J0;->a(Lyc/a;)V

    return-void
.end method
