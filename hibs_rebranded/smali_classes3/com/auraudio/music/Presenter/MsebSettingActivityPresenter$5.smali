.class Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/RadioGroup$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->initRadioView(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/RadioGroup;I)V
    .locals 0
    .param p2    # I
        .annotation build Lf/D;
        .end annotation
    .end param

    .line 1
    invoke-virtual {p1}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    packed-switch p1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :pswitch_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 10
    .line 11
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 12
    .line 13
    const/4 p2, 0x3

    .line 14
    invoke-interface {p1, p2}, Lt5/G$a;->L(I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :pswitch_1
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 19
    .line 20
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 21
    .line 22
    const/4 p2, 0x1

    .line 23
    invoke-interface {p1, p2}, Lt5/G$a;->L(I)V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :pswitch_2
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 28
    .line 29
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 30
    .line 31
    const/4 p2, 0x2

    .line 32
    invoke-interface {p1, p2}, Lt5/G$a;->L(I)V

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter$5;->this$0:Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;

    .line 36
    .line 37
    iget-object p1, p1, Lcom/auraudio/music/Presenter/MsebSettingActivityPresenter;->mActivityInterface:Lt5/G$a;

    .line 38
    .line 39
    invoke-interface {p1}, Lt5/G$a;->C()V

    .line 40
    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x7f0a06d3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
