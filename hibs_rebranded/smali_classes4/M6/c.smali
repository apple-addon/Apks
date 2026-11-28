.class public final synthetic LM6/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LM6/d;

.field public final synthetic b:Landroid/widget/ImageView;

.field public final synthetic c:Landroid/graphics/Bitmap;


# direct methods
.method public synthetic constructor <init>(LM6/d;Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LM6/c;->a:LM6/d;

    .line 5
    .line 6
    iput-object p2, p0, LM6/c;->b:Landroid/widget/ImageView;

    .line 7
    .line 8
    iput-object p3, p0, LM6/c;->c:Landroid/graphics/Bitmap;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, LM6/c;->a:LM6/d;

    .line 2
    .line 3
    iget-object v1, p0, LM6/c;->b:Landroid/widget/ImageView;

    .line 4
    .line 5
    iget-object v2, p0, LM6/c;->c:Landroid/graphics/Bitmap;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, LM6/d;->u1(LM6/d;Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
