.class public final synthetic LO9/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Loi/p;Lcom/apple/android/music/mediaapi/models/MediaEntity;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, LO9/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LO9/j;->c:Ljava/lang/Object;

    iput-object p2, p0, LO9/j;->d:Ljava/lang/Object;

    iput-boolean p3, p0, LO9/j;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(ZLQ9/b;Lz0/t0;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LO9/j;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LO9/j;->b:Z

    iput-object p2, p0, LO9/j;->c:Ljava/lang/Object;

    iput-object p3, p0, LO9/j;->d:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget v0, p0, LO9/j;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, LO9/j;->b:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 11
    .line 12
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->NAVIGATE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v10, 0x0

    .line 16
    iget-object v0, p0, LO9/j;->c:Ljava/lang/Object;

    .line 17
    .line 18
    move-object v1, v0

    .line 19
    check-cast v1, LQ9/b;

    .line 20
    .line 21
    const-string v4, "GetGDPRDetailsLink"

    .line 22
    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x0

    .line 27
    const/16 v11, 0x3f0

    .line 28
    .line 29
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object p0, p0, LO9/j;->d:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Lz0/t0;

    .line 35
    .line 36
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 37
    .line 38
    invoke-interface {p0, v0}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_0
    iget-boolean v0, p0, LO9/j;->b:Z

    .line 45
    .line 46
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, LO9/j;->c:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast v1, Loi/p;

    .line 53
    .line 54
    iget-object p0, p0, LO9/j;->d:Ljava/lang/Object;

    .line 55
    .line 56
    check-cast p0, Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 57
    .line 58
    invoke-interface {v1, p0, v0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 62
    .line 63
    return-object p0

    .line 64
    nop

    .line 65
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
