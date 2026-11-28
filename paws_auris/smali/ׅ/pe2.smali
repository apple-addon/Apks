.class public final Lׅ/pe2;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/sn0;


# instance fields
.field public final В:Lׅ/jg2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/sn0;

    .line 2
    .line 3
    const-string v1, "DiscoveryManager"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/sn0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/pe2;->B:Lׅ/sn0;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lׅ/jg2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/pe2;->В:Lׅ/jg2;

    .line 5
    .line 6
    return-void
.end method
