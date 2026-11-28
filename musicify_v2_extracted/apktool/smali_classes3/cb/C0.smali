.class public final synthetic Lcb/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcb/C0;->a:I

    iput-object p3, p0, Lcb/C0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LH0/h;I)V
    .locals 0

    .line 2
    const/4 p2, 0x2

    iput p2, p0, Lcb/C0;->a:I

    sget p2, Lw0/l;->a:F

    sget p2, Lw0/l;->a:F

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcb/C0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcb/C0;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, Lcb/C0;->a:I

    .line 5
    .line 6
    check-cast p1, Lz0/n;

    .line 7
    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 9
    .line 10
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    packed-switch p0, :pswitch_data_0

    .line 14
    .line 15
    .line 16
    const/16 p0, 0x1b7

    .line 17
    .line 18
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    sget p2, Lw0/l;->a:F

    .line 23
    .line 24
    sget p2, Lw0/l;->a:F

    .line 25
    .line 26
    check-cast v1, LH0/h;

    .line 27
    .line 28
    invoke-static {v1, p1, p0}, Lw0/l;->b(LH0/h;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    check-cast v1, LQ7/e;

    .line 39
    .line 40
    invoke-static {v1, p1, p0}, Lcom/apple/android/music/library3/v0;->i(LQ7/e;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    check-cast v1, Loi/a;

    .line 51
    .line 52
    invoke-static {v1, p1, p0}, Lcb/L0;->a(Loi/a;Lz0/n;I)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0

    .line 58
    nop

    .line 59
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
