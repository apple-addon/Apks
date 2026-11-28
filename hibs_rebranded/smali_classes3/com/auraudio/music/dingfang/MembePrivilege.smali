.class public Lcom/auraudio/music/dingfang/MembePrivilege;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/dingfang/MembePrivilege$ProlocolInfo;
    }
.end annotation


# instance fields
.field private agree_prolocol:Landroid/widget/CheckBox;

.field private context:Landroid/content/Context;

.field private explain1:Landroid/widget/TextView;

.field private explain2:Landroid/widget/TextView;

.field private explain3:Landroid/widget/TextView;

.field private hasProlocol:Z

.field private i5_member_privilege:Landroid/view/View;

.field private member_privilege_title:Landroid/widget/TextView;

.field private member_prolocol:Landroid/widget/LinearLayout;

.field private protocol_text:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 13
    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->hasProlocol:Z

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_0

    .line 16
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MembePrivilege;->init(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    .line 9
    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p2, 0x0

    .line 10
    iput-boolean p2, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->hasProlocol:Z

    .line 11
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p2

    if-nez p2, :cond_0

    .line 12
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MembePrivilege;->init(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    .line 5
    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const/4 p2, 0x0

    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->hasProlocol:Z

    .line 7
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p2

    if-nez p2, :cond_0

    .line 8
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MembePrivilege;->init(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    const/4 p2, 0x0

    .line 2
    iput-boolean p2, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->hasProlocol:Z

    .line 3
    invoke-virtual {p0}, Landroid/view/View;->isInEditMode()Z

    move-result p2

    if-nez p2, :cond_0

    .line 4
    invoke-direct {p0, p1}, Lcom/auraudio/music/dingfang/MembePrivilege;->init(Landroid/content/Context;)V

    :cond_0
    return-void
.end method

.method private init(Landroid/content/Context;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->context:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const v0, 0x7f0d0112

    .line 8
    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    invoke-virtual {p1, v0, p0, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 16
    .line 17
    const v0, 0x7f0a0549

    .line 18
    .line 19
    .line 20
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Landroid/widget/TextView;

    .line 25
    .line 26
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->member_privilege_title:Landroid/widget/TextView;

    .line 27
    .line 28
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 29
    .line 30
    const v0, 0x7f0a054b

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Landroid/widget/LinearLayout;

    .line 38
    .line 39
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->member_prolocol:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 42
    .line 43
    const v0, 0x7f0a06bd

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Landroid/widget/TextView;

    .line 51
    .line 52
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->protocol_text:Landroid/widget/TextView;

    .line 53
    .line 54
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 55
    .line 56
    const v0, 0x7f0a0077

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    check-cast p1, Landroid/widget/CheckBox;

    .line 64
    .line 65
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->agree_prolocol:Landroid/widget/CheckBox;

    .line 66
    .line 67
    const/4 v0, 0x0

    .line 68
    invoke-virtual {p1, v0}, Landroid/widget/CompoundButton;->setChecked(Z)V

    .line 69
    .line 70
    .line 71
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 72
    .line 73
    const v0, 0x7f0a0320

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Landroid/widget/TextView;

    .line 81
    .line 82
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain1:Landroid/widget/TextView;

    .line 83
    .line 84
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 85
    .line 86
    const v0, 0x7f0a0321

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    check-cast p1, Landroid/widget/TextView;

    .line 94
    .line 95
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain2:Landroid/widget/TextView;

    .line 96
    .line 97
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 98
    .line 99
    const v0, 0x7f0a0322

    .line 100
    .line 101
    .line 102
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 103
    .line 104
    .line 105
    move-result-object p1

    .line 106
    check-cast p1, Landroid/widget/TextView;

    .line 107
    .line 108
    iput-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain3:Landroid/widget/TextView;

    .line 109
    .line 110
    iget-boolean p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->hasProlocol:Z

    .line 111
    .line 112
    invoke-virtual {p0, p1}, Lcom/auraudio/music/dingfang/MembePrivilege;->hasProlocol(Z)V

    .line 113
    .line 114
    .line 115
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->protocol_text:Landroid/widget/TextView;

    .line 116
    .line 117
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 118
    .line 119
    .line 120
    move-result-object p1

    .line 121
    const/16 v0, 0x8

    .line 122
    .line 123
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setFlags(I)V

    .line 124
    .line 125
    .line 126
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->protocol_text:Landroid/widget/TextView;

    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/widget/TextView;->getPaint()Landroid/text/TextPaint;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 133
    .line 134
    .line 135
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->protocol_text:Landroid/widget/TextView;

    .line 136
    .line 137
    new-instance v0, Lcom/auraudio/music/dingfang/MembePrivilege$ProlocolInfo;

    .line 138
    .line 139
    invoke-direct {v0, p0}, Lcom/auraudio/music/dingfang/MembePrivilege$ProlocolInfo;-><init>(Lcom/auraudio/music/dingfang/MembePrivilege;)V

    .line 140
    .line 141
    .line 142
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 143
    .line 144
    .line 145
    return-void
.end method


# virtual methods
.method public hasProlocol(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->hasProlocol:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->member_prolocol:Landroid/widget/LinearLayout;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->member_prolocol:Landroid/widget/LinearLayout;

    .line 13
    .line 14
    const/16 v0, 0x8

    .line 15
    .line 16
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public hascolon(Z)V
    .locals 3

    .line 1
    const v0, 0x7f1303bd

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->member_privilege_title:Landroid/widget/TextView;

    .line 7
    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 9
    .line 10
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v0, ":"

    .line 25
    .line 26
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->member_privilege_title:Landroid/widget/TextView;

    .line 38
    .line 39
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    return-void
.end method

.method public hintExplain(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/16 v1, 0x8

    .line 3
    .line 4
    if-eq p1, v0, :cond_2

    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    if-eq p1, v0, :cond_1

    .line 8
    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p1, v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain3:Landroid/widget/TextView;

    .line 14
    .line 15
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain2:Landroid/widget/TextView;

    .line 20
    .line 21
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 22
    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain1:Landroid/widget/TextView;

    .line 26
    .line 27
    invoke-virtual {p1, v1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method

.method public setExplain(ILjava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_2

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_1

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p1, v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain3:Landroid/widget/TextView;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain2:Landroid/widget/TextView;

    .line 18
    .line 19
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_2
    iget-object p1, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->explain1:Landroid/widget/TextView;

    .line 24
    .line 25
    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public setOnCheckListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->agree_prolocol:Landroid/widget/CheckBox;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/widget/CompoundButton;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public setbg(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/MembePrivilege;->i5_member_privilege:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
