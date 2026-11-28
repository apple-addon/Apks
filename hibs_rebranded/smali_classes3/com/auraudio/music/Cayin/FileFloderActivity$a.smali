.class public Lcom/auraudio/music/Cayin/FileFloderActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/FileFloderActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Comparator<",
        "Lcom/auraudio/music/tools/StorageModel;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/FileFloderActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/FileFloderActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$a;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Lcom/auraudio/music/tools/StorageModel;Lcom/auraudio/music/tools/StorageModel;)I
    .locals 0

    .line 1
    iget p2, p2, Lcom/auraudio/music/tools/StorageModel;->sortValue:I

    .line 2
    .line 3
    iget p1, p1, Lcom/auraudio/music/tools/StorageModel;->sortValue:I

    .line 4
    .line 5
    sub-int/2addr p2, p1

    .line 6
    return p2
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/auraudio/music/tools/StorageModel;

    .line 2
    .line 3
    check-cast p2, Lcom/auraudio/music/tools/StorageModel;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lcom/auraudio/music/Cayin/FileFloderActivity$a;->a(Lcom/auraudio/music/tools/StorageModel;Lcom/auraudio/music/tools/StorageModel;)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    return p1
.end method
