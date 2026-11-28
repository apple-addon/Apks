.class public final synthetic Landroidx/fragment/app/E;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/G;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/E;->a:Landroidx/fragment/app/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lk2/u;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/E;->a:Landroidx/fragment/app/G;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/fragment/app/G;->O()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-boolean p1, p1, Lk2/u;->a:Z

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-virtual {p0, p1, v0}, Landroidx/fragment/app/G;->s(ZZ)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
.end method
