.class public Lt4/d0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "AffectedPropertyId"
    .end annotation
.end field

.field private b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ConditionType"
    .end annotation
.end field

.field private c:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "TargetPropertyId"
    .end annotation
.end field

.field private d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "SimpleCondition"
    .end annotation
.end field

.field private e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "ValueCondition"
    .end annotation
.end field

.field private f:Ljava/lang/Object;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Value"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lt4/d0;->a:Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 8
    .line 9
    iput-object v0, p0, Lt4/d0;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 12
    .line 13
    iput-object v0, p0, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 14
    .line 15
    iput-object v0, p0, Lt4/d0;->f:Ljava/lang/Object;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lt4/d0;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;)Lt4/d0;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/d0;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    if-eq v2, v3, :cond_1

    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_1
    check-cast p1, Lt4/d0;

    .line 20
    .line 21
    iget-object v2, p0, Lt4/d0;->a:Ljava/lang/String;

    .line 22
    .line 23
    iget-object v3, p1, Lt4/d0;->a:Ljava/lang/String;

    .line 24
    .line 25
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_2

    .line 30
    .line 31
    iget-object v2, p0, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 32
    .line 33
    iget-object v3, p1, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 34
    .line 35
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    if-eqz v2, :cond_2

    .line 40
    .line 41
    iget-object v2, p0, Lt4/d0;->c:Ljava/lang/String;

    .line 42
    .line 43
    iget-object v3, p1, Lt4/d0;->c:Ljava/lang/String;

    .line 44
    .line 45
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    if-eqz v2, :cond_2

    .line 50
    .line 51
    iget-object v2, p0, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 52
    .line 53
    iget-object v3, p1, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 54
    .line 55
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    if-eqz v2, :cond_2

    .line 60
    .line 61
    iget-object v2, p0, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 62
    .line 63
    iget-object v3, p1, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 64
    .line 65
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    iget-object v2, p0, Lt4/d0;->f:Ljava/lang/Object;

    .line 72
    .line 73
    iget-object p1, p1, Lt4/d0;->f:Ljava/lang/Object;

    .line 74
    .line 75
    invoke-static {v2, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_2

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    const/4 v0, 0x0

    .line 83
    :goto_0
    return v0

    .line 84
    :cond_3
    :goto_1
    return v1
.end method

.method public f()Ljava/lang/String;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/d0;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public g()Ljava/lang/Object;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/d0;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-object v0
.end method

.method public h()Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;
    .locals 1
    .annotation runtime LXa/f;
        description = ""
    .end annotation

    .line 1
    iget-object v0, p0, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 8

    .line 1
    iget-object v0, p0, Lt4/d0;->a:Ljava/lang/String;

    .line 2
    .line 3
    iget-object v1, p0, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 4
    .line 5
    iget-object v2, p0, Lt4/d0;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v3, p0, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 8
    .line 9
    iget-object v4, p0, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 10
    .line 11
    iget-object v5, p0, Lt4/d0;->f:Ljava/lang/Object;

    .line 12
    .line 13
    const/4 v6, 0x6

    .line 14
    new-array v6, v6, [Ljava/lang/Object;

    .line 15
    .line 16
    const/4 v7, 0x0

    .line 17
    aput-object v0, v6, v7

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    aput-object v1, v6, v0

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    aput-object v2, v6, v0

    .line 24
    .line 25
    const/4 v0, 0x3

    .line 26
    aput-object v3, v6, v0

    .line 27
    .line 28
    const/4 v0, 0x4

    .line 29
    aput-object v4, v6, v0

    .line 30
    .line 31
    const/4 v0, 0x5

    .line 32
    aput-object v5, v6, v0

    .line 33
    .line 34
    invoke-static {v6}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    return v0
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public j(Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 2
    .line 3
    return-void
.end method

.method public k(Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 2
    .line 3
    return-void
.end method

.method public l(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public m(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method

.method public n(Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 2
    .line 3
    return-void
.end method

.method public o(Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;)Lt4/d0;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 2
    .line 3
    return-object p0
.end method

.method public p(Ljava/lang/String;)Lt4/d0;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final q(Ljava/lang/Object;)Ljava/lang/String;
    .locals 2

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    const-string p1, "null"

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    const-string v0, "\n"

    .line 11
    .line 12
    const-string v1, "\n    "

    .line 13
    .line 14
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public r(Ljava/lang/Object;)Lt4/d0;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->f:Ljava/lang/Object;

    .line 2
    .line 3
    return-object p0
.end method

.method public s(Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;)Lt4/d0;
    .locals 0

    .line 1
    iput-object p1, p0, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "class EmbyWebGenericEditConditionsPropertyCondition {\n"

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    const-string v1, "    affectedPropertyId: "

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lt4/d0;->a:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lt4/d0;->q(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, "\n"

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    const-string v2, "    conditionType: "

    .line 31
    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    iget-object v2, p0, Lt4/d0;->b:Lcom/auraudio/eby/io/swagger/client/model/EmbyWebGenericEditConditionsPropertyConditionType;

    .line 36
    .line 37
    invoke-virtual {p0, v2}, Lt4/d0;->q(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v2, "    targetPropertyId: "

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lt4/d0;->c:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {p0, v2}, Lt4/d0;->q(Ljava/lang/Object;)Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    const-string v2, "    simpleCondition: "

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    iget-object v2, p0, Lt4/d0;->d:Lcom/auraudio/eby/io/swagger/client/model/AttributesSimpleCondition;

    .line 70
    .line 71
    invoke-virtual {p0, v2}, Lt4/d0;->q(Ljava/lang/Object;)Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    const-string v2, "    valueCondition: "

    .line 82
    .line 83
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 84
    .line 85
    .line 86
    iget-object v2, p0, Lt4/d0;->e:Lcom/auraudio/eby/io/swagger/client/model/AttributesValueCondition;

    .line 87
    .line 88
    invoke-virtual {p0, v2}, Lt4/d0;->q(Ljava/lang/Object;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    const-string v2, "    value: "

    .line 99
    .line 100
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 101
    .line 102
    .line 103
    iget-object v2, p0, Lt4/d0;->f:Ljava/lang/Object;

    .line 104
    .line 105
    invoke-virtual {p0, v2}, Lt4/d0;->q(Ljava/lang/Object;)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v2

    .line 109
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    .line 111
    .line 112
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    const-string v1, "}"

    .line 116
    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    return-object v0
.end method
