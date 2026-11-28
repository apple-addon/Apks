.class public final synthetic Lcom/hiby/music/sdk/net/http/server/nano/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/FilenameFilter;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/io/File;Ljava/lang/String;)Z
    .locals 0

    .line 1
    invoke-static {p1, p2}, Lcom/hiby/music/sdk/net/http/server/nano/FileServer;->b(Ljava/io/File;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
