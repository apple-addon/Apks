.class public final synthetic Lcom/apple/android/music/collection/mediaapi/fragment/a1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    iget v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    move-object v1, p1

    .line 7
    check-cast v1, LX0/c;

    .line 8
    .line 9
    invoke-interface {v1}, LX0/c;->Z1()V

    .line 10
    .line 11
    .line 12
    new-instance v3, LV0/i0;

    .line 13
    .line 14
    iget-object p1, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->c:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Lw0/T1;

    .line 17
    .line 18
    iget-object p1, p1, Lw0/T1;->a0:LI/c;

    .line 19
    .line 20
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1}, LI/c;->d()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, LV0/y;

    .line 28
    .line 29
    iget-wide v4, p1, LV0/y;->a:J

    .line 30
    .line 31
    invoke-direct {v3, v4, v5}, LV0/i0;-><init>(J)V

    .line 32
    .line 33
    .line 34
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->b:Ljava/lang/Object;

    .line 35
    .line 36
    move-object v2, p0

    .line 37
    check-cast v2, LV0/k;

    .line 38
    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v7, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    const/16 v8, 0x3c

    .line 44
    .line 45
    invoke-static/range {v1 .. v8}, LX0/e;->A(LX0/e;LV0/X;LV0/v;FLX0/f;LV0/z;II)V

    .line 46
    .line 47
    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    .line 50
    return-object p0

    .line 51
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->b:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;

    .line 56
    .line 57
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->c:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, [Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;

    .line 60
    .line 61
    invoke-static {v0, p0, p1}, Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;->c(Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao_Impl;[Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;Lo5/a;)Lkotlin/Unit;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    :pswitch_1
    check-cast p1, Ljava/lang/Integer;

    .line 67
    .line 68
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    iget-object v0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->b:Ljava/lang/Object;

    .line 73
    .line 74
    check-cast v0, LT0/o;

    .line 75
    .line 76
    const/4 v1, 0x0

    .line 77
    invoke-interface {v0, v1}, LT0/o;->x(Z)V

    .line 78
    .line 79
    .line 80
    iget-object p0, p0, Lcom/apple/android/music/collection/mediaapi/fragment/a1;->c:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast p0, Lz0/r0;

    .line 83
    .line 84
    invoke-interface {p0, p1}, Lz0/r0;->f(I)V

    .line 85
    .line 86
    .line 87
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    .line 89
    return-object p0

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
