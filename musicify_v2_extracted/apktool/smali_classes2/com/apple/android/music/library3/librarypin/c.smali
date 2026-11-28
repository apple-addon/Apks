.class public final synthetic Lcom/apple/android/music/library3/librarypin/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/l;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Loi/a;Loi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/library3/librarypin/c;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/c;->d:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/c;->b:Loi/l;

    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/c;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    return-void
.end method

.method public synthetic constructor <init>(Loi/l;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/library3/librarypin/c;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library3/librarypin/c;->b:Loi/l;

    iput-object p2, p0, Lcom/apple/android/music/library3/librarypin/c;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/c;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/library3/librarypin/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/c;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/c;->d:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 13
    .line 14
    :cond_0
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/c;->b:Loi/l;

    .line 15
    .line 16
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/c;->d:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Loi/a;

    .line 25
    .line 26
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/c;->b:Loi/l;

    .line 30
    .line 31
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/c;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 32
    .line 33
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
