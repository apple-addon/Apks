.class public final Lׅ/ie2;
.super Lׅ/ee2;
.source "_"


# static fields
.field public static final x:Lׅ/zm0;

.field public static final y:I


# instance fields
.field public X:I

.field public final Х:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lׅ/zm0;

    .line 2
    .line 3
    const-string v1, "AppVisibilityProxy"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lׅ/zm0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lׅ/ie2;->x:Lׅ/zm0;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    sput v0, Lׅ/ie2;->y:I

    .line 13
    .line 14
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "com.google.android.gms.cast.framework.IAppVisibilityListener"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, v0, v1}, Lׅ/ee2;-><init>(Ljava/lang/String;I)V

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {v0}, Lj$/util/DesugarCollections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lׅ/ie2;->Х:Ljava/util/Set;

    .line 17
    .line 18
    sget v0, Lׅ/ie2;->y:I

    .line 19
    .line 20
    iput v0, p0, Lׅ/ie2;->X:I

    .line 21
    .line 22
    return-void
.end method
