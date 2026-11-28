.class Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/viewpager/widget/ViewPager$j;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "HiFiVipInfoChangeListener"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onPageScrollStateChanged(I)V
    .locals 0

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 0

    return-void
.end method

.method public onPageSelected(I)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 10
    .line 11
    new-instance v1, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    invoke-static {v0, v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$202(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;Ljava/util/List;)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 20
    .line 21
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/util/List;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 26
    .line 27
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$300(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/TextView;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 35
    .line 36
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/util/List;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 41
    .line 42
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$400(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/TextView;

    .line 43
    .line 44
    .line 45
    move-result-object v1

    .line 46
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    iget-object v0, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 50
    .line 51
    invoke-static {v0}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/util/List;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 56
    .line 57
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$500(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Landroid/widget/TextView;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    :cond_0
    const/4 v0, 0x0

    .line 65
    :goto_0
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 66
    .line 67
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/util/List;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-ge v0, v1, :cond_2

    .line 76
    .line 77
    iget-object v1, p0, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity$HiFiVipInfoChangeListener;->this$0:Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;

    .line 78
    .line 79
    invoke-static {v1}, Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;->access$200(Lcom/auraudio/music/dingfang/HiFiMemberShipActivity;)Ljava/util/List;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    check-cast v1, Landroid/widget/TextView;

    .line 88
    .line 89
    if-ne p1, v0, :cond_1

    .line 90
    .line 91
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 92
    .line 93
    .line 94
    move-result-object v2

    .line 95
    const v3, 0x7f0603d8

    .line 96
    .line 97
    .line 98
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->q0(Landroid/view/View;I)V

    .line 99
    .line 100
    .line 101
    const/high16 v2, 0x41700000    # 15.0f

    .line 102
    .line 103
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 104
    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_1
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    const v3, 0x7f0603d7

    .line 112
    .line 113
    .line 114
    invoke-virtual {v2, v1, v3}, Lcom/auraudio/music/skinloader/a;->p0(Landroid/view/View;I)V

    .line 115
    .line 116
    .line 117
    const/high16 v2, 0x41500000    # 13.0f

    .line 118
    .line 119
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextSize(F)V

    .line 120
    .line 121
    .line 122
    :goto_1
    add-int/lit8 v0, v0, 0x1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_2
    return-void
.end method
