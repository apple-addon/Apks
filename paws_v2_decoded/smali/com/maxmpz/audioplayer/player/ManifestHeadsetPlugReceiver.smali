.class public final Lcom/maxmpz/audioplayer/player/ManifestHeadsetPlugReceiver;
.super Landroid/content/BroadcastReceiver;
.source "_"


# static fields
.field public static В:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 10

    .line 1
    sget-boolean v0, Lcom/maxmpz/audioplayer/player/ManifestHeadsetPlugReceiver;->В:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    const-string v0, "state"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {p2, v0, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const-string v2, "portName"

    .line 14
    .line 15
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p2

    .line 19
    const/4 v2, 0x1

    .line 20
    if-eqz p2, :cond_1

    .line 21
    .line 22
    const-string v3, "USB-Audio"

    .line 23
    .line 24
    invoke-static {p2, v3}, Lkotlin/text/StringsKt;->m(Ljava/lang/String;Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    if-eqz p2, :cond_1

    .line 29
    .line 30
    const/4 p2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p2, 0x0

    .line 33
    :goto_0
    if-eqz v0, :cond_3

    .line 34
    .line 35
    if-eq v0, v2, :cond_2

    .line 36
    .line 37
    :goto_1
    return-void

    .line 38
    :cond_2
    const/4 v4, 0x0

    .line 39
    goto :goto_2

    .line 40
    :cond_3
    const/4 v4, 0x1

    .line 41
    :goto_2
    if-eqz p2, :cond_4

    .line 42
    .line 43
    const/4 v1, 0x3

    .line 44
    const/4 v5, 0x3

    .line 45
    goto :goto_3

    .line 46
    :cond_4
    const/4 v5, 0x0

    .line 47
    :goto_3
    const/4 v8, 0x0

    .line 48
    const/4 v9, 0x0

    .line 49
    const-string v6, "ManifestHeadsetPlugReceiver"

    .line 50
    .line 51
    const/4 v7, 0x0

    .line 52
    move-object v3, p1

    .line 53
    invoke-static/range {v3 .. v9}, Lׅ/ra0;->р(Landroid/content/Context;ZILjava/lang/String;Ljava/lang/String;ZZ)V

    .line 54
    .line 55
    .line 56
    return-void
.end method
