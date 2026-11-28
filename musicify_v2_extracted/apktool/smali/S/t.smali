.class public final synthetic LS/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LH0/h;LS/w;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LS/t;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/t;->b:Ljava/lang/Object;

    iput-object p2, p0, LS/t;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/apple/android/music/radio3/RadioScheduleFragment;Ljava/util/List;I)V
    .locals 0

    .line 2
    const/4 p3, 0x1

    iput p3, p0, LS/t;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS/t;->b:Ljava/lang/Object;

    iput-object p2, p0, LS/t;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LS/t;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LS/t;->c:Ljava/lang/Object;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget p0, p0, LS/t;->a:I

    .line 7
    .line 8
    check-cast p1, Lz0/n;

    .line 9
    .line 10
    check-cast p2, Ljava/lang/Integer;

    .line 11
    .line 12
    packed-switch p0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    sget p0, Lcom/apple/android/music/radio3/RadioScheduleFragment;->d:I

    .line 19
    .line 20
    invoke-static {v2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 21
    .line 22
    .line 23
    move-result p0

    .line 24
    check-cast v1, Ljava/util/List;

    .line 25
    .line 26
    check-cast v0, Lcom/apple/android/music/radio3/RadioScheduleFragment;

    .line 27
    .line 28
    invoke-virtual {v0, v1, p1, p0}, Lcom/apple/android/music/radio3/RadioScheduleFragment;->v1(Ljava/util/List;Lz0/n;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0

    .line 34
    :pswitch_0
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    and-int/lit8 p2, p0, 0x3

    .line 39
    .line 40
    const/4 v3, 0x2

    .line 41
    const/4 v4, 0x0

    .line 42
    if-eq p2, v3, :cond_0

    .line 43
    .line 44
    move p2, v2

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    move p2, v4

    .line 47
    :goto_0
    and-int/2addr p0, v2

    .line 48
    invoke-interface {p1, p0, p2}, Lz0/n;->s(IZ)Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_1

    .line 53
    .line 54
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    check-cast v0, LH0/h;

    .line 59
    .line 60
    check-cast v1, LS/w;

    .line 61
    .line 62
    invoke-virtual {v0, v1, p1, p0}, LH0/h;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    invoke-interface {p1}, Lz0/n;->I()V

    .line 67
    .line 68
    .line 69
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    .line 71
    return-object p0

    .line 72
    nop

    .line 73
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
