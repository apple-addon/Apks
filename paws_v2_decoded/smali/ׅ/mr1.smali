.class public final synthetic Lׅ/mr1;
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
    iput p2, p0, Lׅ/mr1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/mr1;->B:Lׅ/lo1;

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
    iget p1, p0, Lׅ/mr1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/or1;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iget-object v1, p0, Lׅ/mr1;->B:Lׅ/lo1;

    .line 10
    .line 11
    invoke-direct {p1, v1, v0}, Lׅ/or1;-><init>(Lׅ/lo1;I)V

    .line 12
    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v1, v2, p1, v0}, Lׅ/yq1;->n(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 16
    .line 17
    .line 18
    const/4 p1, 0x1

    .line 19
    return p1

    .line 20
    :pswitch_0
    iget-object p1, p0, Lׅ/mr1;->B:Lׅ/lo1;

    .line 21
    .line 22
    iget-object v0, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 23
    .line 24
    invoke-static {v0}, Lcom/maxmpz/utils/AUtils;->H(Landroid/content/Context;)Landroid/app/Activity;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    iget-object p1, p1, Lׅ/yq1;->Р:Lׅ/bf1;

    .line 29
    .line 30
    iget-object p1, p1, Lׅ/bf1;->A:Landroid/net/Uri;

    .line 31
    .line 32
    const-class v1, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-static {v0, v1, v2, p1}, Lcom/maxmpz/widget/app/В;->у(Landroid/content/Context;Ljava/lang/Class;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return v2

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
