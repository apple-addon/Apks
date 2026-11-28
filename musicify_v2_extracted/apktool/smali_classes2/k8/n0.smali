.class public final synthetic Lk8/n0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Lw0/p1;

.field public final synthetic c:LN8/q;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;Lw0/p1;LN8/q;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/n0;->a:Lz0/t0;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/n0;->b:Lw0/p1;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/n0;->c:LN8/q;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p0, Lk8/n0;->a:Lz0/t0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lk8/n0;->b:Lw0/p1;

    .line 8
    .line 9
    invoke-virtual {v0, v1, v1}, Lw0/p1;->f(Ljava/lang/Long;Ljava/lang/Long;)V

    .line 10
    .line 11
    .line 12
    sget-object v3, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 13
    .line 14
    sget-object v4, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->DELETE:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 15
    .line 16
    const/4 v10, 0x0

    .line 17
    const/4 v11, 0x0

    .line 18
    iget-object v2, p0, Lk8/n0;->c:LN8/q;

    .line 19
    .line 20
    const-string v5, "Clear"

    .line 21
    .line 22
    const/4 v6, 0x0

    .line 23
    const/4 v7, 0x0

    .line 24
    const/4 v8, 0x0

    .line 25
    const/4 v9, 0x0

    .line 26
    const/16 v12, 0x3e0

    .line 27
    .line 28
    invoke-static/range {v2 .. v12}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 29
    .line 30
    .line 31
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    .line 33
    return-object p0
.end method
