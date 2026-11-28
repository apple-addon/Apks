.class public Lcom/youth/banner/Banner$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/youth/banner/Banner$b;->instantiateItem(Landroid/view/ViewGroup;I)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/youth/banner/Banner$b;


# direct methods
.method public constructor <init>(Lcom/youth/banner/Banner$b;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/youth/banner/Banner$b$a;->b:Lcom/youth/banner/Banner$b;

    .line 2
    .line 3
    iput p2, p0, Lcom/youth/banner/Banner$b$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/youth/banner/Banner$b$a;->b:Lcom/youth/banner/Banner$b;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/youth/banner/Banner$b;->a:Lcom/youth/banner/Banner;

    .line 4
    .line 5
    iget-object p1, p1, Lcom/youth/banner/Banner;->a:Ljava/lang/String;

    .line 6
    .line 7
    const-string v0, "\u4f60\u6b63\u5728\u4f7f\u7528\u65e7\u7248\u70b9\u51fb\u4e8b\u4ef6\u63a5\u53e3\uff0c\u4e0b\u6807\u662f\u4ece1\u5f00\u59cb\uff0c\u4e3a\u4e86\u4f53\u9a8c\u8bf7\u66f4\u6362\u4e3asetOnBannerListener\uff0c\u4e0b\u6807\u4ece0\u5f00\u59cb\u8ba1\u7b97"

    .line 8
    .line 9
    invoke-static {p1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/youth/banner/Banner$b$a;->b:Lcom/youth/banner/Banner$b;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/youth/banner/Banner$b;->a:Lcom/youth/banner/Banner;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/youth/banner/Banner;->j(Lcom/youth/banner/Banner;)Lv9/a;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iget v0, p0, Lcom/youth/banner/Banner$b$a;->a:I

    .line 21
    .line 22
    invoke-interface {p1, v0}, Lv9/a;->a(I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
