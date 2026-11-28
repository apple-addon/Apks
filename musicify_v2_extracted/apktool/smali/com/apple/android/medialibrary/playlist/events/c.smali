.class public final Lcom/apple/android/medialibrary/playlist/events/c;
.super Lcom/apple/android/medialibrary/playlist/events/f;
.source "MusicApp"


# instance fields
.field public final b:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->ITEMS_PROCESSED:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 2
    .line 3
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 4
    .line 5
    .line 6
    iput p1, p0, Lcom/apple/android/medialibrary/playlist/events/c;->b:I

    .line 7
    .line 8
    return-void
.end method
