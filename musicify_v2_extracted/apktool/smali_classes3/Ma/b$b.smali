.class public final enum LMa/b$b;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LMa/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LMa/b$b;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LMa/b$b;

.field public static final enum DOWNLOAD_LOCATION_INTERNAL_STORAGE:LMa/b$b;

.field public static final enum DOWNLOAD_LOCATION_SD_CARD:LMa/b$b;


# instance fields
.field private displayString:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, LMa/b$b;

    .line 2
    .line 3
    sget-object v1, LMa/b;->a:Landroid/content/res/Resources;

    .line 4
    .line 5
    const v2, 0x7f03000f

    .line 6
    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    const/4 v4, 0x0

    .line 13
    aget-object v3, v3, v4

    .line 14
    .line 15
    const-string v5, "DOWNLOAD_LOCATION_INTERNAL_STORAGE"

    .line 16
    .line 17
    invoke-direct {v0, v5, v4, v3}, LMa/b$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 18
    .line 19
    .line 20
    sput-object v0, LMa/b$b;->DOWNLOAD_LOCATION_INTERNAL_STORAGE:LMa/b$b;

    .line 21
    .line 22
    new-instance v3, LMa/b$b;

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v2, 0x1

    .line 29
    aget-object v1, v1, v2

    .line 30
    .line 31
    const-string v4, "DOWNLOAD_LOCATION_SD_CARD"

    .line 32
    .line 33
    invoke-direct {v3, v4, v2, v1}, LMa/b$b;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 34
    .line 35
    .line 36
    sput-object v3, LMa/b$b;->DOWNLOAD_LOCATION_SD_CARD:LMa/b$b;

    .line 37
    .line 38
    filled-new-array {v0, v3}, [LMa/b$b;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    sput-object v0, LMa/b$b;->$VALUES:[LMa/b$b;

    .line 43
    .line 44
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LMa/b$b;->displayString:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LMa/b$b;
    .locals 1

    .line 1
    const-class v0, LMa/b$b;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LMa/b$b;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LMa/b$b;
    .locals 1

    .line 1
    sget-object v0, LMa/b$b;->$VALUES:[LMa/b$b;

    .line 2
    .line 3
    invoke-virtual {v0}, [LMa/b$b;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LMa/b$b;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LMa/b$b;->displayString:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
