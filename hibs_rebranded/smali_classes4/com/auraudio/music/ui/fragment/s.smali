.class public final synthetic Lcom/auraudio/music/ui/fragment/s;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/app/Activity;

.field public final synthetic b:Ljava/io/File;


# direct methods
.method public synthetic constructor <init>(Landroid/app/Activity;Ljava/io/File;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/s;->a:Landroid/app/Activity;

    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/s;->b:Ljava/io/File;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/s;->a:Landroid/app/Activity;

    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/s;->b:Ljava/io/File;

    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/H;->P1(Landroid/app/Activity;Ljava/io/File;)V

    return-void
.end method
