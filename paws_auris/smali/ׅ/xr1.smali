.class public final synthetic Lׅ/xr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/yp1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/yp1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/xr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/xr1;->B:Lׅ/yp1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceClick(Landroid/preference/Preference;)Z
    .locals 6

    .line 1
    iget p1, p0, Lׅ/xr1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/yr1;

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iget-object v1, p0, Lׅ/xr1;->B:Lׅ/yp1;

    .line 10
    .line 11
    invoke-direct {p1, v1, v0}, Lׅ/yr1;-><init>(Lׅ/yp1;I)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lׅ/yr1;

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    invoke-direct {v0, v1, v2}, Lׅ/yr1;-><init>(Lׅ/yp1;I)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {v1, p1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 22
    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :pswitch_0
    iget-object v0, p0, Lׅ/xr1;->B:Lׅ/yp1;

    .line 27
    .line 28
    iget-object p1, v0, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    const v1, 0x7f080633

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    const v2, 0x7f080724

    .line 38
    .line 39
    .line 40
    invoke-virtual {p1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    const v3, 0x7f0801b7

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    const v4, 0x7f080001

    .line 52
    .line 53
    .line 54
    invoke-virtual {p1, v4}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    new-instance v5, Lׅ/wr1;

    .line 59
    .line 60
    const/4 p1, 0x0

    .line 61
    invoke-direct {v5, v0, p1}, Lׅ/wr1;-><init>(Lׅ/js1;I)V

    .line 62
    .line 63
    .line 64
    invoke-virtual/range {v0 .. v5}, Lׅ/js1;->w(Ljava/lang/String;Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 65
    .line 66
    .line 67
    return p1

    .line 68
    :pswitch_1
    iget-object p1, p0, Lׅ/xr1;->B:Lׅ/yp1;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    invoke-static {p1}, Lׅ/yp1;->J(Lׅ/js1;)V

    .line 74
    .line 75
    .line 76
    const/4 p1, 0x0

    .line 77
    return p1

    .line 78
    nop

    .line 79
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
