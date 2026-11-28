.class public abstract enum Lfj/C;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lfj/C$a;,
        Lfj/C$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lfj/C;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lhi/a;

.field private static final synthetic $VALUES:[Lfj/C;

.field public static final enum HTML:Lfj/C;

.field public static final enum PLAIN:Lfj/C;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lfj/C$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lfj/C$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfj/C;->PLAIN:Lfj/C;

    .line 7
    .line 8
    new-instance v1, Lfj/C$a;

    .line 9
    .line 10
    invoke-direct {v1}, Lfj/C$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lfj/C;->HTML:Lfj/C;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    new-array v2, v2, [Lfj/C;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v0, v2, v3

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    aput-object v1, v2, v0

    .line 23
    .line 24
    sput-object v2, Lfj/C;->$VALUES:[Lfj/C;

    .line 25
    .line 26
    invoke-static {v2}, Lcom/google/android/gms/internal/measurement/h0;->e([Ljava/lang/Enum;)Lhi/b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    sput-object v0, Lfj/C;->$ENTRIES:Lhi/a;

    .line 31
    .line 32
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)Lfj/C;
    .locals 1

    .line 1
    const-class v0, Lfj/C;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lfj/C;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lfj/C;
    .locals 1

    .line 1
    sget-object v0, Lfj/C;->$VALUES:[Lfj/C;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lfj/C;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract a(Ljava/lang/String;)Ljava/lang/String;
.end method
