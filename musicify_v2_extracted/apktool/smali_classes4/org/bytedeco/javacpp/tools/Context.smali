.class Lorg/bytedeco/javacpp/tools/Context;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field baseType:Ljava/lang/String;

.field beanify:Z

.field constBaseName:Ljava/lang/String;

.field constName:Ljava/lang/String;

.field cppName:Ljava/lang/String;

.field immutable:Z

.field inaccessible:Z

.field infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

.field javaName:Ljava/lang/String;

.field namespace:Ljava/lang/String;

.field namespaceMap:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field objectify:Z

.field templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

.field upcast:Z

.field usingList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field variable:Lorg/bytedeco/javacpp/tools/Declarator;

.field virtualize:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->namespace:Ljava/lang/String;

    .line 3
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->baseType:Ljava/lang/String;

    .line 4
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->cppName:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->javaName:Ljava/lang/String;

    .line 6
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->constName:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->constBaseName:Ljava/lang/String;

    const/4 v1, 0x0

    .line 8
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->immutable:Z

    .line 9
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->inaccessible:Z

    .line 10
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->beanify:Z

    .line 11
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->objectify:Z

    .line 12
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->upcast:Z

    .line 13
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->virtualize:Z

    .line 14
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->variable:Lorg/bytedeco/javacpp/tools/Declarator;

    .line 15
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 16
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    .line 17
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->usingList:Ljava/util/List;

    .line 18
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->namespaceMap:Ljava/util/Map;

    .line 19
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->usingList:Ljava/util/List;

    .line 20
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->namespaceMap:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/tools/Context;)V
    .locals 2

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->namespace:Ljava/lang/String;

    .line 23
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->baseType:Ljava/lang/String;

    .line 24
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->cppName:Ljava/lang/String;

    .line 25
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->javaName:Ljava/lang/String;

    .line 26
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->constName:Ljava/lang/String;

    .line 27
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->constBaseName:Ljava/lang/String;

    const/4 v1, 0x0

    .line 28
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->immutable:Z

    .line 29
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->inaccessible:Z

    .line 30
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->beanify:Z

    .line 31
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->objectify:Z

    .line 32
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->upcast:Z

    .line 33
    iput-boolean v1, p0, Lorg/bytedeco/javacpp/tools/Context;->virtualize:Z

    .line 34
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->variable:Lorg/bytedeco/javacpp/tools/Declarator;

    .line 35
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 36
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    .line 37
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->usingList:Ljava/util/List;

    .line 38
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->namespaceMap:Ljava/util/Map;

    .line 39
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->namespace:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->namespace:Ljava/lang/String;

    .line 40
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->baseType:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->baseType:Ljava/lang/String;

    .line 41
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->cppName:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->cppName:Ljava/lang/String;

    .line 42
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->javaName:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->javaName:Ljava/lang/String;

    .line 43
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->constName:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->constName:Ljava/lang/String;

    .line 44
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->constBaseName:Ljava/lang/String;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->constBaseName:Ljava/lang/String;

    .line 45
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Context;->immutable:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Context;->immutable:Z

    .line 46
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Context;->inaccessible:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Context;->inaccessible:Z

    .line 47
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Context;->beanify:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Context;->beanify:Z

    .line 48
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Context;->objectify:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Context;->objectify:Z

    .line 49
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Context;->upcast:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Context;->upcast:Z

    .line 50
    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Context;->virtualize:Z

    iput-boolean v0, p0, Lorg/bytedeco/javacpp/tools/Context;->virtualize:Z

    .line 51
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->variable:Lorg/bytedeco/javacpp/tools/Declarator;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->variable:Lorg/bytedeco/javacpp/tools/Declarator;

    .line 52
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 53
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    .line 54
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Context;->usingList:Ljava/util/List;

    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->usingList:Ljava/util/List;

    .line 55
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Context;->namespaceMap:Ljava/util/Map;

    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Context;->namespaceMap:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public qualify(Ljava/lang/String;)[Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lorg/bytedeco/javacpp/tools/Context;->qualify(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public qualify(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const/4 v3, 0x0

    if-eqz v1, :cond_14

    .line 2
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-nez v4, :cond_0

    goto/16 :goto_c

    .line 3
    :cond_0
    const-string v4, "::"

    invoke-virtual {v1, v4}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    const/4 v6, 0x2

    if-eqz v5, :cond_1

    .line 4
    invoke-virtual {v1, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    return-object v0

    .line 5
    :cond_1
    iget-object v5, v0, Lorg/bytedeco/javacpp/tools/Context;->namespaceMap:Ljava/util/Map;

    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    .line 6
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 7
    invoke-static {v8, v9, v4}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 8
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1, v8, v7}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    .line 9
    :cond_2
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 10
    iget-object v7, v0, Lorg/bytedeco/javacpp/tools/Context;->namespace:Ljava/lang/String;

    const-string v8, ""

    if-eqz v7, :cond_3

    goto :goto_1

    :cond_3
    move-object v7, v8

    .line 11
    :goto_1
    iget-object v9, v0, Lorg/bytedeco/javacpp/tools/Context;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    const/4 v10, 0x1

    invoke-virtual {v9, v1, v3, v10}, Lorg/bytedeco/javacpp/tools/InfoMap;->normalize(Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v9

    :goto_2
    if-eqz v7, :cond_13

    .line 12
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v11

    if-lez v11, :cond_4

    .line 13
    invoke-static {v7, v4, v1}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    goto :goto_3

    :cond_4
    move-object v11, v1

    :goto_3
    if-eqz v2, :cond_5

    .line 14
    invoke-virtual {v11, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_5

    .line 15
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v12

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v13

    sub-int/2addr v12, v13

    invoke-virtual {v11, v3, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    .line 16
    :cond_5
    iget-object v12, v0, Lorg/bytedeco/javacpp/tools/Context;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    .line 17
    const-string v13, ">"

    invoke-virtual {v11, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v14

    if-nez v14, :cond_c

    :goto_4
    if-eqz v12, :cond_c

    .line 18
    invoke-virtual {v12}, Lorg/bytedeco/javacpp/tools/TemplateMap;->getName()Ljava/lang/String;

    move-result-object v14

    if-eqz v2, :cond_6

    if-eqz v14, :cond_6

    .line 19
    invoke-virtual {v14, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v15

    if-eqz v15, :cond_6

    .line 20
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    move-result v15

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v16

    sub-int v15, v15, v16

    invoke-virtual {v14, v3, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v14

    .line 21
    :cond_6
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_b

    .line 22
    invoke-virtual {v12}, Ljava/util/AbstractMap;->values()Ljava/util/Collection;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v12

    const-string v14, "<"

    move-object v15, v8

    :goto_5
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_8

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move/from16 v17, v6

    move-object/from16 v6, v16

    check-cast v6, Lorg/bytedeco/javacpp/tools/Type;

    if-eqz v6, :cond_7

    .line 23
    invoke-static {v14, v15}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v14

    .line 24
    iget-object v6, v6, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 25
    const-string v15, ","

    move-object v14, v6

    :cond_7
    move/from16 v6, v17

    goto :goto_5

    :cond_8
    move/from16 v17, v6

    .line 26
    invoke-static {v11, v14}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    .line 27
    invoke-virtual {v14, v13}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_9

    const-string v13, " >"

    :cond_9
    invoke-virtual {v6, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v2, :cond_a

    move-object v12, v2

    goto :goto_6

    :cond_a
    move-object v12, v8

    :goto_6
    invoke-virtual {v6, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_b
    move/from16 v17, v6

    .line 28
    iget-object v12, v12, Lorg/bytedeco/javacpp/tools/TemplateMap;->parent:Lorg/bytedeco/javacpp/tools/TemplateMap;

    goto :goto_4

    :cond_c
    move/from16 v17, v6

    .line 29
    :goto_7
    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Context;->usingList:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_d
    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_10

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .line 31
    invoke-virtual {v11, v4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v12

    add-int/lit8 v12, v12, 0x2

    .line 32
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v13

    if-lez v13, :cond_e

    .line 33
    invoke-static {v7, v4}, LA/e;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v13

    .line 34
    invoke-virtual {v11, v3, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    goto :goto_9

    :cond_e
    invoke-virtual {v11, v3, v12}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v13

    .line 35
    :goto_9
    invoke-virtual {v11, v12}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v11

    .line 36
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    move-result v12

    if-eqz v12, :cond_f

    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_d

    .line 37
    :cond_f
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    .line 38
    :cond_10
    iget-object v6, v0, Lorg/bytedeco/javacpp/tools/Context;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    invoke-virtual {v6, v7, v3, v10}, Lorg/bytedeco/javacpp/tools/InfoMap;->normalize(Ljava/lang/String;ZZ)Ljava/lang/String;

    move-result-object v6

    .line 39
    invoke-virtual {v6, v4}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v7

    if-ltz v7, :cond_11

    .line 40
    invoke-virtual {v6, v3, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    :goto_a
    move-object v7, v6

    goto :goto_b

    :cond_11
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_12

    move-object v7, v8

    goto :goto_b

    :cond_12
    const/4 v6, 0x0

    goto :goto_a

    :goto_b
    move/from16 v6, v17

    goto/16 :goto_2

    .line 41
    :cond_13
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v0, v0, [Ljava/lang/String;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    return-object v0

    .line 42
    :cond_14
    :goto_c
    new-array v0, v3, [Ljava/lang/String;

    return-object v0
.end method

.method public shorten(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Context;->javaName:Ljava/lang/String;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Context;->javaName:Ljava/lang/String;

    .line 11
    .line 12
    const/16 v1, 0x2e

    .line 13
    .line 14
    invoke-static {v0, p0, v1}, LH/a;->f(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    const/4 v0, 0x0

    .line 19
    move v2, v0

    .line 20
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 21
    .line 22
    .line 23
    move-result v3

    .line 24
    if-ge v0, v3, :cond_2

    .line 25
    .line 26
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-ge v0, v3, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    .line 37
    .line 38
    .line 39
    move-result v4

    .line 40
    if-eq v3, v4, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->charAt(I)C

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-ne v3, v1, :cond_1

    .line 48
    .line 49
    move v2, v0

    .line 50
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_2
    :goto_1
    if-lez v2, :cond_3

    .line 54
    .line 55
    add-int/lit8 v2, v2, 0x1

    .line 56
    .line 57
    invoke-virtual {p1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p0

    .line 61
    return-object p0

    .line 62
    :cond_3
    return-object p1
.end method
