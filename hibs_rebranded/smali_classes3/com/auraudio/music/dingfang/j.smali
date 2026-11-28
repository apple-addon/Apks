.class public final synthetic Lcom/auraudio/music/dingfang/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:I

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/j;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/j;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/dingfang/j;->c:Ljava/util/List;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/dingfang/j;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/dingfang/j;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/dingfang/j;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/dingfang/j;->b:Landroid/content/Context;

    iget-object v2, p0, Lcom/auraudio/music/dingfang/j;->c:Ljava/util/List;

    iget v3, p0, Lcom/auraudio/music/dingfang/j;->d:I

    iget-object v4, p0, Lcom/auraudio/music/dingfang/j;->e:LP6/A;

    move-object v5, p1

    move-object v6, p2

    move v7, p3

    move-wide v8, p4

    invoke-static/range {v0 .. v9}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->a(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
