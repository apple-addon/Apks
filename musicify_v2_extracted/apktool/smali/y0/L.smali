.class public final Ly0/L;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ly0/m;

.field public static final b:Ly0/J;

.field public static final c:Ly0/m;

.field public static final d:F

.field public static final e:F

.field public static final f:F


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ly0/m;->SurfaceContainerLow:Ly0/m;

    .line 2
    .line 3
    sput-object v0, Ly0/L;->a:Ly0/m;

    .line 4
    .line 5
    sget-object v0, Ly0/J;->CornerExtraLargeTop:Ly0/J;

    .line 6
    .line 7
    sput-object v0, Ly0/L;->b:Ly0/J;

    .line 8
    .line 9
    sget-object v0, Ly0/m;->OnSurfaceVariant:Ly0/m;

    .line 10
    .line 11
    sput-object v0, Ly0/L;->c:Ly0/m;

    .line 12
    .line 13
    const-wide/high16 v0, 0x4010000000000000L    # 4.0

    .line 14
    .line 15
    double-to-float v0, v0

    .line 16
    sput v0, Ly0/L;->d:F

    .line 17
    .line 18
    const-wide/high16 v0, 0x4040000000000000L    # 32.0

    .line 19
    .line 20
    double-to-float v0, v0

    .line 21
    sput v0, Ly0/L;->e:F

    .line 22
    .line 23
    sget v0, Ly0/q;->b:F

    .line 24
    .line 25
    sput v0, Ly0/L;->f:F

    .line 26
    .line 27
    return-void
.end method
