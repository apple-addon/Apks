.class public final synthetic Lׅ/gr1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lkotlin/jvm/internal/Ref$BooleanRef;

.field public final synthetic B:I

.field public final synthetic X:Lׅ/nr1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$BooleanRef;Lׅ/nr1;I)V
    .locals 0

    .line 1
    iput p3, p0, Lׅ/gr1;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/gr1;->A:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 4
    .line 5
    iput-object p2, p0, Lׅ/gr1;->X:Lׅ/nr1;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget v0, p0, Lׅ/gr1;->B:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/gr1;->A:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 7
    .line 8
    iget-boolean v0, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x7

    .line 13
    iget-object v1, p0, Lׅ/gr1;->X:Lׅ/nr1;

    .line 14
    .line 15
    invoke-static {v1, v0}, Lׅ/bq1;->Q(Lׅ/bq1;I)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v1, v0, v2}, Lׅ/nr1;->b0(ILandroid/preference/Preference;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void

    .line 24
    :pswitch_0
    iget-object v0, p0, Lׅ/gr1;->X:Lׅ/nr1;

    .line 25
    .line 26
    iget-object v1, v0, Lׅ/nr1;->L:Lcom/auris/audioplayer/plugin/NativePluginInfo;

    .line 27
    .line 28
    iget-object v1, v1, Lcom/auris/audioplayer/plugin/NativePluginInfo;->uniq_name:Ljava/lang/String;

    .line 29
    .line 30
    iget v2, v0, Lׅ/nr1;->G:I

    .line 31
    .line 32
    iget-object v0, v0, Lׅ/nr1;->I:Ljava/lang/String;

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    invoke-static {v1, v0, v2, v3}, Lׅ/u01;->Р(Ljava/lang/String;Ljava/lang/String;IZ)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    iget-object v1, p0, Lׅ/gr1;->A:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 40
    .line 41
    iput-boolean v0, v1, Lkotlin/jvm/internal/Ref$BooleanRef;->element:Z

    .line 42
    .line 43
    return-void

    .line 44
    nop

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
