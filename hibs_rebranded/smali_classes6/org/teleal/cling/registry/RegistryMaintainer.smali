.class public Lorg/teleal/cling/registry/RegistryMaintainer;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field private static log:Ljava/util/logging/Logger;


# instance fields
.field private final registry:Lorg/teleal/cling/registry/RegistryImpl;

.field private final sleepIntervalMillis:I

.field private volatile stopped:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lorg/teleal/cling/registry/RegistryMaintainer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    sput-object v0, Lorg/teleal/cling/registry/RegistryMaintainer;->log:Ljava/util/logging/Logger;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Lorg/teleal/cling/registry/RegistryImpl;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->stopped:Z

    .line 6
    .line 7
    iput-object p1, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->registry:Lorg/teleal/cling/registry/RegistryImpl;

    .line 8
    .line 9
    iput p2, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->sleepIntervalMillis:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->stopped:Z

    .line 3
    .line 4
    sget-object v0, Lorg/teleal/cling/registry/RegistryMaintainer;->log:Ljava/util/logging/Logger;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "Running registry maintenance loop every milliseconds: "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    iget v2, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->sleepIntervalMillis:I

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    :goto_0
    iget-boolean v0, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->stopped:Z

    .line 29
    .line 30
    if-nez v0, :cond_0

    .line 31
    .line 32
    :try_start_0
    iget-object v0, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->registry:Lorg/teleal/cling/registry/RegistryImpl;

    .line 33
    .line 34
    invoke-virtual {v0}, Lorg/teleal/cling/registry/RegistryImpl;->maintain()V

    .line 35
    .line 36
    .line 37
    iget v0, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->sleepIntervalMillis:I

    .line 38
    .line 39
    int-to-long v0, v0

    .line 40
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :catch_0
    move-exception v0

    .line 45
    new-instance v1, Ljava/lang/RuntimeException;

    .line 46
    .line 47
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 48
    .line 49
    .line 50
    throw v1

    .line 51
    :cond_0
    sget-object v0, Lorg/teleal/cling/registry/RegistryMaintainer;->log:Ljava/util/logging/Logger;

    .line 52
    .line 53
    const-string v1, "Stopped status on thread received, ending maintenance loop"

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 56
    .line 57
    .line 58
    return-void
.end method

.method public stop()V
    .locals 2

    .line 1
    sget-object v0, Lorg/teleal/cling/registry/RegistryMaintainer;->log:Ljava/util/logging/Logger;

    .line 2
    .line 3
    const-string v1, "Setting stopped status on thread"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/logging/Logger;->fine(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x1

    .line 9
    iput-boolean v0, p0, Lorg/teleal/cling/registry/RegistryMaintainer;->stopped:Z

    .line 10
    .line 11
    return-void
.end method
