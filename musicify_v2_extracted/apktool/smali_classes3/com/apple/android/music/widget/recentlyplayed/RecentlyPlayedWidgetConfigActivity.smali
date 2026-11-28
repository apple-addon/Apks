.class public final Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigActivity;
.super Lmc/n;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigActivity;",
        "Lmc/n;",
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
.field public final f0:Luc/f;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lmc/n;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Luc/f;

    .line 5
    .line 6
    invoke-direct {v0}, Luc/f;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigActivity;->f0:Luc/f;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final S()Landroidx/fragment/app/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/widget/recentlyplayed/RecentlyPlayedWidgetConfigActivity;->f0:Luc/f;

    .line 2
    .line 3
    return-object p0
.end method

.method public final T()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lk/d;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const v0, 0x7f1401f5

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    const-string v0, "getString(...)"

    .line 13
    .line 14
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    return-object p0
.end method
