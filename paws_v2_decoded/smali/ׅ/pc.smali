.class public final Lׅ/pc;
.super Landroid/widget/ArrayAdapter;
.source "_"


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;

.field public final B:Lcom/maxmpz/audioplayer/rest/RestProvider;

.field public final А:Ljava/lang/String;

.field public final В:Lׅ/oc;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;Ljava/lang/String;)V
    .locals 1

    .line 1
    iput-object p1, p0, Lׅ/pc;->A:Lcom/maxmpz/audioplayer/dialogs/BaseAddPresetActivity;

    .line 2
    .line 3
    new-instance p1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    const v0, 0x109000a

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p2, v0, p1}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 12
    .line 13
    .line 14
    new-instance p1, Lׅ/oc;

    .line 15
    .line 16
    invoke-direct {p1, p0}, Lׅ/oc;-><init>(Lׅ/pc;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, Lׅ/pc;->В:Lׅ/oc;

    .line 20
    .line 21
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string p2, "__RestProvider"

    .line 26
    .line 27
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 32
    .line 33
    iput-object p1, p0, Lׅ/pc;->B:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 34
    .line 35
    iput-object p3, p0, Lׅ/pc;->А:Ljava/lang/String;

    .line 36
    .line 37
    return-void
.end method


# virtual methods
.method public final getFilter()Landroid/widget/Filter;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/pc;->В:Lׅ/oc;

    .line 2
    .line 3
    return-object v0
.end method
