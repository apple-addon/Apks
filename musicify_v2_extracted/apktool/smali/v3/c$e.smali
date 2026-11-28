.class public final enum Lv3/c$e;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lv3/c$e;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lv3/c$e;

.field public static final enum FINISHED:Lv3/c$e;

.field public static final enum PENDING:Lv3/c$e;

.field public static final enum RUNNING:Lv3/c$e;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lv3/c$e;

    .line 2
    .line 3
    const-string v1, "PENDING"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lv3/c$e;->PENDING:Lv3/c$e;

    .line 10
    .line 11
    new-instance v1, Lv3/c$e;

    .line 12
    .line 13
    const-string v2, "RUNNING"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Lv3/c$e;->RUNNING:Lv3/c$e;

    .line 20
    .line 21
    new-instance v2, Lv3/c$e;

    .line 22
    .line 23
    const-string v3, "FINISHED"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Lv3/c$e;->FINISHED:Lv3/c$e;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Lv3/c$e;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lv3/c$e;->$VALUES:[Lv3/c$e;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lv3/c$e;
    .locals 1

    .line 1
    const-class v0, Lv3/c$e;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lv3/c$e;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lv3/c$e;
    .locals 1

    .line 1
    sget-object v0, Lv3/c$e;->$VALUES:[Lv3/c$e;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lv3/c$e;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lv3/c$e;

    .line 8
    .line 9
    return-object v0
.end method
