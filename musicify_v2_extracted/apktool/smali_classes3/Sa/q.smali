.class public final synthetic LSa/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/collection/fragment/DialogHostFragment;Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;Lq8/q4;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    iput p1, p0, LSa/q;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LSa/q;->b:Ljava/lang/Object;

    iput-object p3, p0, LSa/q;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 2
    iput p2, p0, LSa/q;->a:I

    iput-object p1, p0, LSa/q;->b:Ljava/lang/Object;

    iput-object p3, p0, LSa/q;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .line 1
    iget-object v0, p0, LSa/q;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, LSa/q;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, LSa/q;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Lg0/b;

    .line 11
    .line 12
    iget-object p0, v1, Lg0/b;->f:LM0/s;

    .line 13
    .line 14
    new-instance v2, LN5/B;

    .line 15
    .line 16
    check-cast v0, Li0/h;

    .line 17
    .line 18
    const/16 v3, 0xa

    .line 19
    .line 20
    invoke-direct {v2, v0, v3}, LN5/B;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Lkotlin/jvm/internal/F;

    .line 24
    .line 25
    invoke-direct {v0}, Lkotlin/jvm/internal/F;-><init>()V

    .line 26
    .line 27
    .line 28
    new-instance v3, LL1/i;

    .line 29
    .line 30
    const/4 v4, 0x4

    .line 31
    invoke-direct {v3, v0, v4, v2}, LL1/i;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iget-object v1, v1, Lg0/b;->e:LM0/t;

    .line 35
    .line 36
    const-string v2, "dataBuilder"

    .line 37
    .line 38
    invoke-virtual {v1, v2, p0, v3}, LM0/t;->c(Ljava/lang/Object;Loi/l;Loi/a;)V

    .line 39
    .line 40
    .line 41
    iget-object p0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 42
    .line 43
    if-eqz p0, :cond_0

    .line 44
    .line 45
    check-cast p0, Le0/c;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_0
    const-string p0, "result"

    .line 49
    .line 50
    invoke-static {p0}, Lkotlin/jvm/internal/l;->m(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const/4 p0, 0x0

    .line 54
    throw p0

    .line 55
    :pswitch_0
    check-cast v1, LAa/m;

    .line 56
    .line 57
    check-cast v0, LOa/d;

    .line 58
    .line 59
    invoke-virtual {v1, v0}, LAa/m;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0

    .line 65
    :pswitch_1
    check-cast v1, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;

    .line 66
    .line 67
    check-cast v0, Landroidx/lifecycle/C;

    .line 68
    .line 69
    invoke-virtual {v1, v0}, Lcom/apple/android/music/common/recyclerview/epoxyDataBindingLayouts/a$c$b;->onDestroy(Landroidx/lifecycle/C;)V

    .line 70
    .line 71
    .line 72
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    .line 74
    return-object p0

    .line 75
    :pswitch_2
    sget-object p0, Lcom/apple/android/music/collection/fragment/DialogHostFragment;->d:Ljava/lang/String;

    .line 76
    .line 77
    check-cast v1, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;

    .line 78
    .line 79
    check-cast v0, Lq8/q4;

    .line 80
    .line 81
    invoke-interface {v1}, Lcom/apple/android/music/collection/fragment/DialogHostFragment$b;->onDestroyActionMode()V

    .line 82
    .line 83
    .line 84
    const/4 p0, 0x0

    .line 85
    invoke-virtual {v0, p0}, Lq8/q4;->q0(Z)V

    .line 86
    .line 87
    .line 88
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 89
    .line 90
    return-object p0

    .line 91
    :pswitch_3
    check-cast v1, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;

    .line 92
    .line 93
    check-cast v0, Lcom/apple/android/music/download/g;

    .line 94
    .line 95
    invoke-static {v1, v0}, Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;->a(Lcom/apple/android/music/settings2/model/DownloadLocationSettingsViewModel;Lcom/apple/android/music/download/g;)Lkotlin/Unit;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    return-object p0

    .line 100
    nop

    .line 101
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
