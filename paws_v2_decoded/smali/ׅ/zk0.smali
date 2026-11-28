.class public final synthetic Lׅ/zk0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/gg1;


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Lׅ/gg1;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/zk0;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/zk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/zk0;->X:Lׅ/gg1;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 5

    .line 1
    iget v0, p0, Lׅ/zk0;->B:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/high16 v2, 0x40000000    # 2.0f

    .line 5
    .line 6
    iget-object v3, p0, Lׅ/zk0;->X:Lׅ/gg1;

    .line 7
    .line 8
    iget-object v4, p0, Lׅ/zk0;->A:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 9
    .line 10
    packed-switch v0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    sget p1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->h:I

    .line 14
    .line 15
    invoke-interface {v3}, Lׅ/gg1;->b()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    const v0, -0x40000001    # -1.9999999f

    .line 20
    .line 21
    .line 22
    and-int/2addr p1, v0

    .line 23
    if-eqz p2, :cond_0

    .line 24
    .line 25
    or-int/2addr p1, v2

    .line 26
    :cond_0
    invoke-interface {v3, p1}, Lׅ/gg1;->I(I)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v4, v1, v3}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->Н(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_0
    iget-boolean v0, v4, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->g:Z

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    if-eqz p2, :cond_1

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 40
    .line 41
    .line 42
    move-result-object p2

    .line 43
    invoke-virtual {v4, p2, p1}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->H(Landroid/view/ViewParent;Landroid/widget/CompoundButton;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Ljava/lang/Integer;

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    invoke-interface {v3}, Lׅ/gg1;->b()I

    .line 57
    .line 58
    .line 59
    move-result p2

    .line 60
    and-int/2addr p2, v2

    .line 61
    or-int/2addr p1, p2

    .line 62
    invoke-interface {v3, p1}, Lׅ/gg1;->I(I)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v4, v1, v3}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->Н(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    :cond_1
    return-void

    .line 69
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
