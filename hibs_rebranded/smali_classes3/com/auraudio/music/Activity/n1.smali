.class public final synthetic Lcom/auraudio/music/Activity/n1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Activity/EqActivity;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/Activity/n1;->a:Lcom/auraudio/music/Activity/EqActivity;

    iput-object p2, p0, Lcom/auraudio/music/Activity/n1;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/n1;->a:Lcom/auraudio/music/Activity/EqActivity;

    iget-object v1, p0, Lcom/auraudio/music/Activity/n1;->b:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/auraudio/music/Activity/EqActivity;->b4(Lcom/auraudio/music/Activity/EqActivity;Ljava/lang/String;)V

    return-void
.end method
