.class public final synthetic LW/s0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Lai/f;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Lai/f;II)V
    .locals 0

    .line 1
    iput p5, p0, LW/s0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LW/s0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, LW/s0;->d:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, LW/s0;->e:Lai/f;

    .line 8
    .line 9
    iput p4, p0, LW/s0;->b:I

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, LW/s0;->a:I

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
    iget p2, p0, LW/s0;->b:I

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
    iget-object v0, p0, LW/s0;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lb0/T1;

    .line 24
    .line 25
    iget-object v1, p0, LW/s0;->d:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v1, [Ljava/lang/Object;

    .line 28
    .line 29
    iget-object p0, p0, LW/s0;->e:Lai/f;

    .line 30
    .line 31
    check-cast p0, Loi/l;

    .line 32
    .line 33
    invoke-virtual {v0, v1, p0, p1, p2}, Lb0/T1;->b([Ljava/lang/Object;Loi/l;Lz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0

    .line 39
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    iget p2, p0, LW/s0;->b:I

    .line 43
    .line 44
    or-int/lit8 p2, p2, 0x1

    .line 45
    .line 46
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    iget-object v0, p0, LW/s0;->e:Lai/f;

    .line 51
    .line 52
    check-cast v0, LH0/h;

    .line 53
    .line 54
    iget-object v1, p0, LW/s0;->c:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast v1, LW/v0;

    .line 57
    .line 58
    iget-object p0, p0, LW/s0;->d:Ljava/lang/Object;

    .line 59
    .line 60
    invoke-virtual {v1, p0, v0, p1, p2}, LW/v0;->e(Ljava/lang/Object;LH0/h;Lz0/n;I)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 64
    .line 65
    return-object p0

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
