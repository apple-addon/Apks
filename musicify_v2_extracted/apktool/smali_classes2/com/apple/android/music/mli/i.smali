.class public final synthetic Lcom/apple/android/music/mli/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/mli/i;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/mli/i;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/mli/i;->c:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p3, p0, Lcom/apple/android/music/mli/i;->d:Ljava/lang/Object;

    .line 8
    .line 9
    iput-object p4, p0, Lcom/apple/android/music/mli/i;->e:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/mli/i;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/mli/i;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lw0/n4;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/apple/android/music/mli/i;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v1, LI/E;

    .line 13
    .line 14
    iput-object v1, v0, Lw0/n4;->e:LI/E;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/android/music/mli/i;->d:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v1, LI/E;

    .line 19
    .line 20
    iput-object v1, v0, Lw0/n4;->f:LI/E;

    .line 21
    .line 22
    iget-object p0, p0, Lcom/apple/android/music/mli/i;->e:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LI/E;

    .line 25
    .line 26
    iput-object p0, v0, Lw0/n4;->c:LI/l;

    .line 27
    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    return-object p0

    .line 31
    :pswitch_0
    iget-object v0, p0, Lcom/apple/android/music/mli/i;->e:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v0, Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;

    .line 34
    .line 35
    iget-object v1, p0, Lcom/apple/android/music/mli/i;->c:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast v1, Lcom/apple/android/music/mli/MLIViewModel;

    .line 38
    .line 39
    iget-object v2, p0, Lcom/apple/android/music/mli/i;->b:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;

    .line 42
    .line 43
    iget-object p0, p0, Lcom/apple/android/music/mli/i;->d:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel$a;

    .line 46
    .line 47
    invoke-static {v2, p0, v1, v0}, Lcom/apple/android/music/mli/MLIViewModel;->b(Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mli/MLIViewModel$a;Lcom/apple/android/music/mli/MLIViewModel;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;)Lkotlin/Unit;

    .line 48
    .line 49
    .line 50
    move-result-object p0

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
