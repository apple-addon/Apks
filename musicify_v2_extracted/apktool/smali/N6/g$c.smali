.class public final enum LN6/g$c;
.super Ljava/lang/Enum;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN6/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LN6/g$c;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LN6/g$c;

.field public static final enum MediaTypeMovie:LN6/g$c;

.field public static final enum MediaTypeMusicVideo:LN6/g$c;

.field public static final enum MediaTypeSong:LN6/g$c;

.field public static final enum MediaTypeTVShow:LN6/g$c;


# instance fields
.field private type:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .line 1
    new-instance v0, LN6/g$c;

    .line 2
    .line 3
    const-string v1, "MediaTypeSong"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, LN6/g$c;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, LN6/g$c;->MediaTypeSong:LN6/g$c;

    .line 11
    .line 12
    new-instance v1, LN6/g$c;

    .line 13
    .line 14
    const-string v2, "MediaTypeMusicVideo"

    .line 15
    .line 16
    const/4 v4, 0x2

    .line 17
    invoke-direct {v1, v2, v3, v4}, LN6/g$c;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, LN6/g$c;->MediaTypeMusicVideo:LN6/g$c;

    .line 21
    .line 22
    new-instance v2, LN6/g$c;

    .line 23
    .line 24
    const-string v3, "MediaTypeTVShow"

    .line 25
    .line 26
    const/4 v5, 0x4

    .line 27
    invoke-direct {v2, v3, v4, v5}, LN6/g$c;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v2, LN6/g$c;->MediaTypeTVShow:LN6/g$c;

    .line 31
    .line 32
    new-instance v3, LN6/g$c;

    .line 33
    .line 34
    const/16 v4, 0x8

    .line 35
    .line 36
    const-string v5, "MediaTypeMovie"

    .line 37
    .line 38
    const/4 v6, 0x3

    .line 39
    invoke-direct {v3, v5, v6, v4}, LN6/g$c;-><init>(Ljava/lang/String;II)V

    .line 40
    .line 41
    .line 42
    sput-object v3, LN6/g$c;->MediaTypeMovie:LN6/g$c;

    .line 43
    .line 44
    filled-new-array {v0, v1, v2, v3}, [LN6/g$c;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    sput-object v0, LN6/g$c;->$VALUES:[LN6/g$c;

    .line 49
    .line 50
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    .line 3
    .line 4
    iput p3, p0, LN6/g$c;->type:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LN6/g$c;
    .locals 1

    .line 1
    const-class v0, LN6/g$c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LN6/g$c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LN6/g$c;
    .locals 1

    .line 1
    sget-object v0, LN6/g$c;->$VALUES:[LN6/g$c;

    .line 2
    .line 3
    invoke-virtual {v0}, [LN6/g$c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LN6/g$c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public final a()I
    .locals 0

    .line 1
    iget p0, p0, LN6/g$c;->type:I

    .line 2
    .line 3
    return p0
.end method
