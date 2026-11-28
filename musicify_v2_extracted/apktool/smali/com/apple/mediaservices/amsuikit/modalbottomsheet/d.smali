.class public final synthetic Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lai/f;


# direct methods
.method public synthetic constructor <init>(ILoi/a;Loi/a;I)V
    .locals 0

    .line 1
    const/4 p4, 0x1

    iput p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->b:I

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->c:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->d:Lai/f;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Loi/p;II)V
    .locals 0

    .line 2
    iput p4, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->a:I

    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->d:Lai/f;

    iput p3, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->a:I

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
    iget p2, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->b:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, [Lz0/P0;

    .line 24
    .line 25
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->d:Lai/f;

    .line 26
    .line 27
    check-cast p0, Loi/p;

    .line 28
    .line 29
    invoke-static {v0, p0, p1, p2}, Lz0/F;->b([Lz0/P0;Loi/p;Lz0/n;I)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    const/16 p2, 0x1b1

    .line 39
    .line 40
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 41
    .line 42
    .line 43
    move-result p2

    .line 44
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Loi/a;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->d:Lai/f;

    .line 49
    .line 50
    check-cast v1, Loi/a;

    .line 51
    .line 52
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->b:I

    .line 53
    .line 54
    invoke-static {p0, v0, v1, p1, p2}, Lwa/n0;->b(ILoi/a;Loi/a;Lz0/n;I)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_1
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->c:Ljava/lang/Object;

    .line 65
    .line 66
    check-cast v0, LI/b0;

    .line 67
    .line 68
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->d:Lai/f;

    .line 69
    .line 70
    check-cast v1, Loi/p;

    .line 71
    .line 72
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/d;->b:I

    .line 73
    .line 74
    invoke-static {v0, v1, p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/modalbottomsheet/ModalDialogForBottomSheetKt;->f(LI/b0;Loi/p;ILz0/n;I)Lkotlin/Unit;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
