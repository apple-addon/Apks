.class public final synthetic Lla/d0;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lla/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Lla/d0;

    .line 2
    .line 3
    const-string v4, "featuredSpotlightCanvas(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;"

    .line 4
    .line 5
    const/4 v5, 0x1

    .line 6
    const/4 v1, 0x1

    .line 7
    const-class v2, Lla/f0;

    .line 8
    .line 9
    const-string v3, "featuredSpotlightCanvas"

    .line 10
    .line 11
    invoke-direct/range {v0 .. v5}, Lkotlin/jvm/internal/k;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lla/d0;->a:Lla/d0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 2
    .line 3
    const-string p0, "p0"

    .line 4
    .line 5
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-static {p1}, Lla/f0;->t(Lcom/apple/android/music/mediaapi/models/MediaEntity;)Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method
