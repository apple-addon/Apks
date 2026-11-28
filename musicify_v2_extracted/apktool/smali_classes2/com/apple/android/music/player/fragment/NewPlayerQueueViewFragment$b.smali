.class public final Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->onActivityCreated(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/g;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$b;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    sget-object p1, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->J0:Ljava/lang/String;

    .line 10
    .line 11
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment$b;->a:Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;

    .line 12
    .line 13
    invoke-static {}, Lcom/apple/android/medialibrary/library/a;->d0()Lcom/apple/android/medialibrary/library/MediaLibrary;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    check-cast p1, Lcom/apple/android/medialibrary/library/a;

    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/library/a;->k0()Lzh/m;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance v0, LI3/w;

    .line 27
    .line 28
    const/4 v1, 0x3

    .line 29
    invoke-direct {v0, p0, v1}, LI3/w;-><init>(Ljava/lang/Object;I)V

    .line 30
    .line 31
    .line 32
    new-instance v1, LI3/x;

    .line 33
    .line 34
    const/4 v2, 0x5

    .line 35
    invoke-direct {v1, p0, v2}, LI3/x;-><init>(Ljava/lang/Object;I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, p1, v0, v1}, Lcom/apple/android/music/common/fragment/a;->bindToUIAndSubscribeSingle(Lzh/m;LDh/e;LDh/e;)LAh/b;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    iget-object p0, p0, Lcom/apple/android/music/player/fragment/NewPlayerQueueViewFragment;->F0:LAh/a;

    .line 43
    .line 44
    invoke-virtual {p0, p1}, LAh/a;->c(LAh/b;)Z

    .line 45
    .line 46
    .line 47
    :goto_0
    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_1
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 51
    .line 52
    return-object p0
.end method
