.class Lcom/auraudio/music/tools/ThemeColorProducteFactory$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO0/b$d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/tools/ThemeColorProducteFactory;->setTheMostOfColor(Landroid/graphics/Bitmap;Landroid/widget/RelativeLayout;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic val$layout:Landroid/widget/RelativeLayout;


# direct methods
.method public constructor <init>(Landroid/widget/RelativeLayout;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$2;->val$layout:Landroid/widget/RelativeLayout;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onGenerated(LO0/b;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, LO0/b;->z()Ljava/util/List;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->access$200(Ljava/util/List;)LO0/b$e;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1}, LO0/b$e;->e()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    iget-object v0, p0, Lcom/auraudio/music/tools/ThemeColorProducteFactory$2;->val$layout:Landroid/widget/RelativeLayout;

    .line 16
    .line 17
    invoke-static {p1, v0}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->access$000(ILandroid/widget/RelativeLayout;)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-static {}, Lcom/auraudio/music/tools/ThemeColorProducteFactory;->access$300()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const-string v0, "swatch is null!!!!!!!!"

    .line 26
    .line 27
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    :goto_0
    return-void
.end method
