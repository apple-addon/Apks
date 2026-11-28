.class public final synthetic Lcom/auraudio/music/qr/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;

.field public final synthetic c:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/qr/b;->a:Ljava/util/List;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/qr/b;->b:Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/qr/b;->c:LP6/A;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/qr/b;->a:Ljava/util/List;

    iget-object v1, p0, Lcom/auraudio/music/qr/b;->b:Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;

    iget-object v2, p0, Lcom/auraudio/music/qr/b;->c:LP6/A;

    move-object v3, p1

    move-object v4, p2

    move v5, p3

    move-wide v6, p4

    invoke-static/range {v0 .. v7}, Lcom/auraudio/music/qr/QrManager;->c(Ljava/util/List;Lcom/auraudio/music/qr/QrManager$OnSelectedCallback;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    return-void
.end method
