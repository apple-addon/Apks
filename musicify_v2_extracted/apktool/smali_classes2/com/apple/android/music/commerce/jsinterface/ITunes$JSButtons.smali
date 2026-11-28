.class public final enum Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/jsinterface/ITunes;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "JSButtons"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

.field public static final enum SYSTEM_BUTTON_CANCEL:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

.field public static final enum SYSTEM_BUTTON_UP:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;


# instance fields
.field private actionOnClick:Ljava/lang/String;

.field private final label:Ljava/lang/String;


# direct methods
.method private static synthetic $values()[Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;
    .locals 2

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->SYSTEM_BUTTON_CANCEL:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    sget-object v1, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->SYSTEM_BUTTON_UP:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 4
    .line 5
    filled-new-array {v0, v1}, [Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "cancel"

    .line 5
    .line 6
    const-string v3, "SYSTEM_BUTTON_CANCEL"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->SYSTEM_BUTTON_CANCEL:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 12
    .line 13
    new-instance v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    const-string v2, "back"

    .line 17
    .line 18
    const-string v3, "SYSTEM_BUTTON_UP"

    .line 19
    .line 20
    invoke-direct {v0, v3, v1, v2}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->SYSTEM_BUTTON_UP:Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 24
    .line 25
    invoke-static {}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->$values()[Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->$VALUES:[Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 30
    .line 31
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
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
    iput-object p3, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->label:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static getByLabel(Ljava/lang/String;)Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;
    .locals 5

    .line 1
    invoke-static {}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->values()[Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    array-length v1, v0

    .line 6
    const/4 v2, 0x0

    .line 7
    :goto_0
    if-ge v2, v1, :cond_1

    .line 8
    .line 9
    aget-object v3, v0, v2

    .line 10
    .line 11
    invoke-virtual {v3}, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->getLabel()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    invoke-virtual {v4, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v4

    .line 19
    if-eqz v4, :cond_0

    .line 20
    .line 21
    return-object v3

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 26
    .line 27
    const-string v1, "Invalid name: "

    .line 28
    .line 29
    invoke-static {v1, p0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    throw v0
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;
    .locals 1

    .line 1
    const-class v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;
    .locals 1

    .line 1
    sget-object v0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->$VALUES:[Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public getActionOnClick()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->actionOnClick:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public getLabel()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->label:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public setActionOnClick(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/jsinterface/ITunes$JSButtons;->actionOnClick:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
