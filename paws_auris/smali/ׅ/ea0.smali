.class public final Lׅ/ea0;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final А:Lׅ/ea0;


# instance fields
.field public final B:Landroid/os/Looper;

.field public final В:Lׅ/cc0;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/cc0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    new-instance v2, Lׅ/ea0;

    .line 11
    .line 12
    invoke-direct {v2, v0, v1}, Lׅ/ea0;-><init>(Lׅ/cc0;Landroid/os/Looper;)V

    .line 13
    .line 14
    .line 15
    sput-object v2, Lׅ/ea0;->А:Lׅ/ea0;

    .line 16
    .line 17
    return-void
.end method

.method public constructor <init>(Lׅ/cc0;Landroid/os/Looper;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ea0;->В:Lׅ/cc0;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ea0;->B:Landroid/os/Looper;

    .line 7
    .line 8
    return-void
.end method
