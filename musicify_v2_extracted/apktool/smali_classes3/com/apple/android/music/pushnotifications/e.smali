.class public final synthetic Lcom/apple/android/music/pushnotifications/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;


# instance fields
.field public final synthetic a:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/pushnotifications/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/pushnotifications/e;->a:Ljava/lang/String;

    .line 2
    .line 3
    check-cast p1, Lcom/apple/android/music/model/BaseResponse;

    .line 4
    .line 5
    invoke-static {p0, p1}, Lcom/apple/android/music/pushnotifications/PushNotificationsHandler$3;->a(Ljava/lang/String;Lcom/apple/android/music/model/BaseResponse;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
