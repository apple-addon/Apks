.class public final synthetic Lcom/apple/android/music/common/fragment/e;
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
    iput p3, p0, Lcom/apple/android/music/common/fragment/e;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/common/fragment/e;->b:Lai/f;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/common/fragment/e;->c:Ljava/lang/Object;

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
    iget-object v0, p0, Lcom/apple/android/music/common/fragment/e;->b:Lai/f;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/common/fragment/e;->c:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/common/fragment/e;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    new-instance p0, Ly7/H$b;

    .line 11
    .line 12
    check-cast v1, LD7/p$a;

    .line 13
    .line 14
    iget-object v1, v1, LD7/p$a;->b:Ljava/util/List;

    .line 15
    .line 16
    invoke-direct {p0, v1}, Ly7/H$b;-><init>(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    check-cast v0, Loi/l;

    .line 20
    .line 21
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    check-cast v0, Loi/a;

    .line 28
    .line 29
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 33
    .line 34
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 35
    .line 36
    const/4 v10, 0x0

    .line 37
    const/4 v11, 0x0

    .line 38
    move-object v2, v1

    .line 39
    check-cast v2, LN8/q;

    .line 40
    .line 41
    const-string v5, "ChooseLocation"

    .line 42
    .line 43
    const/4 v6, 0x0

    .line 44
    const/4 v7, 0x0

    .line 45
    const/4 v8, 0x0

    .line 46
    const/4 v9, 0x0

    .line 47
    const/16 v12, 0x3f0

    .line 48
    .line 49
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 50
    .line 51
    .line 52
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_1
    check-cast v0, Loi/l;

    .line 56
    .line 57
    check-cast v1, Lcom/apple/android/music/common/y;

    .line 58
    .line 59
    invoke-interface {v0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
