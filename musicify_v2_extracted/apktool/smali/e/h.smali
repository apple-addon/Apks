.class public final synthetic Le/h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/A;


# instance fields
.field public final synthetic a:Le/y;

.field public final synthetic b:Le/i;


# direct methods
.method public synthetic constructor <init>(Le/y;Le/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Le/h;->a:Le/y;

    .line 5
    .line 6
    iput-object p2, p0, Le/h;->b:Le/i;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final i(Landroidx/lifecycle/C;Landroidx/lifecycle/u$a;)V
    .locals 0

    .line 1
    sget p1, Le/i;->V:I

    .line 2
    .line 3
    sget-object p1, Landroidx/lifecycle/u$a;->ON_CREATE:Landroidx/lifecycle/u$a;

    .line 4
    .line 5
    if-ne p2, p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Le/h;->b:Le/i;

    .line 8
    .line 9
    invoke-static {p1}, Le/i$b;->a(Landroid/app/Activity;)Landroid/window/OnBackInvokedDispatcher;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iget-object p0, p0, Le/h;->a:Le/y;

    .line 14
    .line 15
    iput-object p1, p0, Le/y;->e:Landroid/window/OnBackInvokedDispatcher;

    .line 16
    .line 17
    iget-boolean p1, p0, Le/y;->g:Z

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Le/y;->e(Z)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method
