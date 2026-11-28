.class public Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;
.super Lcom/maxmpz/audioplayer/plugin/SkinOption;
.source "_"


# instance fields
.field public C:Ljava/lang/String;

.field public H:I

.field public K:I

.field public O:Ljava/lang/String;

.field public P:I

.field public o:Z

.field public p:I

.field public К:I

.field public Н:F

.field public О:Ljava/lang/String;

.field public Р:I

.field public о:Ljava/lang/String;

.field public р:F


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/maxmpz/audioplayer/plugin/SkinOption;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x64

    .line 5
    .line 6
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->H:I

    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->P:I

    .line 10
    .line 11
    const/high16 v0, -0x40800000    # -1.0f

    .line 12
    .line 13
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->р:F

    .line 14
    .line 15
    const/high16 v0, -0x80000000

    .line 16
    .line 17
    iput v0, p0, Lcom/maxmpz/audioplayer/plugin/SkinSeekbarOption;->p:I

    .line 18
    .line 19
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-super {p0}, Lcom/maxmpz/audioplayer/plugin/SkinOption;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, " "

    .line 11
    .line 12
    invoke-static {v0, v1, v2}, Lׅ/hw1;->p(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
