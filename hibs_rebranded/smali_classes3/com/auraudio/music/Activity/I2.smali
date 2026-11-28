.class public final synthetic Lcom/auraudio/music/Activity/I2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/k1$a;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/PEQActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/PEQActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/I2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/I2;->a:Lcom/auraudio/music/Activity/PEQActivity;

    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/PEQActivity;->D3(Lcom/auraudio/music/Activity/PEQActivity;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method
