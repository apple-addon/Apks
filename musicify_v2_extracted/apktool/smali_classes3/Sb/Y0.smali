.class public final synthetic LSb/Y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILoi/a;)V
    .locals 0

    .line 1
    const/4 p2, 0x1

    iput p2, p0, LSb/Y0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LSb/Y0;->b:I

    iput-object p3, p0, LSb/Y0;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LO0/i;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LSb/Y0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LSb/Y0;->c:Ljava/lang/Object;

    iput p2, p0, LSb/Y0;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LSb/Y0;->a:I

    .line 2
    .line 3
    check-cast p1, Lz0/n;

    .line 4
    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget v0, p0, LSb/Y0;->b:I

    .line 19
    .line 20
    iget-object p0, p0, LSb/Y0;->c:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p0, Loi/a;

    .line 23
    .line 24
    invoke-static {p0, v0, p1, p2}, Lcb/L0;->b(Loi/a;ILz0/n;I)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0

    .line 30
    :pswitch_0
    iget p2, p0, LSb/Y0;->b:I

    .line 31
    .line 32
    or-int/lit8 p2, p2, 0x1

    .line 33
    .line 34
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    iget-object p0, p0, LSb/Y0;->c:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p0, LO0/i;

    .line 41
    .line 42
    invoke-static {p0, p1, p2}, LSb/Z0;->a(LO0/i;Lz0/n;I)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 46
    .line 47
    return-object p0

    .line 48
    nop

    .line 49
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
