.class public final Lw0/a2;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:LS/T0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Ly0/q;->a:F

    .line 2
    .line 3
    sput v0, Lw0/a2;->a:F

    .line 4
    .line 5
    sget v0, Ly0/z;->b:F

    .line 6
    .line 7
    sput v0, Lw0/a2;->b:F

    .line 8
    .line 9
    sget v0, Lw0/j2;->c:F

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    int-to-float v1, v1

    .line 13
    new-instance v2, LS/T0;

    .line 14
    .line 15
    invoke-direct {v2, v0, v1, v0, v1}, LS/T0;-><init>(FFFF)V

    .line 16
    .line 17
    .line 18
    sput-object v2, Lw0/a2;->c:LS/T0;

    .line 19
    .line 20
    return-void
.end method
