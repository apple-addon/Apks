.class public LV/y$g;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "g"
.end annotation


# static fields
.field public static final a:Lw/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw/i<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lf/B;
        value = "sGnssStatusListeners"
    .end annotation
.end field

.field public static final b:Lw/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lw/i<",
            "Landroid/location/GnssMeasurementsEvent$Callback;",
            "Landroid/location/GnssMeasurementsEvent$Callback;",
            ">;"
        }
    .end annotation

    .annotation build Lf/B;
        value = "sGnssMeasurementListeners"
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw/i;

    .line 2
    .line 3
    invoke-direct {v0}, Lw/i;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LV/y$g;->a:Lw/i;

    .line 7
    .line 8
    new-instance v0, Lw/i;

    .line 9
    .line 10
    invoke-direct {v0}, Lw/i;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LV/y$g;->b:Lw/i;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
