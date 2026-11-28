.class public final synthetic Lk8/C0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/l;

.field public final synthetic b:Lj8/A;

.field public final synthetic c:LN8/q;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Loi/l;Lj8/A;LN8/q;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/C0;->a:Loi/l;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/C0;->b:Lj8/A;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/C0;->c:LN8/q;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/C0;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lk8/C0;->b:Lj8/A;

    .line 2
    .line 3
    iget-object v1, p0, Lk8/C0;->a:Loi/l;

    .line 4
    .line 5
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 9
    .line 10
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->TOGGLE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 11
    .line 12
    iget-object v0, p0, Lk8/C0;->d:Ljava/lang/String;

    .line 13
    .line 14
    const-string v1, "GenrePicker_"

    .line 15
    .line 16
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v5

    .line 20
    const/4 v10, 0x0

    .line 21
    const/4 v11, 0x0

    .line 22
    iget-object v2, p0, Lk8/C0;->c:LN8/q;

    .line 23
    .line 24
    const/4 v6, 0x0

    .line 25
    const/4 v7, 0x0

    .line 26
    const/4 v8, 0x0

    .line 27
    const/4 v9, 0x0

    .line 28
    const/16 v12, 0x3f0

    .line 29
    .line 30
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 31
    .line 32
    .line 33
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
