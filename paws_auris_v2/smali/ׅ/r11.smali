.class public final Lׅ/r11;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:I

.field public final B:Ljava/lang/String;

.field public H:Z

.field public K:I

.field public final X:I

.field public final x:I

.field public final y:Z

.field public final А:Landroid/os/ParcelFileDescriptor;

.field public final В:Lׅ/q11;

.field public final К:Lׅ/m22;

.field public Н:I

.field public Р:Z

.field public final Х:I

.field public final у:[B

.field public х:I


# direct methods
.method public constructor <init>(Lׅ/q11;Ljava/lang/String;Landroid/os/ParcelFileDescriptor;IIIIIZ[BLׅ/m22;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/r11;->В:Lׅ/q11;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/r11;->B:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/r11;->А:Landroid/os/ParcelFileDescriptor;

    .line 9
    .line 10
    iput p4, p0, Lׅ/r11;->A:I

    .line 11
    .line 12
    iput p5, p0, Lׅ/r11;->х:I

    .line 13
    .line 14
    iput p6, p0, Lׅ/r11;->Х:I

    .line 15
    .line 16
    iput p7, p0, Lׅ/r11;->X:I

    .line 17
    .line 18
    iput p8, p0, Lׅ/r11;->x:I

    .line 19
    .line 20
    iput-boolean p9, p0, Lׅ/r11;->y:Z

    .line 21
    .line 22
    iput-object p10, p0, Lׅ/r11;->у:[B

    .line 23
    .line 24
    iput-object p11, p0, Lׅ/r11;->К:Lׅ/m22;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 7

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lkotlin/text/HexFormat;->access$getDefault$cp()Lkotlin/text/HexFormat;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, Lkotlin/text/HexExtensionsKt;->toHexString(ILkotlin/text/HexFormat;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Lׅ/r11;->K:I

    .line 14
    .line 15
    iget v2, p0, Lׅ/r11;->Н:I

    .line 16
    .line 17
    iget v3, p0, Lׅ/r11;->A:I

    .line 18
    .line 19
    iget-object v4, p0, Lׅ/r11;->у:[B

    .line 20
    .line 21
    invoke-static {v4}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    new-instance v5, Ljava/lang/StringBuilder;

    .line 26
    .line 27
    const-string v6, "PipelineTrack@"

    .line 28
    .line 29
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, " serial="

    .line 36
    .line 37
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    const-string v0, " state="

    .line 44
    .line 45
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    const-string v0, " flags="

    .line 49
    .line 50
    const-string v1, " cueOffsetMs="

    .line 51
    .line 52
    invoke-static {v5, v2, v0, v3, v1}, Lׅ/cz0;->C(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 53
    .line 54
    .line 55
    iget v0, p0, Lׅ/r11;->Х:I

    .line 56
    .line 57
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, " shuffled="

    .line 61
    .line 62
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget-boolean v0, p0, Lׅ/r11;->y:Z

    .line 66
    .line 67
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    const-string v0, " pfd="

    .line 71
    .line 72
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    .line 74
    .line 75
    iget-object v0, p0, Lׅ/r11;->А:Landroid/os/ParcelFileDescriptor;

    .line 76
    .line 77
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 78
    .line 79
    .line 80
    const-string v0, " tag="

    .line 81
    .line 82
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    iget-object v0, p0, Lׅ/r11;->В:Lׅ/q11;

    .line 86
    .line 87
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v0, " decoderExtras="

    .line 91
    .line 92
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    return-object v0
.end method
