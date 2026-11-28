.class public final synthetic Lcom/auraudio/music/ui/adapters/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/E;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/c;->a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    iput p2, p0, Lcom/auraudio/music/ui/adapters/c;->b:I

    return-void
.end method


# virtual methods
.method public final subscribe(Lja/D;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/c;->a:Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;

    .line 2
    .line 3
    iget v1, p0, Lcom/auraudio/music/ui/adapters/c;->b:I

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;->d(Lcom/auraudio/music/ui/adapters/AlbumMediaListRecleAdapter;ILja/D;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
