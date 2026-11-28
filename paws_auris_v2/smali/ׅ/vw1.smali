.class public abstract Lׅ/vw1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x1e

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    sget v0, Lׅ/p31;->о:I

    .line 8
    .line 9
    const/16 v1, 0xc0

    .line 10
    .line 11
    if-lt v0, v1, :cond_0

    .line 12
    .line 13
    const/16 v0, 0x8

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x4

    .line 17
    :goto_0
    sput v0, Lׅ/vw1;->В:I

    .line 18
    .line 19
    return-void
.end method
