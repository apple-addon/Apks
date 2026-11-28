.class public final synthetic LSa/a0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LSa/a0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LSa/a0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LSa/a0;->c:Ljava/lang/Object;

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
    .locals 13

    .line 1
    iget v0, p0, LSa/a0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 7
    .line 8
    iget-object v1, p0, LSa/a0;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v1, Lz0/t0;

    .line 11
    .line 12
    invoke-interface {v1, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 16
    .line 17
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 18
    .line 19
    const/4 v10, 0x0

    .line 20
    const/4 v11, 0x0

    .line 21
    iget-object p0, p0, LSa/a0;->c:Ljava/lang/Object;

    .line 22
    .line 23
    move-object v2, p0

    .line 24
    check-cast v2, LN8/q;

    .line 25
    .line 26
    const-string v5, "DatesFilter"

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v7, 0x0

    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v9, 0x0

    .line 32
    const/16 v12, 0x3f0

    .line 33
    .line 34
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0

    .line 40
    :pswitch_0
    iget-object v0, p0, LSa/a0;->b:Ljava/lang/Object;

    .line 41
    .line 42
    check-cast v0, Ljava/lang/ref/WeakReference;

    .line 43
    .line 44
    iget-object p0, p0, LSa/a0;->c:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p0, Lcom/apple/android/music/mli/MLIViewModel;

    .line 47
    .line 48
    invoke-static {v0, p0}, Lcom/apple/android/music/mli/MLIViewModel;->c(Ljava/lang/ref/WeakReference;Lcom/apple/android/music/mli/MLIViewModel;)Lkotlin/Unit;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :pswitch_1
    iget-object v0, p0, LSa/a0;->c:Ljava/lang/Object;

    .line 54
    .line 55
    check-cast v0, Lcom/apple/android/music/settings2/model/SettingsViewModel;

    .line 56
    .line 57
    iget-object p0, p0, LSa/a0;->b:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Loi/q;

    .line 60
    .line 61
    invoke-static {p0, v0}, Lcom/apple/android/music/settings2/model/SettingsViewModel;->h(Loi/q;Lcom/apple/android/music/settings2/model/SettingsViewModel;)Lkotlin/Unit;

    .line 62
    .line 63
    .line 64
    move-result-object p0

    .line 65
    return-object p0

    .line 66
    nop

    .line 67
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
