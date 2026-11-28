.class public Lcom/auraudio/music/Activity/DeviceInfoActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/DeviceInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;
    }
.end annotation


# instance fields
.field public a:LP6/A;

.field public b:Landroid/view/View;

.field public c:Landroid/widget/EditText;

.field public d:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

.field public e:Landroid/widget/ProgressBar;

.field public final synthetic f:Lcom/auraudio/music/Activity/DeviceInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/DeviceInfoActivity;Lcom/auraudio/music/ui/adapters/DeviceAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->d:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)LP6/A;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)Landroid/widget/EditText;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->c:Landroid/widget/EditText;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic c(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)Lcom/auraudio/music/ui/adapters/DeviceAdapter;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->d:Lcom/auraudio/music/ui/adapters/DeviceAdapter;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    new-instance p1, LP6/A;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 4
    .line 5
    const v1, 0x7f140154

    .line 6
    .line 7
    .line 8
    invoke-direct {p1, v0, v1}, LP6/A;-><init>(Landroid/content/Context;I)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    invoke-virtual {p1, v0}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 18
    .line 19
    invoke-static {p1}, Lcom/auraudio/music/Activity/DeviceInfoActivity;->u3(Lcom/auraudio/music/Activity/DeviceInfoActivity;)Z

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    if-eqz p1, :cond_0

    .line 24
    .line 25
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 26
    .line 27
    iget-object p1, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 28
    .line 29
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 30
    .line 31
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    const v1, 0x7f13004c

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 47
    .line 48
    iget-object p1, p1, LP6/A;->f:Landroid/widget/TextView;

    .line 49
    .line 50
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const v1, 0x7f130046

    .line 57
    .line 58
    .line 59
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 64
    .line 65
    .line 66
    :goto_0
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 67
    .line 68
    const v0, 0x7f0d020a

    .line 69
    .line 70
    .line 71
    invoke-virtual {p1, v0}, LP6/A;->o(I)V

    .line 72
    .line 73
    .line 74
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 75
    .line 76
    invoke-virtual {p1}, LP6/A;->s()Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iput-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->b:Landroid/view/View;

    .line 81
    .line 82
    const v0, 0x7f0a02c6

    .line 83
    .line 84
    .line 85
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 86
    .line 87
    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Landroid/widget/EditText;

    .line 90
    .line 91
    iput-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->c:Landroid/widget/EditText;

    .line 92
    .line 93
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->b:Landroid/view/View;

    .line 94
    .line 95
    const v0, 0x7f0a06b5

    .line 96
    .line 97
    .line 98
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Landroid/widget/ProgressBar;

    .line 103
    .line 104
    iput-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->e:Landroid/widget/ProgressBar;

    .line 105
    .line 106
    const/16 v0, 0x8

    .line 107
    .line 108
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 109
    .line 110
    .line 111
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 112
    .line 113
    invoke-static {p1}, Lcom/auraudio/music/Activity/DeviceInfoActivity;->u3(Lcom/auraudio/music/Activity/DeviceInfoActivity;)Z

    .line 114
    .line 115
    .line 116
    move-result p1

    .line 117
    if-eqz p1, :cond_1

    .line 118
    .line 119
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->c:Landroid/widget/EditText;

    .line 120
    .line 121
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 122
    .line 123
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    const v1, 0x7f1303f0

    .line 128
    .line 129
    .line 130
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 135
    .line 136
    .line 137
    goto :goto_1

    .line 138
    :cond_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->c:Landroid/widget/EditText;

    .line 139
    .line 140
    iget-object v0, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->f:Lcom/auraudio/music/Activity/DeviceInfoActivity;

    .line 141
    .line 142
    invoke-virtual {v0}, Lcom/auraudio/music/Activity/BaseActivity;->getResources()Landroid/content/res/Resources;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const v1, 0x7f1303ef

    .line 147
    .line 148
    .line 149
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setHint(Ljava/lang/CharSequence;)V

    .line 154
    .line 155
    .line 156
    :goto_1
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 157
    .line 158
    iget-object p1, p1, LP6/A;->c:Landroid/widget/TextView;

    .line 159
    .line 160
    new-instance v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;

    .line 161
    .line 162
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$b;-><init>(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 166
    .line 167
    .line 168
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 169
    .line 170
    iget-object p1, p1, LP6/A;->d:Landroid/widget/TextView;

    .line 171
    .line 172
    new-instance v0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$a;

    .line 173
    .line 174
    invoke-direct {v0, p0}, Lcom/auraudio/music/Activity/DeviceInfoActivity$a$a;-><init>(Lcom/auraudio/music/Activity/DeviceInfoActivity$a;)V

    .line 175
    .line 176
    .line 177
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 178
    .line 179
    .line 180
    iget-object p1, p0, Lcom/auraudio/music/Activity/DeviceInfoActivity$a;->a:LP6/A;

    .line 181
    .line 182
    invoke-virtual {p1}, LP6/A;->show()V

    .line 183
    .line 184
    .line 185
    return-void
.end method
