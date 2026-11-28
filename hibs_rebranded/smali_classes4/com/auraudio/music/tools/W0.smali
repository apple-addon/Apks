.class public final synthetic Lcom/auraudio/music/tools/W0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Landroid/content/Context;IILP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/tools/W0;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/tools/W0;->b:Landroid/content/Context;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/tools/W0;->c:I

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/tools/W0;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/auraudio/music/tools/W0;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/tools/W0;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/tools/W0;->b:Landroid/content/Context;

    iget v2, p0, Lcom/auraudio/music/tools/W0;->c:I

    iget v3, p0, Lcom/auraudio/music/tools/W0;->d:I

    iget-object v4, p0, Lcom/auraudio/music/tools/W0;->e:LP6/A;

    move-object v5, p1

    move-object v6, p2

    move v7, p3

    move-wide v8, p4

    invoke-static/range {v0 .. v9}, Lcom/auraudio/music/tools/OptionMenuUtils;->e(Ljava/util/List;Landroid/content/Context;IILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
