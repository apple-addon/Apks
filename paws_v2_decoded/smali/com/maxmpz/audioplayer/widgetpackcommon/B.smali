.class public final Lcom/maxmpz/audioplayer/widgetpackcommon/B;
.super Lׅ/w60;
.source "_"


# instance fields
.field public final synthetic X:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;Landroidx/fragment/app/A;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/B;->X:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lׅ/w60;-><init>(Landroidx/fragment/app/A;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final A(I)Landroidx/fragment/app/B;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/B;->X:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->Y:[I

    .line 4
    .line 5
    aget v0, v0, p1

    .line 6
    .line 7
    new-instance v1, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;

    .line 8
    .line 9
    invoke-direct {v1}, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure$А;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v2, Landroid/os/Bundle;

    .line 13
    .line 14
    const/4 v3, 0x2

    .line 15
    invoke-direct {v2, v3}, Landroid/os/Bundle;-><init>(I)V

    .line 16
    .line 17
    .line 18
    const-string v3, "layoutId"

    .line 19
    .line 20
    invoke-virtual {v2, v3, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    const-string v0, "index"

    .line 24
    .line 25
    invoke-virtual {v2, v0, p1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2}, Landroidx/fragment/app/B;->setArguments(Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    return-object v1
.end method

.method public final А()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/B;->X:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->W:[I

    .line 4
    .line 5
    array-length v0, v0

    .line 6
    return v0
.end method

.method public final х(I)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/maxmpz/audioplayer/widgetpackcommon/B;->X:Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/maxmpz/audioplayer/widgetpackcommon/BaseWidgetConfigure;->W:[I

    .line 4
    .line 5
    aget p1, v1, p1

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
