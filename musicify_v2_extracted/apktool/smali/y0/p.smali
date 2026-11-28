.class public final Ly0/p;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ly0/m;

.field public static final b:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ly0/m;->OutlineVariant:Ly0/m;

    .line 2
    .line 3
    sput-object v0, Ly0/p;->a:Ly0/m;

    .line 4
    .line 5
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 6
    .line 7
    double-to-float v0, v0

    .line 8
    sput v0, Ly0/p;->b:F

    .line 9
    .line 10
    return-void
.end method
