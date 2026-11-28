.class public abstract Lׅ/jg0;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final A:I

.field public final B:Landroid/content/Context;

.field public final X:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/jg0;->B:Landroid/content/Context;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/jg0;->X:Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;

    .line 7
    .line 8
    iget p1, p2, Lcom/maxmpz/audioplayer/plugin/NativePluginInfo;->id:I

    .line 9
    .line 10
    iput p1, p0, Lׅ/jg0;->A:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/jg0;->х()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public B()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lׅ/jg0;->А()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public X(IIILׅ/d51;)Z
    .locals 2

    .line 1
    const-string p4, " param="

    .line 2
    .line 3
    const-string v0, " param2="

    .line 4
    .line 5
    const-string v1, "unhandled msg="

    .line 6
    .line 7
    invoke-static {p1, p2, v1, p4, v0}, Lׅ/hw1;->o(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p2, " me="

    .line 15
    .line 16
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    const-string p2, "InternalPluginService"

    .line 27
    .line 28
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    return p1
.end method

.method public x(I[BLׅ/d51;)Z
    .locals 1

    .line 1
    const-string p3, "unhandled msgId="

    .line 2
    .line 3
    const-string v0, " msg="

    .line 4
    .line 5
    invoke-static {p1, p3, v0}, Lׅ/hw1;->C(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-static {p2}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p2, " me="

    .line 17
    .line 18
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string p2, "InternalPluginService"

    .line 29
    .line 30
    invoke-static {p2, p1}, Lׅ/cz0;->о(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    .line 32
    .line 33
    const/4 p1, 0x0

    .line 34
    return p1
.end method

.method public y()V
    .locals 0

    .line 1
    return-void
.end method

.method public А()I
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public Х(ILׅ/d51;)V
    .locals 0

    .line 1
    return-void
.end method

.method public х()Z
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/maxmpz/audioplayer/decoder/amedia/AmediaPluginService;

    .line 2
    .line 3
    return v0
.end method
