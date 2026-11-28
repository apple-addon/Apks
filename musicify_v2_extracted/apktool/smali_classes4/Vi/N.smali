.class public final LVi/N;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LVi/N;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LVi/N;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LVi/N;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LVi/N;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    check-cast v0, Lcom/apple/android/music/common/r;

    .line 13
    .line 14
    iput-object p1, v0, Lcom/apple/android/music/common/r;->k:Lcom/apple/android/music/storeapi/model/BagConfig;

    .line 15
    .line 16
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    .line 18
    return-object p0

    .line 19
    :pswitch_0
    check-cast p1, LVi/Z$a$a;

    .line 20
    .line 21
    const-string p0, "$this$function"

    .line 22
    .line 23
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, LVi/Q;->b:LVi/h;

    .line 27
    .line 28
    filled-new-array {p0}, [LVi/h;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    check-cast v0, Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {p1, v0, p0}, LVi/Z$a$a;->a(Ljava/lang/String;[LVi/h;)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    nop

    .line 41
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
