.class public final Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModelCursor$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ9/b;


# annotations
.annotation build LV9/c;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModelCursor;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZ9/b<",
        "Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;",
        ">;"
    }
.end annotation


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


# virtual methods
.method public a(Lio/objectbox/Transaction;JLio/objectbox/BoxStore;)Lio/objectbox/Cursor;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/objectbox/Transaction;",
            "J",
            "Lio/objectbox/BoxStore;",
            ")",
            "Lio/objectbox/Cursor<",
            "Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModel;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModelCursor;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/auraudio/music/database/entity/local/AlbumArtistConfigModelCursor;-><init>(Lio/objectbox/Transaction;JLio/objectbox/BoxStore;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
