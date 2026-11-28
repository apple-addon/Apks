.class public final Lru/rustore/sdk/core/config/SdkType$Companion;
.super Ljava/lang/Object;
.source "_"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lru/rustore/sdk/core/config/SdkType;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final fromMap(Ljava/util/Map;)Lru/rustore/sdk/core/config/SdkType;
    .locals 3

    .line 1
    const-string v0, "map"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "type"

    .line 7
    .line 8
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    instance-of v0, p1, Ljava/lang/String;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    check-cast p1, Ljava/lang/String;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object p1, v1

    .line 21
    :goto_0
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->KOTLIN:Lru/rustore/sdk/core/config/SdkType;

    .line 22
    .line 23
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    return-object v0

    .line 32
    :cond_1
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->UNITY:Lru/rustore/sdk/core/config/SdkType;

    .line 33
    .line 34
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 35
    .line 36
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_2

    .line 41
    .line 42
    return-object v0

    .line 43
    :cond_2
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->FLUTTER:Lru/rustore/sdk/core/config/SdkType;

    .line 44
    .line 45
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_3

    .line 52
    .line 53
    return-object v0

    .line 54
    :cond_3
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->UNREAL_ENGINE:Lru/rustore/sdk/core/config/SdkType;

    .line 55
    .line 56
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 57
    .line 58
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_4

    .line 63
    .line 64
    return-object v0

    .line 65
    :cond_4
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->GODOT:Lru/rustore/sdk/core/config/SdkType;

    .line 66
    .line 67
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v2

    .line 73
    if-eqz v2, :cond_5

    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_5
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->REACT_NATIVE:Lru/rustore/sdk/core/config/SdkType;

    .line 77
    .line 78
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 79
    .line 80
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_6

    .line 85
    .line 86
    return-object v0

    .line 87
    :cond_6
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->CONSTRUCT:Lru/rustore/sdk/core/config/SdkType;

    .line 88
    .line 89
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 90
    .line 91
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    if-eqz v2, :cond_7

    .line 96
    .line 97
    return-object v0

    .line 98
    :cond_7
    sget-object v0, Lru/rustore/sdk/core/config/SdkType;->DEFOLD:Lru/rustore/sdk/core/config/SdkType;

    .line 99
    .line 100
    iget-object v2, v0, Lru/rustore/sdk/core/config/SdkType;->B:Ljava/lang/String;

    .line 101
    .line 102
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    if-eqz p1, :cond_8

    .line 107
    .line 108
    return-object v0

    .line 109
    :cond_8
    return-object v1
.end method
