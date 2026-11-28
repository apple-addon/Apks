.class public final synthetic Lz5/L;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Lz5/P;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Landroid/content/Context;

.field public final synthetic d:Ly4/d;

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Lz5/P;Ljava/util/List;Landroid/content/Context;Ly4/d;LP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lz5/L;->a:Lz5/P;

    .line 5
    .line 6
    iput-object p2, p0, Lz5/L;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lz5/L;->c:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p4, p0, Lz5/L;->d:Ly4/d;

    .line 11
    .line 12
    iput-object p5, p0, Lz5/L;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 10

    .line 1
    iget-object v0, p0, Lz5/L;->a:Lz5/P;

    .line 2
    .line 3
    iget-object v1, p0, Lz5/L;->b:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Lz5/L;->c:Landroid/content/Context;

    .line 6
    .line 7
    iget-object v3, p0, Lz5/L;->d:Ly4/d;

    .line 8
    .line 9
    iget-object v4, p0, Lz5/L;->e:LP6/A;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    move-object v6, p2

    .line 13
    move v7, p3

    .line 14
    move-wide v8, p4

    .line 15
    invoke-static/range {v0 .. v9}, Lz5/P;->E(Lz5/P;Ljava/util/List;Landroid/content/Context;Ly4/d;LP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
