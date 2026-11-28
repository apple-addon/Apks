.class public final synthetic Lׅ/ur1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/lo1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/lo1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/ur1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/ur1;->B:Lׅ/lo1;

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
    iget p1, p0, Lׅ/ur1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/pi1;

    .line 7
    .line 8
    const/16 v0, 0x9

    .line 9
    .line 10
    iget-object v1, p0, Lׅ/ur1;->B:Lׅ/lo1;

    .line 11
    .line 12
    invoke-direct {p1, v0, v1}, Lׅ/pi1;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {v1, p1, v0, v2}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 18
    .line 19
    .line 20
    const/4 p1, 0x1

    .line 21
    return p1

    .line 22
    :pswitch_0
    iget-object p1, p0, Lׅ/ur1;->B:Lׅ/lo1;

    .line 23
    .line 24
    iget-object v0, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 25
    .line 26
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object p1, p1, Lׅ/yq1;->Р:Lׅ/bf1;

    .line 31
    .line 32
    invoke-virtual {p1}, Lׅ/bf1;->getSearch()Lׅ/yh1;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {p1}, Lׅ/ge;->z0()Landroid/net/Uri;

    .line 37
    .line 38
    .line 39
    move-result-object p1

    .line 40
    const-class v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 41
    .line 42
    const/4 v2, 0x1

    .line 43
    invoke-static {v0, v1, v2, p1}, Lcom/maxmpz/widget/app/В;->у(Landroid/content/Context;Ljava/lang/Class;ILjava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    return v2

    .line 47
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
