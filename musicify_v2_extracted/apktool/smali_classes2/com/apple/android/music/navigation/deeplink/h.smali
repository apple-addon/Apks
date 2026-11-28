.class public final Lcom/apple/android/music/navigation/deeplink/h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.navigation.deeplink.DeepLinkHandler"
    f = "DeepLinkHandler.kt"
    l = {
        0x76
    }
    m = "resolveShortLink"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/navigation/deeplink/e;

.field public b:Landroid/net/Uri;

.field public c:Landroidx/fragment/app/t;

.field public synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lcom/apple/android/music/navigation/deeplink/e;

.field public f:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/navigation/deeplink/e;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/h;->e:Lcom/apple/android/music/navigation/deeplink/e;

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
    .locals 1

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/navigation/deeplink/h;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/navigation/deeplink/h;->f:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/navigation/deeplink/h;->f:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/navigation/deeplink/h;->e:Lcom/apple/android/music/navigation/deeplink/e;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-static {p1, v0, v0, p0}, Lcom/apple/android/music/navigation/deeplink/e;->b(Lcom/apple/android/music/navigation/deeplink/e;Landroid/net/Uri;Landroidx/fragment/app/t;Lgi/c;)Ljava/lang/Comparable;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
