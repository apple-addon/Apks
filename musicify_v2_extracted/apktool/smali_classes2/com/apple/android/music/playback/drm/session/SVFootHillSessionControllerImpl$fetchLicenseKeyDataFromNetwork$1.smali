.class final Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->fetchLicenseKeyDataFromNetwork(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lgi/e;
    c = "com.apple.android.music.playback.drm.session.SVFootHillSessionControllerImpl"
    f = "SVFootHillSessionControllerImpl.kt"
    l = {
        0x23d
    }
    m = "fetchLicenseKeyDataFromNetwork"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field L$5:Ljava/lang/Object;

.field Z$0:Z

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->this$0:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lgi/c;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->result:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->label:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->label:I

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl$fetchLicenseKeyDataFromNetwork$1;->this$0:Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;

    .line 11
    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v8, 0x0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x0

    .line 19
    const/4 v6, 0x0

    .line 20
    move-object v9, p0

    .line 21
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;->access$fetchLicenseKeyDataFromNetwork(Lcom/apple/android/music/playback/drm/session/SVFootHillSessionControllerImpl;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method
