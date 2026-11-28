.class public final synthetic Lcom/apple/android/music/common/activity/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/activity/PlayerActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/common/activity/PlayerActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/activity/I;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/common/activity/I;->a:Lcom/apple/android/music/common/activity/PlayerActivity;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    invoke-static {}, Lgc/d;->d()Lgc/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    invoke-static {p0}, Lgc/d;->f(Landroid/content/Context;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getId()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/music/model/BaseContentItem;->getTitle()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    sget-object v0, Lcom/apple/android/music/AppleMusicApplication;->Q:Lcom/apple/android/music/AppleMusicApplication;

    .line 26
    .line 27
    invoke-static {}, Lcom/apple/android/music/AppleMusicApplication$a;->a()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/4 v1, 0x1

    .line 32
    xor-int/2addr p0, v1

    .line 33
    const/4 v2, 0x0

    .line 34
    invoke-static {v0, p1, v2, v1, p0}, Lcom/apple/android/music/download/controller/a;->c(Landroid/content/Context;Lcom/apple/android/music/model/BaseContentItem;ZZZ)V

    .line 35
    .line 36
    .line 37
    return-void
.end method
