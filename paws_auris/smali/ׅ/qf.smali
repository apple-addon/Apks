.class public final synthetic Lׅ/qf;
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
    iput p3, p0, Lׅ/qf;->B:I

    .line 2
    .line 3
    iput-object p4, p0, Lׅ/qf;->x:Ljava/lang/Object;

    .line 4
    .line 5
    iput p1, p0, Lׅ/qf;->A:I

    .line 6
    .line 7
    iput p2, p0, Lׅ/qf;->X:I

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
    .locals 4

    .line 1
    iget v0, p0, Lׅ/qf;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/qf;->x:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lׅ/yp1;

    .line 9
    .line 10
    iget v1, p0, Lׅ/qf;->A:I

    .line 11
    .line 12
    iget v2, p0, Lׅ/qf;->X:I

    .line 13
    .line 14
    if-le v1, v2, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Lׅ/js1;->х()V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-object v0, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 20
    .line 21
    const v1, 0x7f0d015d

    .line 22
    .line 23
    .line 24
    invoke-static {v0, v1}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const v1, 0x7f0d0644

    .line 29
    .line 30
    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    invoke-interface {v0, v1, v3, v3, v2}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    iget-object v0, p0, Lׅ/qf;->x:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 40
    .line 41
    iget-object v1, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 42
    .line 43
    iget v2, p0, Lׅ/qf;->A:I

    .line 44
    .line 45
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object v1, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/fa2;

    .line 49
    .line 50
    iget v3, v1, Lׅ/fa2;->X:I

    .line 51
    .line 52
    if-lez v3, :cond_1

    .line 53
    .line 54
    iget-object v3, v1, Lׅ/fa2;->x:Landroid/util/SparseArray;

    .line 55
    .line 56
    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->delete(I)V

    .line 57
    .line 58
    .line 59
    iget v2, v1, Lׅ/fa2;->X:I

    .line 60
    .line 61
    add-int/lit8 v2, v2, -0x1

    .line 62
    .line 63
    iput v2, v1, Lׅ/fa2;->X:I

    .line 64
    .line 65
    invoke-virtual {v1}, Lׅ/h80;->X()V

    .line 66
    .line 67
    .line 68
    :cond_1
    invoke-virtual {v0}, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->b()V

    .line 69
    .line 70
    .line 71
    new-instance v1, Lׅ/fa2;

    .line 72
    .line 73
    invoke-virtual {v0}, Lׅ/p70;->getSupportFragmentManager()Landroidx/fragment/app/A;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    iget-object v3, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 80
    .line 81
    .line 82
    move-result v3

    .line 83
    invoke-direct {v1, v2, v3}, Lׅ/fa2;-><init>(Landroidx/fragment/app/A;I)V

    .line 84
    .line 85
    .line 86
    iput-object v1, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/fa2;

    .line 87
    .line 88
    iget-object v2, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 89
    .line 90
    invoke-virtual {v2, v1}, Landroidx/viewpager/widget/ViewPager;->c(Lׅ/h80;)V

    .line 91
    .line 92
    .line 93
    iget-object v0, v0, Lcom/auris/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 94
    .line 95
    const/4 v1, 0x0

    .line 96
    iput-boolean v1, v0, Landroidx/viewpager/widget/ViewPager;->c:Z

    .line 97
    .line 98
    iget v2, p0, Lׅ/qf;->X:I

    .line 99
    .line 100
    invoke-virtual {v0, v2, v1, v1, v1}, Landroidx/viewpager/widget/ViewPager;->a(IIZZ)V

    .line 101
    .line 102
    .line 103
    return-void

    .line 104
    nop

    .line 105
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
