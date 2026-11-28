.class public final synthetic Lׅ/kq1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceClickListener;


# instance fields
.field public final synthetic B:Lׅ/nq1;

.field public final synthetic В:I


# direct methods
.method public synthetic constructor <init>(Lׅ/nq1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/kq1;->В:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/kq1;->B:Lׅ/nq1;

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
    iget p1, p0, Lׅ/kq1;->В:I

    .line 2
    .line 3
    packed-switch p1, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p1, Lׅ/lq1;

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    iget-object v1, p0, Lׅ/kq1;->B:Lׅ/nq1;

    .line 10
    .line 11
    invoke-direct {p1, v1, v0}, Lׅ/lq1;-><init>(Lׅ/nq1;I)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lׅ/lq1;

    .line 15
    .line 16
    const/4 v2, 0x3

    .line 17
    invoke-direct {v0, v1, v2}, Lׅ/lq1;-><init>(Lׅ/nq1;I)V

    .line 18
    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    invoke-virtual {v1, p1, v0, v2}, Lׅ/js1;->k(Ljava/lang/Runnable;Ljava/lang/Runnable;I)V

    .line 22
    .line 23
    .line 24
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :pswitch_0
    iget-object p1, p0, Lׅ/kq1;->B:Lׅ/nq1;

    .line 27
    .line 28
    iget-object p1, p1, Lׅ/js1;->X:Lcom/auris/audioplayer/preference/SettingsActivity;

    .line 29
    .line 30
    const-string v0, "https://google.com/search?q=android+disable+absolute+bluetooth+volume"

    .line 31
    .line 32
    invoke-static {p1, v0}, Lcom/auris/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    goto :goto_0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
