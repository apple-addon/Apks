.class Lorg/bytedeco/javacpp/tools/DeclarationList;
.super Ljava/util/ArrayList;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/ArrayList<",
        "Lorg/bytedeco/javacpp/tools/Declaration;",
        ">;"
    }
.end annotation


# instance fields
.field context:Lorg/bytedeco/javacpp/tools/Context;

.field infoIterator:Ljava/util/ListIterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ListIterator<",
            "Lorg/bytedeco/javacpp/tools/Info;",
            ">;"
        }
    .end annotation
.end field

.field infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

.field inherited:Lorg/bytedeco/javacpp/tools/DeclarationList;

.field spacing:Ljava/lang/String;

.field templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 3
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->context:Lorg/bytedeco/javacpp/tools/Context;

    .line 4
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    .line 5
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoIterator:Ljava/util/ListIterator;

    .line 6
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->spacing:Ljava/lang/String;

    .line 7
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->inherited:Lorg/bytedeco/javacpp/tools/DeclarationList;

    return-void
.end method

.method public constructor <init>(Lorg/bytedeco/javacpp/tools/DeclarationList;)V
    .locals 1

    .line 8
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    .line 10
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->context:Lorg/bytedeco/javacpp/tools/Context;

    .line 11
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    .line 12
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoIterator:Ljava/util/ListIterator;

    .line 13
    iput-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->spacing:Ljava/lang/String;

    .line 14
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->inherited:Lorg/bytedeco/javacpp/tools/DeclarationList;

    return-void
.end method


