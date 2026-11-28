.class public final synthetic LTa/b0;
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
    iput p2, p0, LTa/b0;->a:I

    iput-object p3, p0, LTa/b0;->b:Ljava/lang/Object;

    iput-object p4, p0, LTa/b0;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lmh/w;Loi/a;I)V
    .locals 0

    .line 2
    const/4 p3, 0x2

    iput p3, p0, LTa/b0;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTa/b0;->c:Ljava/lang/Object;

    iput-object p2, p0, LTa/b0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LTa/b0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LTa/b0;->c:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget p0, p0, LTa/b0;->a:I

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
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    check-cast v1, Ljava/lang/String;

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/widget/charts/a;

    .line 25
    .line 26
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/android/music/widget/charts/a;->f1(Ljava/lang/String;Lz0/n;I)V

    .line 27
    .line 28
    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    .line 31
    return-object p0

    .line 32
    :pswitch_0
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    check-cast v1, Lmh/w;

    .line 37
    .line 38
    check-cast v0, Loi/a;

    .line 39
    .line 40
    invoke-static {v1, v0, p1, p0}, Lcom/apple/android/music/library3/i1;->a(Lmh/w;Loi/a;Lz0/n;I)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    return-object p0

    .line 46
    :pswitch_1
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    check-cast v0, Ljava/lang/String;

    .line 51
    .line 52
    check-cast v1, Ljava/lang/String;

    .line 53
    .line 54
    invoke-static {v0, v1, p1, p0}, Lcb/p0;->a(Ljava/lang/String;Ljava/lang/String;Lz0/n;I)V

    .line 55
    .line 56
    .line 57
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 58
    .line 59
    return-object p0

    .line 60
    :pswitch_2
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 61
    .line 62
    .line 63
    move-result p0

    .line 64
    check-cast v0, Loi/a;

    .line 65
    .line 66
    check-cast v1, Loi/a;

    .line 67
    .line 68
    invoke-static {v0, v1, p1, p0}, LTa/j0;->d(Loi/a;Loi/a;Lz0/n;I)V

    .line 69
    .line 70
    .line 71
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    .line 73
    return-object p0

    .line 74
    nop

    .line 75
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
