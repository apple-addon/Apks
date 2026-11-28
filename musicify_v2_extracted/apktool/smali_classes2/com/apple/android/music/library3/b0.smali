.class public final Lcom/apple/android/music/library3/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/library3/b0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/library3/b0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lcom/apple/android/music/library3/b0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/library3/b0;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast p0, Lyi/e0;

    .line 9
    .line 10
    invoke-virtual {p0}, Lyi/e0;->b()Ljava/lang/reflect/Type;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    invoke-static {p0}, LKi/f;->c(Ljava/lang/reflect/Type;)Ljava/util/List;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :pswitch_0
    iget-object p0, p0, Lcom/apple/android/music/library3/b0;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lsj/j$a;

    .line 25
    .line 26
    iget-object v0, p0, Lsj/j$a;->g:Lvj/g;

    .line 27
    .line 28
    iget-object p0, p0, Lsj/j$a;->j:Lsj/j;

    .line 29
    .line 30
    invoke-virtual {v0, p0}, Lvj/g;->g(LEi/e;)Ljava/util/Collection;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :pswitch_1
    iget-object p0, p0, Lcom/apple/android/music/library3/b0;->b:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, LX/g;

    .line 38
    .line 39
    invoke-virtual {p0}, LX/g;->invoke()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
