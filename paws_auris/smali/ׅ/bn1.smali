.class public final Lׅ/bn1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final X:Lׅ/bn1;


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Ljava/lang/String;

.field public final А:I

.field public final В:J

.field public final Х:I

.field public final х:I


# direct methods
.method static constructor <clinit>()V
    .locals 8

    .line 1
    new-instance v0, Lׅ/bn1;

    .line 2
    .line 3
    const/4 v6, -0x1

    .line 4
    const/4 v7, -0x1

    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    const-string v3, ""

    .line 8
    .line 9
    const/4 v4, -0x1

    .line 10
    const-string v5, ""

    .line 11
    .line 12
    invoke-direct/range {v0 .. v7}, Lׅ/bn1;-><init>(JLjava/lang/String;ILjava/lang/String;II)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lׅ/bn1;->X:Lׅ/bn1;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(JLjava/lang/String;ILjava/lang/String;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lׅ/bn1;->В:J

    .line 5
    .line 6
    iput-object p3, p0, Lׅ/bn1;->B:Ljava/lang/String;

    .line 7
    .line 8
    iput p4, p0, Lׅ/bn1;->А:I

    .line 9
    .line 10
    iput-object p5, p0, Lׅ/bn1;->A:Ljava/lang/String;

    .line 11
    .line 12
    iput p6, p0, Lׅ/bn1;->х:I

    .line 13
    .line 14
    iput p7, p0, Lׅ/bn1;->Х:I

    .line 15
    .line 16
    return-void
.end method
