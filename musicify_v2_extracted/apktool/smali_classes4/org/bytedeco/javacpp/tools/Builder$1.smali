.class Lorg/bytedeco/javacpp/tools/Builder$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/FilenameFilter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lorg/bytedeco/javacpp/tools/Builder;->includeJavaPaths(Lorg/bytedeco/javacpp/ClassProperties;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lorg/bytedeco/javacpp/tools/Builder;

.field final synthetic val$jnipath:Ljava/util/HashSet;

.field final synthetic val$jvmlib:Ljava/lang/String;

.field final synthetic val$jvmlink:Ljava/lang/String;

.field final synthetic val$jvmpath:Ljava/util/HashSet;


# direct methods
.method public constructor <init>(Lorg/bytedeco/javacpp/tools/Builder;Ljava/util/HashSet;Ljava/lang/String;Ljava/util/HashSet;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->this$0:Lorg/bytedeco/javacpp/tools/Builder;

    .line 2
    .line 3
    iput-object p2, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jnipath:Ljava/util/HashSet;

    .line 4
    .line 5
    iput-object p3, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jvmlink:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jvmpath:Ljava/util/HashSet;

    .line 8
    .line 9
    iput-object p5, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jvmlib:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public accept(Ljava/io/File;Ljava/lang/String;)Z
    .locals 2

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, "jni.h"

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jnipath:Ljava/util/HashSet;

    .line 15
    .line 16
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    new-instance v0, Ljava/io/File;

    .line 24
    .line 25
    const-string v1, "jni_md.h"

    .line 26
    .line 27
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jnipath:Ljava/util/HashSet;

    .line 37
    .line 38
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    :cond_1
    new-instance v0, Ljava/io/File;

    .line 46
    .line 47
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jvmlink:Ljava/lang/String;

    .line 48
    .line 49
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    iget-object v0, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jvmpath:Ljava/util/HashSet;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    :cond_2
    new-instance v0, Ljava/io/File;

    .line 68
    .line 69
    iget-object v1, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jvmlib:Ljava/lang/String;

    .line 70
    .line 71
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    iget-object p0, p0, Lorg/bytedeco/javacpp/tools/Builder$1;->val$jvmpath:Ljava/util/HashSet;

    .line 81
    .line 82
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    invoke-virtual {p0, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    :cond_3
    new-instance p0, Ljava/io/File;

    .line 90
    .line 91
    invoke-direct {p0, p1, p2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    .line 95
    .line 96
    .line 97
    move-result p0

    .line 98
    return p0
.end method
