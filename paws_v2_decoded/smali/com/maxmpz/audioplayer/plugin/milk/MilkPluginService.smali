.class public Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;
.super Lׅ/jg0;
.source "_"


# instance fields
.field public x:Z

.field public final y:Lcom/maxmpz/widget/MsgBus;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lׅ/jg0;-><init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V

    .line 2
    .line 3
    .line 4
    const p2, 0x7f0d0033

    .line 5
    .line 6
    .line 7
    invoke-static {p1, p2}, Lcom/maxmpz/widget/MsgBusHelper;->fromContextOrThrow(Landroid/content/Context;I)Lcom/maxmpz/widget/MsgBus;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iput-object p1, p0, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;->y:Lcom/maxmpz/widget/MsgBus;

    .line 12
    .line 13
    return-void
.end method

.method public static у()V
    .locals 3

    .line 1
    sget v0, Lׅ/y70;->В:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-lt v0, v1, :cond_0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const/16 v2, 0x80

    .line 10
    .line 11
    invoke-static {v2, v0}, Lׅ/tt0;->х(IZ)V

    .line 12
    .line 13
    .line 14
    sget-object v0, Lׅ/q20;->k:Lׅ/mt1;

    .line 15
    .line 16
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 17
    .line 18
    invoke-static {v1, v0}, Lׅ/tt0;->х(IZ)V

    .line 19
    .line 20
    .line 21
    sget-object v0, Lׅ/q20;->h:Lׅ/mt1;

    .line 22
    .line 23
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 24
    .line 25
    const/4 v1, 0x2

    .line 26
    invoke-static {v1, v0}, Lׅ/tt0;->х(IZ)V

    .line 27
    .line 28
    .line 29
    sget-object v0, Lׅ/q20;->j:Lׅ/mt1;

    .line 30
    .line 31
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 32
    .line 33
    const/16 v1, 0x40

    .line 34
    .line 35
    invoke-static {v1, v0}, Lׅ/tt0;->х(IZ)V

    .line 36
    .line 37
    .line 38
    sget-object v0, Lׅ/q20;->i:Lׅ/mt1;

    .line 39
    .line 40
    iget-boolean v0, v0, Lׅ/hh;->А:Z

    .line 41
    .line 42
    const/4 v1, 0x4

    .line 43
    invoke-static {v1, v0}, Lׅ/tt0;->х(IZ)V

    .line 44
    .line 45
    .line 46
    return-void
.end method


# virtual methods
.method public final X(IIILׅ/d51;)Z
    .locals 2

    .line 1
    const/4 p4, 0x1

    .line 2
    if-eq p1, p4, :cond_0

    .line 3
    .line 4
    const-string p2, "bad msgId="

    .line 5
    .line 6
    invoke-static {p1, p2}, Lׅ/cz0;->Н(ILjava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string p2, "MilkPluginService"

    .line 11
    .line 12
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    return p1

    .line 17
    :cond_0
    const p1, 0x7f0d0094

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x0

    .line 21
    iget-object v1, p0, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;->y:Lcom/maxmpz/widget/MsgBus;

    .line 22
    .line 23
    invoke-interface {v1, p1, p2, p3, v0}, Lcom/maxmpz/widget/MsgBus;->post(IIILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    return p4
.end method

.method public final y()V
    .locals 0

    .line 1
    return-void
.end method

.method public final Х(ILׅ/d51;)V
    .locals 8

    .line 1
    const/16 v0, 0x10

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    iget-boolean p1, p0, Lcom/maxmpz/audioplayer/plugin/milk/MilkPluginService;->x:Z

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    const/4 v6, 0x0

    .line 10
    const/4 v7, 0x0

    .line 11
    iget v1, p0, Lׅ/jg0;->A:I

    .line 12
    .line 13
    const/4 v2, 0x2

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    move-object v0, p2

    .line 18
    invoke-interface/range {v0 .. v7}, Lׅ/d51;->В(IIIIIII)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
