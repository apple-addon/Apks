.class public final synthetic Lcom/apple/android/music/common/coil/g;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/common/coil/g;->a:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/coil/g;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/common/coil/g;->c:Lz0/t0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/16 p2, 0x6c01

    .line 9
    .line 10
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    iget-object v0, p0, Lcom/apple/android/music/common/coil/g;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/common/coil/g;->c:Lz0/t0;

    .line 17
    .line 18
    iget-object p0, p0, Lcom/apple/android/music/common/coil/g;->a:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/android/music/common/coil/ImageUtilKt;->b(Landroid/content/Context;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/t0;Lz0/n;I)V

    .line 21
    .line 22
    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    .line 25
    return-object p0
.end method
