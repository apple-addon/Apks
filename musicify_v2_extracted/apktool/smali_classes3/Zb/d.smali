.class public final synthetic LZb/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/connect/fragments/ReportConcernFragment;Ljava/util/List;I)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, LZb/d;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZb/d;->b:Ljava/lang/Object;

    iput-object p2, p0, LZb/d;->d:Ljava/util/List;

    iput p3, p0, LZb/d;->c:I

    return-void
.end method

.method public synthetic constructor <init>(Loi/p;ILjava/util/List;I)V
    .locals 0

    .line 2
    iput p4, p0, LZb/d;->a:I

    iput-object p1, p0, LZb/d;->b:Ljava/lang/Object;

    iput p2, p0, LZb/d;->c:I

    iput-object p3, p0, LZb/d;->d:Ljava/util/List;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget v0, p0, LZb/d;->c:I

    .line 2
    .line 3
    iget-object v1, p0, LZb/d;->d:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, LZb/d;->b:Ljava/lang/Object;

    .line 6
    .line 7
    iget p0, p0, LZb/d;->a:I

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    sget p0, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->c:I

    .line 13
    .line 14
    check-cast v2, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;

    .line 15
    .line 16
    invoke-virtual {v2}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/connect/fragments/ReportConcernFragment;->t1()Lcom/apple/android/music/connect/activity/ReportConcernViewModel;

    .line 21
    .line 22
    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->getSelectedConcernFlow()LQj/x0;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-interface {v2}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/util/Map$Entry;

    .line 37
    .line 38
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-nez v2, :cond_0

    .line 47
    .line 48
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    check-cast v0, Ljava/util/Map$Entry;

    .line 53
    .line 54
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    check-cast v0, Ljava/lang/String;

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_0
    const/4 v0, 0x0

    .line 62
    :goto_0
    invoke-virtual {p0, v0}, Lcom/apple/android/music/connect/activity/ReportConcernViewModel;->notifyConcernSelected(Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    .line 67
    return-object p0

    .line 68
    :pswitch_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object p0

    .line 72
    check-cast v2, Loi/p;

    .line 73
    .line 74
    invoke-interface {v2, p0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 78
    .line 79
    return-object p0

    .line 80
    :pswitch_1
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast v2, Loi/p;

    .line 85
    .line 86
    invoke-interface {v2, p0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 90
    .line 91
    return-object p0

    .line 92
    nop

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
