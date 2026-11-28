.class public final LC9/h;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt"
    f = "MediaLibraryUtils.kt"
    l = {
        0x72,
        0x7a
    }
    m = "queryItems"
.end annotation


# instance fields
.field public a:Z

.field public b:Lcom/apple/android/music/mediaapi/repository/MediaApiPage;

.field public synthetic c:Ljava/lang/Object;

.field public d:I


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iput-object p1, p0, LC9/h;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, LC9/h;->d:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, LC9/h;->d:I

    .line 9
    .line 10
    const/4 p1, 0x0

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {p1, p1, v0, p1, p0}, LC9/e;->g(LM6/d;LN6/g;ZLcom/apple/android/music/mediaapi/repository/MediaApiPage;Lgi/c;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
