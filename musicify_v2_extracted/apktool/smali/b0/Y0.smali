.class public final synthetic Lb0/Y0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lb0/m1;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lb0/Y0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/Y0;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;I)V
    .locals 0

    .line 2
    const/4 p2, 0x1

    iput p2, p0, Lb0/Y0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/Y0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lb0/Y0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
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
    const/4 p2, 0x1

    .line 14
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    iget-object p0, p0, Lb0/Y0;->b:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast p0, Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;

    .line 21
    .line 22
    invoke-static {p0, p1, p2}, Lk8/i1;->a(Lcom/apple/android/music/concerts/ConcertHubLocationPickerFragment$c;Lz0/n;I)V

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    check-cast p1, Li1/x;

    .line 29
    .line 30
    check-cast p2, LU0/c;

    .line 31
    .line 32
    iget-wide p1, p2, LU0/c;->a:J

    .line 33
    .line 34
    iget-object p0, p0, Lb0/Y0;->b:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Lb0/m1;

    .line 37
    .line 38
    invoke-interface {p0, p1, p2}, Lb0/m1;->e(J)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
