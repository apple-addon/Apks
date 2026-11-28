.class public final synthetic Lcom/apple/android/music/library3/S;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lai/f;

.field public final synthetic e:Loi/a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Lai/f;Loi/a;II)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/library3/S;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library3/S;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/library3/S;->d:Lai/f;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/library3/S;->e:Loi/a;

    .line 8
    .line 9
    iput p4, p0, Lcom/apple/android/music/library3/S;->b:I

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
    iget v0, p0, Lcom/apple/android/music/library3/S;->a:I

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
    iget p2, p0, Lcom/apple/android/music/library3/S;->b:I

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
    iget-object v0, p0, Lcom/apple/android/music/library3/S;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Lj8/c;

    .line 24
    .line 25
    iget-object v1, p0, Lcom/apple/android/music/library3/S;->d:Lai/f;

    .line 26
    .line 27
    check-cast v1, Loi/a;

    .line 28
    .line 29
    iget-object p0, p0, Lcom/apple/android/music/library3/S;->e:Loi/a;

    .line 30
    .line 31
    invoke-static {v0, v1, p0, p1, p2}, Lk8/k1;->b(Lj8/c;Loi/a;Loi/a;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0

    .line 37
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    iget p2, p0, Lcom/apple/android/music/library3/S;->b:I

    .line 41
    .line 42
    or-int/lit8 p2, p2, 0x1

    .line 43
    .line 44
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 45
    .line 46
    .line 47
    move-result p2

    .line 48
    iget-object v0, p0, Lcom/apple/android/music/library3/S;->d:Lai/f;

    .line 49
    .line 50
    check-cast v0, LU5/x;

    .line 51
    .line 52
    iget-object v1, p0, Lcom/apple/android/music/library3/S;->e:Loi/a;

    .line 53
    .line 54
    check-cast v1, LX/g;

    .line 55
    .line 56
    iget-object p0, p0, Lcom/apple/android/music/library3/S;->c:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p0, LQ7/e;

    .line 59
    .line 60
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/android/music/library3/v0;->d(LQ7/e;LU5/x;LX/g;Lz0/n;I)V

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
