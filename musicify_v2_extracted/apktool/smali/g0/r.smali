.class public final synthetic Lg0/r;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO0/i;

.field public final synthetic c:I

.field public final synthetic d:Lai/f;


# direct methods
.method public synthetic constructor <init>(LO0/i;Lai/f;II)V
    .locals 0

    .line 1
    iput p4, p0, Lg0/r;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lg0/r;->b:LO0/i;

    .line 4
    .line 5
    iput-object p2, p0, Lg0/r;->d:Lai/f;

    .line 6
    .line 7
    iput p3, p0, Lg0/r;->c:I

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
    .locals 1

    .line 1
    iget v0, p0, Lg0/r;->a:I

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
    iget p2, p0, Lg0/r;->c:I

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
    iget-object v0, p0, Lg0/r;->b:LO0/i;

    .line 22
    .line 23
    iget-object p0, p0, Lg0/r;->d:Lai/f;

    .line 24
    .line 25
    check-cast p0, Loi/a;

    .line 26
    .line 27
    invoke-static {p2, v0, p0, p1}, Lk8/H1;->a(ILO0/i;Loi/a;Lz0/n;)V

    .line 28
    .line 29
    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    .line 32
    return-object p0

    .line 33
    :pswitch_0
    iget p2, p0, Lg0/r;->c:I

    .line 34
    .line 35
    or-int/lit8 p2, p2, 0x1

    .line 36
    .line 37
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 38
    .line 39
    .line 40
    move-result p2

    .line 41
    iget-object v0, p0, Lg0/r;->d:Lai/f;

    .line 42
    .line 43
    check-cast v0, LH0/h;

    .line 44
    .line 45
    iget-object p0, p0, Lg0/r;->b:LO0/i;

    .line 46
    .line 47
    invoke-static {p0, v0, p1, p2}, Lg0/u;->b(LO0/i;LH0/h;Lz0/n;I)V

    .line 48
    .line 49
    .line 50
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
