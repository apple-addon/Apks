.class public Lorg/teleal/cling/Main;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 2
    .line 3
    const-string v0, "Starting Cling..."

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    new-instance v0, Lorg/teleal/cling/UpnpServiceImpl;

    .line 9
    .line 10
    new-instance v1, Lorg/teleal/cling/Main$1;

    .line 11
    .line 12
    invoke-direct {v1}, Lorg/teleal/cling/Main$1;-><init>()V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    new-array v2, v2, [Lorg/teleal/cling/registry/RegistryListener;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v1, v2, v3

    .line 20
    .line 21
    invoke-direct {v0, v2}, Lorg/teleal/cling/UpnpServiceImpl;-><init>([Lorg/teleal/cling/registry/RegistryListener;)V

    .line 22
    .line 23
    .line 24
    invoke-interface {v0}, Lorg/teleal/cling/UpnpService;->getControlPoint()Lorg/teleal/cling/controlpoint/ControlPoint;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    new-instance v2, Lorg/teleal/cling/model/message/header/STAllHeader;

    .line 29
    .line 30
    invoke-direct {v2}, Lorg/teleal/cling/model/message/header/STAllHeader;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-interface {v1, v2}, Lorg/teleal/cling/controlpoint/ControlPoint;->search(Lorg/teleal/cling/model/message/header/UpnpHeader;)V

    .line 34
    .line 35
    .line 36
    const-string v1, "Waiting 10 seconds before shutting down..."

    .line 37
    .line 38
    invoke-virtual {p0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-wide/16 v1, 0x2710

    .line 42
    .line 43
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V

    .line 44
    .line 45
    .line 46
    const-string v1, "Stopping Cling..."

    .line 47
    .line 48
    invoke-virtual {p0, v1}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 49
    .line 50
    .line 51
    invoke-interface {v0}, Lorg/teleal/cling/UpnpService;->shutdown()V

    .line 52
    .line 53
    .line 54
    return-void
.end method
