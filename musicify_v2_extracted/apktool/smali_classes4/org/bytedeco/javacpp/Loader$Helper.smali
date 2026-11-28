.class public Lorg/bytedeco/javacpp/Loader$Helper;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lorg/bytedeco/javacpp/Loader;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Helper"
.end annotation


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    :try_start_0
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->load()Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    return-void

    .line 5
    :catchall_0
    move-exception v0

    .line 6
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->access$000()Lorg/bytedeco/javacpp/tools/Logger;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Lorg/bytedeco/javacpp/tools/Logger;->isDebugEnabled()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    invoke-static {}, Lorg/bytedeco/javacpp/Loader;->access$000()Lorg/bytedeco/javacpp/tools/Logger;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Ljava/lang/StringBuilder;

    .line 21
    .line 22
    const-string v3, "Could not load Loader.Helper: "

    .line 23
    .line 24
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v1, v0}, Lorg/bytedeco/javacpp/tools/Logger;->debug(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static native accessGlobalRef(Lorg/bytedeco/javacpp/Pointer;)Ljava/lang/Object;
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "jobject"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_accessGlobalRef"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method

.method public static native addressof(Ljava/lang/String;)Lorg/bytedeco/javacpp/Pointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_addressof"
        }
    .end annotation
.end method

.method public static native deleteGlobalRef(Lorg/bytedeco/javacpp/Pointer;)V
    .param p0    # Lorg/bytedeco/javacpp/Pointer;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
            value = {
                "jobject"
            }
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_deleteGlobalRef"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method

.method public static native getJavaVM()Lorg/bytedeco/javacpp/Pointer;
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "JavaVM*"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_getJavaVM"
        }
    .end annotation
.end method

.method public static native loadGlobal(Ljava/lang/String;)V
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_loadGlobal"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
        withEnv = true
    .end annotation
.end method

.method public static native newGlobalRef(Ljava/lang/Object;)Lorg/bytedeco/javacpp/Pointer;
    .param p0    # Ljava/lang/Object;
        .annotation runtime Lorg/bytedeco/javacpp/annotation/Raw;
            withEnv = true
        .end annotation
    .end param
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Cast;
        value = {
            "jobject"
        }
    .end annotation

    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_newGlobalRef"
        }
    .end annotation
.end method

.method public static native totalChips()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_totalChips"
        }
    .end annotation
.end method

.method public static native totalCores()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_totalCores"
        }
    .end annotation
.end method

.method public static native totalProcessors()I
    .annotation runtime Lorg/bytedeco/javacpp/annotation/Name;
        value = {
            "JavaCPP_totalProcessors"
        }
    .end annotation
.end method
