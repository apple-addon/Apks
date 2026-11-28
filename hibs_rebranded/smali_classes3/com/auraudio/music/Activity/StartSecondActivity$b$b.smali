.class public Lcom/auraudio/music/Activity/StartSecondActivity$b$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/StartSecondActivity$b;->setimageView(Landroid/graphics/Bitmap;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:Lcom/auraudio/music/Activity/StartSecondActivity$b;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/StartSecondActivity$b;Landroid/graphics/Bitmap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b$b;->b:Lcom/auraudio/music/Activity/StartSecondActivity$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b$b;->a:Landroid/graphics/Bitmap;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b$b;->b:Lcom/auraudio/music/Activity/StartSecondActivity$b;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/StartSecondActivity$b;->a:Lcom/auraudio/music/Activity/StartSecondActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/StartSecondActivity;->v3(Lcom/auraudio/music/Activity/StartSecondActivity;)LP6/c;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Activity/StartSecondActivity$b$b;->a:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, LP6/c;->o(Landroid/graphics/Bitmap;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
