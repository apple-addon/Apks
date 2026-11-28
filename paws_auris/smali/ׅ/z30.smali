.class public final Lׅ/z30;
.super Lׅ/y40;
.source "_"


# static fields
.field public static final H:Lׅ/ey1;

.field public static final INSTANCE:Lׅ/z30;

.field public static final K:Lׅ/ey1;

.field public static final Н:Lׅ/pg0;

.field public static final Р:Lׅ/ey1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/z30;

    .line 2
    .line 3
    const-string v1, "search"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lׅ/y40;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lׅ/z30;->INSTANCE:Lׅ/z30;

    .line 9
    .line 10
    invoke-virtual {v0}, Lׅ/y40;->P()Lׅ/ey1;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    sput-object v1, Lׅ/z30;->K:Lׅ/ey1;

    .line 15
    .line 16
    const/4 v1, -0x1

    .line 17
    invoke-virtual {v0, v1}, Lׅ/y40;->р(I)Lׅ/pg0;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    sput-object v1, Lׅ/z30;->Н:Lׅ/pg0;

    .line 22
    .line 23
    invoke-virtual {v0}, Lׅ/y40;->P()Lׅ/ey1;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    sput-object v1, Lׅ/z30;->H:Lׅ/ey1;

    .line 28
    .line 29
    invoke-virtual {v0}, Lׅ/y40;->P()Lׅ/ey1;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Lׅ/z30;->Р:Lׅ/ey1;

    .line 34
    .line 35
    invoke-virtual {v0}, Lׅ/y40;->O()V

    .line 36
    .line 37
    .line 38
    return-void
.end method


# virtual methods
.method public final x(I)Lׅ/u81;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    new-instance p1, Lׅ/ug;

    .line 4
    .line 5
    const/16 v0, 0xf

    .line 6
    .line 7
    invoke-direct {p1, v0}, Lׅ/ug;-><init>(I)V

    .line 8
    .line 9
    .line 10
    return-object p1

    .line 11
    :cond_0
    const/4 p1, 0x0

    .line 12
    return-object p1
.end method
