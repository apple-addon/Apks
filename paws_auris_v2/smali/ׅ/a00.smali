.class public final Lׅ/a00;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:I

.field public А:Ljava/lang/Object;

.field public В:I


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 1
    packed-switch p1, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    .line 6
    .line 7
    const/16 p1, 0x64

    .line 8
    .line 9
    iput p1, p0, Lׅ/a00;->В:I

    .line 10
    .line 11
    const/16 p1, 0xa

    .line 12
    .line 13
    new-array v0, p1, [F

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    :goto_0
    if-ge v1, p1, :cond_0

    .line 17
    .line 18
    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    .line 20
    aput v2, v0, v1

    .line 21
    .line 22
    add-int/lit8 v1, v1, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iput-object v0, p0, Lׅ/a00;->А:Ljava/lang/Object;

    .line 26
    .line 27
    return-void

    .line 28
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 29
    .line 30
    .line 31
    const/16 p1, 0x100

    .line 32
    .line 33
    new-array p1, p1, [Lׅ/a00;

    .line 34
    .line 35
    iput-object p1, p0, Lׅ/a00;->А:Ljava/lang/Object;

    .line 36
    .line 37
    const/4 p1, 0x0

    .line 38
    iput p1, p0, Lׅ/a00;->В:I

    .line 39
    .line 40
    iput p1, p0, Lׅ/a00;->B:I

    .line 41
    .line 42
    return-void

    .line 43
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
    .end packed-switch
.end method
