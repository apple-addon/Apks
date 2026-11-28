.class public final Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lia/a$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;->loadPreview(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel$a;->a:Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onBrowserConnected(LJ4/x;)V
    .locals 3

    .line 1
    const-string v0, "mediaBrowser"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LJ4/B;->c()Lz3/w;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-eqz p1, :cond_8

    .line 11
    .line 12
    iget-object p1, p1, Lz3/w;->d:Lz3/y;

    .line 13
    .line 14
    if-nez p1, :cond_0

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iget-object v1, p1, Lz3/y;->b:Ljava/lang/CharSequence;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    move-object v1, v0

    .line 28
    :goto_0
    iget-object v2, p1, Lz3/y;->a:Ljava/lang/CharSequence;

    .line 29
    .line 30
    if-eqz v2, :cond_2

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v2

    .line 36
    if-nez v2, :cond_3

    .line 37
    .line 38
    :cond_2
    const-string v2, ""

    .line 39
    .line 40
    :cond_3
    iget-object p0, p0, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel$a;->a:Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;

    .line 41
    .line 42
    invoke-static {p0, v2}, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;->access$setPreviewTitle(Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    if-eqz v1, :cond_4

    .line 46
    .line 47
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-nez v2, :cond_6

    .line 52
    .line 53
    :cond_4
    iget-object v1, p1, Lz3/y;->f:Ljava/lang/CharSequence;

    .line 54
    .line 55
    if-eqz v1, :cond_5

    .line 56
    .line 57
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    goto :goto_1

    .line 62
    :cond_5
    move-object v1, v0

    .line 63
    :cond_6
    :goto_1
    invoke-static {p0, v1}, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;->access$setPreviewSubtitle(Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    iget-object p1, p1, Lz3/y;->n:Landroid/net/Uri;

    .line 67
    .line 68
    if-eqz p1, :cond_7

    .line 69
    .line 70
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    :cond_7
    invoke-static {p0, v0}, Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;->access$setPreviewArtworkUrl(Lcom/apple/android/music/widget/nowplaying/AppleMusicWidgetConfigViewModel;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    :cond_8
    :goto_2
    return-void
.end method
