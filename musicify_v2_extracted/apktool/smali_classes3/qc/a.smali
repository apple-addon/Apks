.class public final Lqc/a;
.super Lmc/s;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lqc/a;",
        "Lmc/s;",
        "<init>",
        "()V",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final b:Landroidx/lifecycle/d0;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lmc/s;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Lqc/a$a;

    .line 13
    .line 14
    invoke-direct {v1, p0}, Lqc/a$a;-><init>(Lqc/a;)V

    .line 15
    .line 16
    .line 17
    new-instance v2, Lqc/a$b;

    .line 18
    .line 19
    invoke-direct {v2, p0}, Lqc/a$b;-><init>(Lqc/a;)V

    .line 20
    .line 21
    .line 22
    new-instance v3, Lqc/a$c;

    .line 23
    .line 24
    invoke-direct {v3, p0}, Lqc/a$c;-><init>(Lqc/a;)V

    .line 25
    .line 26
    .line 27
    invoke-static {p0, v0, v1, v2, v3}, Landroidx/fragment/app/a0;->a(Landroidx/fragment/app/o;Lvi/d;Loi/a;Loi/a;Loi/a;)Landroidx/lifecycle/d0;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    iput-object v0, p0, Lqc/a;->b:Landroidx/lifecycle/d0;

    .line 32
    .line 33
    return-void
.end method


# virtual methods
.method public final g1(Lz0/n;)V
    .locals 7

    .line 1
    const v0, 0x3ddff30e

    .line 2
    .line 3
    .line 4
    invoke-interface {p1, v0}, Lz0/n;->P(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Lqc/a;->b:Landroidx/lifecycle/d0;

    .line 8
    .line 9
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;->getPreviewTitle()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    check-cast v0, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;

    .line 24
    .line 25
    invoke-virtual {v0}, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;->getPreviewSubtitle()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;->getPreviewArtworkUrl()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v4, 0x0

    .line 41
    move-object v5, p1

    .line 42
    invoke-static/range {v1 .. v6}, Lsc/j;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LO0/i$a;Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v5}, Lz0/n;->J()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public final i1()Lcom/apple/android/music/widget/WidgetConfigViewModel;
    .locals 0

    .line 1
    iget-object p0, p0, Lqc/a;->b:Landroidx/lifecycle/d0;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;

    .line 8
    .line 9
    return-object p0
.end method
