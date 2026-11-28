.class public Lorg/bytedeco/javacpp/ClassProperties;
.super Ljava/util/HashMap;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/HashMap<",
        "Ljava/lang/String;",
        "Ljava/util/List<",
        "Ljava/lang/String;",
        ">;>;"
    }
.end annotation


# static fields
.field private static final logger:Lorg/bytedeco/javacpp/tools/Logger;


# instance fields
.field defaultNames:[Ljava/lang/String;

.field effectiveClasses:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation
.end field

.field inheritedClasses:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation
.end field

.field loaded:Z

.field pathSeparator:Ljava/lang/String;

.field platform:Ljava/lang/String;

.field platformExtension:Ljava/lang/String;

.field platformRoot:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/bytedeco/javacpp/ClassProperties;

    .line 2
    .line 3
    invoke-static {v0}, Lorg/bytedeco/javacpp/tools/Logger;->create(Ljava/lang/Class;)Lorg/bytedeco/javacpp/tools/Logger;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lorg/bytedeco/javacpp/ClassProperties;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/String;

    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->defaultNames:[Ljava/lang/String;

    const/4 v1, 0x0

    .line 3
    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->inheritedClasses:Ljava/util/List;

    .line 4
    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->effectiveClasses:Ljava/util/List;

    .line 5
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/ClassProperties;->loaded:Z

    return-void
.end method

.method public constructor <init>(Ljava/util/Properties;)V
    .locals 4

    .line 6
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    const/4 v0, 0x0

    .line 7
    new-array v1, v0, [Ljava/lang/String;

    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->defaultNames:[Ljava/lang/String;

    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->inheritedClasses:Ljava/util/List;

    .line 9
    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->effectiveClasses:Ljava/util/List;

    .line 10
    iput-boolean v0, p0, Lorg/bytedeco/javacpp/ClassProperties;->loaded:Z

    .line 11
    const-string v0, "platform"

    invoke-virtual {p1, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lorg/bytedeco/javacpp/ClassProperties;->platform:Ljava/lang/String;

    .line 12
    const-string v0, "platform.extension"

    invoke-virtual {p1, v0}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformExtension:Ljava/lang/String;

    .line 13
    const-string v1, "platform.root"

    invoke-virtual {p1, v1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformRoot:Ljava/lang/String;

    .line 14
    const-string v1, "platform.path.separator"

    invoke-virtual {p1, v1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->pathSeparator:Ljava/lang/String;

    .line 15
    iget-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformRoot:Ljava/lang/String;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_1

    .line 16
    :cond_0
    const-string v1, "."

    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformRoot:Ljava/lang/String;

    .line 17
    :cond_1
    iget-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformRoot:Ljava/lang/String;

    sget-object v2, Ljava/io/File;->separator:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 18
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformRoot:Ljava/lang/String;

    .line 19
    invoke-static {v1, v3, v2}, LJ3/B;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 20
    iput-object v1, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformRoot:Ljava/lang/String;

    .line 21
    :cond_2
    invoke-virtual {p1}, Ljava/util/Properties;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_3
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 22
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_3

    .line 23
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_4

    goto :goto_0

    .line 24
    :cond_4
    const-string v3, "platform.includepath"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.includeresource"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.include"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.linkpath"

    .line 25
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.linkresource"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.link"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.preloadpath"

    .line 26
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.preloadresource"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.preload"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.resourcepath"

    .line 27
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.resource"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.frameworkpath"

    .line 28
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.framework"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.executablepath"

    .line 29
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.executable"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.compiler.*"

    .line 30
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "platform.library.suffix"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_1

    .line 31
    :cond_5
    invoke-virtual {p0, v2, v1}, Lorg/bytedeco/javacpp/ClassProperties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    goto/16 :goto_0

    .line 32
    :cond_6
    :goto_1
    iget-object v3, p0, Lorg/bytedeco/javacpp/ClassProperties;->pathSeparator:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v2, v1}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_7
    return-void
.end method


# virtual methods
.method public addAll(Ljava/lang/String;Ljava/util/Collection;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Collection<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    if-eqz p2, :cond_5

    .line 2
    const-string v0, "platform.compiler"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "platform.sysroot"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "platform.toolchain"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "platform.includepath"

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "platform.linkpath"

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    .line 4
    :cond_1
    :goto_0
    iget-object v0, p0, Lorg/bytedeco/javacpp/ClassProperties;->platformRoot:Ljava/lang/String;

    .line 5
    :goto_1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    .line 6
    invoke-interface {p2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    if-nez p2, :cond_3

    goto :goto_2

    :cond_3
    if-eqz v0, :cond_4

    .line 7
    new-instance v1, Ljava/io/File;

    invoke-direct {v1, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->isAbsolute()Z

    move-result v1

    if-nez v1, :cond_4

    new-instance v1, Ljava/io/File;

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v1

    if-eqz v1, :cond_4

    .line 9
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 10
    :cond_4
    invoke-interface {p0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    .line 11
    invoke-interface {p0, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    return-void
.end method

.method public varargs addAll(Ljava/lang/String;[Ljava/lang/String;)V
    .locals 0

    if-eqz p2, :cond_0

    .line 1
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;Ljava/util/Collection;)V

    :cond_0
    return-void
.end method

.method public get(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/List;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    new-instance v0, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1, v0}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    :cond_0
    return-object v0
.end method

.method public getEffectiveClasses()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/ClassProperties;->effectiveClasses:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getInheritedClasses()Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lorg/bytedeco/javacpp/ClassProperties;->inheritedClasses:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public getProperty(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    .line 3
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    return-object p2

    :cond_0
    const/4 p1, 0x0

    invoke-interface {p0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    return-object p0
.end method

.method public isLoaded()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lorg/bytedeco/javacpp/ClassProperties;->loaded:Z

    .line 2
    .line 3
    return p0
.end method

.method public load(Ljava/lang/Class;Z)V
    .locals 42

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p2

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Lorg/bytedeco/javacpp/Loader;->getEnclosingClass(Ljava/lang/Class;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v3, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-virtual {v3, v4, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    const-class v5, Lorg/bytedeco/javacpp/annotation/Properties;

    .line 19
    .line 20
    invoke-virtual {v2, v5}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    .line 21
    .line 22
    .line 23
    move-result v6

    .line 24
    const-class v7, Lorg/bytedeco/javacpp/annotation/Platform;

    .line 25
    .line 26
    if-nez v6, :cond_0

    .line 27
    .line 28
    invoke-virtual {v2, v7}, Ljava/lang/Class;->isAnnotationPresent(Ljava/lang/Class;)Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    if-nez v6, :cond_0

    .line 33
    .line 34
    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    if-eqz v6, :cond_0

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    const-class v8, Ljava/lang/Object;

    .line 45
    .line 46
    if-eq v6, v8, :cond_0

    .line 47
    .line 48
    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    const-class v8, Lorg/bytedeco/javacpp/Pointer;

    .line 53
    .line 54
    if-eq v6, v8, :cond_0

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v3, v4, v2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_0
    iget-object v6, v1, Lorg/bytedeco/javacpp/ClassProperties;->effectiveClasses:Ljava/util/List;

    .line 65
    .line 66
    if-nez v6, :cond_1

    .line 67
    .line 68
    iput-object v3, v1, Lorg/bytedeco/javacpp/ClassProperties;->effectiveClasses:Ljava/util/List;

    .line 69
    .line 70
    :cond_1
    invoke-virtual {v2, v5}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 71
    .line 72
    .line 73
    move-result-object v3

    .line 74
    check-cast v3, Lorg/bytedeco/javacpp/annotation/Properties;

    .line 75
    .line 76
    invoke-virtual {v2, v7}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    .line 77
    .line 78
    .line 79
    move-result-object v5

    .line 80
    check-cast v5, Lorg/bytedeco/javacpp/annotation/Platform;

    .line 81
    .line 82
    const-string v6, "global"

    .line 83
    .line 84
    if-eqz v3, :cond_d

    .line 85
    .line 86
    invoke-interface {v3}, Lorg/bytedeco/javacpp/annotation/Properties;->inherit()[Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    if-eqz v0, :cond_4

    .line 91
    .line 92
    if-eqz v7, :cond_4

    .line 93
    .line 94
    iget-object v8, v1, Lorg/bytedeco/javacpp/ClassProperties;->inheritedClasses:Ljava/util/List;

    .line 95
    .line 96
    if-nez v8, :cond_2

    .line 97
    .line 98
    new-instance v8, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object v8, v1, Lorg/bytedeco/javacpp/ClassProperties;->inheritedClasses:Ljava/util/List;

    .line 104
    .line 105
    :cond_2
    array-length v8, v7

    .line 106
    move v9, v4

    .line 107
    :goto_1
    if-ge v9, v8, :cond_4

    .line 108
    .line 109
    aget-object v10, v7, v9

    .line 110
    .line 111
    invoke-virtual {v1, v10, v0}, Lorg/bytedeco/javacpp/ClassProperties;->load(Ljava/lang/Class;Z)V

    .line 112
    .line 113
    .line 114
    iget-object v11, v1, Lorg/bytedeco/javacpp/ClassProperties;->inheritedClasses:Ljava/util/List;

    .line 115
    .line 116
    invoke-interface {v11, v10}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    if-nez v11, :cond_3

    .line 121
    .line 122
    iget-object v11, v1, Lorg/bytedeco/javacpp/ClassProperties;->inheritedClasses:Ljava/util/List;

    .line 123
    .line 124
    invoke-interface {v11, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    :cond_3
    add-int/lit8 v9, v9, 0x1

    .line 128
    .line 129
    goto :goto_1

    .line 130
    :cond_4
    invoke-interface {v3}, Lorg/bytedeco/javacpp/annotation/Properties;->target()Ljava/lang/String;

    .line 131
    .line 132
    .line 133
    move-result-object v0

    .line 134
    invoke-interface {v3}, Lorg/bytedeco/javacpp/annotation/Properties;->global()Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v7

    .line 138
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    const-string v9, "."

    .line 143
    .line 144
    if-nez v8, :cond_5

    .line 145
    .line 146
    move-object v7, v0

    .line 147
    goto :goto_2

    .line 148
    :cond_5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 149
    .line 150
    .line 151
    move-result v8

    .line 152
    if-nez v8, :cond_6

    .line 153
    .line 154
    move-object v0, v7

    .line 155
    goto :goto_2

    .line 156
    :cond_6
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 157
    .line 158
    .line 159
    move-result v8

    .line 160
    if-lez v8, :cond_7

    .line 161
    .line 162
    invoke-virtual {v7, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 163
    .line 164
    .line 165
    move-result v8

    .line 166
    if-nez v8, :cond_7

    .line 167
    .line 168
    invoke-static {v0, v9, v7}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 169
    .line 170
    .line 171
    move-result-object v7

    .line 172
    :cond_7
    move-object/from16 v41, v7

    .line 173
    .line 174
    move-object v7, v0

    .line 175
    move-object/from16 v0, v41

    .line 176
    .line 177
    :goto_2
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    if-lez v8, :cond_8

    .line 182
    .line 183
    const-string v8, "target"

    .line 184
    .line 185
    filled-new-array {v7}, [Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object v10

    .line 189
    invoke-virtual {v1, v8, v10}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    :cond_8
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 193
    .line 194
    .line 195
    move-result v8

    .line 196
    if-lez v8, :cond_9

    .line 197
    .line 198
    filled-new-array {v0}, [Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    move-result-object v8

    .line 202
    invoke-virtual {v1, v6, v8}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :cond_9
    invoke-interface {v3}, Lorg/bytedeco/javacpp/annotation/Properties;->helper()Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 210
    .line 211
    .line 212
    move-result v10

    .line 213
    if-lez v10, :cond_a

    .line 214
    .line 215
    invoke-virtual {v8, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 216
    .line 217
    .line 218
    move-result v10

    .line 219
    if-nez v10, :cond_a

    .line 220
    .line 221
    invoke-static {v7, v9, v8}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v8

    .line 225
    :cond_a
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 226
    .line 227
    .line 228
    move-result v7

    .line 229
    if-lez v7, :cond_b

    .line 230
    .line 231
    const-string v7, "helper"

    .line 232
    .line 233
    filled-new-array {v8}, [Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    move-result-object v8

    .line 237
    invoke-virtual {v1, v7, v8}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 238
    .line 239
    .line 240
    :cond_b
    invoke-interface {v3}, Lorg/bytedeco/javacpp/annotation/Properties;->names()[Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v7

    .line 244
    array-length v8, v7

    .line 245
    if-lez v8, :cond_c

    .line 246
    .line 247
    iput-object v7, v1, Lorg/bytedeco/javacpp/ClassProperties;->defaultNames:[Ljava/lang/String;

    .line 248
    .line 249
    :cond_c
    invoke-interface {v3}, Lorg/bytedeco/javacpp/annotation/Properties;->value()[Lorg/bytedeco/javacpp/annotation/Platform;

    .line 250
    .line 251
    .line 252
    move-result-object v7

    .line 253
    goto :goto_3

    .line 254
    :cond_d
    const/4 v0, 0x0

    .line 255
    move-object v7, v0

    .line 256
    :goto_3
    const/4 v8, 0x1

    .line 257
    if-eqz v5, :cond_f

    .line 258
    .line 259
    if-nez v7, :cond_e

    .line 260
    .line 261
    new-array v7, v8, [Lorg/bytedeco/javacpp/annotation/Platform;

    .line 262
    .line 263
    aput-object v5, v7, v4

    .line 264
    .line 265
    goto :goto_4

    .line 266
    :cond_e
    array-length v9, v7

    .line 267
    add-int/2addr v9, v8

    .line 268
    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 269
    .line 270
    .line 271
    move-result-object v7

    .line 272
    check-cast v7, [Lorg/bytedeco/javacpp/annotation/Platform;

    .line 273
    .line 274
    array-length v9, v7

    .line 275
    sub-int/2addr v9, v8

    .line 276
    aput-object v5, v7, v9

    .line 277
    .line 278
    :cond_f
    :goto_4
    if-eqz v7, :cond_11

    .line 279
    .line 280
    array-length v9, v7

    .line 281
    if-eqz v3, :cond_10

    .line 282
    .line 283
    if-eqz v5, :cond_10

    .line 284
    .line 285
    move v3, v8

    .line 286
    goto :goto_5

    .line 287
    :cond_10
    move v3, v4

    .line 288
    :goto_5
    if-le v9, v3, :cond_11

    .line 289
    .line 290
    move v3, v8

    .line 291
    goto :goto_6

    .line 292
    :cond_11
    move v3, v4

    .line 293
    :goto_6
    new-array v5, v4, [Ljava/lang/String;

    .line 294
    .line 295
    new-array v9, v4, [Ljava/lang/String;

    .line 296
    .line 297
    new-array v10, v4, [Ljava/lang/String;

    .line 298
    .line 299
    new-array v11, v4, [Ljava/lang/String;

    .line 300
    .line 301
    new-array v12, v4, [Ljava/lang/String;

    .line 302
    .line 303
    new-array v13, v4, [Ljava/lang/String;

    .line 304
    .line 305
    new-array v14, v4, [Ljava/lang/String;

    .line 306
    .line 307
    new-array v15, v4, [Ljava/lang/String;

    .line 308
    .line 309
    move/from16 p2, v8

    .line 310
    .line 311
    new-array v8, v4, [Ljava/lang/String;

    .line 312
    .line 313
    move/from16 v16, v3

    .line 314
    .line 315
    new-array v3, v4, [Ljava/lang/String;

    .line 316
    .line 317
    move-object/from16 v17, v3

    .line 318
    .line 319
    new-array v3, v4, [Ljava/lang/String;

    .line 320
    .line 321
    move-object/from16 v18, v3

    .line 322
    .line 323
    new-array v3, v4, [Ljava/lang/String;

    .line 324
    .line 325
    move-object/from16 v19, v3

    .line 326
    .line 327
    new-array v3, v4, [Ljava/lang/String;

    .line 328
    .line 329
    move-object/from16 v20, v3

    .line 330
    .line 331
    new-array v3, v4, [Ljava/lang/String;

    .line 332
    .line 333
    move-object/from16 v21, v3

    .line 334
    .line 335
    new-array v3, v4, [Ljava/lang/String;

    .line 336
    .line 337
    move-object/from16 v22, v3

    .line 338
    .line 339
    new-array v3, v4, [Ljava/lang/String;

    .line 340
    .line 341
    move-object/from16 v23, v3

    .line 342
    .line 343
    new-array v3, v4, [Ljava/lang/String;

    .line 344
    .line 345
    move-object/from16 v24, v3

    .line 346
    .line 347
    new-array v3, v4, [Ljava/lang/String;

    .line 348
    .line 349
    move-object/from16 v25, v3

    .line 350
    .line 351
    new-array v3, v4, [Ljava/lang/String;

    .line 352
    .line 353
    move-object/from16 v26, v3

    .line 354
    .line 355
    new-array v3, v4, [Ljava/lang/String;

    .line 356
    .line 357
    move-object/from16 v27, v3

    .line 358
    .line 359
    new-array v3, v4, [Ljava/lang/String;

    .line 360
    .line 361
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v4

    .line 365
    move-object/from16 v29, v3

    .line 366
    .line 367
    const-string v3, "jni"

    .line 368
    .line 369
    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 370
    .line 371
    .line 372
    move-result-object v4

    .line 373
    move-object/from16 v30, v4

    .line 374
    .line 375
    const/16 v4, 0x2e

    .line 376
    .line 377
    if-eqz v16, :cond_12

    .line 378
    .line 379
    if-eqz v0, :cond_13

    .line 380
    .line 381
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 382
    .line 383
    .line 384
    move-result v6

    .line 385
    if-lez v6, :cond_13

    .line 386
    .line 387
    new-instance v6, Ljava/lang/StringBuilder;

    .line 388
    .line 389
    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v0, v4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 393
    .line 394
    .line 395
    move-result v3

    .line 396
    add-int/lit8 v3, v3, 0x1

    .line 397
    .line 398
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 399
    .line 400
    .line 401
    move-result-object v0

    .line 402
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 403
    .line 404
    .line 405
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    goto :goto_7

    .line 410
    :cond_12
    invoke-virtual {v1, v6}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 411
    .line 412
    .line 413
    move-result-object v0

    .line 414
    if-eqz v0, :cond_13

    .line 415
    .line 416
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 417
    .line 418
    .line 419
    move-result v6

    .line 420
    if-lez v6, :cond_13

    .line 421
    .line 422
    move/from16 v6, p2

    .line 423
    .line 424
    invoke-static {v6, v0}, LJ3/x;->b(ILjava/util/List;)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v0

    .line 428
    check-cast v0, Ljava/lang/String;

    .line 429
    .line 430
    new-instance v6, Ljava/lang/StringBuilder;

    .line 431
    .line 432
    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 433
    .line 434
    .line 435
    invoke-virtual {v0, v4}, Ljava/lang/String;->lastIndexOf(I)I

    .line 436
    .line 437
    .line 438
    move-result v3

    .line 439
    add-int/lit8 v3, v3, 0x1

    .line 440
    .line 441
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v0

    .line 445
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 446
    .line 447
    .line 448
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 449
    .line 450
    .line 451
    move-result-object v0

    .line 452
    goto :goto_7

    .line 453
    :cond_13
    move-object/from16 v0, v30

    .line 454
    .line 455
    :goto_7
    if-eqz v7, :cond_14

    .line 456
    .line 457
    goto :goto_8

    .line 458
    :cond_14
    const/4 v3, 0x0

    .line 459
    new-array v7, v3, [Lorg/bytedeco/javacpp/annotation/Platform;

    .line 460
    .line 461
    :goto_8
    array-length v3, v7

    .line 462
    move-object/from16 v33, v5

    .line 463
    .line 464
    move-object/from16 v34, v8

    .line 465
    .line 466
    move-object/from16 v35, v9

    .line 467
    .line 468
    move-object/from16 v36, v10

    .line 469
    .line 470
    move-object/from16 v37, v11

    .line 471
    .line 472
    move-object/from16 v38, v12

    .line 473
    .line 474
    move-object/from16 v39, v13

    .line 475
    .line 476
    move-object v4, v14

    .line 477
    move-object/from16 v5, v17

    .line 478
    .line 479
    move-object/from16 v6, v18

    .line 480
    .line 481
    move-object/from16 v8, v19

    .line 482
    .line 483
    move-object/from16 v9, v20

    .line 484
    .line 485
    move-object/from16 v10, v21

    .line 486
    .line 487
    move-object/from16 v11, v22

    .line 488
    .line 489
    move-object/from16 v12, v23

    .line 490
    .line 491
    move-object/from16 v13, v24

    .line 492
    .line 493
    move-object/from16 v14, v25

    .line 494
    .line 495
    move-object/from16 v32, v26

    .line 496
    .line 497
    move-object/from16 v31, v29

    .line 498
    .line 499
    move-object/from16 v19, v2

    .line 500
    .line 501
    move-object/from16 v18, v7

    .line 502
    .line 503
    move-object v7, v15

    .line 504
    move-object/from16 v15, v27

    .line 505
    .line 506
    const/4 v2, 0x0

    .line 507
    :goto_9
    if-ge v2, v3, :cond_39

    .line 508
    .line 509
    aget-object v20, v18, v2

    .line 510
    .line 511
    move/from16 v21, v2

    .line 512
    .line 513
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->value()[Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v2

    .line 517
    array-length v2, v2

    .line 518
    if-lez v2, :cond_15

    .line 519
    .line 520
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->value()[Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    move-result-object v2

    .line 524
    :goto_a
    move/from16 v22, v3

    .line 525
    .line 526
    goto :goto_b

    .line 527
    :cond_15
    iget-object v2, v1, Lorg/bytedeco/javacpp/ClassProperties;->defaultNames:[Ljava/lang/String;

    .line 528
    .line 529
    goto :goto_a

    .line 530
    :goto_b
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->not()[Ljava/lang/String;

    .line 531
    .line 532
    .line 533
    move-result-object v3

    .line 534
    move-object/from16 v23, v0

    .line 535
    .line 536
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->pattern()[Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v0

    .line 540
    filled-new-array {v2, v3, v0}, [[Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v0

    .line 544
    const/4 v2, 0x3

    .line 545
    new-array v3, v2, [Z

    .line 546
    .line 547
    const/16 v28, 0x0

    .line 548
    .line 549
    aput-boolean v28, v3, v28

    .line 550
    .line 551
    const/16 v24, 0x1

    .line 552
    .line 553
    aput-boolean v28, v3, v24

    .line 554
    .line 555
    const/4 v2, 0x2

    .line 556
    aput-boolean v28, v3, v2

    .line 557
    .line 558
    move-object/from16 v24, v0

    .line 559
    .line 560
    const/4 v2, 0x0

    .line 561
    :goto_c
    const/4 v0, 0x3

    .line 562
    if-ge v2, v0, :cond_1a

    .line 563
    .line 564
    aget-object v0, v24, v2

    .line 565
    .line 566
    move-object/from16 v27, v3

    .line 567
    .line 568
    array-length v3, v0

    .line 569
    move-object/from16 v29, v0

    .line 570
    .line 571
    const/4 v0, 0x0

    .line 572
    :goto_d
    if-ge v0, v3, :cond_19

    .line 573
    .line 574
    move/from16 v30, v0

    .line 575
    .line 576
    aget-object v0, v29, v30

    .line 577
    .line 578
    move/from16 v40, v3

    .line 579
    .line 580
    const/4 v3, 0x2

    .line 581
    if-ge v2, v3, :cond_17

    .line 582
    .line 583
    iget-object v3, v1, Lorg/bytedeco/javacpp/ClassProperties;->platform:Ljava/lang/String;

    .line 584
    .line 585
    invoke-virtual {v3, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 586
    .line 587
    .line 588
    move-result v3

    .line 589
    if-nez v3, :cond_16

    .line 590
    .line 591
    goto :goto_f

    .line 592
    :cond_16
    :goto_e
    const/4 v0, 0x1

    .line 593
    goto :goto_10

    .line 594
    :cond_17
    :goto_f
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 595
    .line 596
    .line 597
    move-result v3

    .line 598
    if-lez v3, :cond_18

    .line 599
    .line 600
    iget-object v3, v1, Lorg/bytedeco/javacpp/ClassProperties;->platform:Ljava/lang/String;

    .line 601
    .line 602
    invoke-virtual {v3, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    .line 603
    .line 604
    .line 605
    move-result v0

    .line 606
    if-eqz v0, :cond_18

    .line 607
    .line 608
    goto :goto_e

    .line 609
    :goto_10
    aput-boolean v0, v27, v2

    .line 610
    .line 611
    goto :goto_11

    .line 612
    :cond_18
    add-int/lit8 v0, v30, 0x1

    .line 613
    .line 614
    move/from16 v3, v40

    .line 615
    .line 616
    goto :goto_d

    .line 617
    :cond_19
    :goto_11
    add-int/lit8 v2, v2, 0x1

    .line 618
    .line 619
    move-object/from16 v3, v27

    .line 620
    .line 621
    goto :goto_c

    .line 622
    :cond_1a
    move-object/from16 v27, v3

    .line 623
    .line 624
    const/16 v28, 0x0

    .line 625
    .line 626
    aget-object v0, v24, v28

    .line 627
    .line 628
    array-length v0, v0

    .line 629
    if-eqz v0, :cond_1b

    .line 630
    .line 631
    aget-boolean v0, v27, v28

    .line 632
    .line 633
    if-eqz v0, :cond_22

    .line 634
    .line 635
    :cond_1b
    const/4 v0, 0x1

    .line 636
    aget-object v2, v24, v0

    .line 637
    .line 638
    array-length v2, v2

    .line 639
    if-eqz v2, :cond_1c

    .line 640
    .line 641
    aget-boolean v2, v27, v0

    .line 642
    .line 643
    if-nez v2, :cond_22

    .line 644
    .line 645
    :cond_1c
    const/16 v25, 0x2

    .line 646
    .line 647
    aget-object v2, v24, v25

    .line 648
    .line 649
    array-length v2, v2

    .line 650
    if-eqz v2, :cond_1d

    .line 651
    .line 652
    aget-boolean v2, v27, v25

    .line 653
    .line 654
    if-eqz v2, :cond_22

    .line 655
    .line 656
    :cond_1d
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->extension()[Ljava/lang/String;

    .line 657
    .line 658
    .line 659
    move-result-object v2

    .line 660
    array-length v2, v2

    .line 661
    if-eqz v2, :cond_1f

    .line 662
    .line 663
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->isLoadLibraries()Z

    .line 664
    .line 665
    .line 666
    move-result v2

    .line 667
    if-eqz v2, :cond_1e

    .line 668
    .line 669
    iget-object v2, v1, Lorg/bytedeco/javacpp/ClassProperties;->platformExtension:Ljava/lang/String;

    .line 670
    .line 671
    if-nez v2, :cond_1e

    .line 672
    .line 673
    goto :goto_12

    .line 674
    :cond_1e
    const/4 v2, 0x0

    .line 675
    goto :goto_13

    .line 676
    :cond_1f
    :goto_12
    move v2, v0

    .line 677
    :goto_13
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->extension()[Ljava/lang/String;

    .line 678
    .line 679
    .line 680
    move-result-object v3

    .line 681
    array-length v0, v3

    .line 682
    move/from16 v24, v2

    .line 683
    .line 684
    const/4 v2, 0x0

    .line 685
    :goto_14
    if-ge v2, v0, :cond_21

    .line 686
    .line 687
    move/from16 v25, v0

    .line 688
    .line 689
    aget-object v0, v3, v2

    .line 690
    .line 691
    move/from16 v26, v2

    .line 692
    .line 693
    iget-object v2, v1, Lorg/bytedeco/javacpp/ClassProperties;->platformExtension:Ljava/lang/String;

    .line 694
    .line 695
    if-eqz v2, :cond_20

    .line 696
    .line 697
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 698
    .line 699
    .line 700
    move-result v2

    .line 701
    if-lez v2, :cond_20

    .line 702
    .line 703
    iget-object v2, v1, Lorg/bytedeco/javacpp/ClassProperties;->platformExtension:Ljava/lang/String;

    .line 704
    .line 705
    invoke-virtual {v2, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 706
    .line 707
    .line 708
    move-result v0

    .line 709
    if-eqz v0, :cond_20

    .line 710
    .line 711
    const/16 v24, 0x1

    .line 712
    .line 713
    goto :goto_15

    .line 714
    :cond_20
    add-int/lit8 v2, v26, 0x1

    .line 715
    .line 716
    move/from16 v0, v25

    .line 717
    .line 718
    goto :goto_14

    .line 719
    :cond_21
    :goto_15
    if-nez v24, :cond_23

    .line 720
    .line 721
    :cond_22
    move-object/from16 v0, v23

    .line 722
    .line 723
    goto/16 :goto_16

    .line 724
    .line 725
    :cond_23
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->pragma()[Ljava/lang/String;

    .line 726
    .line 727
    .line 728
    move-result-object v0

    .line 729
    array-length v0, v0

    .line 730
    if-lez v0, :cond_24

    .line 731
    .line 732
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->pragma()[Ljava/lang/String;

    .line 733
    .line 734
    .line 735
    move-result-object v33

    .line 736
    :cond_24
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->define()[Ljava/lang/String;

    .line 737
    .line 738
    .line 739
    move-result-object v0

    .line 740
    array-length v0, v0

    .line 741
    if-lez v0, :cond_25

    .line 742
    .line 743
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->define()[Ljava/lang/String;

    .line 744
    .line 745
    .line 746
    move-result-object v35

    .line 747
    :cond_25
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->exclude()[Ljava/lang/String;

    .line 748
    .line 749
    .line 750
    move-result-object v0

    .line 751
    array-length v0, v0

    .line 752
    if-lez v0, :cond_26

    .line 753
    .line 754
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->exclude()[Ljava/lang/String;

    .line 755
    .line 756
    .line 757
    move-result-object v36

    .line 758
    :cond_26
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->include()[Ljava/lang/String;

    .line 759
    .line 760
    .line 761
    move-result-object v0

    .line 762
    array-length v0, v0

    .line 763
    if-lez v0, :cond_27

    .line 764
    .line 765
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->include()[Ljava/lang/String;

    .line 766
    .line 767
    .line 768
    move-result-object v37

    .line 769
    :cond_27
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->cinclude()[Ljava/lang/String;

    .line 770
    .line 771
    .line 772
    move-result-object v0

    .line 773
    array-length v0, v0

    .line 774
    if-lez v0, :cond_28

    .line 775
    .line 776
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->cinclude()[Ljava/lang/String;

    .line 777
    .line 778
    .line 779
    move-result-object v38

    .line 780
    :cond_28
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->includepath()[Ljava/lang/String;

    .line 781
    .line 782
    .line 783
    move-result-object v0

    .line 784
    array-length v0, v0

    .line 785
    if-lez v0, :cond_29

    .line 786
    .line 787
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->includepath()[Ljava/lang/String;

    .line 788
    .line 789
    .line 790
    move-result-object v39

    .line 791
    :cond_29
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->includeresource()[Ljava/lang/String;

    .line 792
    .line 793
    .line 794
    move-result-object v0

    .line 795
    array-length v0, v0

    .line 796
    if-lez v0, :cond_2a

    .line 797
    .line 798
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->includeresource()[Ljava/lang/String;

    .line 799
    .line 800
    .line 801
    move-result-object v4

    .line 802
    :cond_2a
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->compiler()[Ljava/lang/String;

    .line 803
    .line 804
    .line 805
    move-result-object v0

    .line 806
    array-length v0, v0

    .line 807
    if-lez v0, :cond_2b

    .line 808
    .line 809
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->compiler()[Ljava/lang/String;

    .line 810
    .line 811
    .line 812
    move-result-object v7

    .line 813
    :cond_2b
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->linkpath()[Ljava/lang/String;

    .line 814
    .line 815
    .line 816
    move-result-object v0

    .line 817
    array-length v0, v0

    .line 818
    if-lez v0, :cond_2c

    .line 819
    .line 820
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->linkpath()[Ljava/lang/String;

    .line 821
    .line 822
    .line 823
    move-result-object v34

    .line 824
    :cond_2c
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->linkresource()[Ljava/lang/String;

    .line 825
    .line 826
    .line 827
    move-result-object v0

    .line 828
    array-length v0, v0

    .line 829
    if-lez v0, :cond_2d

    .line 830
    .line 831
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->linkresource()[Ljava/lang/String;

    .line 832
    .line 833
    .line 834
    move-result-object v5

    .line 835
    :cond_2d
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->link()[Ljava/lang/String;

    .line 836
    .line 837
    .line 838
    move-result-object v0

    .line 839
    array-length v0, v0

    .line 840
    if-lez v0, :cond_2e

    .line 841
    .line 842
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->link()[Ljava/lang/String;

    .line 843
    .line 844
    .line 845
    move-result-object v6

    .line 846
    :cond_2e
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->frameworkpath()[Ljava/lang/String;

    .line 847
    .line 848
    .line 849
    move-result-object v0

    .line 850
    array-length v0, v0

    .line 851
    if-lez v0, :cond_2f

    .line 852
    .line 853
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->frameworkpath()[Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v8

    .line 857
    :cond_2f
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->framework()[Ljava/lang/String;

    .line 858
    .line 859
    .line 860
    move-result-object v0

    .line 861
    array-length v0, v0

    .line 862
    if-lez v0, :cond_30

    .line 863
    .line 864
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->framework()[Ljava/lang/String;

    .line 865
    .line 866
    .line 867
    move-result-object v9

    .line 868
    :cond_30
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->preloadresource()[Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v0

    .line 872
    array-length v0, v0

    .line 873
    if-lez v0, :cond_31

    .line 874
    .line 875
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->preloadresource()[Ljava/lang/String;

    .line 876
    .line 877
    .line 878
    move-result-object v11

    .line 879
    :cond_31
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->preloadpath()[Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    move-result-object v0

    .line 883
    array-length v0, v0

    .line 884
    if-lez v0, :cond_32

    .line 885
    .line 886
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->preloadpath()[Ljava/lang/String;

    .line 887
    .line 888
    .line 889
    move-result-object v10

    .line 890
    :cond_32
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->preload()[Ljava/lang/String;

    .line 891
    .line 892
    .line 893
    move-result-object v0

    .line 894
    array-length v0, v0

    .line 895
    if-lez v0, :cond_33

    .line 896
    .line 897
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->preload()[Ljava/lang/String;

    .line 898
    .line 899
    .line 900
    move-result-object v12

    .line 901
    :cond_33
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->resourcepath()[Ljava/lang/String;

    .line 902
    .line 903
    .line 904
    move-result-object v0

    .line 905
    array-length v0, v0

    .line 906
    if-lez v0, :cond_34

    .line 907
    .line 908
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->resourcepath()[Ljava/lang/String;

    .line 909
    .line 910
    .line 911
    move-result-object v13

    .line 912
    :cond_34
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->resource()[Ljava/lang/String;

    .line 913
    .line 914
    .line 915
    move-result-object v0

    .line 916
    array-length v0, v0

    .line 917
    if-lez v0, :cond_35

    .line 918
    .line 919
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->resource()[Ljava/lang/String;

    .line 920
    .line 921
    .line 922
    move-result-object v14

    .line 923
    :cond_35
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->extension()[Ljava/lang/String;

    .line 924
    .line 925
    .line 926
    move-result-object v0

    .line 927
    array-length v0, v0

    .line 928
    if-lez v0, :cond_36

    .line 929
    .line 930
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->extension()[Ljava/lang/String;

    .line 931
    .line 932
    .line 933
    move-result-object v32

    .line 934
    :cond_36
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->executablepath()[Ljava/lang/String;

    .line 935
    .line 936
    .line 937
    move-result-object v0

    .line 938
    array-length v0, v0

    .line 939
    if-lez v0, :cond_37

    .line 940
    .line 941
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->executablepath()[Ljava/lang/String;

    .line 942
    .line 943
    .line 944
    move-result-object v15

    .line 945
    :cond_37
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->executable()[Ljava/lang/String;

    .line 946
    .line 947
    .line 948
    move-result-object v0

    .line 949
    array-length v0, v0

    .line 950
    if-lez v0, :cond_38

    .line 951
    .line 952
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->executable()[Ljava/lang/String;

    .line 953
    .line 954
    .line 955
    move-result-object v31

    .line 956
    :cond_38
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->library()Ljava/lang/String;

    .line 957
    .line 958
    .line 959
    move-result-object v0

    .line 960
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 961
    .line 962
    .line 963
    move-result v0

    .line 964
    if-lez v0, :cond_22

    .line 965
    .line 966
    invoke-interface/range {v20 .. v20}, Lorg/bytedeco/javacpp/annotation/Platform;->library()Ljava/lang/String;

    .line 967
    .line 968
    .line 969
    move-result-object v0

    .line 970
    :goto_16
    add-int/lit8 v2, v21, 0x1

    .line 971
    .line 972
    move/from16 v3, v22

    .line 973
    .line 974
    goto/16 :goto_9

    .line 975
    .line 976
    :cond_39
    move-object/from16 v23, v0

    .line 977
    .line 978
    const/4 v3, 0x0

    .line 979
    :goto_17
    array-length v0, v4

    .line 980
    const-string v2, "/"

    .line 981
    .line 982
    if-ge v3, v0, :cond_3c

    .line 983
    .line 984
    aget-object v0, v4, v3

    .line 985
    .line 986
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 987
    .line 988
    .line 989
    move-result v18

    .line 990
    if-nez v18, :cond_3b

    .line 991
    .line 992
    move/from16 v18, v3

    .line 993
    .line 994
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 995
    .line 996
    .line 997
    move-result-object v3

    .line 998
    move-object/from16 v21, v14

    .line 999
    .line 1000
    move-object/from16 v20, v15

    .line 1001
    .line 1002
    const/16 v14, 0x2f

    .line 1003
    .line 1004
    const/16 v15, 0x2e

    .line 1005
    .line 1006
    invoke-virtual {v3, v15, v14}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1007
    .line 1008
    .line 1009
    move-result-object v3

    .line 1010
    invoke-virtual {v3, v14}, Ljava/lang/String;->lastIndexOf(I)I

    .line 1011
    .line 1012
    .line 1013
    move-result v14

    .line 1014
    if-ltz v14, :cond_3a

    .line 1015
    .line 1016
    new-instance v15, Ljava/lang/StringBuilder;

    .line 1017
    .line 1018
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 1019
    .line 1020
    .line 1021
    add-int/lit8 v14, v14, 0x1

    .line 1022
    .line 1023
    move-object/from16 v22, v13

    .line 1024
    .line 1025
    const/4 v13, 0x0

    .line 1026
    invoke-virtual {v3, v13, v14}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1027
    .line 1028
    .line 1029
    move-result-object v3

    .line 1030
    invoke-virtual {v15, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1031
    .line 1032
    .line 1033
    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1034
    .line 1035
    .line 1036
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1037
    .line 1038
    .line 1039
    move-result-object v0

    .line 1040
    goto :goto_18

    .line 1041
    :cond_3a
    move-object/from16 v22, v13

    .line 1042
    .line 1043
    :goto_18
    invoke-static {v2, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    move-result-object v0

    .line 1047
    aput-object v0, v4, v18

    .line 1048
    .line 1049
    goto :goto_19

    .line 1050
    :cond_3b
    move/from16 v18, v3

    .line 1051
    .line 1052
    move-object/from16 v22, v13

    .line 1053
    .line 1054
    move-object/from16 v21, v14

    .line 1055
    .line 1056
    move-object/from16 v20, v15

    .line 1057
    .line 1058
    :goto_19
    add-int/lit8 v3, v18, 0x1

    .line 1059
    .line 1060
    move-object/from16 v15, v20

    .line 1061
    .line 1062
    move-object/from16 v14, v21

    .line 1063
    .line 1064
    move-object/from16 v13, v22

    .line 1065
    .line 1066
    goto :goto_17

    .line 1067
    :cond_3c
    move-object/from16 v22, v13

    .line 1068
    .line 1069
    move-object/from16 v21, v14

    .line 1070
    .line 1071
    move-object/from16 v20, v15

    .line 1072
    .line 1073
    const/4 v3, 0x0

    .line 1074
    :goto_1a
    array-length v0, v5

    .line 1075
    if-ge v3, v0, :cond_3f

    .line 1076
    .line 1077
    aget-object v0, v5, v3

    .line 1078
    .line 1079
    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1080
    .line 1081
    .line 1082
    move-result v13

    .line 1083
    if-nez v13, :cond_3e

    .line 1084
    .line 1085
    invoke-virtual/range {p1 .. p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 1086
    .line 1087
    .line 1088
    move-result-object v13

    .line 1089
    const/16 v14, 0x2f

    .line 1090
    .line 1091
    const/16 v15, 0x2e

    .line 1092
    .line 1093
    invoke-virtual {v13, v15, v14}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 1094
    .line 1095
    .line 1096
    move-result-object v13

    .line 1097
    invoke-virtual {v13, v14}, Ljava/lang/String;->lastIndexOf(I)I

    .line 1098
    .line 1099
    .line 1100
    move-result v17

    .line 1101
    if-ltz v17, :cond_3d

    .line 1102
    .line 1103
    new-instance v14, Ljava/lang/StringBuilder;

    .line 1104
    .line 1105
    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    .line 1106
    .line 1107
    .line 1108
    add-int/lit8 v15, v17, 0x1

    .line 1109
    .line 1110
    move/from16 v17, v3

    .line 1111
    .line 1112
    const/4 v3, 0x0

    .line 1113
    invoke-virtual {v13, v3, v15}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1114
    .line 1115
    .line 1116
    move-result-object v13

    .line 1117
    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1118
    .line 1119
    .line 1120
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1121
    .line 1122
    .line 1123
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1124
    .line 1125
    .line 1126
    move-result-object v0

    .line 1127
    goto :goto_1b

    .line 1128
    :cond_3d
    move/from16 v17, v3

    .line 1129
    .line 1130
    const/4 v3, 0x0

    .line 1131
    :goto_1b
    invoke-static {v2, v0}, LA/b;->e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1132
    .line 1133
    .line 1134
    move-result-object v0

    .line 1135
    aput-object v0, v5, v17

    .line 1136
    .line 1137
    goto :goto_1c

    .line 1138
    :cond_3e
    move/from16 v17, v3

    .line 1139
    .line 1140
    const/4 v3, 0x0

    .line 1141
    :goto_1c
    add-int/lit8 v0, v17, 0x1

    .line 1142
    .line 1143
    move v3, v0

    .line 1144
    goto :goto_1a

    .line 1145
    :cond_3f
    const-string v0, "platform.pragma"

    .line 1146
    .line 1147
    move-object/from16 v2, v33

    .line 1148
    .line 1149
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1150
    .line 1151
    .line 1152
    const-string v0, "platform.define"

    .line 1153
    .line 1154
    move-object/from16 v2, v35

    .line 1155
    .line 1156
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1157
    .line 1158
    .line 1159
    const-string v0, "platform.exclude"

    .line 1160
    .line 1161
    move-object/from16 v2, v36

    .line 1162
    .line 1163
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1164
    .line 1165
    .line 1166
    const-string v0, "platform.include"

    .line 1167
    .line 1168
    move-object/from16 v2, v37

    .line 1169
    .line 1170
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1171
    .line 1172
    .line 1173
    const-string v0, "platform.cinclude"

    .line 1174
    .line 1175
    move-object/from16 v2, v38

    .line 1176
    .line 1177
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1178
    .line 1179
    .line 1180
    const-string v0, "platform.includepath"

    .line 1181
    .line 1182
    move-object/from16 v13, v39

    .line 1183
    .line 1184
    invoke-virtual {v1, v0, v13}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1185
    .line 1186
    .line 1187
    const-string v0, "platform.includeresource"

    .line 1188
    .line 1189
    invoke-virtual {v1, v0, v4}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1190
    .line 1191
    .line 1192
    const-string v0, "platform.compiler.*"

    .line 1193
    .line 1194
    invoke-virtual {v1, v0, v7}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1195
    .line 1196
    .line 1197
    const-string v0, "platform.linkpath"

    .line 1198
    .line 1199
    move-object/from16 v2, v34

    .line 1200
    .line 1201
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1202
    .line 1203
    .line 1204
    const-string v0, "platform.linkresource"

    .line 1205
    .line 1206
    invoke-virtual {v1, v0, v5}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1207
    .line 1208
    .line 1209
    const-string v0, "platform.link"

    .line 1210
    .line 1211
    invoke-virtual {v1, v0, v6}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1212
    .line 1213
    .line 1214
    const-string v0, "platform.frameworkpath"

    .line 1215
    .line 1216
    invoke-virtual {v1, v0, v8}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1217
    .line 1218
    .line 1219
    const-string v0, "platform.framework"

    .line 1220
    .line 1221
    invoke-virtual {v1, v0, v9}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1222
    .line 1223
    .line 1224
    const-string v0, "platform.preloadresource"

    .line 1225
    .line 1226
    invoke-virtual {v1, v0, v11}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1227
    .line 1228
    .line 1229
    const-string v0, "platform.preloadpath"

    .line 1230
    .line 1231
    invoke-virtual {v1, v0, v10}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1232
    .line 1233
    .line 1234
    const-string v0, "platform.preload"

    .line 1235
    .line 1236
    invoke-virtual {v1, v0, v12}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1237
    .line 1238
    .line 1239
    const-string v0, "platform.resourcepath"

    .line 1240
    .line 1241
    move-object/from16 v13, v22

    .line 1242
    .line 1243
    invoke-virtual {v1, v0, v13}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1244
    .line 1245
    .line 1246
    const-string v0, "platform.resource"

    .line 1247
    .line 1248
    move-object/from16 v14, v21

    .line 1249
    .line 1250
    invoke-virtual {v1, v0, v14}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1251
    .line 1252
    .line 1253
    iget-object v0, v1, Lorg/bytedeco/javacpp/ClassProperties;->platformExtension:Ljava/lang/String;

    .line 1254
    .line 1255
    if-eqz v0, :cond_40

    .line 1256
    .line 1257
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1258
    .line 1259
    .line 1260
    move-result v0

    .line 1261
    if-nez v0, :cond_41

    .line 1262
    .line 1263
    :cond_40
    const-string v0, "platform.extension"

    .line 1264
    .line 1265
    move-object/from16 v2, v32

    .line 1266
    .line 1267
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1268
    .line 1269
    .line 1270
    :cond_41
    const-string v0, "platform.executablepath"

    .line 1271
    .line 1272
    move-object/from16 v15, v20

    .line 1273
    .line 1274
    invoke-virtual {v1, v0, v15}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1275
    .line 1276
    .line 1277
    const-string v0, "platform.executable"

    .line 1278
    .line 1279
    move-object/from16 v2, v31

    .line 1280
    .line 1281
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 1282
    .line 1283
    .line 1284
    const-string v0, "platform.library"

    .line 1285
    .line 1286
    if-nez v16, :cond_42

    .line 1287
    .line 1288
    const-string v2, ""

    .line 1289
    .line 1290
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1291
    .line 1292
    .line 1293
    move-result-object v2

    .line 1294
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 1295
    .line 1296
    .line 1297
    move-result v2

    .line 1298
    if-nez v2, :cond_43

    .line 1299
    .line 1300
    :cond_42
    move-object/from16 v2, v23

    .line 1301
    .line 1302
    invoke-virtual {v1, v0, v2}, Lorg/bytedeco/javacpp/ClassProperties;->setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1303
    .line 1304
    .line 1305
    :cond_43
    const-class v0, Lorg/bytedeco/javacpp/LoadEnabled;

    .line 1306
    .line 1307
    move-object/from16 v2, v19

    .line 1308
    .line 1309
    invoke-virtual {v0, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 1310
    .line 1311
    .line 1312
    move-result v0

    .line 1313
    if-eqz v0, :cond_44

    .line 1314
    .line 1315
    :try_start_0
    invoke-virtual {v2}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;

    .line 1316
    .line 1317
    .line 1318
    move-result-object v0

    .line 1319
    check-cast v0, Lorg/bytedeco/javacpp/LoadEnabled;

    .line 1320
    .line 1321
    invoke-interface {v0, v1}, Lorg/bytedeco/javacpp/LoadEnabled;->init(Lorg/bytedeco/javacpp/ClassProperties;)V
    :try_end_0
    .catch Ljava/lang/ClassCastException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 1322
    .line 1323
    .line 1324
    goto :goto_1d

    .line 1325
    :catch_0
    move-exception v0

    .line 1326
    sget-object v3, Lorg/bytedeco/javacpp/ClassProperties;->logger:Lorg/bytedeco/javacpp/tools/Logger;

    .line 1327
    .line 1328
    new-instance v4, Ljava/lang/StringBuilder;

    .line 1329
    .line 1330
    const-string v5, "Could not create an instance of "

    .line 1331
    .line 1332
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1333
    .line 1334
    .line 1335
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1336
    .line 1337
    .line 1338
    const-string v2, ": "

    .line 1339
    .line 1340
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1341
    .line 1342
    .line 1343
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 1344
    .line 1345
    .line 1346
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v0

    .line 1350
    invoke-virtual {v3, v0}, Lorg/bytedeco/javacpp/tools/Logger;->warn(Ljava/lang/String;)V

    .line 1351
    .line 1352
    .line 1353
    :cond_44
    :goto_1d
    iget-boolean v0, v1, Lorg/bytedeco/javacpp/ClassProperties;->loaded:Z

    .line 1354
    .line 1355
    or-int v0, v0, v16

    .line 1356
    .line 1357
    iput-boolean v0, v1, Lorg/bytedeco/javacpp/ClassProperties;->loaded:Z

    .line 1358
    .line 1359
    return-void
.end method

.method public setProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lorg/bytedeco/javacpp/ClassProperties;->get(Ljava/lang/String;)Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v1, 0x0

    .line 14
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Ljava/lang/String;

    .line 19
    .line 20
    :goto_0
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 21
    .line 22
    .line 23
    filled-new-array {p2}, [Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    invoke-virtual {p0, p1, p2}, Lorg/bytedeco/javacpp/ClassProperties;->addAll(Ljava/lang/String;[Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    return-object v1
.end method
