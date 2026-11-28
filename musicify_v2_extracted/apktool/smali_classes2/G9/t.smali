.class public final LG9/t;
.super Lcom/apple/android/medialibrary/playlist/events/f;
.source "MusicApp"


# instance fields
.field public final b:LK9/b;

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LG9/c;",
            ">;"
        }
    .end annotation
.end field

.field public final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/lang/String;

.field public final f:Ljava/lang/String;

.field public final g:LK6/b;


# direct methods
.method public constructor <init>(LK9/b;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;LK6/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK9/b;",
            "Ljava/util/List<",
            "LG9/c;",
            ">;",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/mediaapi/models/anthem/Edits;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LK6/b;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "responseType"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/medialibrary/playlist/events/f$a;->ANTHEM:Lcom/apple/android/medialibrary/playlist/events/f$a;

    .line 7
    .line 8
    invoke-direct {p0, v0}, Lcom/apple/android/medialibrary/playlist/events/f;-><init>(Lcom/apple/android/medialibrary/playlist/events/f$a;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, LG9/t;->b:LK9/b;

    .line 12
    .line 13
    iput-object p2, p0, LG9/t;->c:Ljava/util/List;

    .line 14
    .line 15
    iput-object p3, p0, LG9/t;->d:Ljava/util/ArrayList;

    .line 16
    .line 17
    iput-object p4, p0, LG9/t;->e:Ljava/lang/String;

    .line 18
    .line 19
    iput-object p5, p0, LG9/t;->f:Ljava/lang/String;

    .line 20
    .line 21
    iput-object p6, p0, LG9/t;->g:LK6/b;

    .line 22
    .line 23
    return-void
.end method
