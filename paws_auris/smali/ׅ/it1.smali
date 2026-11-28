.class public final synthetic Lׅ/it1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/nt1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nt1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/it1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/it1;->B:Lׅ/nt1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 3

    .line 1
    iget p1, p0, Lׅ/it1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/it1;->B:Lׅ/nt1;

    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    invoke-virtual {p1, p2}, Lׅ/js1;->h(Z)V

    .line 10
    .line 11
    .line 12
    return p2

    .line 13
    :pswitch_0
    iget-object p1, p0, Lׅ/it1;->B:Lׅ/nt1;

    .line 14
    .line 15
    iget-object v0, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 16
    .line 17
    new-instance v1, Lׅ/us1;

    .line 18
    .line 19
    const/4 v2, 0x3

    .line 20
    invoke-direct {v1, p1, v2, p2}, Lׅ/us1;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 24
    .line 25
    .line 26
    :goto_0
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :pswitch_1
    iget-object p1, p0, Lׅ/it1;->B:Lׅ/nt1;

    .line 29
    .line 30
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 31
    .line 32
    const p2, 0x7f0d0034

    .line 33
    .line 34
    .line 35
    invoke-static {p1, p2}, Lcom/auris/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/auris/widget/MsgBus;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const/4 p2, 0x0

    .line 40
    const/4 v0, 0x0

    .line 41
    const v1, 0x7f0d0222

    .line 42
    .line 43
    .line 44
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/auris/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :pswitch_2
    iget-object p1, p0, Lׅ/it1;->B:Lׅ/nt1;

    .line 49
    .line 50
    iget-object p2, p1, Lׅ/js1;->B:Landroid/os/Handler;

    .line 51
    .line 52
    new-instance v0, Lׅ/jt1;

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    invoke-direct {v0, p1, v1}, Lׅ/jt1;-><init>(Lׅ/nt1;I)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
