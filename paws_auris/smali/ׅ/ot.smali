.class public final Lׅ/ot;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/eo1;


# static fields
.field public static final Х:Ljava/util/logging/Logger;


# instance fields
.field public final A:Lׅ/c20;

.field public final B:Ljava/util/concurrent/Executor;

.field public final А:Lׅ/ou0;

.field public final В:Lׅ/ft0;

.field public final х:Lׅ/zy1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lׅ/d42;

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
    sput-object v0, Lׅ/ot;->Х:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/util/concurrent/Executor;Lׅ/ou0;Lׅ/ft0;Lׅ/c20;Lׅ/zy1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/ot;->B:Ljava/util/concurrent/Executor;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/ot;->А:Lׅ/ou0;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/ot;->В:Lׅ/ft0;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/ot;->A:Lׅ/c20;

    .line 11
    .line 12
    iput-object p5, p0, Lׅ/ot;->х:Lׅ/zy1;

    .line 13
    .line 14
    return-void
.end method
