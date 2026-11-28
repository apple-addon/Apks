.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LO0/i;ILjava/util/List;I)V
    .locals 0

    .line 1
    const/4 p4, 0x1

    iput p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->c:Ljava/lang/Object;

    iput p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->b:I

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->d:Ljava/lang/Object;

    iput p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->a:I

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
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x7

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->d:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v0, Ljava/util/List;

    .line 21
    .line 22
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v1, LO0/i;

    .line 25
    .line 26
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->b:I

    .line 27
    .line 28
    invoke-static {v1, p0, v0, p1, p2}, Lwa/J0;->a(LO0/i;ILjava/util/List;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->d:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Loi/a;

    .line 41
    .line 42
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->b:I

    .line 43
    .line 44
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/d;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 47
    .line 48
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->d(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
