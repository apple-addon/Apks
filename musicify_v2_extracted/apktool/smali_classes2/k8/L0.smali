.class public final synthetic Lk8/L0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Loi/a;

.field public final synthetic c:LN8/q;

.field public final synthetic d:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Loi/l;Loi/a;LN8/q;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/L0;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/L0;->b:Loi/a;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/L0;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/L0;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 12

    .line 1
    iget-object v0, p0, Lk8/L0;->d:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Set;

    .line 8
    .line 9
    iget-object v1, p0, Lk8/L0;->a:Loi/l;

    .line 10
    .line 11
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lk8/L0;->b:Loi/a;

    .line 15
    .line 16
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    sget-object v2, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 20
    .line 21
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SUBMIT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    const/4 v10, 0x0

    .line 25
    iget-object v1, p0, Lk8/L0;->c:LN8/q;

    .line 26
    .line 27
    const-string v4, "ShowConcerts"

    .line 28
    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x0

    .line 31
    const/4 v7, 0x0

    .line 32
    const/4 v8, 0x0

    .line 33
    const/16 v11, 0x3f0

    .line 34
    .line 35
    invoke-static/range {v1 .. v11}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
