.class public final synthetic LGf/x;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LGf/x;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LGf/x;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LGf/x;->b:Ljava/lang/Object;

    .line 3
    .line 4
    iget p0, p0, LGf/x;->a:I

    .line 5
    .line 6
    packed-switch p0, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    instance-of p0, p1, Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 10
    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    move-object p0, p1

    .line 14
    check-cast p0, Lcom/apple/android/music/common/SwipingPageHeaderActionButton;

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object p0, v0

    .line 18
    :goto_0
    if-eqz p0, :cond_1

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/apple/android/music/common/SwipingAddDownloadStateButton;->getMediaEntity()Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    goto :goto_1

    .line 25
    :cond_1
    move-object p0, v0

    .line 26
    :goto_1
    if-eqz p0, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->getLibraryAttributes()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move-object v2, v0

    .line 34
    :goto_2
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    if-eqz p0, :cond_3

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lcom/apple/android/music/mediaapi/models/MediaEntity;->toCollectionItemView(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    :cond_3
    check-cast v1, Lcom/apple/android/music/common/t0;

    .line 44
    .line 45
    invoke-virtual {v1, p1, v0}, Lcom/apple/android/music/common/r;->t(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_0
    check-cast v1, Lcom/apple/android/music/commerce/fragments/p;

    .line 50
    .line 51
    const/4 p0, 0x2

    .line 52
    invoke-static {v1, p0}, Lcom/apple/android/music/commerce/fragments/p;->d1(Lcom/apple/android/music/commerce/fragments/p;I)V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :pswitch_1
    check-cast v1, Landroidx/mediarouter/app/d;

    .line 57
    .line 58
    invoke-virtual {v1}, Landroidx/mediarouter/app/d;->dismiss()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :pswitch_2
    check-cast v1, LGf/y;

    .line 63
    .line 64
    iget-object p0, v1, LGf/y;->f:Landroid/widget/EditText;

    .line 65
    .line 66
    if-nez p0, :cond_4

    .line 67
    .line 68
    goto :goto_4

    .line 69
    :cond_4
    invoke-virtual {p0}, Landroid/widget/TextView;->getSelectionEnd()I

    .line 70
    .line 71
    .line 72
    move-result p0

    .line 73
    iget-object p1, v1, LGf/y;->f:Landroid/widget/EditText;

    .line 74
    .line 75
    if-eqz p1, :cond_5

    .line 76
    .line 77
    invoke-virtual {p1}, Landroid/widget/TextView;->getTransformationMethod()Landroid/text/method/TransformationMethod;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    instance-of p1, p1, Landroid/text/method/PasswordTransformationMethod;

    .line 82
    .line 83
    if-eqz p1, :cond_5

    .line 84
    .line 85
    iget-object p1, v1, LGf/y;->f:Landroid/widget/EditText;

    .line 86
    .line 87
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 88
    .line 89
    .line 90
    goto :goto_3

    .line 91
    :cond_5
    iget-object p1, v1, LGf/y;->f:Landroid/widget/EditText;

    .line 92
    .line 93
    invoke-static {}, Landroid/text/method/PasswordTransformationMethod;->getInstance()Landroid/text/method/PasswordTransformationMethod;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

    .line 98
    .line 99
    .line 100
    :goto_3
    if-ltz p0, :cond_6

    .line 101
    .line 102
    iget-object p1, v1, LGf/y;->f:Landroid/widget/EditText;

    .line 103
    .line 104
    invoke-virtual {p1, p0}, Landroid/widget/EditText;->setSelection(I)V

    .line 105
    .line 106
    .line 107
    :cond_6
    invoke-virtual {v1}, LGf/r;->q()V

    .line 108
    .line 109
    .line 110
    :goto_4
    return-void

    .line 111
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
