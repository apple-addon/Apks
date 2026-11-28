.class public final synthetic Lcom/auraudio/music/ui/adapters/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/FilenameFilter;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/g;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/g;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/io/File;Ljava/lang/String;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/g;->a:Ljava/lang/String;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/g;->b:Ljava/lang/String;

    invoke-static {v0, v1, p1, p2}, Lcom/auraudio/music/ui/adapters/CoverListAdapter;->c(Ljava/lang/String;Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
