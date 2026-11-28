.class public final Lb7/M;
.super Lgi/c;
.source "MusicApp"


# annotations
.annotation runtime Lgi/e;
    c = "com.apple.android.music.androidauto.RadioMediaProvider"
    f = "RadioMediaProvider.kt"
    l = {
        0x15a,
        0x15d,
        0x16f
    }
    m = "fetchGenreRadioStations"
.end annotation


# instance fields
.field public a:Lb7/Y;

.field public b:Ljava/util/List;

.field public c:Ljava/util/ArrayList;

.field public d:Landroid/os/Bundle;

.field public e:[Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public f:I

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic j:Lb7/Y;

.field public k:I


# direct methods
.method public constructor <init>(Lb7/Y;Lgi/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb7/M;->j:Lb7/Y;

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
    iput-object p1, p0, Lb7/M;->h:Ljava/lang/Object;

    .line 2
    .line 3
    iget p1, p0, Lb7/M;->k:I

    .line 4
    .line 5
    const/high16 v0, -0x80000000

    .line 6
    .line 7
    or-int/2addr p1, v0

    .line 8
    iput p1, p0, Lb7/M;->k:I

    .line 9
    .line 10
    iget-object p1, p0, Lb7/M;->j:Lb7/Y;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    invoke-virtual {p1, p0, v0, v0}, Lb7/Y;->e(Lgi/c;Ljava/lang/String;Ljava/util/List;)Ljava/io/Serializable;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
