.class public final Lׅ/oj2;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public A:J

.field public final B:J

.field public final А:Ljava/lang/Boolean;

.field public final В:Ljava/lang/Integer;

.field public final х:I


# direct methods
.method public constructor <init>(Lׅ/e7;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget v0, p1, Lׅ/e7;->B:I

    .line 5
    .line 6
    iput v0, p0, Lׅ/oj2;->х:I

    .line 7
    .line 8
    iget-object v0, p1, Lׅ/e7;->А:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v0, Ljava/lang/Integer;

    .line 11
    .line 12
    iput-object v0, p0, Lׅ/oj2;->В:Ljava/lang/Integer;

    .line 13
    .line 14
    iget-object p1, p1, Lׅ/e7;->A:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast p1, Ljava/lang/Boolean;

    .line 17
    .line 18
    iput-object p1, p0, Lׅ/oj2;->А:Ljava/lang/Boolean;

    .line 19
    .line 20
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    iput-wide v0, p0, Lׅ/oj2;->B:J

    .line 25
    .line 26
    return-void
.end method
