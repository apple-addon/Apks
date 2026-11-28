.class public final synthetic LC4/u;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/g;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Cayin/MainCayinLanActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LC4/u;->a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LC4/u;->a:Lcom/auraudio/music/Cayin/MainCayinLanActivity;

    .line 2
    .line 3
    check-cast p1, Lcom/auraudio/music/tools/IsFavoriteEvent;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/Cayin/MainCayinLanActivity;->w3(Lcom/auraudio/music/Cayin/MainCayinLanActivity;Lcom/auraudio/music/tools/IsFavoriteEvent;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
