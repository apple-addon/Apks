.class public LJ7/c$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ7/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:I

.field public b:F

.field public c:F


# direct methods
.method public constructor <init>(IFF)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LJ7/c$c;->a:I

    .line 5
    .line 6
    iput p2, p0, LJ7/c$c;->b:F

    .line 7
    .line 8
    iput p3, p0, LJ7/c$c;->c:F

    .line 9
    .line 10
    return-void
.end method
