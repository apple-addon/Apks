.class public final synthetic Lcom/auraudio/music/widget/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lra/o;


# instance fields
.field public final synthetic a:[B

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>([BI)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/auraudio/music/widget/o;->a:[B

    iput p2, p0, Lcom/auraudio/music/widget/o;->b:I

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/widget/o;->a:[B

    iget v1, p0, Lcom/auraudio/music/widget/o;->b:I

    check-cast p1, [B

    invoke-static {v0, v1, p1}, Lcom/auraudio/music/widget/m$h;->a([BI[B)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method
