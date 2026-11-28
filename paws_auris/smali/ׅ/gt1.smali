.class public final synthetic Lׅ/gt1;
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
    iput p2, p0, Lׅ/gt1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/gt1;->B:Lׅ/yp1;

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
    .locals 3

    .line 1
    iget p1, p0, Lׅ/gt1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/zp1;

    .line 7
    .line 8
    const/4 v0, 0x6

    .line 9
    iget-object v1, p0, Lׅ/gt1;->B:Lׅ/yp1;

    .line 10
    .line 11
    invoke-direct {p1, v0, v1}, Lׅ/zp1;-><init>(ILjava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {v1, p1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    return p1

    .line 21
    :pswitch_0
    iget-object p1, p0, Lׅ/gt1;->B:Lׅ/yp1;

    .line 22
    .line 23
    iget-object v0, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 24
    .line 25
    invoke-static {v0}, Lcom/auris/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    iget-object p1, p1, Lׅ/js1;->Р:Lׅ/mg1;

    .line 30
    .line 31
    invoke-virtual {p1}, Lׅ/mg1;->getSearch()Lׅ/jj1;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {p1}, Lׅ/ge;->A0()Landroid/net/Uri;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    const-class v1, Lcom/auris/audioplayer/dialogs/ListOptsActivity;

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-static {v0, v1, v2, p1}, Lcom/auris/widget/app/В;->у(Landroid/content/Context;Ljava/lang/Class;ILjava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    return v2

    .line 46
    nop

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
