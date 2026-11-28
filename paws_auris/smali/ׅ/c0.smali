.class public final Lׅ/c0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/text/TextWatcher;


# instance fields
.field public final synthetic A:Lcom/auris/audioplayer/widget/APMUnlockContainer;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lcom/auris/audioplayer/widget/APMUnlockContainer;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/c0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/c0;->A:Lcom/auris/audioplayer/widget/APMUnlockContainer;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method private final A(IIILjava/lang/CharSequence;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final B(IIILjava/lang/CharSequence;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final А(IIILjava/lang/CharSequence;)V
    .locals 0

    .line 1
    return-void
.end method

.method private final В(IIILjava/lang/CharSequence;)V
    .locals 0

    .line 1
    return-void
.end method


# virtual methods
.method public final afterTextChanged(Landroid/text/Editable;)V
    .locals 2

    .line 1
    iget v0, p0, Lׅ/c0;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const v0, 0x7f0d023a

    .line 7
    .line 8
    .line 9
    iget-object v1, p0, Lׅ/c0;->A:Lcom/auris/audioplayer/widget/APMUnlockContainer;

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroid/widget/ImageView;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Lcom/auris/audioplayer/widget/APMUnlockContainer;->t1(Ljava/lang/CharSequence;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    const/16 v1, 0x270f

    .line 22
    .line 23
    if-le p1, v1, :cond_0

    .line 24
    .line 25
    const p1, 0x7f020147

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    const/16 p1, 0x8

    .line 37
    .line 38
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    :goto_0
    return-void

    .line 42
    :pswitch_0
    const v0, 0x7f0d0239

    .line 43
    .line 44
    .line 45
    iget-object v1, p0, Lׅ/c0;->A:Lcom/auris/audioplayer/widget/APMUnlockContainer;

    .line 46
    .line 47
    invoke-virtual {v1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroid/widget/ImageView;

    .line 52
    .line 53
    iget-object v1, v1, Lcom/auris/audioplayer/widget/APMUnlockContainer;->t:Ljava/util/regex/Matcher;

    .line 54
    .line 55
    invoke-virtual {v1, p1}, Ljava/util/regex/Matcher;->reset(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_1

    .line 64
    .line 65
    const p1, 0x7f020147

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 69
    .line 70
    .line 71
    const/4 p1, 0x0

    .line 72
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_1
    const/16 p1, 0x8

    .line 77
    .line 78
    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 79
    .line 80
    .line 81
    :goto_1
    return-void

    .line 82
    nop

    .line 83
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/c0;->B:I

    .line 2
    .line 3
    return-void
.end method

.method public final onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    .line 1
    iget p1, p0, Lׅ/c0;->B:I

    .line 2
    .line 3
    return-void
.end method
