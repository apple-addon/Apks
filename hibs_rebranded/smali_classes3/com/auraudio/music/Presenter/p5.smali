.class public final synthetic Lcom/auraudio/music/Presenter/p5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroid/graphics/Bitmap;

.field public final synthetic e:LZ6/q;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Lo5/a;


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper;IILandroid/graphics/Bitmap;LZ6/q;Ljava/lang/String;Lo5/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/p5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    .line 5
    .line 6
    iput p2, p0, Lcom/auraudio/music/Presenter/p5;->b:I

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/Presenter/p5;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/auraudio/music/Presenter/p5;->d:Landroid/graphics/Bitmap;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/Presenter/p5;->e:LZ6/q;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/auraudio/music/Presenter/p5;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/auraudio/music/Presenter/p5;->g:Lo5/a;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/p5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper;

    iget v1, p0, Lcom/auraudio/music/Presenter/p5;->b:I

    iget v2, p0, Lcom/auraudio/music/Presenter/p5;->c:I

    iget-object v3, p0, Lcom/auraudio/music/Presenter/p5;->d:Landroid/graphics/Bitmap;

    iget-object v4, p0, Lcom/auraudio/music/Presenter/p5;->e:LZ6/q;

    iget-object v5, p0, Lcom/auraudio/music/Presenter/p5;->f:Ljava/lang/String;

    iget-object v6, p0, Lcom/auraudio/music/Presenter/p5;->g:Lo5/a;

    invoke-static/range {v0 .. v6}, Lcom/auraudio/music/Presenter/UsbHidHelper;->m(Lcom/auraudio/music/Presenter/UsbHidHelper;IILandroid/graphics/Bitmap;LZ6/q;Ljava/lang/String;Lo5/a;)V

    return-void
.end method
