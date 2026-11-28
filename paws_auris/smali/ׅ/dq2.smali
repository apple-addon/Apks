.class public final Lׅ/dq2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static p:J

.field public static final р:Lׅ/sn0;


# instance fields
.field public A:J

.field public B:Ljava/lang/String;

.field public H:I

.field public K:Ljava/lang/String;

.field public P:I

.field public X:I

.field public x:Ljava/lang/String;

.field public y:Ljava/lang/String;

.field public А:Ljava/lang/String;

.field public final В:Lׅ/we2;

.field public К:Ljava/lang/String;

.field public Н:Ljava/lang/String;

.field public Р:Z

.field public Х:Ljava/lang/String;

.field public у:Ljava/lang/String;

.field public х:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "ApplicationAnalyticsSession"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/dq2;->р:Lׅ/sn0;

    .line 10
    .line 11
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 12
    .line 13
    .line 14
    move-result-wide v0

    .line 15
    sput-wide v0, Lׅ/dq2;->p:J

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lׅ/we2;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lׅ/dq2;->x:Ljava/lang/String;

    .line 7
    .line 8
    iput-object v0, p0, Lׅ/dq2;->y:Ljava/lang/String;

    .line 9
    .line 10
    iput-object v0, p0, Lׅ/dq2;->у:Ljava/lang/String;

    .line 11
    .line 12
    iput-object v0, p0, Lׅ/dq2;->К:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p0, Lׅ/dq2;->K:Ljava/lang/String;

    .line 15
    .line 16
    iput-object v0, p0, Lׅ/dq2;->Н:Ljava/lang/String;

    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput v0, p0, Lׅ/dq2;->H:I

    .line 20
    .line 21
    sget-wide v0, Lׅ/dq2;->p:J

    .line 22
    .line 23
    iput-wide v0, p0, Lׅ/dq2;->A:J

    .line 24
    .line 25
    const/4 v0, 0x1

    .line 26
    iput v0, p0, Lׅ/dq2;->х:I

    .line 27
    .line 28
    iput-object p1, p0, Lׅ/dq2;->В:Lׅ/we2;

    .line 29
    .line 30
    return-void
.end method
