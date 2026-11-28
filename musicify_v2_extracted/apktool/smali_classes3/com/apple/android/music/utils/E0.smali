.class public final Lcom/apple/android/music/utils/E0;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.utils.StoreAppLocUtil"
    f = "StoreAppLocUtil.kt"
    l = {
        0xe1,
        0xe2,
        0xea
    }
    m = "getLocMap"
.end annotation


# instance fields
.field public a:Lcom/apple/android/music/utils/I0;

.field public b:Ljava/lang/String;

.field public synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lcom/apple/android/music/utils/I0;

.field public e:I


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/I0;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/utils/E0;->d:Lcom/apple/android/music/utils/I0;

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
    iput-object p1, p0, Lcom/apple/android/music/utils/E0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lcom/apple/android/music/utils/E0;->e:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lcom/apple/android/music/utils/E0;->e:I

    .line 9
    .line 10
    iget-object p1, p0, Lcom/apple/android/music/utils/E0;->d:Lcom/apple/android/music/utils/I0;

    .line 11
    .line 12
    invoke-virtual {p1, p0}, Lcom/apple/android/music/utils/I0;->i(Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
