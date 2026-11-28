.class public abstract Lׅ/s10;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final В:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "pa"

    .line 2
    .line 3
    const-string v1, "peq"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    new-array v0, v3, [Ljava/lang/String;

    .line 10
    .line 11
    const-string v1, "peq-settings"

    .line 12
    .line 13
    aput-object v1, v0, v2

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x2

    .line 17
    new-array v0, v0, [Ljava/lang/String;

    .line 18
    .line 19
    const-string v1, "poweramp-settings"

    .line 20
    .line 21
    aput-object v1, v0, v2

    .line 22
    .line 23
    const-string v1, "poweramp-backup"

    .line 24
    .line 25
    aput-object v1, v0, v3

    .line 26
    .line 27
    :goto_0
    sput-object v0, Lׅ/s10;->В:[Ljava/lang/String;

    .line 28
    .line 29
    return-void
.end method
