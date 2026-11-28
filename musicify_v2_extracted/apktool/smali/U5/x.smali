.class public final synthetic LU5/x;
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
    iput p2, p0, LU5/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LU5/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LU5/x;->c:Ljava/lang/Object;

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
    .locals 13

    .line 1
    iget-object v0, p0, LU5/x;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LU5/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LU5/x;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    move-object v10, p1

    .line 11
    check-cast v10, Ljava/lang/String;

    .line 12
    .line 13
    sget p0, Lcom/apple/android/music/library3/LibraryComposeContentFragment;->U:I

    .line 14
    .line 15
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->banner:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 16
    .line 17
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DISMISS:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 18
    .line 19
    move-object v2, v1

    .line 20
    check-cast v2, Lcom/apple/android/music/library3/LibraryComposeContentFragment;

    .line 21
    .line 22
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    const/4 v9, 0x0

    .line 26
    const/4 v11, 0x0

    .line 27
    const-string v5, "Close"

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    const/4 v7, 0x0

    .line 31
    const/4 v8, 0x0

    .line 32
    const/16 v12, 0x200

    .line 33
    .line 34
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 35
    .line 36
    .line 37
    check-cast v0, Lz0/t0;

    .line 38
    .line 39
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, LQ7/e;

    .line 44
    .line 45
    if-eqz p0, :cond_0

    .line 46
    .line 47
    iget-object p0, p0, LQ7/e;->h:Loi/a;

    .line 48
    .line 49
    if-eqz p0, :cond_0

    .line 50
    .line 51
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    .line 56
    return-object p0

    .line 57
    :pswitch_0
    check-cast p1, Lo5/a;

    .line 58
    .line 59
    const-string p0, "_connection"

    .line 60
    .line 61
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    check-cast v1, LU5/y;

    .line 65
    .line 66
    iget-object p0, v1, LU5/y;->b:LU5/y$a;

    .line 67
    .line 68
    check-cast v0, LU5/v;

    .line 69
    .line 70
    invoke-virtual {p0, p1, v0}, Landroidx/room/f;->insert(Lo5/a;Ljava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 74
    .line 75
    return-object p0

    .line 76
    nop

    .line 77
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
