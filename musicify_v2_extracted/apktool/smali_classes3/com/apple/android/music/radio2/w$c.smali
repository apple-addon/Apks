.class public final Lcom/apple/android/music/radio2/w$c;
.super Landroid/content/BroadcastReceiver;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/radio2/w;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/radio2/w;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/radio2/w;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/radio2/w$c;->a:Lcom/apple/android/music/radio2/w;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1

    .line 1
    sget-object p1, Lcom/apple/android/music/radio2/w;->U:Lcom/apple/android/music/model/notifications/BannerTargetLocation;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/radio2/w$c;->a:Lcom/apple/android/music/radio2/w;

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p1}, Lcom/apple/android/music/radio2/RadioViewModel;->getNextLiveRadioUpdateTime()Ljava/util/Date;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    if-eqz p1, :cond_1

    .line 14
    .line 15
    new-instance p1, Ljava/text/SimpleDateFormat;

    .line 16
    .line 17
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    const-string v0, "h:mm a"

    .line 22
    .line 23
    invoke-static {p2, v0}, Landroid/text/format/DateFormat;->getBestDateTimePattern(Ljava/util/Locale;Ljava/lang/String;)Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-direct {p1, p2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    new-instance p2, Ljava/util/Date;

    .line 31
    .line 32
    invoke-direct {p2}, Ljava/util/Date;-><init>()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {v0}, Lcom/apple/android/music/radio2/RadioViewModel;->getNextLiveRadioUpdateTime()Ljava/util/Date;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    invoke-virtual {p2, v0}, Ljava/util/Date;->before(Ljava/util/Date;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p2}, Lcom/apple/android/music/radio2/RadioViewModel;->getNextLiveRadioUpdateTime()Ljava/util/Date;

    .line 54
    .line 55
    .line 56
    move-result-object p2

    .line 57
    invoke-virtual {p1, p2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->reload()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_0
    invoke-virtual {p1, p2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/w;->y1()Lcom/apple/android/music/radio2/RadioViewModel;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-virtual {p0}, Lcom/apple/android/music/radio2/RadioViewModel;->getNextLiveRadioUpdateTime()Ljava/util/Date;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {p1, p0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    :cond_1
    return-void
.end method
