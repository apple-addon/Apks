.class public final Lׅ/xf;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/xf;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xf;->A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/xf;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/xf;->A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 15
    .line 16
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iget v3, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 21
    .line 22
    invoke-virtual {v1, v2, v3}, Lׅ/s92;->x(Landroid/content/SharedPreferences$Editor;I)V

    .line 23
    .line 24
    .line 25
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 26
    .line 27
    .line 28
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->F:Lׅ/u92;

    .line 29
    .line 30
    iget-object v1, v1, Lׅ/u92;->x:Landroid/util/SparseArray;

    .line 31
    .line 32
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 33
    .line 34
    iget v2, v2, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 35
    .line 36
    invoke-virtual {v1, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lׅ/t92;

    .line 41
    .line 42
    if-eqz v1, :cond_0

    .line 43
    .line 44
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 45
    .line 46
    iget v2, v2, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    invoke-virtual {v0, v2, v1, v3}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->updateWidgetInFragment(ILׅ/t92;Z)V

    .line 50
    .line 51
    .line 52
    :cond_0
    return-void

    .line 53
    :pswitch_0
    iget-object v0, p0, Lׅ/xf;->A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 54
    .line 55
    invoke-virtual {v0}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->getCurrentStyle()Lׅ/s92;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    if-eqz v1, :cond_1

    .line 60
    .line 61
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->m:Landroid/content/SharedPreferences;

    .line 62
    .line 63
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget v0, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->k:I

    .line 68
    .line 69
    invoke-virtual {v1, v2, v0}, Lׅ/s92;->x(Landroid/content/SharedPreferences$Editor;I)V

    .line 70
    .line 71
    .line 72
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 73
    .line 74
    .line 75
    :cond_1
    return-void

    .line 76
    :pswitch_1
    iget-object v0, p0, Lׅ/xf;->A:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 77
    .line 78
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->z:Ljava/util/ArrayList;

    .line 79
    .line 80
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->E:Landroidx/viewpager/widget/ViewPager;

    .line 81
    .line 82
    iget v2, v2, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 83
    .line 84
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    check-cast v1, Lׅ/s92;

    .line 89
    .line 90
    iget-object v2, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Z:Landroidx/viewpager/widget/ViewPager;

    .line 91
    .line 92
    iget v2, v2, Landroidx/viewpager/widget/ViewPager;->H:I

    .line 93
    .line 94
    invoke-virtual {v0, v2, v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->D(ILׅ/s92;)V

    .line 95
    .line 96
    .line 97
    return-void

    .line 98
    nop

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
