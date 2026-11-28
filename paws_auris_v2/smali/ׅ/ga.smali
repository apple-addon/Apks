.class public final Lׅ/ga;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/xx0;


# static fields
.field public static final B:Lׅ/u30;

.field public static final А:Lׅ/u30;

.field public static final В:Lׅ/ga;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lׅ/ga;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lׅ/ga;->В:Lׅ/ga;

    .line 7
    .line 8
    const-string v0, "networkType"

    .line 9
    .line 10
    invoke-static {v0}, Lׅ/u30;->В(Ljava/lang/String;)Lׅ/u30;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, Lׅ/ga;->B:Lׅ/u30;

    .line 15
    .line 16
    const-string v0, "mobileSubtype"

    .line 17
    .line 18
    invoke-static {v0}, Lׅ/u30;->В(Ljava/lang/String;)Lׅ/u30;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lׅ/ga;->А:Lׅ/u30;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lׅ/jw0;

    .line 2
    .line 3
    check-cast p2, Lׅ/yx0;

    .line 4
    .line 5
    check-cast p1, Lׅ/kb;

    .line 6
    .line 7
    iget-object v0, p1, Lׅ/kb;->В:Lׅ/iw0;

    .line 8
    .line 9
    sget-object v1, Lׅ/ga;->B:Lׅ/u30;

    .line 10
    .line 11
    invoke-interface {p2, v1, v0}, Lׅ/yx0;->В(Lׅ/u30;Ljava/lang/Object;)Lׅ/yx0;

    .line 12
    .line 13
    .line 14
    sget-object v0, Lׅ/ga;->А:Lׅ/u30;

    .line 15
    .line 16
    iget-object p1, p1, Lׅ/kb;->B:Lׅ/hw0;

    .line 17
    .line 18
    invoke-interface {p2, v0, p1}, Lׅ/yx0;->В(Lׅ/u30;Ljava/lang/Object;)Lׅ/yx0;

    .line 19
    .line 20
    .line 21
    return-void
.end method
