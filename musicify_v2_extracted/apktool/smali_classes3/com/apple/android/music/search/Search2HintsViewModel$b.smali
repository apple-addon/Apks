.class public final Lcom/apple/android/music/search/Search2HintsViewModel$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/search/Search2HintsViewModel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;


# direct methods
.method public constructor <init>(LDa/a$a;Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;)V
    .locals 1

    .line 1
    const-string v0, "type"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/apple/android/music/search/Search2HintsViewModel$b;->a:Lcom/apple/android/music/mediaapi/models/internals/ResultsHintsResponse;

    .line 10
    .line 11
    return-void
.end method
