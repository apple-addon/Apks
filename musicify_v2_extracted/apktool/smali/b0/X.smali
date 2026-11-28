.class public final synthetic Lb0/X;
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
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;Loi/l;II)V
    .locals 0

    .line 1
    const/4 p4, 0x1

    iput p4, p0, Lb0/X;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/X;->c:Ljava/lang/Object;

    iput-object p2, p0, Lb0/X;->d:Lai/f;

    iput p3, p0, Lb0/X;->b:I

    return-void
.end method

.method public synthetic constructor <init>(Lp0/p0;LH0/h;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lb0/X;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lb0/X;->c:Ljava/lang/Object;

    iput-object p2, p0, Lb0/X;->d:Lai/f;

    iput p3, p0, Lb0/X;->b:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, Lb0/X;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget v1, p0, Lb0/X;->b:I

    .line 4
    .line 5
    iget-object v2, p0, Lb0/X;->d:Lai/f;

    .line 6
    .line 7
    const/4 v3, 0x1

    .line 8
    iget p0, p0, Lb0/X;->a:I

    .line 9
    .line 10
    check-cast p1, Lz0/n;

    .line 11
    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 13
    .line 14
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    packed-switch p0, :pswitch_data_0

    .line 18
    .line 19
    .line 20
    sget-object p0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->e:Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    check-cast v2, Loi/l;

    .line 27
    .line 28
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;

    .line 29
    .line 30
    invoke-virtual {v0, v2, v1, p1, p0}, Lcom/apple/android/music/collection/mediaapi/fragment/PlaylistEditFragment;->v1(Loi/l;ILz0/n;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    or-int/lit8 p0, v1, 0x1

    .line 37
    .line 38
    invoke-static {p0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 39
    .line 40
    .line 41
    move-result p0

    .line 42
    check-cast v0, Lp0/p0;

    .line 43
    .line 44
    check-cast v2, LH0/h;

    .line 45
    .line 46
    invoke-static {v0, v2, p1, p0}, Lb0/Z;->b(Lp0/p0;LH0/h;Lz0/n;I)V

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
