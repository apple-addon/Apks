.class public Lcom/auraudio/music/Cayin/CayinLanActivity$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/CayinLanActivity;->D3()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Cayin/CayinLanActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLanActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLanActivity$a;->a:Lcom/auraudio/music/Cayin/CayinLanActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLanActivity$a;->a:Lcom/auraudio/music/Cayin/CayinLanActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLanActivity;->z3(Lcom/auraudio/music/Cayin/CayinLanActivity;)Lt5/A;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lt5/A;->onSearchClick()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
