.class public final enum Landroidx/paging/h$d;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/paging/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/paging/h$d;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/paging/h$d;

.field public static final enum ITEM_KEYED:Landroidx/paging/h$d;

.field public static final enum PAGE_KEYED:Landroidx/paging/h$d;

.field public static final enum POSITIONAL:Landroidx/paging/h$d;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroidx/paging/h$d;

    .line 2
    .line 3
    const-string v1, "POSITIONAL"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Landroidx/paging/h$d;->POSITIONAL:Landroidx/paging/h$d;

    .line 10
    .line 11
    new-instance v1, Landroidx/paging/h$d;

    .line 12
    .line 13
    const-string v2, "PAGE_KEYED"

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v1, Landroidx/paging/h$d;->PAGE_KEYED:Landroidx/paging/h$d;

    .line 20
    .line 21
    new-instance v2, Landroidx/paging/h$d;

    .line 22
    .line 23
    const-string v3, "ITEM_KEYED"

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    invoke-direct {v2, v3, v4}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v2, Landroidx/paging/h$d;->ITEM_KEYED:Landroidx/paging/h$d;

    .line 30
    .line 31
    filled-new-array {v0, v1, v2}, [Landroidx/paging/h$d;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Landroidx/paging/h$d;->$VALUES:[Landroidx/paging/h$d;

    .line 36
    .line 37
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/paging/h$d;
    .locals 1

    .line 1
    const-class v0, Landroidx/paging/h$d;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/paging/h$d;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/paging/h$d;
    .locals 1

    .line 1
    sget-object v0, Landroidx/paging/h$d;->$VALUES:[Landroidx/paging/h$d;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/paging/h$d;

    .line 8
    .line 9
    return-object v0
.end method
