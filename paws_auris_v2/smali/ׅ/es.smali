.class public final Lׅ/es;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/sm1;


# static fields
.field public static final Х:Ljava/util/logging/Logger;


# instance fields
.field public final A:Lׅ/r00;

.field public final B:Ljava/util/concurrent/Executor;

.field public final А:Lׅ/kt0;

.field public final В:Lׅ/ls0;

.field public final х:Lׅ/xy1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lׅ/s32;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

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
    sput-object v0, Lׅ/es;->Х:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Lׅ/kt0;Lׅ/ls0;Lׅ/r00;Lׅ/xy1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/es;->B:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/es;->А:Lׅ/kt0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/es;->В:Lׅ/ls0;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/es;->A:Lׅ/r00;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/es;->х:Lׅ/xy1;

    .line 13
    .line 14
    return-void
.end method
