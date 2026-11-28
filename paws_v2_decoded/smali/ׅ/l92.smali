.class public final Lׅ/l92;
.super Lׅ/kd;
.source "_"


# static fields
.field public static final k:Lׅ/l92;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lׅ/l92;

    .line 2
    .line 3
    const-string v1, "fv"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const v3, 0xf0d0146

    .line 7
    .line 8
    .line 9
    const/4 v4, 0x0

    .line 10
    invoke-direct {v0, v3, v4, v2, v1}, Lׅ/kd;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lׅ/l92;->k:Lׅ/l92;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-super/range {p0 .. p5}, Lׅ/kd;->onBusMsg(Lcom/maxmpz/widget/MsgBus;IIILjava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    const p3, 0xf0d015c

    .line 6
    .line 7
    .line 8
    if-ne p2, p3, :cond_1

    .line 9
    .line 10
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const-string p3, "zh"

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p4

    .line 20
    invoke-static {p3, p4}, Lkotlin/text/StringsKt;->X(Ljava/lang/String;Ljava/lang/String;)Z

    .line 21
    .line 22
    .line 23
    move-result p3

    .line 24
    iget-object p4, p1, Lׅ/kd;->g:Landroid/app/Application;

    .line 25
    .line 26
    if-eqz p3, :cond_0

    .line 27
    .line 28
    const-string p3, "cn"

    .line 29
    .line 30
    invoke-virtual {p2}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    invoke-static {p3, p2}, Lkotlin/text/StringsKt;->X(Ljava/lang/String;Ljava/lang/String;)Z

    .line 35
    .line 36
    .line 37
    move-result p2

    .line 38
    if-eqz p2, :cond_0

    .line 39
    .line 40
    const-string p2, "https://store.payproglobal.com/checkout?products[1][id]=24163&language=zh-chs"

    .line 41
    .line 42
    invoke-static {p4, p2}, Lcom/maxmpz/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    return-void

    .line 46
    :cond_0
    const-string p2, "https://store.payproglobal.com/checkout?products[1][id]=24163"

    .line 47
    .line 48
    invoke-static {p4, p2}, Lcom/maxmpz/utils/AUtils;->q(Landroid/content/Context;Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    :cond_1
    return-void
.end method

.method public final x()V
    .locals 3

    .line 1
    invoke-super {p0}, Lׅ/kd;->x()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/os/Bundle;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 7
    .line 8
    .line 9
    const-string v1, "s"

    .line 10
    .line 11
    iget-object v2, p0, Lׅ/kd;->X:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lׅ/kd;->g:Landroid/app/Application;

    .line 17
    .line 18
    const v2, 0x7f080480

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    const-string v2, "p"

    .line 26
    .line 27
    invoke-virtual {v0, v2, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    new-array v1, v1, [Landroid/os/Bundle;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    aput-object v0, v1, v2

    .line 35
    .line 36
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->х([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {p0, v0}, Lׅ/kd;->B(Ljava/util/ArrayList;)V

    .line 41
    .line 42
    .line 43
    return-void
.end method
