.class public final Lׅ/hc1;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public final B:Landroid/content/res/Resources;

.field public X:I

.field public final x:Ljava/lang/String;

.field public final А:Landroid/content/res/Resources$Theme;

.field public final В:Landroid/content/Context;

.field public Х:I

.field public final х:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lׅ/hc1;->В:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lׅ/hc1;->B:Landroid/content/res/Resources;

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lׅ/hc1;->А:Landroid/content/res/Resources$Theme;

    .line 21
    .line 22
    iput p2, p0, Lׅ/hc1;->A:I

    .line 23
    .line 24
    const/4 p2, 0x1

    .line 25
    iput p2, p0, Lׅ/hc1;->х:I

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;

    .line 32
    .line 33
    invoke-virtual {p1}, Lcom/maxmpz/widget/app/BasePowerWidgetApplication;->Х()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p1

    .line 37
    iput-object p1, p0, Lׅ/hc1;->x:Ljava/lang/String;

    .line 38
    .line 39
    return-void
.end method
