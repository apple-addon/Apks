.class public final Landroidx/fragment/app/G$b;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic d:Landroidx/fragment/app/G;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/G;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/G$b;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Le/t;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/G$b;->d:Landroidx/fragment/app/G;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    invoke-virtual {p0, v0}, Landroidx/fragment/app/G;->y(Z)Z

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Landroidx/fragment/app/G;->h:Landroidx/fragment/app/G$b;

    .line 8
    .line 9
    iget-boolean v0, v0, Le/t;->a:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroidx/fragment/app/G;->U()Z

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    iget-object p0, p0, Landroidx/fragment/app/G;->g:Le/y;

    .line 18
    .line 19
    invoke-virtual {p0}, Le/y;->d()V

    .line 20
    .line 21
    .line 22
    return-void
.end method
