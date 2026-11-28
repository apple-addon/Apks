.class public final synthetic Lׅ/rf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:I

.field public final synthetic X:I

.field public final synthetic x:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IIILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/rf;->B:I

    .line 2
    .line 3
    iput-object p4, p0, Lׅ/rf;->x:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lׅ/rf;->A:I

    .line 6
    .line 7
    iput p2, p0, Lׅ/rf;->X:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .line 1
    iget v0, p0, Lׅ/rf;->B:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iget v2, p0, Lׅ/rf;->X:I

    .line 5
    .line 6
    iget v3, p0, Lׅ/rf;->A:I

    .line 7
    .line 8
    iget-object v4, p0, Lׅ/rf;->x:Ljava/lang/Object;

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    check-cast v4, Lׅ/lo1;

    .line 14
    .line 15
    if-le v3, v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v4}, Lׅ/yq1;->х()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, v4, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 21
    .line 22
    const v2, 0x7f0d015d

    .line 23
    .line 24
    .line 25
    invoke-static {v0, v2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const v2, 0x7f0d0644

    .line 30
    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-interface {v0, v2, v1, v1, v3}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    check-cast v4, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 38
    .line 39
    iget-object v0, v4, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    iget-object v0, v4, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 45
    .line 46
    iget v5, v0, Lׅ/u92;->X:I

    .line 47
    .line 48
    if-lez v5, :cond_1

    .line 49
    .line 50
    iget-object v5, v0, Lׅ/u92;->x:Landroid/util/SparseArray;

    .line 51
    .line 52
    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->delete(I)V

    .line 53
    .line 54
    .line 55
    iget v3, v0, Lׅ/u92;->X:I

    .line 56
    .line 57
    add-int/lit8 v3, v3, -0x1

    .line 58
    .line 59
    iput v3, v0, Lׅ/u92;->X:I

    .line 60
    .line 61
    invoke-virtual {v0}, Lׅ/w60;->X()V

    .line 62
    .line 63
    .line 64
    :cond_1
    invoke-virtual {v4}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->a()V

    .line 65
    .line 66
    .line 67
    new-instance v0, Lׅ/u92;

    .line 68
    .line 69
    invoke-virtual {v4}, Lׅ/f60;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    iget-object v5, v4, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 76
    .line 77
    .line 78
    move-result v5

    .line 79
    invoke-direct {v0, v3, v5}, Lׅ/u92;-><init>(Landroidx/fragment/app/A;I)V

    .line 80
    .line 81
    .line 82
    iput-object v0, v4, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 83
    .line 84
    iget-object v3, v4, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 85
    .line 86
    invoke-virtual {v3, v0}, Landroidx/viewpager/widget/ViewPager;->с(Lׅ/w60;)V

    .line 87
    .line 88
    .line 89
    iget-object v0, v4, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 90
    .line 91
    iput-boolean v1, v0, Landroidx/viewpager/widget/ViewPager;->c:Z

    .line 92
    .line 93
    invoke-virtual {v0, v2, v1, v1, v1}, Landroidx/viewpager/widget/ViewPager;->b(IIZZ)V

    .line 94
    .line 95
    .line 96
    return-void

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
