.class public final Lׅ/jx1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final B:Lׅ/jx1;

.field public static final А:Ljava/lang/String;


# instance fields
.field public final В:Lׅ/z4;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/jx1;

    .line 2
    .line 3
    invoke-direct {v0}, Lׅ/jx1;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/jx1;->B:Lׅ/jx1;

    .line 7
    .line 8
    const-string v0, "1.6"

    .line 9
    .line 10
    sput-object v0, Lׅ/jx1;->А:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lׅ/z4;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Lׅ/z4;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object v0, p0, Lׅ/jx1;->В:Lׅ/z4;

    .line 11
    .line 12
    return-void
.end method
