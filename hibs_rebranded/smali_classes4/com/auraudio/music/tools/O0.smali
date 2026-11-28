.class public final synthetic Lcom/auraudio/music/tools/O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/tools/HiddenFoldersStorage;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/tools/HiddenFoldersStorage;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/tools/O0;->a:Lcom/auraudio/music/tools/HiddenFoldersStorage;

    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/O0;->a:Lcom/auraudio/music/tools/HiddenFoldersStorage;

    check-cast p1, Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    invoke-static {v0, p1, p2}, Lcom/auraudio/music/tools/HiddenFoldersStorage;->a(Lcom/auraudio/music/tools/HiddenFoldersStorage;Ljava/lang/String;Ljava/lang/String;)I

    move-result p1

    return p1
.end method
