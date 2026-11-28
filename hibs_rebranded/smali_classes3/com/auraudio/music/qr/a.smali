.class public final synthetic Lcom/auraudio/music/qr/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/FileFilter;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/qr/QrManager;

.field public final synthetic b:Ljava/io/File;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/qr/QrManager;Ljava/io/File;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/qr/a;->a:Lcom/auraudio/music/qr/QrManager;

    iput-object p2, p0, Lcom/auraudio/music/qr/a;->b:Ljava/io/File;

    iput-object p3, p0, Lcom/auraudio/music/qr/a;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/io/File;)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/a;->a:Lcom/auraudio/music/qr/QrManager;

    iget-object v1, p0, Lcom/auraudio/music/qr/a;->b:Ljava/io/File;

    iget-object v2, p0, Lcom/auraudio/music/qr/a;->c:Ljava/lang/String;

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/qr/QrManager;->b(Lcom/auraudio/music/qr/QrManager;Ljava/io/File;Ljava/lang/String;Ljava/io/File;)Z

    move-result p1

    return p1
.end method
