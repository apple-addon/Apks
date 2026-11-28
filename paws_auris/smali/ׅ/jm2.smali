.class public abstract Lׅ/jm2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:Lׅ/i7;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lׅ/xy;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lׅ/wc2;

    .line 7
    .line 8
    const/4 v2, 0x5

    .line 9
    invoke-direct {v1, v2}, Lׅ/wc2;-><init>(I)V

    .line 10
    .line 11
    .line 12
    new-instance v2, Lׅ/i7;

    .line 13
    .line 14
    const-string v3, "UsageReporting.API"

    .line 15
    .line 16
    invoke-direct {v2, v3, v1, v0}, Lׅ/i7;-><init>(Ljava/lang/String;Lׅ/vs;Lׅ/xy;)V

    .line 17
    .line 18
    .line 19
    sput-object v2, Lׅ/jm2;->В:Lׅ/i7;

    .line 20
    .line 21
    return-void
.end method