# virtual methods
.method public bridge synthetic add(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lorg/bytedeco/javacpp/tools/Declaration;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/DeclarationList;->add(Lorg/bytedeco/javacpp/tools/Declaration;)Z

    move-result p0

    return p0
.end method

.method public add(Lorg/bytedeco/javacpp/tools/Declaration;)Z
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lorg/bytedeco/javacpp/tools/DeclarationList;->add(Lorg/bytedeco/javacpp/tools/Declaration;Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public add(Lorg/bytedeco/javacpp/tools/Declaration;Ljava/lang/String;)Z
    .locals 9

    .line 3
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Lorg/bytedeco/javacpp/tools/TemplateMap;->empty()Z

    move-result v0

    if-eqz v0, :cond_c

    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Declaration;->custom:Z

    if-nez v0, :cond_c

    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Declaration;->type:Lorg/bytedeco/javacpp/tools/Type;

    if-nez v0, :cond_0

    iget-object v4, p1, Lorg/bytedeco/javacpp/tools/Declaration;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    if-eqz v4, :cond_c

    .line 4
    :cond_0
    iget-object v4, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoIterator:Ljava/util/ListIterator;

    if-nez v4, :cond_b

    .line 5
    iget-object v4, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->templateMap:Lorg/bytedeco/javacpp/tools/TemplateMap;

    iput-object v0, v4, Lorg/bytedeco/javacpp/tools/TemplateMap;->type:Lorg/bytedeco/javacpp/tools/Type;

    .line 6
    iget-object v5, p1, Lorg/bytedeco/javacpp/tools/Declaration;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    iput-object v5, v4, Lorg/bytedeco/javacpp/tools/TemplateMap;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    if-eqz v5, :cond_2

    .line 7
    iget-object v0, v5, Lorg/bytedeco/javacpp/tools/Declarator;->type:Lorg/bytedeco/javacpp/tools/Type;

    iget-boolean v0, v0, Lorg/bytedeco/javacpp/tools/Type;->constructor:Z

    if-eqz v0, :cond_1

    iget-object v0, v5, Lorg/bytedeco/javacpp/tools/Declarator;->cppName:Ljava/lang/String;

    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Parser;->constructorName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    iget-object v0, v5, Lorg/bytedeco/javacpp/tools/Declarator;->cppName:Ljava/lang/String;

    goto :goto_0

    :cond_2
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    :goto_0
    filled-new-array {p2, v0}, [Ljava/lang/String;

    move-result-object p2

    move v0, v2

    :goto_1
    const/4 v4, 0x2

    if-ge v0, v4, :cond_b

    aget-object v4, p2, v0

    if-nez v4, :cond_3

    goto :goto_4

    .line 8
    :cond_3
    iget-object v5, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    invoke-virtual {v5, v4}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v4

    .line 9
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    move v6, v2

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lorg/bytedeco/javacpp/tools/Info;

    .line 10
    iget-object v8, v7, Lorg/bytedeco/javacpp/tools/Info;->javaNames:[Ljava/lang/String;

    if-eqz v8, :cond_4

    array-length v8, v8

    if-gtz v8, :cond_5

    :cond_4
    iget-boolean v7, v7, Lorg/bytedeco/javacpp/tools/Info;->define:Z

    if-eqz v7, :cond_6

    :cond_5
    move v7, v3

    goto :goto_3

    :cond_6
    move v7, v2

    :goto_3
    or-int/2addr v6, v7

    goto :goto_2

    .line 11
    :cond_7
    iget-boolean v5, p1, Lorg/bytedeco/javacpp/tools/Declaration;->function:Z

    if-eqz v5, :cond_9

    if-eqz v6, :cond_8

    goto :goto_5

    :cond_8
    :goto_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 12
    :cond_9
    :goto_5
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result p2

    if-lez p2, :cond_a

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {p2}, Ljava/util/ArrayList;->listIterator()Ljava/util/ListIterator;

    move-result-object v1

    :cond_a
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoIterator:Ljava/util/ListIterator;

    :cond_b
    :goto_6
    move p2, v2

    goto/16 :goto_9

    .line 13
    :cond_c
    iget-object p2, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    if-eqz p2, :cond_13

    iget-boolean v0, p1, Lorg/bytedeco/javacpp/tools/Declaration;->incomplete:Z

    if-nez v0, :cond_13

    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Declaration;->type:Lorg/bytedeco/javacpp/tools/Type;

    if-eqz v0, :cond_13

    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    if-eqz v0, :cond_13

    .line 14
    iget-object v4, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoIterator:Ljava/util/ListIterator;

    if-nez v4, :cond_13

    .line 15
    invoke-virtual {p2, v0}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object p2

    .line 16
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "const "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v5, p1, Lorg/bytedeco/javacpp/tools/Declaration;->type:Lorg/bytedeco/javacpp/tools/Type;

    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Lorg/bytedeco/javacpp/tools/InfoMap;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    if-eqz p2, :cond_11

    if-eqz v0, :cond_11

    .line 17
    invoke-interface {p2, v0}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_11

    .line 18
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_d
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const-string v6, " "

    if-eqz v5, :cond_e

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/bytedeco/javacpp/tools/Info;

    .line 19
    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    if-eqz v5, :cond_d

    array-length v7, v5

    if-lez v7, :cond_d

    .line 20
    aget-object v4, v5, v2

    invoke-virtual {v4, v6}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v5

    add-int/2addr v5, v3

    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_7

    :cond_e
    move-object v4, v1

    .line 21
    :goto_7
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_10

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lorg/bytedeco/javacpp/tools/Info;

    .line 22
    iget-object v7, v7, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    if-eqz v7, :cond_f

    array-length v8, v7

    if-lez v8, :cond_f

    .line 23
    aget-object v5, v7, v2

    invoke-virtual {v5, v6}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v6

    add-int/2addr v6, v3

    invoke-virtual {v5, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    goto :goto_8

    :cond_10
    move-object v5, v1

    goto :goto_8

    :cond_11
    move-object v4, v1

    move-object v5, v4

    :goto_8
    if-eqz v5, :cond_13

    if-eqz v4, :cond_13

    .line 24
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_13

    .line 25
    invoke-interface {p2, v0}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 26
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_12

    invoke-interface {p2}, Ljava/util/List;->listIterator()Ljava/util/ListIterator;

    move-result-object v1

    :cond_12
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoIterator:Ljava/util/ListIterator;

    goto/16 :goto_6

    :cond_13
    move p2, v3

    .line 27
    :goto_9
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    if-eqz v0, :cond_16

    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Declaration;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    if-eqz v1, :cond_16

    iget-object v1, v1, Lorg/bytedeco/javacpp/tools/Declarator;->type:Lorg/bytedeco/javacpp/tools/Type;

    if-eqz v1, :cond_16

    .line 28
    iget-object v1, v1, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lorg/bytedeco/javacpp/tools/InfoMap;->getFirst(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    move-result-object v0

    if-eqz v0, :cond_14

    .line 29
    iget-boolean v1, v0, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    if-eqz v1, :cond_14

    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    if-nez v1, :cond_14

    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    if-nez v0, :cond_14

    :goto_a
    move p2, v2

    goto :goto_c

    .line 30
    :cond_14
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Declaration;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Declarator;->parameters:Lorg/bytedeco/javacpp/tools/Parameters;

    if-eqz v0, :cond_16

    .line 31
    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Parameters;->declarators:[Lorg/bytedeco/javacpp/tools/Declarator;

    array-length v1, v0

    move v4, v2

    :goto_b
    if-ge v4, v1, :cond_16

    aget-object v5, v0, v4

    if-eqz v5, :cond_15

    .line 32
    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Declarator;->type:Lorg/bytedeco/javacpp/tools/Type;

    if-eqz v5, :cond_15

    .line 33
    iget-object v6, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->infoMap:Lorg/bytedeco/javacpp/tools/InfoMap;

    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Type;->cppName:Ljava/lang/String;

    invoke-virtual {v6, v5}, Lorg/bytedeco/javacpp/tools/InfoMap;->getFirst(Ljava/lang/String;)Lorg/bytedeco/javacpp/tools/Info;

    move-result-object v5

    if-eqz v5, :cond_15

    .line 34
    iget-boolean v6, v5, Lorg/bytedeco/javacpp/tools/Info;->skip:Z

    if-eqz v6, :cond_15

    iget-object v6, v5, Lorg/bytedeco/javacpp/tools/Info;->valueTypes:[Ljava/lang/String;

    if-nez v6, :cond_15

    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Info;->pointerTypes:[Ljava/lang/String;

    if-nez v5, :cond_15

    goto :goto_a

    :cond_15
    add-int/lit8 v4, v4, 0x1

    goto :goto_b

    .line 35
    :cond_16
    :goto_c
    iget-object v0, p1, Lorg/bytedeco/javacpp/tools/Declaration;->type:Lorg/bytedeco/javacpp/tools/Type;

    if-eqz v0, :cond_17

    iget-object v0, v0, Lorg/bytedeco/javacpp/tools/Type;->javaName:Ljava/lang/String;

    const-string v1, "Pointer"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    move p2, v2

    :cond_17
    if-nez p2, :cond_18

    return v2

    .line 36
    :cond_18
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 37
    invoke-virtual {p2}, Ljava/util/ArrayList;->listIterator()Ljava/util/ListIterator;

    move-result-object v0

    .line 38
    invoke-interface {v0, p1}, Ljava/util/ListIterator;->add(Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 39
    :cond_19
    invoke-interface {v0}, Ljava/util/ListIterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_1c

    .line 40
    invoke-interface {v0}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lorg/bytedeco/javacpp/tools/Declaration;

    .line 41
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Declaration;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    if-eqz p1, :cond_1a

    .line 42
    iget-object v1, p1, Lorg/bytedeco/javacpp/tools/Declarator;->definition:Lorg/bytedeco/javacpp/tools/Declaration;

    if-eqz v1, :cond_1a

    .line 43
    invoke-interface {v0, v1}, Ljava/util/ListIterator;->add(Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    :cond_1a
    if-eqz p1, :cond_19

    .line 44
    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Declarator;->parameters:Lorg/bytedeco/javacpp/tools/Parameters;

    if-eqz p1, :cond_19

    iget-object p1, p1, Lorg/bytedeco/javacpp/tools/Parameters;->declarators:[Lorg/bytedeco/javacpp/tools/Declarator;

    if-eqz p1, :cond_19

    .line 45
    array-length v1, p1

    move v4, v2

    :goto_d
    if-ge v4, v1, :cond_19

    aget-object v5, p1, v4

    if-eqz v5, :cond_1b

    .line 46
    iget-object v5, v5, Lorg/bytedeco/javacpp/tools/Declarator;->definition:Lorg/bytedeco/javacpp/tools/Declaration;

    if-eqz v5, :cond_1b

    .line 47
    invoke-interface {v0, v5}, Ljava/util/ListIterator;->add(Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    :cond_1b
    add-int/lit8 v4, v4, 0x1

    goto :goto_d

    :cond_1c
    move p1, v2

    .line 48
    :cond_1d
    :goto_e
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2a

    .line 49
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    sub-int/2addr v0, v3

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/bytedeco/javacpp/tools/Declaration;

    .line 50
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->context:Lorg/bytedeco/javacpp/tools/Context;

    if-eqz v1, :cond_20

    .line 51
    iget-boolean v4, v1, Lorg/bytedeco/javacpp/tools/Context;->inaccessible:Z

    if-eqz v4, :cond_1f

    iget-boolean v1, v1, Lorg/bytedeco/javacpp/tools/Context;->virtualize:Z

    if-eqz v1, :cond_1e

    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/Declaration;->declarator:Lorg/bytedeco/javacpp/tools/Declarator;

    if-eqz v1, :cond_1e

    iget-object v1, v1, Lorg/bytedeco/javacpp/tools/Declarator;->type:Lorg/bytedeco/javacpp/tools/Type;

    if-eqz v1, :cond_1e

    iget-boolean v1, v1, Lorg/bytedeco/javacpp/tools/Type;->virtual:Z

    if-nez v1, :cond_1f

    :cond_1e
    move v1, v3

    goto :goto_f

    :cond_1f
    move v1, v2

    :goto_f
    iput-boolean v1, v0, Lorg/bytedeco/javacpp/tools/Declaration;->inaccessible:Z

    .line 52
    :cond_20
    iget-object v1, v0, Lorg/bytedeco/javacpp/tools/Declaration;->text:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_21

    .line 53
    iput-boolean v3, v0, Lorg/bytedeco/javacpp/tools/Declaration;->inaccessible:Z

    .line 54
    :cond_21
    invoke-virtual {p0}, Ljava/util/AbstractList;->listIterator()Ljava/util/ListIterator;

    move-result-object v1

    move v4, v2

    .line 55
    :cond_22
    :goto_10
    invoke-interface {v1}, Ljava/util/ListIterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_27

    .line 56
    invoke-interface {v1}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/bytedeco/javacpp/tools/Declaration;

    if-eqz v5, :cond_22

    .line 57
    iget-object v6, v5, Lorg/bytedeco/javacpp/tools/Declaration;->signature:Ljava/lang/String;

    if-eqz v6, :cond_22

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_22

    iget-object v6, v5, Lorg/bytedeco/javacpp/tools/Declaration;->signature:Ljava/lang/String;

    iget-object v7, v0, Lorg/bytedeco/javacpp/tools/Declaration;->signature:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_22

    .line 58
    iget-boolean v6, v5, Lorg/bytedeco/javacpp/tools/Declaration;->constMember:Z

    if-eqz v6, :cond_23

    iget-boolean v6, v0, Lorg/bytedeco/javacpp/tools/Declaration;->constMember:Z

    if-eqz v6, :cond_25

    :cond_23
    iget-boolean v6, v5, Lorg/bytedeco/javacpp/tools/Declaration;->inaccessible:Z

    if-eqz v6, :cond_24

    iget-boolean v6, v0, Lorg/bytedeco/javacpp/tools/Declaration;->inaccessible:Z

    if-eqz v6, :cond_25

    :cond_24
    iget-boolean v5, v5, Lorg/bytedeco/javacpp/tools/Declaration;->incomplete:Z

    if-eqz v5, :cond_26

    iget-boolean v5, v0, Lorg/bytedeco/javacpp/tools/Declaration;->incomplete:Z

    if-nez v5, :cond_26

    .line 59
    :cond_25
    invoke-interface {v1}, Ljava/util/ListIterator;->remove()V

    goto :goto_10

    :cond_26
    move v4, v3

    goto :goto_10

    .line 60
    :cond_27
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->inherited:Lorg/bytedeco/javacpp/tools/DeclarationList;

    if-eqz v1, :cond_29

    .line 61
    invoke-virtual {v1}, Ljava/util/AbstractList;->listIterator()Ljava/util/ListIterator;

    move-result-object v1

    .line 62
    :cond_28
    invoke-interface {v1}, Ljava/util/ListIterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_29

    .line 63
    invoke-interface {v1}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lorg/bytedeco/javacpp/tools/Declaration;

    .line 64
    iget-object v6, v5, Lorg/bytedeco/javacpp/tools/Declaration;->signature:Ljava/lang/String;

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_28

    iget-object v6, v5, Lorg/bytedeco/javacpp/tools/Declaration;->signature:Ljava/lang/String;

    iget-object v7, v0, Lorg/bytedeco/javacpp/tools/Declaration;->signature:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_28

    iget-boolean v5, v5, Lorg/bytedeco/javacpp/tools/Declaration;->incomplete:Z

    if-nez v5, :cond_28

    iget-boolean v5, v0, Lorg/bytedeco/javacpp/tools/Declaration;->incomplete:Z

    if-eqz v5, :cond_28

    move v4, v3

    :cond_29
    if-nez v4, :cond_1d

    .line 65
    iget-object p1, v0, Lorg/bytedeco/javacpp/tools/Declaration;->text:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/tools/DeclarationList;->rescan(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lorg/bytedeco/javacpp/tools/Declaration;->text:Ljava/lang/String;

    .line 66
    invoke-super {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move p1, v3

    goto/16 :goto_e

    :cond_2a
    return p1
.end method

.method public rescan(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->spacing:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-object p1

    .line 6
    :cond_0
    new-instance v0, Ljava/util/Scanner;

    .line 7
    .line 8
    invoke-direct {v0, p1}, Ljava/util/Scanner;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p1, ""

    .line 12
    .line 13
    :goto_0
    :try_start_0
    invoke-virtual {v0}, Ljava/util/Scanner;->hasNextLine()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_2

    .line 18
    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    .line 20
    .line 21
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 22
    .line 23
    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 25
    .line 26
    .line 27
    iget-object p1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->spacing:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/Scanner;->nextLine()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->spacing:Ljava/lang/String;

    .line 44
    .line 45
    const/16 v2, 0xa

    .line 46
    .line 47
    invoke-virtual {v1, v2}, Ljava/lang/String;->lastIndexOf(I)I

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    if-ltz v1, :cond_1

    .line 52
    .line 53
    iget-object v2, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->spacing:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v2, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    goto :goto_1

    .line 60
    :catchall_0
    move-exception p0

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    const-string v1, "\n"

    .line 63
    .line 64
    :goto_1
    iput-object v1, p0, Lorg/bytedeco/javacpp/tools/DeclarationList;->spacing:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_2
    invoke-virtual {v0}, Ljava/util/Scanner;->close()V

    .line 68
    .line 69
    .line 70
    return-object p1

    .line 71
    :goto_2
    :try_start_1
    invoke-virtual {v0}, Ljava/util/Scanner;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 72
    .line 73
    .line 74
    goto :goto_3

    .line 75
    :catchall_1
    move-exception p1

    .line 76
    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 77
    .line 78
    .line 79
    :goto_3
    throw p0
.end method
