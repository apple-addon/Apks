.class public final LSb/a4;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const/16 v0, 0xf

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, LSb/a4;->a:F

    .line 5
    .line 6
    const/16 v0, 0xd

    .line 7
    .line 8
    int-to-float v0, v0

    .line 9
    sput v0, LSb/a4;->b:F

    .line 10
    .line 11
    const-wide/high16 v0, 0x3fe0000000000000L    # 0.5

    .line 12
    .line 13
    double-to-float v0, v0

    .line 14
    sput v0, LSb/a4;->c:F

    .line 15
    .line 16
    return-void
.end method
