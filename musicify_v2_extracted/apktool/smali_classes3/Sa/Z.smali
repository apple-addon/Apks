.class public final synthetic LSa/Z;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lai/f;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lai/f;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p3, p0, LSa/Z;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/Z;->b:Lai/f;

    .line 4
    .line 5
    iput-object p2, p0, LSa/Z;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, LSa/Z;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LSa/Z;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LC7/a;

    .line 9
    .line 10
    iget-object p0, p0, LSa/Z;->b:Lai/f;

    .line 11
    .line 12
    check-cast p0, LBa/f0;

    .line 13
    .line 14
    iget-object v0, v0, LC7/a;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-virtual {p0, v0}, LBa/f0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 20
    .line 21
    return-object p0

    .line 22
    :pswitch_0
    iget-object v0, p0, LSa/Z;->c:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 25
    .line 26
    iget-object p0, p0, LSa/Z;->b:Lai/f;

    .line 27
    .line 28
    check-cast p0, Loi/q;

    .line 29
    .line 30
    invoke-static {p0, v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->p(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    return-object p0

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
