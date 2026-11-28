.class public final synthetic Lcom/auraudio/music/dingfang/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILjava/lang/String;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/i;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/i;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/dingfang/i;->c:Ljava/util/List;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/dingfang/i;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/dingfang/i;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/auraudio/music/dingfang/i;->f:LP6/A;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 12

    .line 1
    move-object v0, p0

    iget-object v1, v0, Lcom/auraudio/music/dingfang/i;->a:Ljava/util/List;

    iget-object v2, v0, Lcom/auraudio/music/dingfang/i;->b:Landroid/content/Context;

    iget-object v3, v0, Lcom/auraudio/music/dingfang/i;->c:Ljava/util/List;

    iget v4, v0, Lcom/auraudio/music/dingfang/i;->d:I

    iget-object v5, v0, Lcom/auraudio/music/dingfang/i;->e:Ljava/lang/String;

    iget-object v6, v0, Lcom/auraudio/music/dingfang/i;->f:LP6/A;

    move-object v7, p1

    move-object v8, p2

    move v9, p3

    move-wide/from16 v10, p4

    invoke-static/range {v1 .. v11}, Lcom/auraudio/music/dingfang/DingFanOptionMenuUtil;->c(Ljava/util/List;Landroid/content/Context;Ljava/util/List;ILjava/lang/String;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
