.class public LP6/g1$a;
.super LX4/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LP6/g1;->q(IIILP6/g1$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LP6/g1;


# direct methods
.method public constructor <init>(LP6/g1;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LP6/g1$a;->b:LP6/g1;

    .line 2
    .line 3
    iput p2, p0, LP6/g1$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, LX4/c;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 4

    .line 1
    iget-object p1, p0, LP6/g1$a;->b:LP6/g1;

    .line 2
    .line 3
    invoke-static {p1}, LP6/g1;->c(LP6/g1;)Landroid/widget/SeekBar;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    iget-object p2, p0, LP6/g1$a;->b:LP6/g1;

    .line 12
    .line 13
    invoke-static {p2}, LP6/g1;->d(LP6/g1;)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    add-int/2addr p1, p2

    .line 18
    iget-object p2, p0, LP6/g1$a;->b:LP6/g1;

    .line 19
    .line 20
    invoke-static {p2}, LP6/g1;->f(LP6/g1;)Landroid/widget/TextView;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    iget-object p3, p0, LP6/g1$a;->b:LP6/g1;

    .line 25
    .line 26
    invoke-static {p3}, LP6/g1;->e(LP6/g1;)Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object p3

    .line 30
    const v0, 0x7f1304b9

    .line 31
    .line 32
    .line 33
    invoke-virtual {p3, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object p3

    .line 37
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v1, 0x1

    .line 42
    new-array v2, v1, [Ljava/lang/Object;

    .line 43
    .line 44
    const/4 v3, 0x0

    .line 45
    aput-object v0, v2, v3

    .line 46
    .line 47
    invoke-static {p3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object p3

    .line 51
    invoke-virtual {p2, p3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 52
    .line 53
    .line 54
    if-lez p1, :cond_1

    .line 55
    .line 56
    iget p2, p0, LP6/g1$a;->a:I

    .line 57
    .line 58
    div-int p3, p2, p1

    .line 59
    .line 60
    rem-int/2addr p2, p1

    .line 61
    if-eqz p2, :cond_0

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const/4 v1, 0x0

    .line 65
    :goto_0
    add-int/2addr p3, v1

    .line 66
    iget-object p1, p0, LP6/g1$a;->b:LP6/g1;

    .line 67
    .line 68
    invoke-static {p1}, LP6/g1;->h(LP6/g1;)Landroid/widget/SeekBar;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    iget-object p2, p0, LP6/g1$a;->b:LP6/g1;

    .line 73
    .line 74
    invoke-static {p2}, LP6/g1;->g(LP6/g1;)I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    sub-int/2addr p3, p2

    .line 79
    invoke-virtual {p1, p3}, Landroid/widget/ProgressBar;->setMax(I)V

    .line 80
    .line 81
    .line 82
    :cond_1
    return-void
.end method
