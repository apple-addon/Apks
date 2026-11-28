.class public final synthetic Lcom/apple/mediaservices/amsuikit/ui/components/a;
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
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->b:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->a:I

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
    iget p2, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->b:I

    .line 14
    .line 15
    or-int/lit8 p2, p2, 0x1

    .line 16
    .line 17
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lmh/w;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->d:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast p0, Lla/c;

    .line 28
    .line 29
    invoke-static {v0, p0, p1, p2}, Lla/p0;->b(Lmh/w;Lla/c;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->d:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v0, Loi/a;

    .line 42
    .line 43
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->b:I

    .line 44
    .line 45
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/ui/components/a;->c:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast p0, Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;

    .line 48
    .line 49
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/mediaservices/amsuikit/ui/components/AppleDialogKt;->g(Lcom/apple/mediaservices/amskit/dialoghandling/DialogAction;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0

    .line 54
    nop

    .line 55
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
