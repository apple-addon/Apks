.class public Lvd/r;
.super Lvd/n;
.source "SourceFile"


# static fields
.field public static final f:Ljava/util/logging/Logger;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lvd/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lvd/r;->f:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "Warning"

    invoke-direct {p0, v0, p1, p2, p3}, Lvd/n;-><init>(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    .line 2
    sget-object p1, Lvd/r;->f:Ljava/util/logging/Logger;

    const-class p2, Lvd/r;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p3

    const-string v0, "Warning()"

    invoke-virtual {p1, p3, v0}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v0}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lvd/l;Ljava/lang/String;)V
    .locals 2

    .line 4
    const-string v0, "Warning"

    invoke-direct {p0, v0, p1, p2}, Lvd/n;-><init>(Ljava/lang/String;Lvd/l;Ljava/lang/String;)V

    .line 5
    sget-object p1, Lvd/r;->f:Ljava/util/logging/Logger;

    const-class p2, Lvd/r;

    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Warning()"

    invoke-virtual {p1, v0, v1}, Ljava/util/logging/Logger;->entering(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p2}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v1}, Ljava/util/logging/Logger;->exiting(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
