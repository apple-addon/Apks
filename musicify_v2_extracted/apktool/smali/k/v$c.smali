.class public final Lk/v$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/appcompat/view/menu/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation


# instance fields
.field public a:Z

.field public final synthetic b:Lk/v;


# direct methods
.method public constructor <init>(Lk/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk/v$c;->b:Lk/v;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Landroidx/appcompat/view/menu/f;Z)V
    .locals 1

    .line 1
    iget-boolean p2, p0, Lk/v$c;->a:Z

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 p2, 0x1

    .line 7
    iput-boolean p2, p0, Lk/v$c;->a:Z

    .line 8
    .line 9
    iget-object p2, p0, Lk/v$c;->b:Lk/v;

    .line 10
    .line 11
    iget-object v0, p2, Lk/v;->a:Landroidx/appcompat/widget/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroidx/appcompat/widget/c;->m()V

    .line 14
    .line 15
    .line 16
    iget-object p2, p2, Lk/v;->b:Landroid/view/Window$Callback;

    .line 17
    .line 18
    const/16 v0, 0x6c

    .line 19
    .line 20
    invoke-interface {p2, v0, p1}, Landroid/view/Window$Callback;->onPanelClosed(ILandroid/view/Menu;)V

    .line 21
    .line 22
    .line 23
    const/4 p1, 0x0

    .line 24
    iput-boolean p1, p0, Lk/v$c;->a:Z

    .line 25
    .line 26
    return-void
.end method

.method public final d(Landroidx/appcompat/view/menu/f;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lk/v$c;->b:Lk/v;

    .line 2
    .line 3
    iget-object p0, p0, Lk/v;->b:Landroid/view/Window$Callback;

    .line 4
    .line 5
    const/16 v0, 0x6c

    .line 6
    .line 7
    invoke-interface {p0, v0, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x1

    .line 11
    return p0
.end method
