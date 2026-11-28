.class public LAb/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldb/p;


# static fields
.field public static final d:I = 0x1

.field public static final e:I = 0x2

.field public static final f:I = 0x4

.field public static final g:I = 0x10


# instance fields
.field public a:J

.field public b:J

.field public c:I


# direct methods
.method public constructor <init>(JJI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LAb/a;->a:J

    .line 5
    .line 6
    iput-wide p3, p0, LAb/a;->b:J

    .line 7
    .line 8
    iput p5, p0, LAb/a;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public k([BI)I
    .locals 3

    .line 1
    iget-wide v0, p0, LAb/a;->a:J

    .line 2
    .line 3
    invoke-static {v0, v1, p1, p2}, LFb/a;->h(J[BI)V

    .line 4
    .line 5
    .line 6
    add-int/lit8 v0, p2, 0x8

    .line 7
    .line 8
    iget-wide v1, p0, LAb/a;->b:J

    .line 9
    .line 10
    invoke-static {v1, v2, p1, v0}, LFb/a;->h(J[BI)V

    .line 11
    .line 12
    .line 13
    add-int/lit8 v0, p2, 0x10

    .line 14
    .line 15
    iget v1, p0, LAb/a;->c:I

    .line 16
    .line 17
    int-to-long v1, v1

    .line 18
    invoke-static {v1, v2, p1, v0}, LFb/a;->g(J[BI)V

    .line 19
    .line 20
    .line 21
    add-int/lit8 p1, p2, 0x18

    .line 22
    .line 23
    sub-int/2addr p1, p2

    .line 24
    return p1
.end method

.method public size()I
    .locals 1

    .line 1
    const/16 v0, 0x18

    .line 2
    .line 3
    return v0
.end method
