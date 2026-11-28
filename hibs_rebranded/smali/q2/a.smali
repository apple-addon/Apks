.class public final enum Lq2/a;
.super Ljava/lang/Enum;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lq2/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum b:Lq2/a;

.field public static final enum c:Lq2/a;

.field public static final enum d:Lq2/a;

.field public static final enum e:Lq2/a;

.field public static final enum f:Lq2/a;

.field public static final enum g:Lq2/a;

.field public static final synthetic h:[Lq2/a;


# instance fields
.field public a:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 14

    .line 1
    new-instance v0, Lq2/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const-string v2, "none"

    .line 5
    .line 6
    const-string v3, "None"

    .line 7
    .line 8
    invoke-direct {v0, v3, v1, v2}, Lq2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sput-object v0, Lq2/a;->b:Lq2/a;

    .line 12
    .line 13
    new-instance v2, Lq2/a;

    .line 14
    .line 15
    const/4 v3, 0x1

    .line 16
    const-string v4, "js://wappay"

    .line 17
    .line 18
    const-string v5, "WapPay"

    .line 19
    .line 20
    invoke-direct {v2, v5, v3, v4}, Lq2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 21
    .line 22
    .line 23
    sput-object v2, Lq2/a;->c:Lq2/a;

    .line 24
    .line 25
    new-instance v4, Lq2/a;

    .line 26
    .line 27
    const/4 v5, 0x2

    .line 28
    const-string v6, "js://update"

    .line 29
    .line 30
    const-string v7, "Update"

    .line 31
    .line 32
    invoke-direct {v4, v7, v5, v6}, Lq2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 33
    .line 34
    .line 35
    sput-object v4, Lq2/a;->d:Lq2/a;

    .line 36
    .line 37
    new-instance v6, Lq2/a;

    .line 38
    .line 39
    const/4 v7, 0x3

    .line 40
    const-string v8, "loc:openweb"

    .line 41
    .line 42
    const-string v9, "OpenWeb"

    .line 43
    .line 44
    invoke-direct {v6, v9, v7, v8}, Lq2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 45
    .line 46
    .line 47
    sput-object v6, Lq2/a;->e:Lq2/a;

    .line 48
    .line 49
    new-instance v8, Lq2/a;

    .line 50
    .line 51
    const/4 v9, 0x4

    .line 52
    const-string v10, "loc:setResult"

    .line 53
    .line 54
    const-string v11, "SetResult"

    .line 55
    .line 56
    invoke-direct {v8, v11, v9, v10}, Lq2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 57
    .line 58
    .line 59
    sput-object v8, Lq2/a;->f:Lq2/a;

    .line 60
    .line 61
    new-instance v10, Lq2/a;

    .line 62
    .line 63
    const/4 v11, 0x5

    .line 64
    const-string v12, "loc:exit"

    .line 65
    .line 66
    const-string v13, "Exit"

    .line 67
    .line 68
    invoke-direct {v10, v13, v11, v12}, Lq2/a;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 69
    .line 70
    .line 71
    sput-object v10, Lq2/a;->g:Lq2/a;

    .line 72
    .line 73
    const/4 v12, 0x6

    .line 74
    new-array v12, v12, [Lq2/a;

    .line 75
    .line 76
    aput-object v0, v12, v1

    .line 77
    .line 78
    aput-object v2, v12, v3

    .line 79
    .line 80
    aput-object v4, v12, v5

    .line 81
    .line 82
    aput-object v6, v12, v7

    .line 83
    .line 84
    aput-object v8, v12, v9

    .line 85
    .line 86
    aput-object v10, v12, v11

    .line 87
    .line 88
    sput-object v12, Lq2/a;->h:[Lq2/a;

    .line 89
    .line 90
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
    iput-object p3, p0, Lq2/a;->a:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method

.method public static a(Ljava/lang/String;)Lq2/a;
    .locals 6

    .line 1
    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object p0, Lq2/a;->b:Lq2/a;

    .line 8
    .line 9
    return-object p0

    .line 10
    :cond_0
    sget-object v0, Lq2/a;->b:Lq2/a;

    .line 11
    .line 12
    invoke-static {}, Lq2/a;->values()[Lq2/a;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    array-length v2, v1

    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_0
    if-ge v3, v2, :cond_2

    .line 19
    .line 20
    aget-object v4, v1, v3

    .line 21
    .line 22
    iget-object v5, v4, Lq2/a;->a:Ljava/lang/String;

    .line 23
    .line 24
    invoke-virtual {p0, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 25
    .line 26
    .line 27
    move-result v5

    .line 28
    if-eqz v5, :cond_1

    .line 29
    .line 30
    move-object v0, v4

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    :goto_1
    return-object v0
.end method

.method public static valueOf(Ljava/lang/String;)Lq2/a;
    .locals 1

    .line 1
    const-class v0, Lq2/a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lq2/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[Lq2/a;
    .locals 1

    .line 1
    sget-object v0, Lq2/a;->h:[Lq2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Lq2/a;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lq2/a;

    .line 8
    .line 9
    return-object v0
.end method
