.class public final Lׅ/fv;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:Ljava/lang/StringBuilder;

.field public final B:Lcom/maxmpz/audioplayer/rest/RestProvider;

.field public final X:Lׅ/e90;

.field public final x:Lׅ/gk1;

.field public final А:Landroid/content/Context;

.field public final В:Lׅ/n;

.field public final Х:Lׅ/d12;

.field public final х:Landroid/database/CharArrayBuffer;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lׅ/n;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 5
    .line 6
    const/16 v1, 0x100

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lׅ/fv;->A:Ljava/lang/StringBuilder;

    .line 12
    .line 13
    new-instance v0, Landroid/database/CharArrayBuffer;

    .line 14
    .line 15
    invoke-direct {v0, v1}, Landroid/database/CharArrayBuffer;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v0, p0, Lׅ/fv;->х:Landroid/database/CharArrayBuffer;

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lׅ/fv;->А:Landroid/content/Context;

    .line 25
    .line 26
    iput-object p2, p0, Lׅ/fv;->В:Lׅ/n;

    .line 27
    .line 28
    const-string p2, "__RestProvider"

    .line 29
    .line 30
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object p2

    .line 34
    check-cast p2, Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 35
    .line 36
    iput-object p2, p0, Lׅ/fv;->B:Lcom/maxmpz/audioplayer/rest/RestProvider;

    .line 37
    .line 38
    new-instance p2, Lׅ/e90;

    .line 39
    .line 40
    const/4 v0, 0x1

    .line 41
    invoke-direct {p2, p1, v0}, Lׅ/e90;-><init>(Landroid/content/Context;Z)V

    .line 42
    .line 43
    .line 44
    iput-object p2, p0, Lׅ/fv;->X:Lׅ/e90;

    .line 45
    .line 46
    new-instance p2, Lׅ/gk1;

    .line 47
    .line 48
    invoke-direct {p2}, Lׅ/gk1;-><init>()V

    .line 49
    .line 50
    .line 51
    iput-object p2, p0, Lׅ/fv;->x:Lׅ/gk1;

    .line 52
    .line 53
    new-instance v0, Lׅ/d12;

    .line 54
    .line 55
    invoke-direct {v0, p1, p2}, Lׅ/d12;-><init>(Landroid/content/Context;Lׅ/gk1;)V

    .line 56
    .line 57
    .line 58
    iput-object v0, p0, Lׅ/fv;->Х:Lׅ/d12;

    .line 59
    .line 60
    return-void
.end method
