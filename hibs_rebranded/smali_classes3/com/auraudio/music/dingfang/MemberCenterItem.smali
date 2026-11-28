.class public Lcom/auraudio/music/dingfang/MemberCenterItem;
.super Landroid/widget/RelativeLayout;
.source "SourceFile"


# instance fields
.field private i5_membercenter_item:Landroid/view/View;

.field private membercenter_buy:Landroid/widget/Button;

.field private membercenter_explain:Landroid/widget/TextView;

.field private membercenter_money:Landroid/widget/TextView;

.field private membercenter_month:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 13
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_0

    .line 15
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MemberCenterItem;->init(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    .line 9
    invoke-direct {p0, p1, p2}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_0

    .line 11
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MemberCenterItem;->init(Landroid/content/Context;)V

    .line 12
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/MemberCenterItem;->initStyleable(Landroid/content/Context;Landroid/util/AttributeSet;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p3

    if-nez p3, :cond_0

    .line 7
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MemberCenterItem;->init(Landroid/content/Context;)V

    .line 8
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/MemberCenterItem;->initStyleable(Landroid/content/Context;Landroid/util/AttributeSet;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p3

    if-nez p3, :cond_0

    .line 3
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MemberCenterItem;->init(Landroid/content/Context;)V

    .line 4
    invoke-direct {p0, p1, p2}, Lcom/auraudio/music/dingfang/MemberCenterItem;->initStyleable(Landroid/content/Context;Landroid/util/AttributeSet;)V

    :cond_0
    return-void
.end method

.method private init(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const v0, 0x7f0d0113

    .line 6
    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-virtual {p1, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->i5_membercenter_item:Landroid/view/View;

    .line 14
    .line 15
    const v0, 0x7f0a0554

    .line 16
    .line 17
    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Landroid/widget/TextView;

    .line 23
    .line 24
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_month:Landroid/widget/TextView;

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->i5_membercenter_item:Landroid/view/View;

    .line 27
    .line 28
    const v0, 0x7f0a0553

    .line 29
    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Landroid/widget/TextView;

    .line 36
    .line 37
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_money:Landroid/widget/TextView;

    .line 38
    .line 39
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->i5_membercenter_item:Landroid/view/View;

    .line 40
    .line 41
    const v0, 0x7f0a0551

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroid/widget/TextView;

    .line 49
    .line 50
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_explain:Landroid/widget/TextView;

    .line 51
    .line 52
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->i5_membercenter_item:Landroid/view/View;

    .line 53
    .line 54
    const v0, 0x7f0a054f

    .line 55
    .line 56
    .line 57
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Landroid/widget/Button;

    .line 62
    .line 63
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_buy:Landroid/widget/Button;

    .line 64
    .line 65
    return-void
.end method

.method private initStyleable(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "Recycle"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/auraudio/music/R$styleable;->membercenter:[I

    .line 2
    .line 3
    invoke-virtual {p1, p2, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_buy:Landroid/widget/Button;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 p2, 0x2

    .line 22
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    if-eqz p2, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_month:Landroid/widget/TextView;

    .line 29
    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    const/4 p2, 0x1

    .line 36
    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->getText(I)Ljava/lang/CharSequence;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_2

    .line 41
    .line 42
    iget-object p2, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_money:Landroid/widget/TextView;

    .line 43
    .line 44
    if-eqz p2, :cond_2

    .line 45
    .line 46
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return-void
.end method


# virtual methods
.method public disableExplain()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_explain:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 v1, 0x8

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
.end method

.method public getI5_membercenter_item()Landroid/view/View;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->i5_membercenter_item:Landroid/view/View;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMembercenter_buy()Landroid/widget/Button;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_buy:Landroid/widget/Button;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMembercenter_money()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_money:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object v0
.end method

.method public getMembercenter_month()Landroid/widget/TextView;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_month:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object v0
.end method

.method public setButtonClickListeren(Landroid/view/View$OnClickListener;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_buy:Landroid/widget/Button;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_buy:Landroid/widget/Button;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
.end method

.method public setButtonType(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_buy:Landroid/widget/Button;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setTag(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setExplain(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_explain:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_explain:Landroid/widget/TextView;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_explain:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
.end method

.method public setI5_membercenter_item(Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->i5_membercenter_item:Landroid/view/View;

    .line 2
    .line 3
    return-void
.end method

.method public setMembercenter_buy_text(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_buy:Landroid/widget/Button;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setMembercenter_money_text(Ljava/lang/String;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_money:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Landroid/view/View;->setVisibility(I)V

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_money:Landroid/widget/TextView;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setMembercenter_month_text(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MemberCenterItem;->membercenter_month:Landroid/widget/TextView;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
