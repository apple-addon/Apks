.class public final Ltf/d$b$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ltf/d$b;->a(Ltf/b;)Landroid/window/OnBackInvokedCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ltf/b;

.field public final synthetic b:Ltf/d$b;


# direct methods
.method public constructor <init>(Ltf/d$b;Ltf/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ltf/d$b$a;->b:Ltf/d$b;

    .line 5
    .line 6
    iput-object p2, p0, Ltf/d$b$a;->a:Ltf/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onBackCancelled()V
    .locals 1

    .line 1
    iget-object v0, p0, Ltf/d$b$a;->b:Ltf/d$b;

    .line 2
    .line 3
    iget-object v0, v0, Ltf/d$a;->a:Landroid/window/OnBackInvokedCallback;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Ltf/d$b$a;->a:Ltf/b;

    .line 8
    .line 9
    invoke-interface {p0}, Ltf/b;->b()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public final onBackInvoked()V
    .locals 0

    .line 1
    iget-object p0, p0, Ltf/d$b$a;->a:Ltf/b;

    .line 2
    .line 3
    invoke-interface {p0}, Ltf/b;->d()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final onBackProgressed(Landroid/window/BackEvent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ltf/d$b$a;->b:Ltf/d$b;

    .line 2
    .line 3
    iget-object v0, v0, Ltf/d$a;->a:Landroid/window/OnBackInvokedCallback;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Ltf/d$b$a;->a:Ltf/b;

    .line 8
    .line 9
    new-instance v0, Le/b;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Le/b;-><init>(Landroid/window/BackEvent;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, Ltf/b;->a(Le/b;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method

.method public final onBackStarted(Landroid/window/BackEvent;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ltf/d$b$a;->b:Ltf/d$b;

    .line 2
    .line 3
    iget-object v0, v0, Ltf/d$a;->a:Landroid/window/OnBackInvokedCallback;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object p0, p0, Ltf/d$b$a;->a:Ltf/b;

    .line 8
    .line 9
    new-instance v0, Le/b;

    .line 10
    .line 11
    invoke-direct {v0, p1}, Le/b;-><init>(Landroid/window/BackEvent;)V

    .line 12
    .line 13
    .line 14
    invoke-interface {p0, v0}, Ltf/b;->c(Le/b;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
