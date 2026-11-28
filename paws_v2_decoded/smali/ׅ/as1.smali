.class public final Lׅ/as1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/preference/Preference$OnPreferenceChangeListener;


# instance fields
.field public final synthetic B:Lׅ/cs1;

.field public final synthetic В:Lׅ/zr1;


# direct methods
.method public constructor <init>(Lׅ/cs1;Lׅ/zr1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/as1;->B:Lׅ/cs1;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/as1;->В:Lׅ/zr1;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lׅ/as1;->В:Lׅ/zr1;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/zr1;->onPreferenceChange(Landroid/preference/Preference;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lׅ/as1;->B:Lׅ/cs1;

    .line 7
    .line 8
    iget-object p1, p1, Lׅ/yq1;->X:Lcom/maxmpz/audioplayer/preference/SettingsActivity;

    .line 9
    .line 10
    const p2, 0x7f0d0034

    .line 11
    .line 12
    .line 13
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const/4 p2, 0x0

    .line 18
    const/4 v0, 0x0

    .line 19
    const v1, 0x7f0d00d6

    .line 20
    .line 21
    .line 22
    invoke-interface {p1, v1, p2, p2, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    const/4 p1, 0x1

    .line 26
    return p1
.end method
