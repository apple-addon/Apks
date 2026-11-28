.class public final Lׅ/hv0;
.super Lׅ/mi1;
.source "_"


# static fields
.field public static final A:Lׅ/hv0;

.field public static final Х:Lׅ/gv0;

.field public static final х:Lׅ/fv0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/hv0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/hv0;->A:Lׅ/hv0;

    .line 7
    .line 8
    new-instance v1, Lׅ/fv0;

    .line 9
    .line 10
    invoke-direct {v1, v0}, Lׅ/ej1;-><init>(Lׅ/aj1;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lׅ/hv0;->х:Lׅ/fv0;

    .line 14
    .line 15
    new-instance v0, Lׅ/gv0;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 18
    .line 19
    .line 20
    sput-object v0, Lׅ/hv0;->Х:Lׅ/gv0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final G0(Ljava/lang/String;)Lׅ/aj1;
    .locals 1

    .line 1
    const-string v0, "stats"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Lׅ/hv0;->Х:Lׅ/gv0;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    return-object p1
.end method

.method public final bridge synthetic c0()Lׅ/ej1;
    .locals 1

    .line 1
    sget-object v0, Lׅ/hv0;->х:Lׅ/fv0;

    .line 2
    .line 3
    return-object v0
.end method
