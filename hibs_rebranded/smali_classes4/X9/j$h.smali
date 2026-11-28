.class public abstract LX9/j$h;
.super LX9/j$f;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX9/j;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "h"
.end annotation


# instance fields
.field public final d:I


# direct methods
.method public constructor <init>(LX9/o;II)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, LX9/j$f;-><init>(LX9/o;II)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, LX9/j$f;->a:LX9/o;

    .line 5
    .line 6
    sub-int/2addr p2, p3

    .line 7
    invoke-static {p1, p2, p3}, LX9/j;->d(LX9/o;II)J

    .line 8
    .line 9
    .line 10
    move-result-wide p1

    .line 11
    long-to-int p2, p1

    .line 12
    iput p2, p0, LX9/j$h;->d:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public b()I
    .locals 1

    .line 1
    iget v0, p0, LX9/j$h;->d:I

    .line 2
    .line 3
    return v0
.end method
