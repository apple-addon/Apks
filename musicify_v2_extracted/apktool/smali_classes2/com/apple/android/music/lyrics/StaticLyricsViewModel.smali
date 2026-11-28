.class public Lcom/apple/android/music/lyrics/StaticLyricsViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# instance fields
.field private lyrics:[Ljava/lang/String;

.field private lyricsId:Ljava/lang/String;

.field private translations:[Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getLyrics()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->lyrics:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLyricsId()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->lyricsId:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getTranslations()[Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->translations:[Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setLyrics([Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->lyrics:[Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->translations:[Ljava/lang/String;

    .line 4
    .line 5
    return-void
.end method

.method public setLyricsId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/lyrics/StaticLyricsViewModel;->lyricsId:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
