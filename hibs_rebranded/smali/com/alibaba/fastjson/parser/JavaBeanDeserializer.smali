.class public Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;


# instance fields
.field private final alterNameFieldDeserializers:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;",
            ">;"
        }
    .end annotation
.end field

.field public final beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

.field protected final clazz:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private extraFieldDeserializers:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final fieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

.field private transient smartMatchHashArray:[J

.field private transient smartMatchHashArrayMapping:[I

.field private final sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;


# direct methods
.method public constructor <init>(Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Class;Ljava/lang/reflect/Type;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/alibaba/fastjson/parser/ParserConfig;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-virtual {p2}, Ljava/lang/Class;->getModifiers()I

    move-result v1

    iget-object v7, p1, Lcom/alibaba/fastjson/parser/ParserConfig;->propertyNamingStrategy:Lcom/alibaba/fastjson/PropertyNamingStrategy;

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x1

    const/4 v6, 0x1

    move-object v0, p2

    move-object v2, p3

    invoke-static/range {v0 .. v7}, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->build(Ljava/lang/Class;ILjava/lang/reflect/Type;ZZZZLcom/alibaba/fastjson/PropertyNamingStrategy;)Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    move-result-object v0

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;-><init>(Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Class;Ljava/lang/reflect/Type;Lcom/alibaba/fastjson/parser/JavaBeanInfo;)V

    return-void
.end method

.method public constructor <init>(Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Class;Ljava/lang/reflect/Type;Lcom/alibaba/fastjson/parser/JavaBeanInfo;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/alibaba/fastjson/parser/ParserConfig;",
            "Ljava/lang/Class<",
            "*>;",
            "Ljava/lang/reflect/Type;",
            "Lcom/alibaba/fastjson/parser/JavaBeanInfo;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    .line 4
    iput-object p4, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    .line 5
    iget-object p3, p4, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->sortedFields:[Lcom/alibaba/fastjson/util/FieldInfo;

    array-length v0, p3

    new-array v0, v0, [Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    iput-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 6
    array-length p3, p3

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, p3, :cond_2

    .line 7
    iget-object v3, p4, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->sortedFields:[Lcom/alibaba/fastjson/util/FieldInfo;

    aget-object v3, v3, v2

    .line 8
    invoke-virtual {p1, p1, p2, v3}, Lcom/alibaba/fastjson/parser/ParserConfig;->createFieldDeserializer(Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Class;Lcom/alibaba/fastjson/util/FieldInfo;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    move-result-object v4

    .line 9
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    aput-object v4, v5, v2

    .line 10
    iget-object v3, v3, Lcom/alibaba/fastjson/util/FieldInfo;->alternateNames:[Ljava/lang/String;

    array-length v5, v3

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v5, :cond_1

    aget-object v7, v3, v6

    if-nez v0, :cond_0

    .line 11
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    :cond_0
    invoke-interface {v0, v7, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 13
    :cond_2
    iput-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->alterNameFieldDeserializers:Ljava/util/Map;

    .line 14
    iget-object p1, p4, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->fields:[Lcom/alibaba/fastjson/util/FieldInfo;

    array-length p2, p1

    new-array p2, p2, [Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    iput-object p2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->fieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 15
    array-length p1, p1

    :goto_2
    if-ge v1, p1, :cond_3

    .line 16
    iget-object p2, p4, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->fields:[Lcom/alibaba/fastjson/util/FieldInfo;

    aget-object p2, p2, v1

    .line 17
    iget-object p2, p2, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    invoke-virtual {p0, p2}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    move-result-object p2

    .line 18
    iget-object p3, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->fieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    aput-object p2, p3, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_3
    return-void
.end method

.method private deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 38
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/alibaba/fastjson/parser/DefaultJSONParser;",
            "Ljava/lang/reflect/Type;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v0, p2

    move-object/from16 v9, p3

    .line 2
    const-class v1, Lcom/alibaba/fastjson/JSON;

    if-eq v0, v1, :cond_0

    const-class v1, Lcom/alibaba/fastjson/JSONObject;

    if-ne v0, v1, :cond_1

    :cond_0
    move-object v9, v7

    move-object v4, v8

    goto/16 :goto_51

    .line 3
    :cond_1
    iget-object v10, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    .line 4
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v2, 0x8

    const/16 v11, 0x10

    const/4 v12, 0x0

    if-ne v1, v2, :cond_2

    .line 5
    invoke-virtual {v10, v11}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    return-object v12

    .line 6
    :cond_2
    iget-boolean v13, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->disableCircularReferenceDetect:Z

    .line 7
    iget-object v2, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->contex:Lcom/alibaba/fastjson/parser/ParseContext;

    if-eqz p4, :cond_3

    if-eqz v2, :cond_3

    .line 8
    iget-object v2, v2, Lcom/alibaba/fastjson/parser/ParseContext;->parent:Lcom/alibaba/fastjson/parser/ParseContext;

    :cond_3
    move-object v14, v2

    const/16 v15, 0xd

    if-ne v1, v15, :cond_5

    .line 9
    :try_start_0
    invoke-virtual {v10, v11}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    if-nez p4, :cond_4

    .line 10
    invoke-virtual/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->createInstance(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object/from16 v3, p4

    :goto_0
    move-object v9, v7

    :goto_1
    move-object v4, v8

    goto/16 :goto_50

    :cond_4
    move-object/from16 v0, p4

    .line 11
    :goto_2
    invoke-virtual {v8, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v0

    :cond_5
    const/16 v2, 0xe

    if-ne v1, v2, :cond_7

    .line 12
    :try_start_1
    iget-object v2, v7, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-boolean v2, v2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->supportBeanToArray:Z

    if-nez v2, :cond_6

    iget v2, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    sget-object v3, Lcom/alibaba/fastjson/parser/Feature;->SupportArrayToBean:Lcom/alibaba/fastjson/parser/Feature;

    iget v3, v3, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    and-int/2addr v2, v3

    if-eqz v2, :cond_7

    .line 13
    :cond_6
    invoke-direct/range {p0 .. p4}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->deserialzeArrayMapping(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    invoke-virtual {v8, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v0

    :cond_7
    const/16 v2, 0xc

    const/4 v6, 0x4

    if-eq v1, v2, :cond_b

    if-eq v1, v11, :cond_b

    .line 15
    :try_start_2
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->isBlankInput()Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_8

    .line 16
    invoke-virtual {v8, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v12

    :cond_8
    if-ne v1, v6, :cond_9

    .line 17
    :try_start_3
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->stringVal()Ljava/lang/String;

    move-result-object v0

    .line 18
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_9

    .line 19
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 20
    invoke-virtual {v8, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v12

    .line 21
    :cond_9
    :try_start_4
    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    const-string v1, "syntax error, expect {, actual "

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 23
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 24
    instance-of v1, v9, Ljava/lang/String;

    if-eqz v1, :cond_a

    .line 25
    const-string v1, ", fieldName "

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    .line 27
    invoke-virtual {v0, v9}, Ljava/lang/StringBuffer;->append(Ljava/lang/Object;)Ljava/lang/StringBuffer;

    .line 28
    :cond_a
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 29
    :cond_b
    :try_start_5
    iget v1, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->resolveStatus:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_17

    const/4 v2, 0x2

    const/4 v5, 0x0

    if-ne v1, v2, :cond_c

    .line 30
    :try_start_6
    iput v5, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->resolveStatus:I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 31
    :cond_c
    :try_start_7
    iget-object v1, v7, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->typeKey:Ljava/lang/String;

    .line 32
    iget-object v1, v7, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    array-length v3, v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_17

    const-wide/16 v16, 0x0

    move-object/from16 v1, p4

    move-object v5, v12

    move-object/from16 v19, v5

    move/from16 v18, v13

    move-wide/from16 v12, v16

    const/4 v2, 0x0

    :goto_3
    cmp-long v20, v12, v16

    if-eqz v20, :cond_e

    .line 33
    :try_start_8
    invoke-virtual {v7, v12, v13}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializerByHash(J)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    move-result-object v12

    if-eqz v12, :cond_d

    .line 34
    iget-object v13, v12, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 35
    iget-object v6, v13, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object v3, v1

    move-object v12, v5

    goto/16 :goto_0

    :cond_d
    const/4 v6, 0x0

    const/4 v13, 0x0

    :goto_4
    move-object/from16 v22, v6

    move-object v6, v12

    move-object/from16 v21, v13

    move-wide/from16 v12, v16

    goto :goto_5

    :cond_e
    const/4 v6, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    :goto_5
    if-nez v6, :cond_10

    if-ge v2, v3, :cond_f

    .line 36
    iget-object v6, v7, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    aget-object v6, v6, v2

    .line 37
    iget-object v11, v6, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 38
    iget-object v15, v11, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    add-int/lit8 v2, v2, 0x1

    move/from16 v21, v3

    move-object/from16 v36, v11

    move v11, v2

    move-object/from16 v2, v36

    goto :goto_6

    :cond_f
    add-int/lit8 v2, v2, 0x1

    :cond_10
    move v11, v2

    move-object/from16 v2, v21

    move-object/from16 v15, v22

    move/from16 v21, v3

    .line 39
    :goto_6
    const-class v3, Ljava/lang/Double;

    move/from16 p4, v11

    const-class v11, Ljava/lang/Float;

    move-wide/from16 v23, v12

    const-class v12, Ljava/lang/Long;

    const-class v13, Ljava/lang/Integer;

    move-object/from16 v22, v1

    const/16 v25, 0x0

    const-wide/16 v26, 0x0

    if-eqz v6, :cond_37

    move-object/from16 v28, v4

    move-object/from16 v29, v5

    .line 40
    :try_start_9
    iget-wide v4, v2, Lcom/alibaba/fastjson/util/FieldInfo;->nameHashCode:J

    .line 41
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    const/4 v7, -0x2

    if-eq v15, v1, :cond_34

    if-ne v15, v13, :cond_11

    goto/16 :goto_19

    .line 42
    :cond_11
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_31

    if-ne v15, v12, :cond_12

    goto/16 :goto_18

    .line 43
    :cond_12
    const-class v1, Ljava/lang/String;

    if-ne v15, v1, :cond_15

    .line 44
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldString(J)Ljava/lang/String;

    move-result-object v1

    .line 45
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_13

    :goto_7
    move-object/from16 v30, v2

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v7, 0x1

    :goto_8
    const/16 v31, 0x0

    :goto_9
    move-wide/from16 v36, v26

    move-object/from16 v27, v1

    move-wide/from16 v25, v16

    move-wide/from16 v1, v36

    goto/16 :goto_1a

    :cond_13
    if-ne v4, v7, :cond_14

    .line 46
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    :goto_a
    move/from16 v2, p4

    move/from16 v3, v21

    move-object/from16 v1, v22

    move-object/from16 v4, v28

    move-object/from16 v5, v29

    const/4 v6, 0x4

    const/16 v11, 0x10

    const/16 v15, 0xd

    move-object/from16 v7, p0

    goto/16 :goto_3

    :catchall_2
    move-exception v0

    move-object/from16 v9, p0

    move-object v4, v8

    move-object/from16 v3, v22

    :goto_b
    move-object/from16 v12, v29

    goto/16 :goto_50

    :cond_14
    move-object/from16 v30, v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    goto :goto_8

    .line 47
    :cond_15
    const-class v1, Ljava/util/Date;

    if-ne v15, v1, :cond_17

    .line 48
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldDate(J)Ljava/util/Date;

    move-result-object v1

    .line 49
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_16

    goto :goto_7

    :cond_16
    if-ne v4, v7, :cond_14

    .line 50
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto :goto_a

    .line 51
    :cond_17
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_2f

    const-class v1, Ljava/lang/Boolean;

    if-ne v15, v1, :cond_18

    goto/16 :goto_17

    .line 52
    :cond_18
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_2c

    if-ne v15, v11, :cond_19

    goto/16 :goto_15

    .line 53
    :cond_19
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_29

    if-ne v15, v3, :cond_1a

    goto/16 :goto_11

    .line 54
    :cond_1a
    iget-boolean v1, v2, Lcom/alibaba/fastjson/util/FieldInfo;->isEnum:Z

    if-eqz v1, :cond_1d

    iget-object v1, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;

    .line 55
    invoke-virtual {v1, v15}, Lcom/alibaba/fastjson/parser/ParserConfig;->getDeserializer(Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;

    move-result-object v1

    instance-of v1, v1, Lcom/alibaba/fastjson/parser/EnumDeserializer;

    if-eqz v1, :cond_1d

    .line 56
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldSymbol(J)J

    move-result-wide v4

    .line 57
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v1, :cond_1b

    .line 58
    invoke-virtual {v6, v4, v5}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->getEnumByHashCode(J)Ljava/lang/Enum;

    move-result-object v1

    const/4 v4, 0x1

    const/4 v5, 0x1

    goto :goto_c

    :cond_1b
    if-ne v1, v7, :cond_1c

    .line 59
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto :goto_a

    :cond_1c
    const/4 v1, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_c
    move-object/from16 v30, v2

    move v7, v5

    const/16 v31, 0x0

    move v5, v4

    const/4 v4, 0x0

    goto/16 :goto_9

    .line 60
    :cond_1d
    const-class v1, [I

    if-ne v15, v1, :cond_1f

    .line 61
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldIntArray(J)[I

    move-result-object v1

    .line 62
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_1e

    goto/16 :goto_7

    :cond_1e
    if-ne v4, v7, :cond_14

    .line 63
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    .line 64
    :cond_1f
    const-class v1, [F

    if-ne v15, v1, :cond_21

    .line 65
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldFloatArray(J)[F

    move-result-object v1

    .line 66
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_20

    goto/16 :goto_7

    :cond_20
    if-ne v4, v7, :cond_14

    .line 67
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    .line 68
    :cond_21
    const-class v1, [D

    if-ne v15, v1, :cond_23

    .line 69
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldDoubleArray(J)[D

    move-result-object v1

    .line 70
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_22

    goto/16 :goto_7

    :cond_22
    if-ne v4, v7, :cond_14

    .line 71
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    .line 72
    :cond_23
    const-class v1, [[F

    if-ne v15, v1, :cond_25

    .line 73
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldFloatArray2(J)[[F

    move-result-object v1

    .line 74
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_24

    goto/16 :goto_7

    :cond_24
    if-ne v4, v7, :cond_14

    .line 75
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    .line 76
    :cond_25
    const-class v1, [[D

    if-ne v15, v1, :cond_27

    .line 77
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldDoubleArray2(J)[[D

    move-result-object v1

    .line 78
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_26

    goto/16 :goto_7

    :cond_26
    if-ne v4, v7, :cond_14

    .line 79
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    .line 80
    :cond_27
    iget-wide v4, v2, Lcom/alibaba/fastjson/util/FieldInfo;->nameHashCode:J

    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->matchField(J)Z

    move-result v1

    if-eqz v1, :cond_28

    move-object/from16 v30, v2

    move-wide/from16 v1, v26

    const/4 v4, 0x0

    const/4 v5, 0x1

    :goto_d
    const/4 v7, 0x0

    :goto_e
    const/16 v27, 0x0

    const/16 v31, 0x0

    :goto_f
    move-wide/from16 v25, v16

    goto/16 :goto_1a

    :cond_28
    :goto_10
    move-object/from16 v2, v28

    move-object/from16 v1, v29

    goto/16 :goto_29

    .line 81
    :cond_29
    :goto_11
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldDouble(J)D

    move-result-wide v26

    .line 82
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v1, :cond_2a

    move-object/from16 v30, v2

    move-wide/from16 v1, v26

    const/4 v4, 0x0

    :goto_12
    const/4 v5, 0x1

    const/4 v7, 0x1

    goto :goto_e

    :cond_2a
    if-ne v1, v7, :cond_2b

    .line 83
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    :cond_2b
    :goto_13
    move-object/from16 v30, v2

    move-wide/from16 v1, v26

    const/4 v4, 0x0

    :goto_14
    const/4 v5, 0x0

    goto :goto_d

    .line 84
    :cond_2c
    :goto_15
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldFloat(J)F

    move-result v25

    .line 85
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v1, :cond_2d

    move-object/from16 v30, v2

    move/from16 v31, v25

    move-wide/from16 v1, v26

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v7, 0x1

    :goto_16
    const/16 v27, 0x0

    goto :goto_f

    :cond_2d
    if-ne v1, v7, :cond_2e

    .line 86
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    :cond_2e
    move-object/from16 v30, v2

    move/from16 v31, v25

    move-wide/from16 v1, v26

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    goto :goto_16

    .line 87
    :cond_2f
    :goto_17
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldBoolean(J)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 88
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_30

    goto/16 :goto_7

    :cond_30
    if-ne v4, v7, :cond_14

    .line 89
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    .line 90
    :cond_31
    :goto_18
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldLong(J)J

    move-result-wide v4

    .line 91
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v1, :cond_32

    move-object/from16 v30, v2

    move-wide/from16 v1, v26

    const/4 v7, 0x1

    const/16 v27, 0x0

    const/16 v31, 0x0

    move-wide/from16 v25, v4

    const/4 v4, 0x0

    const/4 v5, 0x1

    goto :goto_1a

    :cond_32
    if-ne v1, v7, :cond_33

    .line 92
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J

    goto/16 :goto_a

    :cond_33
    move-object/from16 v30, v2

    move-wide/from16 v1, v26

    const/4 v7, 0x0

    const/16 v27, 0x0

    const/16 v31, 0x0

    move-wide/from16 v25, v4

    const/4 v4, 0x0

    const/4 v5, 0x0

    goto :goto_1a

    .line 93
    :cond_34
    :goto_19
    invoke-virtual {v10, v4, v5}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanFieldInt(J)I

    move-result v1

    .line 94
    iget v4, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I

    if-lez v4, :cond_35

    move v4, v1

    move-object/from16 v30, v2

    move-wide/from16 v1, v26

    goto :goto_12

    :cond_35
    if-ne v4, v7, :cond_36

    .line 95
    iget-wide v12, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->fieldHash:J
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    goto/16 :goto_a

    :cond_36
    move v4, v1

    move-object/from16 v30, v2

    move-wide/from16 v1, v26

    goto :goto_14

    :cond_37
    move-object/from16 v28, v4

    move-object/from16 v29, v5

    goto/16 :goto_13

    :goto_1a
    if-nez v5, :cond_51

    move/from16 v32, v4

    .line 96
    :try_start_a
    iget-object v4, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->symbolTable:Lcom/alibaba/fastjson/parser/SymbolTable;

    invoke-virtual {v10, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanSymbol(Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;

    move-result-object v4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_d

    if-nez v4, :cond_39

    move-wide/from16 v33, v1

    .line 97
    :try_start_b
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v2, 0xd

    if-ne v1, v2, :cond_38

    const/16 v2, 0x10

    .line 98
    invoke-virtual {v10, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    move-object/from16 v1, v29

    goto/16 :goto_28

    :cond_38
    const/16 v2, 0x10

    if-ne v1, v2, :cond_3a

    goto/16 :goto_10

    :cond_39
    move-wide/from16 v33, v1

    .line 99
    :cond_3a
    :try_start_c
    const-string v1, "$ref"
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_d

    const/16 v2, 0x3a

    if-ne v1, v4, :cond_44

    if-eqz v14, :cond_44

    .line 100
    :try_start_d
    invoke-virtual {v10, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextTokenWithChar(C)V

    .line 101
    iget v0, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/4 v1, 0x4

    if-ne v0, v1, :cond_43

    .line 102
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->stringVal()Ljava/lang/String;

    move-result-object v0

    .line 103
    const-string v1, "@"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    if-eqz v1, :cond_3b

    .line 104
    :try_start_e
    iget-object v0, v14, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    move-object v1, v0

    :goto_1b
    const/16 v0, 0xd

    goto :goto_1f

    .line 105
    :cond_3b
    :try_start_f
    const-string v1, ".."

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_5

    if-eqz v1, :cond_3d

    .line 106
    :try_start_10
    iget-object v1, v14, Lcom/alibaba/fastjson/parser/ParseContext;->parent:Lcom/alibaba/fastjson/parser/ParseContext;

    .line 107
    iget-object v2, v1, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    if-eqz v2, :cond_3c

    :goto_1c
    move-object v1, v2

    goto :goto_1b

    .line 108
    :cond_3c
    new-instance v2, Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;

    invoke-direct {v2, v1, v0}, Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;-><init>(Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->addResolveTask(Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V

    const/4 v0, 0x1

    .line 109
    iput v0, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->resolveStatus:I
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    goto :goto_1e

    .line 110
    :cond_3d
    :try_start_11
    const-string v1, "$"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    if-eqz v1, :cond_40

    move-object v1, v14

    .line 111
    :goto_1d
    :try_start_12
    iget-object v2, v1, Lcom/alibaba/fastjson/parser/ParseContext;->parent:Lcom/alibaba/fastjson/parser/ParseContext;

    if-eqz v2, :cond_3e

    move-object v1, v2

    goto :goto_1d

    .line 112
    :cond_3e
    iget-object v2, v1, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    if-eqz v2, :cond_3f

    goto :goto_1c

    .line 113
    :cond_3f
    new-instance v2, Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;

    invoke-direct {v2, v1, v0}, Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;-><init>(Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->addResolveTask(Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V

    const/4 v0, 0x1

    .line 114
    iput v0, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->resolveStatus:I
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_2

    goto :goto_1e

    .line 115
    :cond_40
    :try_start_13
    new-instance v1, Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;

    invoke-direct {v1, v14, v0}, Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;-><init>(Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/String;)V

    invoke-virtual {v8, v1}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->addResolveTask(Lcom/alibaba/fastjson/parser/DefaultJSONParser$ResolveTask;)V

    const/4 v1, 0x1

    .line 116
    iput v1, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->resolveStatus:I
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_5

    :goto_1e
    move-object/from16 v1, v22

    goto :goto_1b

    .line 117
    :goto_1f
    :try_start_14
    invoke-virtual {v10, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    .line 118
    iget v2, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    if-ne v2, v0, :cond_42

    const/16 v0, 0x10

    .line 119
    invoke-virtual {v10, v0}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    .line 120
    invoke-virtual {v8, v14, v1, v9}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    if-eqz v29, :cond_41

    move-object/from16 v2, v29

    .line 121
    iput-object v1, v2, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    .line 122
    :cond_41
    invoke-virtual {v8, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v1

    :catchall_3
    move-exception v0

    move-object/from16 v2, v29

    :goto_20
    move-object/from16 v9, p0

    move-object v3, v1

    move-object v12, v2

    goto/16 :goto_1

    :cond_42
    move-object/from16 v2, v29

    .line 123
    :try_start_15
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    const-string v3, "illegal ref"

    invoke-direct {v0, v3}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    :catchall_4
    move-exception v0

    goto :goto_20

    :catchall_5
    move-exception v0

    move-object/from16 v2, v29

    :goto_21
    move-object/from16 v9, p0

    move-object v12, v2

    :goto_22
    move-object v4, v8

    :goto_23
    move-object/from16 v3, v22

    goto/16 :goto_50

    :cond_43
    move-object/from16 v2, v29

    .line 124
    :try_start_16
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "illegal ref, "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/alibaba/fastjson/parser/JSONToken;->name(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_6

    :catchall_6
    move-exception v0

    goto :goto_21

    :cond_44
    move-object/from16 v1, v29

    if-eqz v28, :cond_46

    move-object/from16 v2, v28

    .line 125
    :try_start_17
    invoke-virtual {v2, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v28
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_7

    if-nez v28, :cond_45

    :goto_24
    move-object/from16 v28, v3

    goto :goto_26

    :cond_45
    :goto_25
    const/16 v3, 0x3a

    goto :goto_27

    :catchall_7
    move-exception v0

    move-object/from16 v9, p0

    move-object v12, v1

    goto :goto_22

    :cond_46
    move-object/from16 v2, v28

    goto :goto_24

    :goto_26
    :try_start_18
    const-string v3, "@type"
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    if-ne v3, v4, :cond_50

    goto :goto_25

    .line 126
    :goto_27
    :try_start_19
    invoke-virtual {v10, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextTokenWithChar(C)V

    .line 127
    iget v3, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/4 v4, 0x4

    if-ne v3, v4, :cond_4f

    .line 128
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->stringVal()Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x10

    .line 129
    invoke-virtual {v10, v4}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V

    .line 130
    instance-of v4, v0, Ljava/lang/Class;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_a

    if-eqz v4, :cond_48

    :try_start_1a
    move-object v4, v0

    check-cast v4, Ljava/lang/Class;

    invoke-virtual {v4}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_48

    .line 131
    iget v3, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v4, 0xd

    if-ne v3, v4, :cond_47

    .line 132
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_7

    :goto_28
    const/4 v12, 0x0

    move-object/from16 v9, p0

    move-object v5, v1

    move-object/from16 v0, v19

    goto/16 :goto_45

    :cond_47
    :goto_29
    move-object v5, v1

    move-object v4, v2

    move/from16 v3, v21

    move-object/from16 v1, v22

    move-wide/from16 v12, v23

    const/4 v6, 0x4

    const/16 v11, 0x10

    const/16 v15, 0xd

    move-object/from16 v7, p0

    move/from16 v2, p4

    goto/16 :goto_3

    .line 133
    :cond_48
    :try_start_1b
    iget-object v4, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_a

    move-object/from16 v5, p0

    :try_start_1c
    iget-object v6, v5, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    invoke-virtual {v5, v4, v6, v3}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getSeeAlso(Lcom/alibaba/fastjson/parser/ParserConfig;Lcom/alibaba/fastjson/parser/JavaBeanInfo;Ljava/lang/String;)Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;

    move-result-object v4
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_9

    if-nez v4, :cond_4b

    .line 134
    :try_start_1d
    iget-object v4, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;

    iget-object v6, v5, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    iget v7, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    invoke-virtual {v4, v3, v6, v7}, Lcom/alibaba/fastjson/parser/ParserConfig;->checkAutoType(Ljava/lang/String;Ljava/lang/Class;I)Ljava/lang/Class;

    move-result-object v4

    .line 135
    invoke-static/range {p2 .. p2}, Lcom/alibaba/fastjson/util/TypeUtils;->getClass(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_4a

    if-eqz v4, :cond_49

    .line 136
    invoke-virtual {v0, v4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_49

    goto :goto_2a

    :catchall_8
    move-exception v0

    move-object v12, v1

    move-object v9, v5

    goto/16 :goto_22

    .line 137
    :cond_49
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    const-string v2, "type not match"

    invoke-direct {v0, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 138
    :cond_4a
    :goto_2a
    iget-object v0, v8, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;

    invoke-virtual {v0, v4}, Lcom/alibaba/fastjson/parser/ParserConfig;->getDeserializer(Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;

    move-result-object v0
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_8

    move-object/from16 v36, v4

    move-object v4, v0

    move-object/from16 v0, v36

    goto :goto_2b

    :cond_4b
    const/4 v0, 0x0

    .line 139
    :goto_2b
    :try_start_1e
    instance-of v6, v4, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_9

    if-eqz v6, :cond_4c

    .line 140
    :try_start_1f
    check-cast v4, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;

    const/4 v6, 0x0

    .line 141
    invoke-direct {v4, v8, v0, v9, v6}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v2, :cond_4d

    .line 142
    invoke-virtual {v4, v2}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    move-result-object v2

    if-eqz v2, :cond_4d

    .line 143
    invoke-virtual {v2, v0, v3}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_8

    goto :goto_2c

    .line 144
    :cond_4c
    :try_start_20
    invoke-interface {v4, v8, v0, v9}, Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;->deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_9

    :cond_4d
    :goto_2c
    if-eqz v1, :cond_4e

    move-object/from16 v3, v22

    .line 145
    iput-object v3, v1, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    .line 146
    :cond_4e
    invoke-virtual {v8, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v0

    :catchall_9
    move-exception v0

    :goto_2d
    move-object/from16 v3, v22

    :goto_2e
    move-object v12, v1

    move-object v9, v5

    goto/16 :goto_1

    :catchall_a
    move-exception v0

    move-object/from16 v5, p0

    goto :goto_2d

    :cond_4f
    move-object/from16 v5, p0

    move-object/from16 v3, v22

    .line 147
    :try_start_21
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    const-string v2, "syntax error"

    invoke-direct {v0, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_b

    :catchall_b
    move-exception v0

    goto :goto_2e

    :cond_50
    move-object/from16 v3, v22

    move-object/from16 v22, v4

    move-object/from16 v4, p0

    goto :goto_30

    :catchall_c
    move-exception v0

    move-object/from16 v4, p0

    move-object/from16 v3, v22

    :goto_2f
    move-object v12, v1

    move-object v9, v4

    goto/16 :goto_1

    :catchall_d
    move-exception v0

    move-object/from16 v4, p0

    move-object/from16 v3, v22

    move-object/from16 v1, v29

    goto :goto_2f

    :cond_51
    move-wide/from16 v33, v1

    move/from16 v32, v4

    move-object/from16 v2, v28

    move-object/from16 v1, v29

    move-object/from16 v4, p0

    move-object/from16 v28, v3

    move-object/from16 v3, v22

    const/16 v22, 0x0

    :goto_30
    if-nez v3, :cond_54

    if-nez v19, :cond_54

    .line 148
    :try_start_22
    invoke-virtual/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->createInstance(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v3
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_f

    if-nez v3, :cond_52

    move-object/from16 v29, v1

    .line 149
    :try_start_23
    new-instance v1, Ljava/util/HashMap;

    move-object/from16 v35, v2

    iget-object v2, v4, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->fieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    array-length v2, v2

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    move-object/from16 v19, v1

    goto :goto_32

    :catchall_e
    move-exception v0

    :goto_31
    move-object v9, v4

    move-object v4, v8

    goto/16 :goto_b

    :cond_52
    move-object/from16 v29, v1

    move-object/from16 v35, v2

    :goto_32
    if-nez v18, :cond_53

    .line 150
    invoke-virtual {v8, v14, v3, v9}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;

    move-result-object v1

    move-object/from16 v29, v1

    :cond_53
    :goto_33
    move-object/from16 v2, v19

    goto :goto_34

    :catchall_f
    move-exception v0

    move-object/from16 v29, v1

    goto :goto_31

    :cond_54
    move-object/from16 v29, v1

    move-object/from16 v35, v2

    goto :goto_33

    :goto_34
    if-eqz v5, :cond_6d

    if-nez v7, :cond_56

    .line 151
    invoke-virtual {v6, v8, v3, v0, v2}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->parseField(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;)V

    :cond_55
    move-object/from16 v19, v2

    move-object v8, v3

    move-object v9, v4

    move/from16 v7, v21

    move-object/from16 v11, v35

    const/4 v0, 0x1

    const/4 v12, 0x0

    const/4 v13, 0x4

    goto/16 :goto_43

    :cond_56
    if-nez v3, :cond_5f

    .line 152
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_5e

    if-ne v15, v13, :cond_57

    goto :goto_39

    .line 153
    :cond_57
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_5d

    if-ne v15, v12, :cond_58

    goto :goto_38

    .line 154
    :cond_58
    sget-object v1, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_5c

    if-ne v15, v11, :cond_59

    goto :goto_37

    .line 155
    :cond_59
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-eq v15, v1, :cond_5b

    move-object/from16 v1, v28

    if-ne v15, v1, :cond_5a

    goto :goto_36

    :cond_5a
    move-object/from16 v1, v27

    :goto_35
    move-object/from16 v7, v30

    goto :goto_3a

    .line 156
    :cond_5b
    :goto_36
    new-instance v1, Ljava/lang/Double;

    move-wide/from16 v5, v33

    invoke-direct {v1, v5, v6}, Ljava/lang/Double;-><init>(D)V

    goto :goto_35

    .line 157
    :cond_5c
    :goto_37
    new-instance v1, Ljava/lang/Float;

    move/from16 v5, v31

    invoke-direct {v1, v5}, Ljava/lang/Float;-><init>(F)V

    goto :goto_35

    .line 158
    :cond_5d
    :goto_38
    invoke-static/range {v25 .. v26}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    goto :goto_35

    .line 159
    :cond_5e
    :goto_39
    invoke-static/range {v32 .. v32}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    goto :goto_35

    .line 160
    :goto_3a
    iget-object v5, v7, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    invoke-interface {v2, v5, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_e

    goto/16 :goto_40

    :cond_5f
    move-object/from16 v1, v28

    move-object/from16 v7, v30

    move/from16 v5, v31

    move-wide/from16 v8, v33

    if-nez v27, :cond_6c

    .line 161
    :try_start_24
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    if-eq v15, v0, :cond_6a

    if-ne v15, v13, :cond_60

    goto/16 :goto_3e

    .line 162
    :cond_60
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    if-eq v15, v0, :cond_68

    if-ne v15, v12, :cond_61

    goto :goto_3d

    .line 163
    :cond_61
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    if-eq v15, v0, :cond_66

    if-ne v15, v11, :cond_62

    goto :goto_3c

    .line 164
    :cond_62
    sget-object v0, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-eq v15, v0, :cond_64

    if-ne v15, v1, :cond_63

    goto :goto_3b

    :cond_63
    move-object/from16 v1, v27

    .line 165
    invoke-virtual {v6, v3, v1}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_40

    :catchall_10
    move-exception v0

    move-object v9, v4

    move-object/from16 v12, v29

    move-object/from16 v4, p1

    goto/16 :goto_50

    :catch_0
    move-exception v0

    goto :goto_3f

    .line 166
    :cond_64
    :goto_3b
    iget-boolean v1, v7, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    if-eqz v1, :cond_65

    if-ne v15, v0, :cond_65

    .line 167
    invoke-virtual {v6, v3, v8, v9}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;D)V

    goto/16 :goto_40

    .line 168
    :cond_65
    new-instance v0, Ljava/lang/Double;

    invoke-direct {v0, v8, v9}, Ljava/lang/Double;-><init>(D)V

    invoke-virtual {v6, v3, v0}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_40

    .line 169
    :cond_66
    :goto_3c
    iget-boolean v1, v7, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    if-eqz v1, :cond_67

    if-ne v15, v0, :cond_67

    .line 170
    invoke-virtual {v6, v3, v5}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;F)V

    goto :goto_40

    .line 171
    :cond_67
    new-instance v0, Ljava/lang/Float;

    invoke-direct {v0, v5}, Ljava/lang/Float;-><init>(F)V

    invoke-virtual {v6, v3, v0}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_40

    .line 172
    :cond_68
    :goto_3d
    iget-boolean v1, v7, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    if-eqz v1, :cond_69

    if-ne v15, v0, :cond_69

    move-wide/from16 v0, v25

    .line 173
    invoke-virtual {v6, v3, v0, v1}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;J)V

    goto :goto_40

    :cond_69
    move-wide/from16 v0, v25

    .line 174
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v6, v3, v0}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_40

    .line 175
    :cond_6a
    :goto_3e
    iget-boolean v1, v7, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    if-eqz v1, :cond_6b

    if-ne v15, v0, :cond_6b

    move/from16 v1, v32

    .line 176
    invoke-virtual {v6, v3, v1}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;I)V

    goto :goto_40

    :cond_6b
    move/from16 v1, v32

    .line 177
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v6, v3, v0}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_24
    .catch Ljava/lang/IllegalAccessException; {:try_start_24 .. :try_end_24} :catch_0
    .catchall {:try_start_24 .. :try_end_24} :catchall_10

    goto :goto_40

    .line 178
    :goto_3f
    :try_start_25
    new-instance v1, Lcom/alibaba/fastjson/JSONException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "set property error, "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, v7, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1

    :cond_6c
    move-object/from16 v1, v27

    .line 179
    invoke-virtual {v6, v3, v1}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 180
    :goto_40
    iget v0, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->matchStat:I
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_10

    const/4 v6, 0x4

    if-ne v0, v6, :cond_55

    move-object/from16 v19, v2

    move-object v8, v3

    move-object v9, v4

    const/4 v12, 0x0

    goto :goto_44

    :cond_6d
    const/4 v0, 0x1

    const/4 v6, 0x4

    move-object/from16 v1, p0

    move-object/from16 v19, v2

    move-object/from16 v5, v35

    move-object/from16 v2, p1

    move-object v8, v3

    move/from16 v7, v21

    move-object/from16 v3, v22

    move-object v9, v4

    move-object v11, v5

    move-object v4, v8

    const/4 v12, 0x0

    move-object/from16 v5, p2

    const/4 v13, 0x4

    move-object/from16 v6, v19

    .line 181
    :try_start_26
    invoke-direct/range {v1 .. v6}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->parseField(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;)Z

    move-result v1

    if-nez v1, :cond_6f

    .line 182
    iget v0, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v1, 0xd

    if-ne v0, v1, :cond_6e

    .line 183
    invoke-virtual {v10}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    goto :goto_44

    :catchall_11
    move-exception v0

    move-object/from16 v4, p1

    :goto_41
    move-object v3, v8

    goto/16 :goto_b

    :cond_6e
    move-object/from16 v4, p1

    move-object/from16 v6, p3

    const/16 v2, 0x10

    :goto_42
    const/16 v3, 0xd

    const/4 v15, 0x0

    goto/16 :goto_4f

    .line 184
    :cond_6f
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v2, 0x11

    if-eq v1, v2, :cond_80

    .line 185
    :goto_43
    iget v1, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    const/16 v2, 0x10

    if-ne v1, v2, :cond_70

    move-object/from16 v4, p1

    move-object/from16 v6, p3

    goto :goto_42

    :cond_70
    const/16 v3, 0xd

    if-ne v1, v3, :cond_7e

    .line 186
    invoke-virtual {v10, v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken(I)V
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_11

    :goto_44
    move-object/from16 v22, v8

    move-object/from16 v0, v19

    move-object/from16 v5, v29

    :goto_45
    if-nez v22, :cond_7b

    if-nez v0, :cond_73

    .line 187
    :try_start_27
    invoke-virtual/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->createInstance(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v1
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_13

    if-nez v5, :cond_71

    move-object/from16 v4, p1

    move-object/from16 v6, p3

    .line 188
    :try_start_28
    invoke-virtual {v4, v14, v1, v6}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;Ljava/lang/Object;Ljava/lang/Object;)Lcom/alibaba/fastjson/parser/ParseContext;

    move-result-object v5
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_12

    goto :goto_47

    :catchall_12
    move-exception v0

    move-object v3, v1

    :goto_46
    move-object v12, v5

    goto/16 :goto_50

    :cond_71
    move-object/from16 v4, p1

    :goto_47
    if-eqz v5, :cond_72

    .line 189
    iput-object v1, v5, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    .line 190
    :cond_72
    invoke-virtual {v4, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v1

    :catchall_13
    move-exception v0

    move-object/from16 v4, p1

    :goto_48
    move-object v12, v5

    goto/16 :goto_23

    :cond_73
    move-object/from16 v4, p1

    .line 191
    :try_start_29
    iget-object v1, v9, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v1, v1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->creatorConstructorParameters:[Ljava/lang/String;

    if-eqz v1, :cond_74

    .line 192
    array-length v2, v1

    goto :goto_49

    :catchall_14
    move-exception v0

    goto :goto_48

    :cond_74
    iget-object v2, v9, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->fieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    array-length v2, v2

    .line 193
    :goto_49
    new-array v3, v2, [Ljava/lang/Object;

    :goto_4a
    if-ge v12, v2, :cond_77

    .line 194
    iget-object v6, v9, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->fieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    aget-object v6, v6, v12

    iget-object v6, v6, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    if-eqz v1, :cond_75

    .line 195
    iget-object v7, v6, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    invoke-interface {v0, v7}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    goto :goto_4b

    .line 196
    :cond_75
    iget-object v7, v6, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    invoke-interface {v0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    :goto_4b
    if-nez v7, :cond_76

    .line 197
    iget-object v6, v6, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;

    invoke-static {v6}, Lcom/alibaba/fastjson/util/TypeUtils;->defaultValue(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v7

    .line 198
    :cond_76
    aput-object v7, v3, v12

    add-int/lit8 v12, v12, 0x1

    goto :goto_4a

    .line 199
    :cond_77
    iget-object v2, v9, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v6, v2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->creatorConstructor:Ljava/lang/reflect/Constructor;
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_14

    if-eqz v6, :cond_79

    .line 200
    :try_start_2a
    invoke-virtual {v6, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2
    :try_end_2a
    .catch Ljava/lang/Exception; {:try_start_2a .. :try_end_2a} :catch_1
    .catchall {:try_start_2a .. :try_end_2a} :catchall_14

    if-eqz v1, :cond_7c

    .line 201
    :try_start_2b
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_78
    :goto_4c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 202
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v9, v3}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    move-result-object v3

    if-eqz v3, :cond_78

    .line 203
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v3, v2, v1}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_15

    goto :goto_4c

    :catchall_15
    move-exception v0

    move-object v3, v2

    goto :goto_46

    :catch_1
    move-exception v0

    move-object v1, v0

    .line 204
    :try_start_2c
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "create instance error, "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v9, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v3, v3, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->creatorConstructor:Ljava/lang/reflect/Constructor;

    .line 205
    invoke-virtual {v3}, Ljava/lang/reflect/Constructor;->toGenericString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    .line 206
    :cond_79
    iget-object v0, v2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->factoryMethod:Ljava/lang/reflect/Method;
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_14

    if-eqz v0, :cond_7a

    const/4 v15, 0x0

    .line 207
    :try_start_2d
    invoke-virtual {v0, v15, v3}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v22
    :try_end_2d
    .catch Ljava/lang/Exception; {:try_start_2d .. :try_end_2d} :catch_2
    .catchall {:try_start_2d .. :try_end_2d} :catchall_14

    :cond_7a
    :goto_4d
    move-object/from16 v2, v22

    goto :goto_4e

    :catch_2
    move-exception v0

    move-object v1, v0

    .line 208
    :try_start_2e
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "create factory method error, "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, v9, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v3, v3, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->factoryMethod:Ljava/lang/reflect/Method;

    invoke-virtual {v3}, Ljava/lang/reflect/Method;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_14

    :cond_7b
    move-object/from16 v4, p1

    goto :goto_4d

    :cond_7c
    :goto_4e
    if-eqz v5, :cond_7d

    .line 209
    iput-object v2, v5, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    .line 210
    :cond_7d
    invoke-virtual {v4, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    return-object v2

    :cond_7e
    move-object/from16 v4, p1

    move-object/from16 v6, p3

    const/4 v15, 0x0

    const/16 v5, 0x12

    if-eq v1, v5, :cond_7f

    if-eq v1, v0, :cond_7f

    :goto_4f
    move-object/from16 v0, p2

    move/from16 v2, p4

    move v3, v7

    move-object v1, v8

    move-object v7, v9

    move-wide/from16 v12, v23

    move-object/from16 v5, v29

    const/16 v15, 0xd

    move-object v8, v4

    move-object v9, v6

    move-object v4, v11

    const/4 v6, 0x4

    const/16 v11, 0x10

    goto/16 :goto_3

    .line 211
    :cond_7f
    :try_start_2f
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "syntax error, unexpect token "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v10, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    invoke-static {v2}, Lcom/alibaba/fastjson/parser/JSONToken;->name(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_16
    move-exception v0

    goto/16 :goto_41

    :cond_80
    move-object/from16 v4, p1

    .line 212
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    const-string v1, "syntax error, unexpect token \':\'"

    invoke-direct {v0, v1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_16

    :catchall_17
    move-exception v0

    move-object v9, v7

    move-object v4, v8

    move-object v15, v12

    move-object/from16 v3, p4

    :goto_50
    if-eqz v12, :cond_81

    .line 213
    iput-object v3, v12, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    .line 214
    :cond_81
    invoke-virtual {v4, v14}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->setContext(Lcom/alibaba/fastjson/parser/ParseContext;)V

    .line 215
    throw v0

    .line 216
    :goto_51
    invoke-virtual/range {p1 .. p1}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->parse()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private deserialzeArrayMapping(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/alibaba/fastjson/parser/DefaultJSONParser;",
            "Ljava/lang/reflect/Type;",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    .line 6
    .line 7
    invoke-virtual/range {p0 .. p2}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->createInstance(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 12
    .line 13
    array-length v4, v4

    .line 14
    const/4 v5, 0x0

    .line 15
    :goto_0
    const/16 v6, 0x10

    .line 16
    .line 17
    const/16 v7, 0x2c

    .line 18
    .line 19
    if-ge v5, v4, :cond_31

    .line 20
    .line 21
    add-int/lit8 v9, v4, -0x1

    .line 22
    .line 23
    const/16 v10, 0x5d

    .line 24
    .line 25
    if-ne v5, v9, :cond_0

    .line 26
    .line 27
    const/16 v9, 0x5d

    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_0
    const/16 v9, 0x2c

    .line 31
    .line 32
    :goto_1
    iget-object v11, v1, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 33
    .line 34
    aget-object v11, v11, v5

    .line 35
    .line 36
    iget-object v12, v11, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 37
    .line 38
    iget-object v13, v12, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;

    .line 39
    .line 40
    :try_start_0
    sget-object v14, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 41
    .line 42
    const/16 v15, 0xf

    .line 43
    .line 44
    if-ne v13, v14, :cond_6

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanLongValue()J

    .line 47
    .line 48
    .line 49
    move-result-wide v13

    .line 50
    long-to-int v9, v13

    .line 51
    iget-boolean v13, v12, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    .line 52
    .line 53
    if-eqz v13, :cond_1

    .line 54
    .line 55
    iget-object v11, v12, Lcom/alibaba/fastjson/util/FieldInfo;->field:Ljava/lang/reflect/Field;

    .line 56
    .line 57
    invoke-virtual {v11, v3, v9}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V

    .line 58
    .line 59
    .line 60
    goto :goto_2

    .line 61
    :catch_0
    move-exception v0

    .line 62
    goto/16 :goto_1a

    .line 63
    .line 64
    :cond_1
    new-instance v13, Ljava/lang/Integer;

    .line 65
    .line 66
    invoke-direct {v13, v9}, Ljava/lang/Integer;-><init>(I)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v11, v3, v13}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :goto_2
    iget-char v9, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 73
    .line 74
    if-ne v9, v7, :cond_3

    .line 75
    .line 76
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 77
    .line 78
    add-int/lit8 v7, v7, 0x1

    .line 79
    .line 80
    iput v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 81
    .line 82
    iget v9, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 83
    .line 84
    if-lt v7, v9, :cond_2

    .line 85
    .line 86
    const/16 v8, 0x1a

    .line 87
    .line 88
    goto :goto_3

    .line 89
    :cond_2
    iget-object v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 92
    .line 93
    .line 94
    move-result v8

    .line 95
    :goto_3
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 96
    .line 97
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 98
    .line 99
    goto :goto_5

    .line 100
    :cond_3
    if-ne v9, v10, :cond_5

    .line 101
    .line 102
    iget v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 103
    .line 104
    add-int/lit8 v6, v6, 0x1

    .line 105
    .line 106
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 107
    .line 108
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 109
    .line 110
    if-lt v6, v7, :cond_4

    .line 111
    .line 112
    const/16 v8, 0x1a

    .line 113
    .line 114
    goto :goto_4

    .line 115
    :cond_4
    iget-object v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 116
    .line 117
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    :goto_4
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 122
    .line 123
    iput v15, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 124
    .line 125
    goto :goto_5

    .line 126
    :cond_5
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 127
    .line 128
    .line 129
    :goto_5
    move-object/from16 v14, p3

    .line 130
    .line 131
    goto/16 :goto_19

    .line 132
    .line 133
    :cond_6
    const-class v14, Ljava/lang/String;

    .line 134
    .line 135
    const/16 v8, 0x22

    .line 136
    .line 137
    if-ne v13, v14, :cond_f

    .line 138
    .line 139
    iget-char v9, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 140
    .line 141
    if-ne v9, v8, :cond_7

    .line 142
    .line 143
    invoke-virtual {v2, v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanStringValue(C)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v8

    .line 147
    goto :goto_7

    .line 148
    :cond_7
    const/16 v8, 0x6e

    .line 149
    .line 150
    if-ne v9, v8, :cond_e

    .line 151
    .line 152
    iget-object v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 153
    .line 154
    const-string v9, "null"

    .line 155
    .line 156
    iget v13, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 157
    .line 158
    invoke-virtual {v8, v9, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;I)Z

    .line 159
    .line 160
    .line 161
    move-result v8

    .line 162
    if-eqz v8, :cond_e

    .line 163
    .line 164
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 165
    .line 166
    add-int/lit8 v8, v8, 0x4

    .line 167
    .line 168
    iput v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 169
    .line 170
    iget v9, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 171
    .line 172
    if-lt v8, v9, :cond_8

    .line 173
    .line 174
    const/16 v8, 0x1a

    .line 175
    .line 176
    goto :goto_6

    .line 177
    :cond_8
    iget-object v9, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 178
    .line 179
    invoke-virtual {v9, v8}, Ljava/lang/String;->charAt(I)C

    .line 180
    .line 181
    .line 182
    move-result v8

    .line 183
    :goto_6
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 184
    .line 185
    const/4 v8, 0x0

    .line 186
    :goto_7
    iget-boolean v9, v12, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    .line 187
    .line 188
    if-eqz v9, :cond_9

    .line 189
    .line 190
    iget-object v9, v12, Lcom/alibaba/fastjson/util/FieldInfo;->field:Ljava/lang/reflect/Field;

    .line 191
    .line 192
    invoke-virtual {v9, v3, v8}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    goto :goto_8

    .line 196
    :cond_9
    invoke-virtual {v11, v3, v8}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    :goto_8
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 200
    .line 201
    if-ne v8, v7, :cond_b

    .line 202
    .line 203
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 204
    .line 205
    add-int/lit8 v7, v7, 0x1

    .line 206
    .line 207
    iput v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 208
    .line 209
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 210
    .line 211
    if-lt v7, v8, :cond_a

    .line 212
    .line 213
    const/16 v8, 0x1a

    .line 214
    .line 215
    goto :goto_9

    .line 216
    :cond_a
    iget-object v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 217
    .line 218
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 219
    .line 220
    .line 221
    move-result v8

    .line 222
    :goto_9
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 223
    .line 224
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 225
    .line 226
    goto :goto_5

    .line 227
    :cond_b
    if-ne v8, v10, :cond_d

    .line 228
    .line 229
    iget v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 230
    .line 231
    add-int/lit8 v6, v6, 0x1

    .line 232
    .line 233
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 234
    .line 235
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 236
    .line 237
    if-lt v6, v7, :cond_c

    .line 238
    .line 239
    const/16 v8, 0x1a

    .line 240
    .line 241
    goto :goto_a

    .line 242
    :cond_c
    iget-object v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 243
    .line 244
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 245
    .line 246
    .line 247
    move-result v8

    .line 248
    :goto_a
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 249
    .line 250
    iput v15, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 251
    .line 252
    goto :goto_5

    .line 253
    :cond_d
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_e
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 258
    .line 259
    new-instance v2, Ljava/lang/StringBuilder;

    .line 260
    .line 261
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 262
    .line 263
    .line 264
    const-string v3, "not match string. feild : "

    .line 265
    .line 266
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 267
    .line 268
    .line 269
    move-object/from16 v14, p3

    .line 270
    .line 271
    invoke-virtual {v2, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 272
    .line 273
    .line 274
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    .line 276
    .line 277
    move-result-object v2

    .line 278
    invoke-direct {v0, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    throw v0

    .line 282
    :cond_f
    move-object/from16 v14, p3

    .line 283
    .line 284
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 285
    .line 286
    if-ne v13, v8, :cond_15

    .line 287
    .line 288
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanLongValue()J

    .line 289
    .line 290
    .line 291
    move-result-wide v8

    .line 292
    iget-boolean v13, v12, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    .line 293
    .line 294
    if-eqz v13, :cond_10

    .line 295
    .line 296
    iget-object v11, v12, Lcom/alibaba/fastjson/util/FieldInfo;->field:Ljava/lang/reflect/Field;

    .line 297
    .line 298
    invoke-virtual {v11, v3, v8, v9}, Ljava/lang/reflect/Field;->setLong(Ljava/lang/Object;J)V

    .line 299
    .line 300
    .line 301
    goto :goto_b

    .line 302
    :cond_10
    new-instance v13, Ljava/lang/Long;

    .line 303
    .line 304
    invoke-direct {v13, v8, v9}, Ljava/lang/Long;-><init>(J)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v11, v3, v13}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :goto_b
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 311
    .line 312
    if-ne v8, v7, :cond_12

    .line 313
    .line 314
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 315
    .line 316
    add-int/lit8 v7, v7, 0x1

    .line 317
    .line 318
    iput v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 319
    .line 320
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 321
    .line 322
    if-lt v7, v8, :cond_11

    .line 323
    .line 324
    const/16 v8, 0x1a

    .line 325
    .line 326
    goto :goto_c

    .line 327
    :cond_11
    iget-object v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 328
    .line 329
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 330
    .line 331
    .line 332
    move-result v8

    .line 333
    :goto_c
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 334
    .line 335
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 336
    .line 337
    goto/16 :goto_19

    .line 338
    .line 339
    :cond_12
    if-ne v8, v10, :cond_14

    .line 340
    .line 341
    iget v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 342
    .line 343
    add-int/lit8 v6, v6, 0x1

    .line 344
    .line 345
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 346
    .line 347
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 348
    .line 349
    if-lt v6, v7, :cond_13

    .line 350
    .line 351
    const/16 v8, 0x1a

    .line 352
    .line 353
    goto :goto_d

    .line 354
    :cond_13
    iget-object v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 355
    .line 356
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 357
    .line 358
    .line 359
    move-result v8

    .line 360
    :goto_d
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 361
    .line 362
    iput v15, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 363
    .line 364
    goto/16 :goto_19

    .line 365
    .line 366
    :cond_14
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 367
    .line 368
    .line 369
    goto/16 :goto_19

    .line 370
    .line 371
    :cond_15
    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 372
    .line 373
    if-ne v13, v8, :cond_1b

    .line 374
    .line 375
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanBoolean()Z

    .line 376
    .line 377
    .line 378
    move-result v8

    .line 379
    iget-boolean v9, v12, Lcom/alibaba/fastjson/util/FieldInfo;->fieldAccess:Z

    .line 380
    .line 381
    if-eqz v9, :cond_16

    .line 382
    .line 383
    iget-object v9, v12, Lcom/alibaba/fastjson/util/FieldInfo;->field:Ljava/lang/reflect/Field;

    .line 384
    .line 385
    invoke-virtual {v9, v3, v8}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V

    .line 386
    .line 387
    .line 388
    goto :goto_e

    .line 389
    :cond_16
    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 390
    .line 391
    .line 392
    move-result-object v8

    .line 393
    invoke-virtual {v11, v3, v8}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 394
    .line 395
    .line 396
    :goto_e
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 397
    .line 398
    if-ne v8, v7, :cond_18

    .line 399
    .line 400
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 401
    .line 402
    add-int/lit8 v7, v7, 0x1

    .line 403
    .line 404
    iput v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 405
    .line 406
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 407
    .line 408
    if-lt v7, v8, :cond_17

    .line 409
    .line 410
    const/16 v8, 0x1a

    .line 411
    .line 412
    goto :goto_f

    .line 413
    :cond_17
    iget-object v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 414
    .line 415
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 416
    .line 417
    .line 418
    move-result v8

    .line 419
    :goto_f
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 420
    .line 421
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 422
    .line 423
    goto/16 :goto_19

    .line 424
    .line 425
    :cond_18
    if-ne v8, v10, :cond_1a

    .line 426
    .line 427
    iget v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 428
    .line 429
    add-int/lit8 v6, v6, 0x1

    .line 430
    .line 431
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 432
    .line 433
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 434
    .line 435
    if-lt v6, v7, :cond_19

    .line 436
    .line 437
    const/16 v8, 0x1a

    .line 438
    .line 439
    goto :goto_10

    .line 440
    :cond_19
    iget-object v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 441
    .line 442
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 443
    .line 444
    .line 445
    move-result v8

    .line 446
    :goto_10
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 447
    .line 448
    iput v15, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 449
    .line 450
    goto/16 :goto_19

    .line 451
    .line 452
    :cond_1a
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 453
    .line 454
    .line 455
    goto/16 :goto_19

    .line 456
    .line 457
    :cond_1b
    invoke-virtual {v13}, Ljava/lang/Class;->isEnum()Z

    .line 458
    .line 459
    .line 460
    move-result v8

    .line 461
    if-eqz v8, :cond_23

    .line 462
    .line 463
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 464
    .line 465
    const/16 v9, 0x22

    .line 466
    .line 467
    if-ne v8, v9, :cond_1d

    .line 468
    .line 469
    iget-object v8, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->symbolTable:Lcom/alibaba/fastjson/parser/SymbolTable;

    .line 470
    .line 471
    invoke-virtual {v2, v8}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanSymbol(Lcom/alibaba/fastjson/parser/SymbolTable;)Ljava/lang/String;

    .line 472
    .line 473
    .line 474
    move-result-object v8

    .line 475
    if-nez v8, :cond_1c

    .line 476
    .line 477
    const/4 v8, 0x0

    .line 478
    goto :goto_11

    .line 479
    :cond_1c
    invoke-static {v13, v8}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 480
    .line 481
    .line 482
    move-result-object v8

    .line 483
    goto :goto_11

    .line 484
    :cond_1d
    const/16 v9, 0x30

    .line 485
    .line 486
    if-lt v8, v9, :cond_22

    .line 487
    .line 488
    const/16 v9, 0x39

    .line 489
    .line 490
    if-gt v8, v9, :cond_22

    .line 491
    .line 492
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanLongValue()J

    .line 493
    .line 494
    .line 495
    move-result-wide v8

    .line 496
    long-to-int v9, v8

    .line 497
    move-object v8, v11

    .line 498
    check-cast v8, Lcom/alibaba/fastjson/parser/DefaultFieldDeserializer;

    .line 499
    .line 500
    iget-object v13, v0, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;

    .line 501
    .line 502
    invoke-virtual {v8, v13}, Lcom/alibaba/fastjson/parser/DefaultFieldDeserializer;->getFieldValueDeserilizer(Lcom/alibaba/fastjson/parser/ParserConfig;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;

    .line 503
    .line 504
    .line 505
    move-result-object v8

    .line 506
    check-cast v8, Lcom/alibaba/fastjson/parser/EnumDeserializer;

    .line 507
    .line 508
    iget-object v8, v8, Lcom/alibaba/fastjson/parser/EnumDeserializer;->ordinalEnums:[Ljava/lang/Enum;

    .line 509
    .line 510
    aget-object v8, v8, v9

    .line 511
    .line 512
    :goto_11
    invoke-virtual {v11, v3, v8}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 513
    .line 514
    .line 515
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 516
    .line 517
    if-ne v8, v7, :cond_1f

    .line 518
    .line 519
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 520
    .line 521
    add-int/lit8 v7, v7, 0x1

    .line 522
    .line 523
    iput v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 524
    .line 525
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 526
    .line 527
    if-lt v7, v8, :cond_1e

    .line 528
    .line 529
    const/16 v8, 0x1a

    .line 530
    .line 531
    goto :goto_12

    .line 532
    :cond_1e
    iget-object v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 533
    .line 534
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 535
    .line 536
    .line 537
    move-result v8

    .line 538
    :goto_12
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 539
    .line 540
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 541
    .line 542
    goto/16 :goto_19

    .line 543
    .line 544
    :cond_1f
    if-ne v8, v10, :cond_21

    .line 545
    .line 546
    iget v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 547
    .line 548
    add-int/lit8 v6, v6, 0x1

    .line 549
    .line 550
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 551
    .line 552
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 553
    .line 554
    if-lt v6, v7, :cond_20

    .line 555
    .line 556
    const/16 v8, 0x1a

    .line 557
    .line 558
    goto :goto_13

    .line 559
    :cond_20
    iget-object v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 560
    .line 561
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 562
    .line 563
    .line 564
    move-result v8

    .line 565
    :goto_13
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 566
    .line 567
    iput v15, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 568
    .line 569
    goto/16 :goto_19

    .line 570
    .line 571
    :cond_21
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 572
    .line 573
    .line 574
    goto/16 :goto_19

    .line 575
    .line 576
    :cond_22
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 577
    .line 578
    new-instance v3, Ljava/lang/StringBuilder;

    .line 579
    .line 580
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 581
    .line 582
    .line 583
    const-string v4, "illegal enum."

    .line 584
    .line 585
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 586
    .line 587
    .line 588
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->info()Ljava/lang/String;

    .line 589
    .line 590
    .line 591
    move-result-object v2

    .line 592
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 593
    .line 594
    .line 595
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 596
    .line 597
    .line 598
    move-result-object v2

    .line 599
    invoke-direct {v0, v2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 600
    .line 601
    .line 602
    throw v0

    .line 603
    :cond_23
    const-class v8, Ljava/util/Date;

    .line 604
    .line 605
    if-ne v13, v8, :cond_28

    .line 606
    .line 607
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 608
    .line 609
    const/16 v13, 0x31

    .line 610
    .line 611
    if-ne v8, v13, :cond_28

    .line 612
    .line 613
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->scanLongValue()J

    .line 614
    .line 615
    .line 616
    move-result-wide v8

    .line 617
    new-instance v13, Ljava/util/Date;

    .line 618
    .line 619
    invoke-direct {v13, v8, v9}, Ljava/util/Date;-><init>(J)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v11, v3, v13}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->setValue(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 623
    .line 624
    .line 625
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 626
    .line 627
    if-ne v8, v7, :cond_25

    .line 628
    .line 629
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 630
    .line 631
    add-int/lit8 v7, v7, 0x1

    .line 632
    .line 633
    iput v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 634
    .line 635
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 636
    .line 637
    if-lt v7, v8, :cond_24

    .line 638
    .line 639
    const/16 v8, 0x1a

    .line 640
    .line 641
    goto :goto_14

    .line 642
    :cond_24
    iget-object v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 643
    .line 644
    invoke-virtual {v8, v7}, Ljava/lang/String;->charAt(I)C

    .line 645
    .line 646
    .line 647
    move-result v8

    .line 648
    :goto_14
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 649
    .line 650
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 651
    .line 652
    goto/16 :goto_19

    .line 653
    .line 654
    :cond_25
    if-ne v8, v10, :cond_27

    .line 655
    .line 656
    iget v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 657
    .line 658
    add-int/lit8 v6, v6, 0x1

    .line 659
    .line 660
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 661
    .line 662
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 663
    .line 664
    if-lt v6, v7, :cond_26

    .line 665
    .line 666
    const/16 v8, 0x1a

    .line 667
    .line 668
    goto :goto_15

    .line 669
    :cond_26
    iget-object v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 670
    .line 671
    invoke-virtual {v7, v6}, Ljava/lang/String;->charAt(I)C

    .line 672
    .line 673
    .line 674
    move-result v8

    .line 675
    :goto_15
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 676
    .line 677
    iput v15, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 678
    .line 679
    goto/16 :goto_19

    .line 680
    .line 681
    :cond_27
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 682
    .line 683
    .line 684
    goto :goto_19

    .line 685
    :cond_28
    iget-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 686
    .line 687
    const/16 v13, 0x5b

    .line 688
    .line 689
    if-ne v8, v13, :cond_2a

    .line 690
    .line 691
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 692
    .line 693
    add-int/lit8 v8, v8, 0x1

    .line 694
    .line 695
    iput v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 696
    .line 697
    iget v13, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 698
    .line 699
    if-lt v8, v13, :cond_29

    .line 700
    .line 701
    const/16 v8, 0x1a

    .line 702
    .line 703
    goto :goto_16

    .line 704
    :cond_29
    iget-object v13, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 705
    .line 706
    invoke-virtual {v13, v8}, Ljava/lang/String;->charAt(I)C

    .line 707
    .line 708
    .line 709
    move-result v8

    .line 710
    :goto_16
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 711
    .line 712
    const/16 v8, 0xe

    .line 713
    .line 714
    iput v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 715
    .line 716
    goto :goto_18

    .line 717
    :cond_2a
    const/16 v13, 0x7b

    .line 718
    .line 719
    if-ne v8, v13, :cond_2c

    .line 720
    .line 721
    iget v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 722
    .line 723
    add-int/lit8 v8, v8, 0x1

    .line 724
    .line 725
    iput v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 726
    .line 727
    iget v13, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 728
    .line 729
    if-lt v8, v13, :cond_2b

    .line 730
    .line 731
    const/16 v8, 0x1a

    .line 732
    .line 733
    goto :goto_17

    .line 734
    :cond_2b
    iget-object v13, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 735
    .line 736
    invoke-virtual {v13, v8}, Ljava/lang/String;->charAt(I)C

    .line 737
    .line 738
    .line 739
    move-result v8

    .line 740
    :goto_17
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 741
    .line 742
    const/16 v8, 0xc

    .line 743
    .line 744
    iput v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 745
    .line 746
    goto :goto_18

    .line 747
    :cond_2c
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 748
    .line 749
    .line 750
    :goto_18
    iget-object v8, v12, Lcom/alibaba/fastjson/util/FieldInfo;->fieldType:Ljava/lang/reflect/Type;

    .line 751
    .line 752
    const/4 v13, 0x0

    .line 753
    invoke-virtual {v11, v0, v3, v8, v13}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->parseField(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 754
    .line 755
    .line 756
    const-string v8, "syntax error"

    .line 757
    .line 758
    if-ne v9, v10, :cond_2e

    .line 759
    .line 760
    :try_start_1
    iget v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 761
    .line 762
    if-ne v6, v15, :cond_2d

    .line 763
    .line 764
    goto :goto_19

    .line 765
    :cond_2d
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 766
    .line 767
    invoke-direct {v0, v8}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 768
    .line 769
    .line 770
    throw v0

    .line 771
    :cond_2e
    if-ne v9, v7, :cond_30

    .line 772
    .line 773
    iget v7, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 774
    .line 775
    if-ne v7, v6, :cond_2f

    .line 776
    .line 777
    goto :goto_19

    .line 778
    :cond_2f
    new-instance v0, Lcom/alibaba/fastjson/JSONException;

    .line 779
    .line 780
    invoke-direct {v0, v8}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 781
    .line 782
    .line 783
    throw v0
    :try_end_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    .line 784
    :cond_30
    :goto_19
    add-int/lit8 v5, v5, 0x1

    .line 785
    .line 786
    goto/16 :goto_0

    .line 787
    .line 788
    :goto_1a
    new-instance v2, Lcom/alibaba/fastjson/JSONException;

    .line 789
    .line 790
    new-instance v3, Ljava/lang/StringBuilder;

    .line 791
    .line 792
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 793
    .line 794
    .line 795
    const-string v4, "set "

    .line 796
    .line 797
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 798
    .line 799
    .line 800
    iget-object v4, v12, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    .line 801
    .line 802
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 803
    .line 804
    .line 805
    const-string v4, "error"

    .line 806
    .line 807
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 808
    .line 809
    .line 810
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 811
    .line 812
    .line 813
    move-result-object v3

    .line 814
    invoke-direct {v2, v3, v0}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 815
    .line 816
    .line 817
    throw v2

    .line 818
    :cond_31
    iget-char v0, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 819
    .line 820
    if-ne v0, v7, :cond_33

    .line 821
    .line 822
    iget v0, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 823
    .line 824
    add-int/lit8 v0, v0, 0x1

    .line 825
    .line 826
    iput v0, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->bp:I

    .line 827
    .line 828
    iget v4, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->len:I

    .line 829
    .line 830
    if-lt v0, v4, :cond_32

    .line 831
    .line 832
    const/16 v8, 0x1a

    .line 833
    .line 834
    goto :goto_1b

    .line 835
    :cond_32
    iget-object v4, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->text:Ljava/lang/String;

    .line 836
    .line 837
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 838
    .line 839
    .line 840
    move-result v8

    .line 841
    :goto_1b
    iput-char v8, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->ch:C

    .line 842
    .line 843
    iput v6, v2, Lcom/alibaba/fastjson/parser/JSONLexer;->token:I

    .line 844
    .line 845
    goto :goto_1c

    .line 846
    :cond_33
    invoke-virtual {v2}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextToken()V

    .line 847
    .line 848
    .line 849
    :goto_1c
    return-object v3
.end method

.method private parseField(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;)Z
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/alibaba/fastjson/parser/DefaultJSONParser;",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            "Ljava/lang/reflect/Type;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)Z"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v10, p2

    .line 6
    .line 7
    move-object/from16 v11, p3

    .line 8
    .line 9
    iget-object v12, v1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    .line 10
    .line 11
    invoke-virtual {v0, v10}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-direct {v0, v10}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatch(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    :cond_0
    sget-object v3, Lcom/alibaba/fastjson/parser/Feature;->SupportNonPublicField:Lcom/alibaba/fastjson/parser/Feature;

    .line 22
    .line 23
    iget v3, v3, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    .line 24
    .line 25
    const/4 v13, 0x0

    .line 26
    const/4 v14, 0x1

    .line 27
    if-nez v2, :cond_9

    .line 28
    .line 29
    iget-object v4, v1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    .line 30
    .line 31
    iget v4, v4, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 32
    .line 33
    and-int/2addr v4, v3

    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    .line 37
    .line 38
    iget v4, v4, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->parserFeatures:I

    .line 39
    .line 40
    and-int/2addr v3, v4

    .line 41
    if-eqz v3, :cond_9

    .line 42
    .line 43
    :cond_1
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->extraFieldDeserializers:Ljava/util/concurrent/ConcurrentMap;

    .line 44
    .line 45
    if-nez v3, :cond_7

    .line 46
    .line 47
    new-instance v3, Ljava/util/concurrent/ConcurrentHashMap;

    .line 48
    .line 49
    const/high16 v4, 0x3f400000    # 0.75f

    .line 50
    .line 51
    invoke-direct {v3, v14, v4, v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(IFI)V

    .line 52
    .line 53
    .line 54
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    .line 55
    .line 56
    :goto_0
    if-eqz v4, :cond_6

    .line 57
    .line 58
    const-class v5, Ljava/lang/Object;

    .line 59
    .line 60
    if-eq v4, v5, :cond_6

    .line 61
    .line 62
    invoke-virtual {v4}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    array-length v6, v5

    .line 67
    const/4 v7, 0x0

    .line 68
    :goto_1
    if-ge v7, v6, :cond_5

    .line 69
    .line 70
    aget-object v8, v5, v7

    .line 71
    .line 72
    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getName()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    invoke-virtual {v0, v9}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 77
    .line 78
    .line 79
    move-result-object v15

    .line 80
    if-eqz v15, :cond_2

    .line 81
    .line 82
    goto :goto_2

    .line 83
    :cond_2
    invoke-virtual {v8}, Ljava/lang/reflect/Field;->getModifiers()I

    .line 84
    .line 85
    .line 86
    move-result v15

    .line 87
    and-int/lit8 v16, v15, 0x10

    .line 88
    .line 89
    if-nez v16, :cond_4

    .line 90
    .line 91
    and-int/lit8 v15, v15, 0x8

    .line 92
    .line 93
    if-eqz v15, :cond_3

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_3
    invoke-virtual {v3, v9, v8}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    :cond_4
    :goto_2
    add-int/lit8 v7, v7, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_5
    invoke-virtual {v4}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object v4

    .line 106
    goto :goto_0

    .line 107
    :cond_6
    iput-object v3, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->extraFieldDeserializers:Ljava/util/concurrent/ConcurrentMap;

    .line 108
    .line 109
    :cond_7
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->extraFieldDeserializers:Ljava/util/concurrent/ConcurrentMap;

    .line 110
    .line 111
    invoke-interface {v3, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    if-eqz v3, :cond_9

    .line 116
    .line 117
    instance-of v2, v3, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 118
    .line 119
    if-eqz v2, :cond_8

    .line 120
    .line 121
    move-object v2, v3

    .line 122
    check-cast v2, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 123
    .line 124
    goto :goto_3

    .line 125
    :cond_8
    move-object v7, v3

    .line 126
    check-cast v7, Ljava/lang/reflect/Field;

    .line 127
    .line 128
    invoke-virtual {v7, v14}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 129
    .line 130
    .line 131
    new-instance v15, Lcom/alibaba/fastjson/util/FieldInfo;

    .line 132
    .line 133
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getDeclaringClass()Ljava/lang/Class;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getType()Ljava/lang/Class;

    .line 138
    .line 139
    .line 140
    move-result-object v5

    .line 141
    invoke-virtual {v7}, Ljava/lang/reflect/Field;->getGenericType()Ljava/lang/reflect/Type;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    const/4 v8, 0x0

    .line 146
    const/4 v9, 0x0

    .line 147
    move-object v2, v15

    .line 148
    move-object/from16 v3, p2

    .line 149
    .line 150
    invoke-direct/range {v2 .. v9}, Lcom/alibaba/fastjson/util/FieldInfo;-><init>(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Type;Ljava/lang/reflect/Field;II)V

    .line 151
    .line 152
    .line 153
    new-instance v2, Lcom/alibaba/fastjson/parser/DefaultFieldDeserializer;

    .line 154
    .line 155
    iget-object v3, v1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->config:Lcom/alibaba/fastjson/parser/ParserConfig;

    .line 156
    .line 157
    iget-object v4, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    .line 158
    .line 159
    invoke-direct {v2, v3, v4, v15}, Lcom/alibaba/fastjson/parser/DefaultFieldDeserializer;-><init>(Lcom/alibaba/fastjson/parser/ParserConfig;Ljava/lang/Class;Lcom/alibaba/fastjson/util/FieldInfo;)V

    .line 160
    .line 161
    .line 162
    iget-object v3, v0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->extraFieldDeserializers:Ljava/util/concurrent/ConcurrentMap;

    .line 163
    .line 164
    invoke-interface {v3, v10, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    :cond_9
    :goto_3
    if-nez v2, :cond_a

    .line 168
    .line 169
    invoke-virtual {v0, v1, v11, v10}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->parseExtra(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    return v13

    .line 173
    :cond_a
    const/16 v3, 0x3a

    .line 174
    .line 175
    invoke-virtual {v12, v3}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextTokenWithChar(C)V

    .line 176
    .line 177
    .line 178
    move-object/from16 v3, p4

    .line 179
    .line 180
    move-object/from16 v4, p5

    .line 181
    .line 182
    invoke-virtual {v2, v1, v11, v3, v4}, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->parseField(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/Object;Ljava/lang/reflect/Type;Ljava/util/Map;)V

    .line 183
    .line 184
    .line 185
    return v14
.end method

.method private smartMatch(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
    .locals 9

    .line 1
    invoke-static {p1}, Lcom/alibaba/fastjson/util/TypeUtils;->fnv_64_lower(Ljava/lang/String;)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-nez v2, :cond_1

    .line 9
    .line 10
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 11
    .line 12
    array-length v2, v2

    .line 13
    new-array v2, v2, [J

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    :goto_0
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 17
    .line 18
    array-length v6, v5

    .line 19
    if-ge v4, v6, :cond_0

    .line 20
    .line 21
    aget-object v5, v5, v4

    .line 22
    .line 23
    iget-object v5, v5, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 24
    .line 25
    iget-object v5, v5, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    .line 26
    .line 27
    invoke-static {v5}, Lcom/alibaba/fastjson/util/TypeUtils;->fnv_64_lower(Ljava/lang/String;)J

    .line 28
    .line 29
    .line 30
    move-result-wide v5

    .line 31
    aput-wide v5, v2, v4

    .line 32
    .line 33
    add-int/lit8 v4, v4, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {v2}, Ljava/util/Arrays;->sort([J)V

    .line 37
    .line 38
    .line 39
    iput-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 40
    .line 41
    :cond_1
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 42
    .line 43
    invoke-static {v2, v0, v1}, Ljava/util/Arrays;->binarySearch([JJ)I

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-gez v0, :cond_2

    .line 48
    .line 49
    const-string v1, "is"

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 56
    .line 57
    const/4 v0, 0x2

    .line 58
    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    invoke-static {p1}, Lcom/alibaba/fastjson/util/TypeUtils;->fnv_64_lower(Ljava/lang/String;)J

    .line 63
    .line 64
    .line 65
    move-result-wide v4

    .line 66
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 67
    .line 68
    invoke-static {p1, v4, v5}, Ljava/util/Arrays;->binarySearch([JJ)I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    const/4 v1, 0x0

    .line 74
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 75
    if-ltz v0, :cond_8

    .line 76
    .line 77
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArrayMapping:[I

    .line 78
    .line 79
    const/4 v4, -0x1

    .line 80
    if-nez v2, :cond_6

    .line 81
    .line 82
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 83
    .line 84
    array-length v2, v2

    .line 85
    new-array v2, v2, [I

    .line 86
    .line 87
    invoke-static {v2, v4}, Ljava/util/Arrays;->fill([II)V

    .line 88
    .line 89
    .line 90
    :goto_2
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 91
    .line 92
    array-length v6, v5

    .line 93
    if-ge v3, v6, :cond_5

    .line 94
    .line 95
    iget-object v6, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 96
    .line 97
    aget-object v5, v5, v3

    .line 98
    .line 99
    iget-object v5, v5, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 100
    .line 101
    iget-object v5, v5, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    .line 102
    .line 103
    invoke-static {v5}, Lcom/alibaba/fastjson/util/TypeUtils;->fnv_64_lower(Ljava/lang/String;)J

    .line 104
    .line 105
    .line 106
    move-result-wide v7

    .line 107
    invoke-static {v6, v7, v8}, Ljava/util/Arrays;->binarySearch([JJ)I

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-ltz v5, :cond_4

    .line 112
    .line 113
    aput v3, v2, v5

    .line 114
    .line 115
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_5
    iput-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArrayMapping:[I

    .line 119
    .line 120
    :cond_6
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArrayMapping:[I

    .line 121
    .line 122
    aget v0, v2, v0

    .line 123
    .line 124
    if-eq v0, v4, :cond_8

    .line 125
    .line 126
    iget-object v2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 127
    .line 128
    aget-object v0, v2, v0

    .line 129
    .line 130
    iget-object v2, v0, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 131
    .line 132
    iget-object v2, v2, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 137
    .line 138
    if-eq v2, v1, :cond_7

    .line 139
    .line 140
    const-class v1, Ljava/lang/Boolean;

    .line 141
    .line 142
    if-eq v2, v1, :cond_7

    .line 143
    .line 144
    goto :goto_3

    .line 145
    :cond_7
    move-object p1, v0

    .line 146
    :cond_8
    :goto_3
    return-object p1
.end method


# virtual methods
.method public createInstance(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;
    .locals 6

    .line 1
    instance-of v0, p2, Ljava/lang/Class;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->isInterface()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 3
    check-cast p2, Ljava/lang/Class;

    .line 4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getContextClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    .line 5
    iget-object p1, p1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    iget p1, p1, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    sget-object v3, Lcom/alibaba/fastjson/parser/Feature;->OrderedField:Lcom/alibaba/fastjson/parser/Feature;

    iget v3, v3, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    and-int/2addr p1, v3

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 6
    :goto_0
    new-instance v3, Lcom/alibaba/fastjson/JSONObject;

    invoke-direct {v3, p1}, Lcom/alibaba/fastjson/JSONObject;-><init>(Z)V

    .line 7
    new-array p1, v1, [Ljava/lang/Class;

    aput-object p2, p1, v2

    invoke-static {v0, p1, v3}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    .line 8
    :cond_1
    iget-object p2, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v0, p2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->defaultConstructor:Ljava/lang/reflect/Constructor;

    const/4 v3, 0x0

    if-nez v0, :cond_2

    iget-object v4, p2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->factoryMethod:Ljava/lang/reflect/Method;

    if-nez v4, :cond_2

    return-object v3

    .line 9
    :cond_2
    iget-object v4, p2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->factoryMethod:Ljava/lang/reflect/Method;

    if-eqz v4, :cond_3

    iget v5, p2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->defaultConstructorParameterSize:I

    if-lez v5, :cond_3

    return-object v3

    .line 10
    :cond_3
    :try_start_0
    iget p2, p2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->defaultConstructorParameterSize:I

    if-nez p2, :cond_5

    if-eqz v0, :cond_4

    .line 11
    new-array p2, v2, [Ljava/lang/Object;

    invoke-virtual {v0, p2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_3

    .line 12
    :cond_4
    new-array p2, v2, [Ljava/lang/Object;

    invoke-virtual {v4, v3, p2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_1

    .line 13
    :cond_5
    new-array p2, v1, [Ljava/lang/Object;

    iget-object v3, p1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->contex:Lcom/alibaba/fastjson/parser/ParseContext;

    iget-object v3, v3, Lcom/alibaba/fastjson/parser/ParseContext;->object:Ljava/lang/Object;

    aput-object v3, p2, v2

    invoke-virtual {v0, p2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    :goto_1
    if-eqz p1, :cond_7

    .line 14
    iget-object p1, p1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    iget p1, p1, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    sget-object v0, Lcom/alibaba/fastjson/parser/Feature;->InitStringFieldAsEmpty:Lcom/alibaba/fastjson/parser/Feature;

    iget v0, v0, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    and-int/2addr p1, v0

    if-eqz p1, :cond_7

    .line 15
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object p1, p1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->fields:[Lcom/alibaba/fastjson/util/FieldInfo;

    array-length v0, p1

    :goto_2
    if-ge v2, v0, :cond_7

    aget-object v3, p1, v2

    .line 16
    iget-object v4, v3, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    if-ne v4, v5, :cond_6

    .line 17
    const-string v4, ""

    invoke-virtual {v3, p2, v4}, Lcom/alibaba/fastjson/util/FieldInfo;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_6
    add-int/2addr v2, v1

    goto :goto_2

    :cond_7
    return-object p2

    .line 18
    :goto_3
    new-instance p2, Lcom/alibaba/fastjson/JSONException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "create instance error, class "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0, p1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

.method public createInstance(Ljava/util/Map;Lcom/alibaba/fastjson/parser/ParserConfig;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/alibaba/fastjson/parser/ParserConfig;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/IllegalAccessException;,
            Ljava/lang/IllegalArgumentException;,
            Ljava/lang/reflect/InvocationTargetException;
        }
    .end annotation

    const/4 v0, 0x1

    .line 19
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v2, v1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->creatorConstructor:Ljava/lang/reflect/Constructor;

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-nez v2, :cond_18

    .line 20
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    invoke-virtual {p0, v4, v1}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->createInstance(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;)Ljava/lang/Object;

    move-result-object v1

    .line 21
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    .line 22
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p0, v5}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    move-result-object v5

    if-nez v5, :cond_0

    goto :goto_0

    .line 23
    :cond_0
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_8

    .line 24
    iget-object v6, v5, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    iget-object v6, v6, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;

    .line 25
    sget-object v7, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_1

    .line 26
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    .line 27
    :cond_1
    sget-object v7, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_2

    const-wide/16 v6, 0x0

    .line 28
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    goto :goto_1

    .line 29
    :cond_2
    sget-object v7, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_3

    .line 30
    invoke-static {v3}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v2

    goto :goto_1

    .line 31
    :cond_3
    sget-object v7, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_4

    .line 32
    invoke-static {v3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v2

    goto :goto_1

    .line 33
    :cond_4
    sget-object v7, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_5

    const/4 v2, 0x0

    .line 34
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    goto :goto_1

    .line 35
    :cond_5
    sget-object v7, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_6

    const-wide/16 v6, 0x0

    .line 36
    invoke-static {v6, v7}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    goto :goto_1

    .line 37
    :cond_6
    sget-object v7, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_7

    const/16 v2, 0x30

    .line 38
    invoke-static {v2}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v2

    goto :goto_1

    .line 39
    :cond_7
    sget-object v7, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-ne v6, v7, :cond_8

    .line 40
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 41
    :cond_8
    :goto_1
    iget-object v6, v5, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    iget-object v7, v6, Lcom/alibaba/fastjson/util/FieldInfo;->method:Ljava/lang/reflect/Method;

    if-eqz v7, :cond_9

    .line 42
    invoke-virtual {v7}, Ljava/lang/reflect/Method;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    move-result-object v5

    aget-object v5, v5, v3

    .line 43
    invoke-static {v2, v5, p2}, Lcom/alibaba/fastjson/util/TypeUtils;->cast(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/alibaba/fastjson/parser/ParserConfig;)Ljava/lang/Object;

    move-result-object v2

    .line 44
    new-array v5, v0, [Ljava/lang/Object;

    aput-object v2, v5, v3

    invoke-virtual {v7, v1, v5}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_0

    .line 45
    :cond_9
    iget-object v7, v6, Lcom/alibaba/fastjson/util/FieldInfo;->field:Ljava/lang/reflect/Field;

    .line 46
    iget-object v6, v6, Lcom/alibaba/fastjson/util/FieldInfo;->fieldType:Ljava/lang/reflect/Type;

    .line 47
    sget-object v8, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    if-ne v6, v8, :cond_b

    .line 48
    sget-object v8, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    if-ne v2, v8, :cond_a

    .line 49
    invoke-virtual {v7, v1, v3}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V

    goto/16 :goto_0

    .line 50
    :cond_a
    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    if-ne v2, v8, :cond_14

    .line 51
    invoke-virtual {v7, v1, v0}, Ljava/lang/reflect/Field;->setBoolean(Ljava/lang/Object;Z)V

    goto/16 :goto_0

    .line 52
    :cond_b
    sget-object v8, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    if-ne v6, v8, :cond_c

    .line 53
    instance-of v8, v2, Ljava/lang/Number;

    if-eqz v8, :cond_14

    .line 54
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    invoke-virtual {v7, v1, v2}, Ljava/lang/reflect/Field;->setInt(Ljava/lang/Object;I)V

    goto/16 :goto_0

    .line 55
    :cond_c
    sget-object v8, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    if-ne v6, v8, :cond_d

    .line 56
    instance-of v8, v2, Ljava/lang/Number;

    if-eqz v8, :cond_14

    .line 57
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    invoke-virtual {v7, v1, v5, v6}, Ljava/lang/reflect/Field;->setLong(Ljava/lang/Object;J)V

    goto/16 :goto_0

    .line 58
    :cond_d
    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    const/16 v9, 0xa

    if-ne v6, v8, :cond_10

    .line 59
    instance-of v8, v2, Ljava/lang/Number;

    if-eqz v8, :cond_e

    .line 60
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v7, v1, v2}, Ljava/lang/reflect/Field;->setFloat(Ljava/lang/Object;F)V

    goto/16 :goto_0

    .line 61
    :cond_e
    instance-of v8, v2, Ljava/lang/String;

    if-eqz v8, :cond_14

    .line 62
    check-cast v2, Ljava/lang/String;

    .line 63
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    if-gt v5, v9, :cond_f

    .line 64
    invoke-static {v2}, Lcom/alibaba/fastjson/util/TypeUtils;->parseFloat(Ljava/lang/String;)F

    move-result v2

    goto :goto_2

    .line 65
    :cond_f
    invoke-static {v2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v2

    .line 66
    :goto_2
    invoke-virtual {v7, v1, v2}, Ljava/lang/reflect/Field;->setFloat(Ljava/lang/Object;F)V

    goto/16 :goto_0

    .line 67
    :cond_10
    sget-object v8, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    if-ne v6, v8, :cond_13

    .line 68
    instance-of v8, v2, Ljava/lang/Number;

    if-eqz v8, :cond_11

    .line 69
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v5

    invoke-virtual {v7, v1, v5, v6}, Ljava/lang/reflect/Field;->setDouble(Ljava/lang/Object;D)V

    goto/16 :goto_0

    .line 70
    :cond_11
    instance-of v8, v2, Ljava/lang/String;

    if-eqz v8, :cond_14

    .line 71
    check-cast v2, Ljava/lang/String;

    .line 72
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v5

    if-gt v5, v9, :cond_12

    .line 73
    invoke-static {v2}, Lcom/alibaba/fastjson/util/TypeUtils;->parseDouble(Ljava/lang/String;)D

    move-result-wide v5

    goto :goto_3

    .line 74
    :cond_12
    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v5

    .line 75
    :goto_3
    invoke-virtual {v7, v1, v5, v6}, Ljava/lang/reflect/Field;->setDouble(Ljava/lang/Object;D)V

    goto/16 :goto_0

    :cond_13
    if-eqz v2, :cond_14

    .line 76
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    if-ne v6, v8, :cond_14

    .line 77
    invoke-virtual {v7, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    .line 78
    :cond_14
    iget-object v5, v5, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    iget-object v5, v5, Lcom/alibaba/fastjson/util/FieldInfo;->format:Ljava/lang/String;

    if-eqz v5, :cond_15

    .line 79
    const-class v8, Ljava/util/Date;

    if-ne v6, v8, :cond_15

    instance-of v8, v2, Ljava/lang/String;

    if-eqz v8, :cond_15

    .line 80
    :try_start_0
    new-instance v6, Ljava/text/SimpleDateFormat;

    invoke-direct {v6, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v6, v2}, Ljava/text/DateFormat;->parse(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v2
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_4

    :catch_0
    move-object v2, v4

    goto :goto_4

    .line 81
    :cond_15
    instance-of v5, v6, Ljava/lang/reflect/ParameterizedType;

    if-eqz v5, :cond_16

    .line 82
    check-cast v6, Ljava/lang/reflect/ParameterizedType;

    invoke-static {v2, v6, p2}, Lcom/alibaba/fastjson/util/TypeUtils;->cast(Ljava/lang/Object;Ljava/lang/reflect/ParameterizedType;Lcom/alibaba/fastjson/parser/ParserConfig;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_4

    .line 83
    :cond_16
    invoke-static {v2, v6, p2}, Lcom/alibaba/fastjson/util/TypeUtils;->cast(Ljava/lang/Object;Ljava/lang/reflect/Type;Lcom/alibaba/fastjson/parser/ParserConfig;)Ljava/lang/Object;

    move-result-object v2

    .line 84
    :goto_4
    invoke-virtual {v7, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    goto/16 :goto_0

    :cond_17
    return-object v1

    .line 85
    :cond_18
    iget-object p2, v1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->fields:[Lcom/alibaba/fastjson/util/FieldInfo;

    .line 86
    array-length v1, p2

    .line 87
    new-array v2, v1, [Ljava/lang/Object;

    :goto_5
    if-ge v3, v1, :cond_1a

    .line 88
    aget-object v5, p2, v3

    .line 89
    iget-object v6, v5, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    invoke-interface {p1, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_19

    .line 90
    iget-object v5, v5, Lcom/alibaba/fastjson/util/FieldInfo;->fieldClass:Ljava/lang/Class;

    invoke-static {v5}, Lcom/alibaba/fastjson/util/TypeUtils;->defaultValue(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    .line 91
    :cond_19
    aput-object v6, v2, v3

    add-int/2addr v3, v0

    goto :goto_5

    .line 92
    :cond_1a
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object p1, p1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->creatorConstructor:Ljava/lang/reflect/Constructor;

    if-eqz p1, :cond_1b

    .line 93
    :try_start_1
    invoke-virtual {p1, v2}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_6

    :catch_1
    move-exception p1

    .line 94
    new-instance p2, Lcom/alibaba/fastjson/JSONException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "create instance error, "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    iget-object v1, v1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->creatorConstructor:Ljava/lang/reflect/Constructor;

    .line 95
    invoke-virtual {v1}, Ljava/lang/reflect/Constructor;->toGenericString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0, p1}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :cond_1b
    :goto_6
    return-object v4
.end method

.method public deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/alibaba/fastjson/parser/DefaultJSONParser;",
            "Ljava/lang/reflect/Type;",
            "Ljava/lang/Object;",
            ")TT;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->deserialze(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public getFieldDeserializer(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    .line 6
    .line 7
    iget-boolean v1, v1, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->ordered:Z

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    :goto_0
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 13
    .line 14
    array-length v3, v1

    .line 15
    if-ge v2, v3, :cond_2

    .line 16
    .line 17
    aget-object v1, v1, v2

    .line 18
    .line 19
    iget-object v3, v1, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 20
    .line 21
    iget-object v3, v3, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v3, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 24
    .line 25
    .line 26
    move-result v3

    .line 27
    if-eqz v3, :cond_1

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    return-object v0

    .line 34
    :cond_3
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 35
    .line 36
    array-length v0, v0

    .line 37
    add-int/lit8 v0, v0, -0x1

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    :goto_1
    if-gt v1, v0, :cond_6

    .line 41
    .line 42
    add-int v3, v1, v0

    .line 43
    .line 44
    ushr-int/lit8 v3, v3, 0x1

    .line 45
    .line 46
    iget-object v4, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 47
    .line 48
    aget-object v4, v4, v3

    .line 49
    .line 50
    iget-object v4, v4, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 51
    .line 52
    iget-object v4, v4, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    .line 53
    .line 54
    invoke-virtual {v4, p1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 55
    .line 56
    .line 57
    move-result v4

    .line 58
    if-gez v4, :cond_4

    .line 59
    .line 60
    add-int/lit8 v1, v3, 0x1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_4
    if-lez v4, :cond_5

    .line 64
    .line 65
    add-int/lit8 v3, v3, -0x1

    .line 66
    .line 67
    move v0, v3

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 70
    .line 71
    aget-object p1, p1, v3

    .line 72
    .line 73
    return-object p1

    .line 74
    :cond_6
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->alterNameFieldDeserializers:Ljava/util/Map;

    .line 75
    .line 76
    if-eqz v0, :cond_7

    .line 77
    .line 78
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    check-cast p1, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 83
    .line 84
    return-object p1

    .line 85
    :cond_7
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 86
    .line 87
    if-nez v0, :cond_9

    .line 88
    .line 89
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 90
    .line 91
    array-length v0, v0

    .line 92
    new-array v0, v0, [J

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    :goto_2
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 96
    .line 97
    array-length v4, v3

    .line 98
    if-ge v1, v4, :cond_8

    .line 99
    .line 100
    aget-object v3, v3, v1

    .line 101
    .line 102
    iget-object v3, v3, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 103
    .line 104
    iget-object v3, v3, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    .line 105
    .line 106
    invoke-static {v3}, Lcom/alibaba/fastjson/util/TypeUtils;->fnv_64_lower(Ljava/lang/String;)J

    .line 107
    .line 108
    .line 109
    move-result-wide v3

    .line 110
    aput-wide v3, v0, v1

    .line 111
    .line 112
    add-int/lit8 v1, v1, 0x1

    .line 113
    .line 114
    goto :goto_2

    .line 115
    :cond_8
    invoke-static {v0}, Ljava/util/Arrays;->sort([J)V

    .line 116
    .line 117
    .line 118
    iput-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 119
    .line 120
    :cond_9
    invoke-static {p1}, Lcom/alibaba/fastjson/util/TypeUtils;->fnv_64_lower(Ljava/lang/String;)J

    .line 121
    .line 122
    .line 123
    move-result-wide v0

    .line 124
    iget-object v3, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 125
    .line 126
    invoke-static {v3, v0, v1}, Ljava/util/Arrays;->binarySearch([JJ)I

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-ltz v0, :cond_d

    .line 131
    .line 132
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArrayMapping:[I

    .line 133
    .line 134
    const/4 v3, -0x1

    .line 135
    if-nez v1, :cond_c

    .line 136
    .line 137
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 138
    .line 139
    array-length v1, v1

    .line 140
    new-array v1, v1, [I

    .line 141
    .line 142
    invoke-static {v1, v3}, Ljava/util/Arrays;->fill([II)V

    .line 143
    .line 144
    .line 145
    :goto_3
    iget-object v4, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 146
    .line 147
    array-length v5, v4

    .line 148
    if-ge v2, v5, :cond_b

    .line 149
    .line 150
    iget-object v5, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArray:[J

    .line 151
    .line 152
    aget-object v4, v4, v2

    .line 153
    .line 154
    iget-object v4, v4, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 155
    .line 156
    iget-object v4, v4, Lcom/alibaba/fastjson/util/FieldInfo;->name:Ljava/lang/String;

    .line 157
    .line 158
    invoke-static {v4}, Lcom/alibaba/fastjson/util/TypeUtils;->fnv_64_lower(Ljava/lang/String;)J

    .line 159
    .line 160
    .line 161
    move-result-wide v6

    .line 162
    invoke-static {v5, v6, v7}, Ljava/util/Arrays;->binarySearch([JJ)I

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    if-ltz v4, :cond_a

    .line 167
    .line 168
    aput v2, v1, v4

    .line 169
    .line 170
    :cond_a
    add-int/lit8 v2, v2, 0x1

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :cond_b
    iput-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArrayMapping:[I

    .line 174
    .line 175
    :cond_c
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatchHashArrayMapping:[I

    .line 176
    .line 177
    aget v0, v1, v0

    .line 178
    .line 179
    if-eq v0, v3, :cond_d

    .line 180
    .line 181
    iget-object p1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 182
    .line 183
    aget-object p1, p1, v0

    .line 184
    .line 185
    return-object p1

    .line 186
    :cond_d
    invoke-direct {p0, p1}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->smartMatch(Ljava/lang/String;)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    return-object p1
.end method

.method public getFieldDeserializerByHash(J)Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->sortedFieldDeserializers:[Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;

    .line 3
    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_1

    .line 6
    .line 7
    aget-object v1, v1, v0

    .line 8
    .line 9
    iget-object v2, v1, Lcom/alibaba/fastjson/parser/deserializer/FieldDeserializer;->fieldInfo:Lcom/alibaba/fastjson/util/FieldInfo;

    .line 10
    .line 11
    iget-wide v2, v2, Lcom/alibaba/fastjson/util/FieldInfo;->nameHashCode:J

    .line 12
    .line 13
    cmp-long v4, v2, p1

    .line 14
    .line 15
    if-nez v4, :cond_0

    .line 16
    .line 17
    return-object v1

    .line 18
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 p1, 0x0

    .line 22
    return-object p1
.end method

.method public getSeeAlso(Lcom/alibaba/fastjson/parser/ParserConfig;Lcom/alibaba/fastjson/parser/JavaBeanInfo;Ljava/lang/String;)Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;
    .locals 6

    .line 1
    iget-object p2, p2, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->jsonType:Lcom/alibaba/fastjson/annotation/JSONType;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    if-nez p2, :cond_0

    .line 5
    .line 6
    return-object v0

    .line 7
    :cond_0
    invoke-interface {p2}, Lcom/alibaba/fastjson/annotation/JSONType;->seeAlso()[Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    array-length v1, p2

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_3

    .line 14
    .line 15
    aget-object v3, p2, v2

    .line 16
    .line 17
    invoke-virtual {p1, v3}, Lcom/alibaba/fastjson/parser/ParserConfig;->getDeserializer(Ljava/lang/reflect/Type;)Lcom/alibaba/fastjson/parser/deserializer/ObjectDeserializer;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    instance-of v4, v3, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;

    .line 22
    .line 23
    if-eqz v4, :cond_2

    .line 24
    .line 25
    check-cast v3, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;

    .line 26
    .line 27
    iget-object v4, v3, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->beanInfo:Lcom/alibaba/fastjson/parser/JavaBeanInfo;

    .line 28
    .line 29
    iget-object v5, v4, Lcom/alibaba/fastjson/parser/JavaBeanInfo;->typeName:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v5, p3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v5

    .line 35
    if-eqz v5, :cond_1

    .line 36
    .line 37
    return-object v3

    .line 38
    :cond_1
    invoke-virtual {p0, p1, v4, p3}, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->getSeeAlso(Lcom/alibaba/fastjson/parser/ParserConfig;Lcom/alibaba/fastjson/parser/JavaBeanInfo;Ljava/lang/String;)Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    if-eqz v3, :cond_2

    .line 43
    .line 44
    return-object v3

    .line 45
    :cond_2
    add-int/lit8 v2, v2, 0x1

    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_3
    return-object v0
.end method

.method public parseExtra(Lcom/alibaba/fastjson/parser/DefaultJSONParser;Ljava/lang/Object;Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->lexer:Lcom/alibaba/fastjson/parser/JSONLexer;

    .line 2
    .line 3
    iget v1, v0, Lcom/alibaba/fastjson/parser/JSONLexer;->features:I

    .line 4
    .line 5
    sget-object v2, Lcom/alibaba/fastjson/parser/Feature;->IgnoreNotMatch:Lcom/alibaba/fastjson/parser/Feature;

    .line 6
    .line 7
    iget v2, v2, Lcom/alibaba/fastjson/parser/Feature;->mask:I

    .line 8
    .line 9
    and-int/2addr v1, v2

    .line 10
    if-eqz v1, :cond_4

    .line 11
    .line 12
    const/16 v1, 0x3a

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/alibaba/fastjson/parser/JSONLexer;->nextTokenWithChar(C)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->extraTypeProviders:Ljava/util/List;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-eqz v2, :cond_0

    .line 31
    .line 32
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Lcom/alibaba/fastjson/parser/deserializer/ExtraTypeProvider;

    .line 37
    .line 38
    invoke-interface {v1, p2, p3}, Lcom/alibaba/fastjson/parser/deserializer/ExtraTypeProvider;->getExtraType(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/reflect/Type;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    if-nez v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {p1}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->parse()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {p1, v1}, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->parseObject(Ljava/lang/reflect/Type;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    :goto_1
    instance-of v1, p2, Lcom/alibaba/fastjson/parser/deserializer/ExtraProcessable;

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    check-cast p2, Lcom/alibaba/fastjson/parser/deserializer/ExtraProcessable;

    .line 59
    .line 60
    invoke-interface {p2, p3, v0}, Lcom/alibaba/fastjson/parser/deserializer/ExtraProcessable;->processExtra(Ljava/lang/String;Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_2
    iget-object p1, p1, Lcom/alibaba/fastjson/parser/DefaultJSONParser;->extraProcessors:Ljava/util/List;

    .line 65
    .line 66
    if-eqz p1, :cond_3

    .line 67
    .line 68
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 79
    .line 80
    .line 81
    move-result-object v1

    .line 82
    check-cast v1, Lcom/alibaba/fastjson/parser/deserializer/ExtraProcessor;

    .line 83
    .line 84
    invoke-interface {v1, p2, p3, v0}, Lcom/alibaba/fastjson/parser/deserializer/ExtraProcessor;->processExtra(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    return-void

    .line 89
    :cond_4
    new-instance p1, Lcom/alibaba/fastjson/JSONException;

    .line 90
    .line 91
    new-instance p2, Ljava/lang/StringBuilder;

    .line 92
    .line 93
    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    .line 94
    .line 95
    .line 96
    const-string v0, "setter not found, class "

    .line 97
    .line 98
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    .line 100
    .line 101
    iget-object v0, p0, Lcom/alibaba/fastjson/parser/JavaBeanDeserializer;->clazz:Ljava/lang/Class;

    .line 102
    .line 103
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 108
    .line 109
    .line 110
    const-string v0, ", property "

    .line 111
    .line 112
    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    .line 114
    .line 115
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    .line 117
    .line 118
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    invoke-direct {p1, p2}, Lcom/alibaba/fastjson/JSONException;-><init>(Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    throw p1
.end method
