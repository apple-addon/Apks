.class public final Lcom/apple/android/music/library3/V0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/collection/mediaapi/fragment/g;

.field public final synthetic b:Lcom/apple/android/music/library/model/LibrarySections;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/g;Lcom/apple/android/music/library/model/LibrarySections;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/V0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/V0;->b:Lcom/apple/android/music/library/model/LibrarySections;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/V0;->a:Lcom/apple/android/music/collection/mediaapi/fragment/g;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/library3/V0;->b:Lcom/apple/android/music/library/model/LibrarySections;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    .line 10
    return-object p0
.end method
