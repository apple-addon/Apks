.class public final LB1/j$a$d;
.super LB1/j$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB1/j$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:J

.field public final b:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, LB1/j$a;-><init>(Lzc/w;)V

    .line 3
    .line 4
    .line 5
    iput-wide p1, p0, LB1/j$a$d;->a:J

    .line 6
    .line 7
    iput-wide p3, p0, LB1/j$a$d;->b:J

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LB1/j$a$d;->a:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()F
    .locals 3

    .line 1
    iget-wide v0, p0, LB1/j$a$d;->a:J

    .line 2
    .line 3
    long-to-float v0, v0

    .line 4
    iget-wide v1, p0, LB1/j$a$d;->b:J

    .line 5
    .line 6
    long-to-float v1, v1

    .line 7
    div-float/2addr v0, v1

    .line 8
    return v0
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-wide v0, p0, LB1/j$a$d;->b:J

    .line 2
    .line 3
    return-wide v0
.end method
