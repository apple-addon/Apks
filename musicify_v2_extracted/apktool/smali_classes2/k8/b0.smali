.class public final synthetic Lk8/b0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lz0/t0;

.field public final synthetic b:Z

.field public final synthetic c:Lw0/p1;

.field public final synthetic d:Lj8/x;

.field public final synthetic e:LN8/q;

.field public final synthetic f:Landroid/content/Context;

.field public final synthetic g:Lj8/y;


# direct methods
.method public synthetic constructor <init>(Lz0/t0;ZLw0/p1;Lj8/x;LN8/q;Landroid/content/Context;Lj8/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/b0;->a:Lz0/t0;

    .line 5
    .line 6
    iput-boolean p2, p0, Lk8/b0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lk8/b0;->c:Lw0/p1;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/b0;->d:Lj8/x;

    .line 11
    .line 12
    iput-object p5, p0, Lk8/b0;->e:LN8/q;

    .line 13
    .line 14
    iput-object p6, p0, Lk8/b0;->f:Landroid/content/Context;

    .line 15
    .line 16
    iput-object p7, p0, Lk8/b0;->g:Lj8/y;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 15

    .line 1
    iget-object v0, p0, Lk8/b0;->c:Lw0/p1;

    .line 2
    .line 3
    iget-boolean v1, p0, Lk8/b0;->b:Z

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-virtual {v0, v1, v1}, Lw0/p1;->f(Ljava/lang/Long;Ljava/lang/Long;)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v1, p0, Lk8/b0;->d:Lj8/x;

    .line 13
    .line 14
    iget-object v2, v1, Lj8/x;->a:Lkotlin/Pair;

    .line 15
    .line 16
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    check-cast v3, Ljava/lang/Number;

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    .line 23
    .line 24
    .line 25
    move-result-wide v3

    .line 26
    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Ljava/lang/Number;

    .line 31
    .line 32
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 33
    .line 34
    .line 35
    move-result-wide v5

    .line 36
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {v0, v2, v3}, Lw0/p1;->f(Ljava/lang/Long;Ljava/lang/Long;)V

    .line 45
    .line 46
    .line 47
    sget-object v5, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;->button:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;

    .line 48
    .line 49
    sget-object v6, Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;->SELECT:Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;

    .line 50
    .line 51
    iget-object v0, p0, Lk8/b0;->g:Lj8/y;

    .line 52
    .line 53
    invoke-virtual {v0}, Lj8/y;->e()I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    iget-object v2, p0, Lk8/b0;->f:Landroid/content/Context;

    .line 58
    .line 59
    invoke-virtual {v2, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    const-string v2, "getString(...)"

    .line 64
    .line 65
    invoke-static {v0, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    const-string v2, "dateSpanPicker_"

    .line 69
    .line 70
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v7

    .line 74
    const/4 v12, 0x0

    .line 75
    const/4 v13, 0x0

    .line 76
    iget-object v4, p0, Lk8/b0;->e:LN8/q;

    .line 77
    .line 78
    const/4 v8, 0x0

    .line 79
    const/4 v9, 0x0

    .line 80
    const/4 v10, 0x0

    .line 81
    const/4 v11, 0x0

    .line 82
    const/16 v14, 0x3f0

    .line 83
    .line 84
    invoke-static/range {v4 .. v14}, Lcom/apple/android/music/metrics/c;->h(LN8/q;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickTargetType;Lcom/apple/android/music/figarometrics/events/ClickEvent$ClickActionType;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/LinkedHashMap;I)V

    .line 85
    .line 86
    .line 87
    :goto_0
    iget-object p0, p0, Lk8/b0;->a:Lz0/t0;

    .line 88
    .line 89
    invoke-interface {p0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 90
    .line 91
    .line 92
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 93
    .line 94
    return-object p0
.end method
