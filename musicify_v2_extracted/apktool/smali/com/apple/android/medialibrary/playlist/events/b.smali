.class public final Lcom/apple/android/medialibrary/playlist/events/b;
.super Lcom/apple/android/medialibrary/playlist/events/f;
.source "MusicApp"


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:LK6/a;


# direct methods
.method public constructor <init>(LK6/a;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "errorType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->ERROR:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/apple/android/medialibrary/playlist/events/b;->b:Ljava/lang/String;

    .line 12
    .line 13
    iput-object p1, p0, Lcom/apple/android/medialibrary/playlist/events/b;->c:LK6/a;

    .line 14
    .line 15
    return-void
.end method
