.class public final synthetic Lcom/auraudio/music/Presenter/u5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper;

.field public final synthetic b:I

.field public final synthetic c:LZ6/q;

.field public final synthetic d:Lo5/a;

.field public final synthetic e:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;ILZ6/q;Lo5/a;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/u5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/Presenter/u5;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/u5;->c:LZ6/q;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Presenter/u5;->d:Lo5/a;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/Presenter/u5;->e:Landroid/graphics/Bitmap;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/u5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    iget v1, p0, Lcom/auraudio/music/Presenter/u5;->b:I

    iget-object v2, p0, Lcom/auraudio/music/Presenter/u5;->c:LZ6/q;

    iget-object v3, p0, Lcom/auraudio/music/Presenter/u5;->d:Lo5/a;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/u5;->e:Landroid/graphics/Bitmap;

    invoke-static {v0, v1, v2, v3, v4}, Lcom/auraudio/music/Presenter/UsbHidHelper;->e(Lcom/auraudio/music/Presenter/UsbHidHelper;ILZ6/q;Lo5/a;Landroid/graphics/Bitmap;)V

    return-void
.end method
