.class public final Lׅ/bl0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# instance fields
.field public final synthetic A:Ljava/lang/StringBuilder;

.field public final synthetic B:Lׅ/rg1;

.field public final synthetic X:Landroid/widget/TextView;

.field public final synthetic x:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;


# direct methods
.method public constructor <init>(Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;Lׅ/rg1;Ljava/lang/StringBuilder;Landroid/widget/TextView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/bl0;->x:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/bl0;->B:Lׅ/rg1;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/bl0;->A:Ljava/lang/StringBuilder;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/bl0;->X:Landroid/widget/TextView;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 1

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lׅ/bl0;->A:Ljava/lang/StringBuilder;

    .line 4
    .line 5
    const/4 p3, 0x0

    .line 6
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 7
    .line 8
    .line 9
    add-int/lit8 p2, p2, 0x1

    .line 10
    .line 11
    const v0, 0xea60

    .line 12
    .line 13
    .line 14
    mul-int p2, p2, v0

    .line 15
    .line 16
    invoke-static {p1, p2, p3}, Lcom/maxmpz/utils/Utils;->A(Ljava/lang/StringBuilder;IZ)V

    .line 17
    .line 18
    .line 19
    iget-object p2, p0, Lׅ/bl0;->X:Landroid/widget/TextView;

    .line 20
    .line 21
    invoke-virtual {p2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void
.end method

.method public final onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getProgress()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 6
    .line 7
    const v0, 0xea60

    .line 8
    .line 9
    .line 10
    mul-int p1, p1, v0

    .line 11
    .line 12
    sget-object v0, Lׅ/a20;->b1:Lׅ/ci0;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Lׅ/zf0;->у(I)V

    .line 15
    .line 16
    .line 17
    iget-object p1, p0, Lׅ/bl0;->B:Lׅ/rg1;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    iget-object v1, p0, Lׅ/bl0;->x:Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;

    .line 21
    .line 22
    invoke-virtual {v1, v0, p1}, Lcom/maxmpz/audioplayer/dialogs/ListOptsActivity;->Н(ILjava/lang/Object;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
