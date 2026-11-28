.class public final synthetic LSb/C1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILO0/i;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    iput p1, p0, LSb/C1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, LSb/C1;->c:Ljava/lang/Object;

    iput p2, p0, LSb/C1;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;I)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LSb/C1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/C1;->c:Ljava/lang/Object;

    iput p2, p0, LSb/C1;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LSb/C1;->a:I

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
    iget-object v0, p0, LSb/C1;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;

    .line 17
    .line 18
    iget p0, p0, LSb/C1;->b:I

    .line 19
    .line 20
    invoke-static {v0, p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;->l(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationBar;ILz0/n;I)Lkotlin/Unit;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0

    .line 25
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    const/4 p2, 0x1

    .line 29
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    iget-object v0, p0, LSb/C1;->c:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, LO0/i;

    .line 36
    .line 37
    iget p0, p0, LSb/C1;->b:I

    .line 38
    .line 39
    invoke-static {v0, p1, p2, p0}, LSb/E1;->b(LO0/i;Lz0/n;II)V

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
