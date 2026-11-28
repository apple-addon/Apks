.class public final synthetic Li0/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Lai/f;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lai/f;II)V
    .locals 0

    .line 1
    iput p4, p0, Li0/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Li0/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Li0/a;->c:Lai/f;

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
    iget v0, p0, Li0/a;->a:I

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
    const/16 p2, 0x31

    .line 14
    .line 15
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result p2

    .line 19
    iget-object v0, p0, Li0/a;->c:Lai/f;

    .line 20
    .line 21
    check-cast v0, LH0/h;

    .line 22
    .line 23
    iget-object p0, p0, Li0/a;->b:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p0, Lz1/X;

    .line 26
    .line 27
    invoke-static {p0, v0, p1, p2}, Lq0/g1;->a(Lz1/X;LH0/h;Lz0/n;I)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_0
    const/4 p2, 0x7

    .line 34
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    iget-object v0, p0, Li0/a;->b:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v0, Li0/c;

    .line 41
    .line 42
    iget-object p0, p0, Li0/a;->c:Lai/f;

    .line 43
    .line 44
    check-cast p0, Loi/a;

    .line 45
    .line 46
    invoke-virtual {v0, p0, p1, p2}, Li0/c;->b(Loi/a;Lz0/n;I)V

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
