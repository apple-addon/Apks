.class public final synthetic Lcom/apple/android/music/library3/librarypin/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library3/librarypin/n;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/android/music/library3/librarypin/n;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lcom/apple/android/music/library3/librarypin/n;->b:I

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/library3/librarypin/n;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    iget-object v0, p0, Lcom/apple/android/music/library3/librarypin/n;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;

    .line 17
    .line 18
    iget p0, p0, Lcom/apple/android/music/library3/librarypin/n;->b:I

    .line 19
    .line 20
    invoke-static {v0, p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;->k(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;ILz0/n;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 26
    .line 27
    .line 28
    iget p2, p0, Lcom/apple/android/music/library3/librarypin/n;->b:I

    .line 29
    .line 30
    or-int/lit8 p2, p2, 0x1

    .line 31
    .line 32
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    iget-object p0, p0, Lcom/apple/android/music/library3/librarypin/n;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 39
    .line 40
    invoke-static {p0, p1, p2}, Lcom/apple/android/music/library3/librarypin/LibraryPinKt;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
