.class public final Lcom/apple/android/music/common/Z;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.common.MainActivity"
    f = "MainActivity.kt"
    l = {
        0x428,
        0x432
    }
    m = "showPrivacyIfNotAcknowledged"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/common/MainActivity;

.field public b:I

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/common/MainActivity;

.field public e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/common/MainActivity;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/common/Z;->d:Lcom/apple/android/music/common/MainActivity;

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
    iput-object p1, p0, Lcom/apple/android/music/common/Z;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/common/Z;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/common/Z;->e:I

    .line 9
    .line 10
    sget p1, Lcom/apple/android/music/common/MainActivity;->n1:I

    .line 11
    .line 12
    iget-object p1, p0, Lcom/apple/android/music/common/Z;->d:Lcom/apple/android/music/common/MainActivity;

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lcom/apple/android/music/common/MainActivity;->m1(Lgi/c;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method
