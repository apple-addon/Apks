.class public final enum Lt8/c;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lt8/c;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lt8/c;

.field public static final enum c:Lt8/c;

.field public static final enum d:Lt8/c;

.field public static final enum e:Lt8/c;

.field public static final enum f:Lt8/c;

.field public static final synthetic g:[Lt8/c;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    new-instance v0, Lt8/c;

    .line 2
    .line 3
    const-string v1, "DomainDisplayUser"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    invoke-direct {v0, v1, v2, v3}, Lt8/c;-><init>(Ljava/lang/String;II)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lt8/c;->b:Lt8/c;

    .line 11
    .line 12
    new-instance v1, Lt8/c;

    .line 13
    .line 14
    const-string v4, "DomainDisplayMachine"

    .line 15
    .line 16
    const/4 v5, 0x2

    .line 17
    invoke-direct {v1, v4, v3, v5}, Lt8/c;-><init>(Ljava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    sput-object v1, Lt8/c;->c:Lt8/c;

    .line 21
    .line 22
    new-instance v4, Lt8/c;

    .line 23
    .line 24
    const-string v6, "DomainDisplayGroup"

    .line 25
    .line 26
    const/4 v7, 0x3

    .line 27
    invoke-direct {v4, v6, v5, v7}, Lt8/c;-><init>(Ljava/lang/String;II)V

    .line 28
    .line 29
    .line 30
    sput-object v4, Lt8/c;->d:Lt8/c;

    .line 31
    .line 32
    new-instance v6, Lt8/c;

    .line 33
    .line 34
    const-string v8, "DomainDisplayOemUser"

    .line 35
    .line 36
    const/4 v9, 0x4

    .line 37
    invoke-direct {v6, v8, v7, v9}, Lt8/c;-><init>(Ljava/lang/String;II)V

    .line 38
    .line 39
    .line 40
    sput-object v6, Lt8/c;->e:Lt8/c;

    .line 41
    .line 42
    new-instance v8, Lt8/c;

    .line 43
    .line 44
    const-string v10, "DomainDisplayOemGroup"

    .line 45
    .line 46
    const/4 v11, 0x5

    .line 47
    invoke-direct {v8, v10, v9, v11}, Lt8/c;-><init>(Ljava/lang/String;II)V

    .line 48
    .line 49
    .line 50
    sput-object v8, Lt8/c;->f:Lt8/c;

    .line 51
    .line 52
    new-array v10, v11, [Lt8/c;

    .line 53
    .line 54
    aput-object v0, v10, v2

    .line 55
    .line 56
    aput-object v1, v10, v3

    .line 57
    .line 58
    aput-object v4, v10, v5

    .line 59
    .line 60
    aput-object v6, v10, v7

    .line 61
    .line 62
    aput-object v8, v10, v9

    .line 63
    .line 64
    sput-object v10, Lt8/c;->g:[Lt8/c;

    .line 65
    .line 66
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
    iput p3, p0, Lt8/c;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lt8/c;
    .locals 1

    .line 1
    const-class v0, Lt8/c;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lt8/c;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lt8/c;
    .locals 1

    .line 1
    sget-object v0, Lt8/c;->g:[Lt8/c;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lt8/c;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lt8/c;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lt8/c;->a:I

    .line 2
    .line 3
    return v0
.end method
