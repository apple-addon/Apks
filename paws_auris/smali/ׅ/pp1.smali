.class public abstract Lׅ/pp1;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lׅ/pp1;->В:Ljava/lang/String;

    .line 10
    .line 11
    return-void
.end method
