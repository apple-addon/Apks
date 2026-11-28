.class public final synthetic Lcb/m0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcb/m0;->a:I

    .line 2
    .line 3
    iput-object p3, p0, Lcb/m0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p4, p0, Lcb/m0;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lcb/m0;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lcb/m0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget p0, p0, Lcb/m0;->a:I

    .line 7
    .line 8
    check-cast p1, Lz0/n;

    .line 9
    .line 10
    check-cast p2, Ljava/lang/Integer;

    .line 11
    .line 12
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    packed-switch p0, :pswitch_data_0

    .line 16
    .line 17
    .line 18
    sget p0, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->e:I

    .line 19
    .line 20
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    check-cast v1, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/concerts/x;

    .line 27
    .line 28
    invoke-virtual {v1, v0, p1, p0}, Lcom/apple/android/music/concerts/ConcertHubRoomFragment;->t1(Lcom/apple/android/music/concerts/x;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    check-cast v1, Ljava/lang/String;

    .line 39
    .line 40
    check-cast v0, Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v1, v0, p1, p0}, Lcb/n0;->b(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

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
