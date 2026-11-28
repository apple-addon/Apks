.class public final Lׅ/c2;
.super Lׅ/au0;
.source "_"


# instance fields
.field public final synthetic K:I

.field public final synthetic Н:Lׅ/f2;


# direct methods
.method public constructor <init>(Lׅ/f2;Landroid/content/Context;Lׅ/ny1;Landroid/view/View;)V
    .locals 8

    const/4 v0, 0x0

    iput v0, p0, Lׅ/c2;->K:I

    .line 8
    iput-object p1, p0, Lׅ/c2;->Н:Lׅ/f2;

    const v6, 0x7f0108af

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 9
    invoke-direct/range {v1 .. v7}, Lׅ/au0;-><init>(Landroid/content/Context;Lׅ/ot0;Landroid/view/View;ZII)V

    .line 10
    iget-object p2, v3, Lׅ/ny1;->h:Lׅ/tt0;

    .line 11
    iget p2, p2, Lׅ/tt0;->f:I

    const/16 p3, 0x20

    and-int/2addr p2, p3

    if-ne p2, p3, :cond_0

    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p1, Lׅ/f2;->P:Lׅ/e2;

    if-nez p2, :cond_1

    .line 13
    iget-object p2, p1, Lׅ/f2;->Р:Lׅ/ju0;

    .line 14
    check-cast p2, Landroid/view/View;

    .line 15
    :cond_1
    iput-object p2, v1, Lׅ/au0;->х:Landroid/view/View;

    .line 16
    :goto_0
    iget-object p1, p1, Lׅ/f2;->a:Lׅ/c5;

    .line 17
    iput-object p1, v1, Lׅ/au0;->x:Lׅ/fu0;

    .line 18
    iget-object p2, v1, Lׅ/au0;->y:Lׅ/yt0;

    if-eqz p2, :cond_2

    .line 19
    invoke-interface {p2, p1}, Lׅ/gu0;->Х(Lׅ/fu0;)V

    :cond_2
    return-void
.end method

.method public constructor <init>(Lׅ/f2;Landroid/content/Context;Lׅ/ot0;Landroid/view/View;)V
    .locals 8

    const/4 v0, 0x1

    iput v0, p0, Lׅ/c2;->K:I

    .line 1
    iput-object p1, p0, Lׅ/c2;->Н:Lׅ/f2;

    const v6, 0x7f0108af

    const/4 v7, 0x0

    const/4 v5, 0x1

    move-object v1, p0

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 2
    invoke-direct/range {v1 .. v7}, Lׅ/au0;-><init>(Landroid/content/Context;Lׅ/ot0;Landroid/view/View;ZII)V

    const p2, 0x800005

    .line 3
    iput p2, v1, Lׅ/au0;->Х:I

    .line 4
    iget-object p1, p1, Lׅ/f2;->a:Lׅ/c5;

    .line 5
    iput-object p1, v1, Lׅ/au0;->x:Lׅ/fu0;

    .line 6
    iget-object p2, v1, Lׅ/au0;->y:Lׅ/yt0;

    if-eqz p2, :cond_0

    .line 7
    invoke-interface {p2, p1}, Lׅ/gu0;->Х(Lׅ/fu0;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final А()V
    .locals 3

    .line 1
    iget v0, p0, Lׅ/c2;->K:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lׅ/c2;->Н:Lׅ/f2;

    .line 7
    .line 8
    iget-object v1, v0, Lׅ/f2;->X:Lׅ/ot0;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    invoke-virtual {v1, v2}, Lׅ/ot0;->А(Z)V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v1, 0x0

    .line 17
    iput-object v1, v0, Lׅ/f2;->С:Lׅ/c2;

    .line 18
    .line 19
    invoke-super {p0}, Lׅ/au0;->А()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :pswitch_0
    const/4 v0, 0x0

    .line 24
    iget-object v1, p0, Lׅ/c2;->Н:Lׅ/f2;

    .line 25
    .line 26
    iput-object v0, v1, Lׅ/f2;->c:Lׅ/c2;

    .line 27
    .line 28
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    invoke-super {p0}, Lׅ/au0;->А()V

    .line 32
    .line 33
    .line 34
    return-void

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
