.class public final Lׅ/rh;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/yi0;


# instance fields
.field public final A:I

.field public B:I

.field public K:Lׅ/su0;

.field public final X:Lׅ/s51;

.field public final x:[Lׅ/s51;

.field public y:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lׅ/rh;->B:I

    .line 5
    .line 6
    iput p2, p0, Lׅ/rh;->A:I

    .line 7
    .line 8
    new-instance p1, Lׅ/s51;

    .line 9
    .line 10
    const/4 p2, 0x1

    .line 11
    invoke-direct {p1, p2}, Lׅ/s51;-><init>(Z)V

    .line 12
    .line 13
    .line 14
    const/16 v0, -0xa

    .line 15
    .line 16
    iput v0, p1, Lׅ/s51;->В:I

    .line 17
    .line 18
    iput-object p1, p0, Lׅ/rh;->X:Lׅ/s51;

    .line 19
    .line 20
    new-array p2, p2, [Lׅ/s51;

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    aput-object p1, p2, v0

    .line 24
    .line 25
    iput-object p2, p0, Lׅ/rh;->x:[Lׅ/s51;

    .line 26
    .line 27
    return-void
.end method
