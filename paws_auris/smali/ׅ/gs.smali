.class public abstract Lׅ/gs;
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
    const/16 v1, 0x19

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    const/16 v0, 0x3a98

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/16 v0, 0x1388

    .line 11
    .line 12
    :goto_0
    sput v0, Lׅ/gs;->В:I

    .line 13
    .line 14
    return-void
.end method
