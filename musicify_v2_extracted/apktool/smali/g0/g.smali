.class public final Lg0/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lz0/Q;


# instance fields
.field public final synthetic a:Lg0/b;


# direct methods
.method public constructor <init>(Lg0/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg0/g;->a:Lg0/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final dispose()V
    .locals 2

    .line 1
    iget-object p0, p0, Lg0/g;->a:Lg0/b;

    .line 2
    .line 3
    iget-object v0, p0, Lg0/b;->e:LM0/t;

    .line 4
    .line 5
    iget-object v1, v0, LM0/t;->h:LJ4/o3;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, LJ4/o3;->dispose()V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-virtual {v0}, LM0/t;->a()V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lg0/b;->h:Landroid/view/ActionMode;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/ActionMode;->finish()V

    .line 20
    .line 21
    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    iput-object v0, p0, Lg0/b;->h:Landroid/view/ActionMode;

    .line 24
    .line 25
    return-void
.end method
