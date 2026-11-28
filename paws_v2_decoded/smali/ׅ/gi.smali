.class public final synthetic Lׅ/gi;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final synthetic A:I

.field public final synthetic B:Lcom/maxmpz/widget/base/BusActionBehavior;

.field public final synthetic H:I

.field public final synthetic K:Z

.field public final synthetic O:I

.field public final synthetic P:Ljava/lang/Object;

.field public final synthetic X:I

.field public final synthetic p:I

.field public final synthetic x:Z

.field public final synthetic y:I

.field public final synthetic О:I

.field public final synthetic Р:Z

.field public final synthetic о:Z

.field public final synthetic р:Z


# direct methods
.method public synthetic constructor <init>(Lcom/maxmpz/widget/base/BusActionBehavior;IIZIZIZLjava/lang/Object;ZIIIZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/gi;->B:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 5
    .line 6
    iput p2, p0, Lׅ/gi;->A:I

    .line 7
    .line 8
    iput p3, p0, Lׅ/gi;->X:I

    .line 9
    .line 10
    iput-boolean p4, p0, Lׅ/gi;->x:Z

    .line 11
    .line 12
    iput p5, p0, Lׅ/gi;->y:I

    .line 13
    .line 14
    iput-boolean p6, p0, Lׅ/gi;->K:Z

    .line 15
    .line 16
    iput p7, p0, Lׅ/gi;->H:I

    .line 17
    .line 18
    iput-boolean p8, p0, Lׅ/gi;->Р:Z

    .line 19
    .line 20
    iput-object p9, p0, Lׅ/gi;->P:Ljava/lang/Object;

    .line 21
    .line 22
    iput-boolean p10, p0, Lׅ/gi;->р:Z

    .line 23
    .line 24
    iput p11, p0, Lׅ/gi;->p:I

    .line 25
    .line 26
    iput p12, p0, Lׅ/gi;->О:I

    .line 27
    .line 28
    iput p13, p0, Lׅ/gi;->O:I

    .line 29
    .line 30
    iput-boolean p14, p0, Lׅ/gi;->о:Z

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/content/DialogInterface;I)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    move/from16 v2, p2

    .line 5
    .line 6
    if-ne v2, v1, :cond_0

    .line 7
    .line 8
    iget-object v2, v0, Lׅ/gi;->B:Lcom/maxmpz/widget/base/BusActionBehavior;

    .line 9
    .line 10
    iget v3, v0, Lׅ/gi;->A:I

    .line 11
    .line 12
    iget v4, v0, Lׅ/gi;->X:I

    .line 13
    .line 14
    iget-boolean v5, v0, Lׅ/gi;->x:Z

    .line 15
    .line 16
    iget v6, v0, Lׅ/gi;->y:I

    .line 17
    .line 18
    iget-boolean v7, v0, Lׅ/gi;->K:Z

    .line 19
    .line 20
    iget v8, v0, Lׅ/gi;->H:I

    .line 21
    .line 22
    iget-boolean v9, v0, Lׅ/gi;->Р:Z

    .line 23
    .line 24
    iget-object v10, v0, Lׅ/gi;->P:Ljava/lang/Object;

    .line 25
    .line 26
    iget-boolean v11, v0, Lׅ/gi;->р:Z

    .line 27
    .line 28
    iget v12, v0, Lׅ/gi;->p:I

    .line 29
    .line 30
    iget v13, v0, Lׅ/gi;->О:I

    .line 31
    .line 32
    iget v14, v0, Lׅ/gi;->O:I

    .line 33
    .line 34
    iget-boolean v15, v0, Lׅ/gi;->о:Z

    .line 35
    .line 36
    invoke-virtual/range {v2 .. v15}, Lcom/maxmpz/widget/base/BusActionBehavior;->А(IIZIZIZLjava/lang/Object;ZIIIZ)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method
