.class public final Lׅ/tz;
.super Lcom/maxmpz/widget/player/LinearKnob;
.source "_"

# interfaces
.implements Lׅ/oz;


# instance fields
.field public u0:Lcom/maxmpz/widget/MsgBus;

.field public v0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0, p2}, Lcom/maxmpz/widget/player/LinearKnob;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    sget-object p1, Lׅ/q20;->S:Lׅ/pt1;

    .line 6
    .line 7
    iget p1, p1, Lׅ/zf0;->А:I

    .line 8
    .line 9
    const/high16 p2, -0x3e900000    # -15.0f

    .line 10
    .line 11
    const/high16 v0, 0x41700000    # 15.0f

    .line 12
    .line 13
    invoke-virtual {p0, p2, v0, p1}, Lcom/maxmpz/widget/player/LinearKnob;->q(FFI)V

    .line 14
    .line 15
    .line 16
    const/4 p1, 0x0

    .line 17
    iput p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->n:I

    .line 18
    .line 19
    const p1, 0x7f080a6b

    .line 20
    .line 21
    .line 22
    iput p1, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->r:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final A(I)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/tz;->v0:I

    .line 2
    .line 3
    return-void
.end method

.method public final X()I
    .locals 1

    .line 1
    iget v0, p0, Lׅ/tz;->v0:I

    .line 2
    .line 3
    return v0
.end method

.method public final c()Ljava/lang/CharSequence;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/maxmpz/widget/player/KnobLabelAndValue;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i(FZ)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2}, Lcom/maxmpz/widget/player/LinearKnob;->i(FZ)V

    .line 2
    .line 3
    .line 4
    if-eqz p2, :cond_1

    .line 5
    .line 6
    iget-object p2, p0, Lׅ/tz;->u0:Lcom/maxmpz/widget/MsgBus;

    .line 7
    .line 8
    if-nez p2, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    const v0, 0x7f0d0036

    .line 15
    .line 16
    .line 17
    invoke-static {p2, v0}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    iput-object p2, p0, Lׅ/tz;->u0:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    :cond_0
    move-object v0, p2

    .line 24
    iget v3, p0, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 25
    .line 26
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    const/4 v5, 0x0

    .line 31
    const v2, 0x7f0d00fb

    .line 32
    .line 33
    .line 34
    move-object v1, p0

    .line 35
    invoke-interface/range {v0 .. v5}, Lcom/maxmpz/widget/MsgBus;->В(Ljava/lang/Object;IIILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    :cond_1
    return-void
.end method

.method public final С(ILcom/maxmpz/dsp/data/Band;IIZIZ)V
    .locals 0

    .line 1
    iput p1, p0, Lׅ/tz;->v0:I

    .line 2
    .line 3
    iget-object p1, p2, Lcom/maxmpz/dsp/data/Band;->x:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {p0, p1}, Lcom/maxmpz/widget/player/KnobLabelAndValue;->p(Ljava/lang/CharSequence;)V

    .line 6
    .line 7
    .line 8
    iput p3, p0, Lcom/maxmpz/widget/player/LinearKnob;->M:I

    .line 9
    .line 10
    iget p1, p2, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 11
    .line 12
    const/high16 p3, -0x40800000    # -1.0f

    .line 13
    .line 14
    const/high16 p4, 0x3f800000    # 1.0f

    .line 15
    .line 16
    invoke-static {p1, p3, p4}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    const/4 p3, 0x0

    .line 21
    if-eqz p5, :cond_0

    .line 22
    .line 23
    const/4 p4, 0x2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 p4, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0, p1, p4, p3, p3}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, p7}, Landroid/view/View;->setEnabled(Z)V

    .line 30
    .line 31
    .line 32
    iget-boolean p1, p2, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lׅ/n82;->о(Z)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/maxmpz/widget/player/LinearKnob;->jumpDrawablesToCurrentState()V

    .line 38
    .line 39
    .line 40
    return-void
.end method

.method public final р(Lcom/maxmpz/dsp/data/Band;ZZ)V
    .locals 3

    .line 1
    iget v0, p1, Lcom/maxmpz/dsp/data/Band;->X:F

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    const/high16 v2, 0x3f800000    # 1.0f

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lcom/maxmpz/utils/Utils;->H(FFF)F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz p2, :cond_0

    .line 13
    .line 14
    const/4 p2, 0x2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p2, 0x0

    .line 17
    :goto_0
    invoke-virtual {p0, v0, p2, v1, v1}, Lcom/maxmpz/widget/player/LinearKnob;->k(FIZZ)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, p3}, Landroid/view/View;->setEnabled(Z)V

    .line 21
    .line 22
    .line 23
    iget-boolean p1, p1, Lcom/maxmpz/dsp/data/Band;->К:Z

    .line 24
    .line 25
    invoke-virtual {p0, p1}, Lׅ/n82;->о(Z)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
