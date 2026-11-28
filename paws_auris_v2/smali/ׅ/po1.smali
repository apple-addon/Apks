.class public final synthetic Lׅ/po1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lׅ/so1;

.field public final synthetic B:I


# direct methods
.method public synthetic constructor <init>(Lׅ/so1;I)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/po1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/po1;->A:Lׅ/so1;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget v0, p0, Lׅ/po1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v7, 0x0

    .line 7
    const/16 v8, 0x1f4

    .line 8
    .line 9
    iget-object v1, p0, Lׅ/po1;->A:Lׅ/so1;

    .line 10
    .line 11
    const-string v2, "SettingsHelperAudioBitPerfect"

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    const/16 v4, 0xff

    .line 15
    .line 16
    const/4 v5, 0x0

    .line 17
    const/4 v6, 0x0

    .line 18
    invoke-virtual/range {v1 .. v8}, Lׅ/dp1;->b0(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLandroid/preference/Preference;I)V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x5

    .line 22
    invoke-static {v1, v0}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :pswitch_0
    iget-object v0, p0, Lׅ/po1;->A:Lׅ/so1;

    .line 27
    .line 28
    const/4 v1, 0x5

    .line 29
    invoke-static {v0, v1}, Lׅ/no1;->U(Lׅ/no1;I)V

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
