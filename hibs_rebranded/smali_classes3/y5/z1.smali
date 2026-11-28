.class public final synthetic Ly5/z1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field public final synthetic a:Ly5/I1;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ly4/d;

.field public final synthetic d:I

.field public final synthetic e:LP6/A;


# direct methods
.method public synthetic constructor <init>(Ly5/I1;Ljava/util/List;Ly4/d;ILP6/A;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly5/z1;->a:Ly5/I1;

    .line 5
    .line 6
    iput-object p2, p0, Ly5/z1;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Ly5/z1;->c:Ly4/d;

    .line 9
    .line 10
    iput p4, p0, Ly5/z1;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Ly5/z1;->e:LP6/A;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 10

    .line 1
    iget-object v0, p0, Ly5/z1;->a:Ly5/I1;

    .line 2
    .line 3
    iget-object v1, p0, Ly5/z1;->b:Ljava/util/List;

    .line 4
    .line 5
    iget-object v2, p0, Ly5/z1;->c:Ly4/d;

    .line 6
    .line 7
    iget v3, p0, Ly5/z1;->d:I

    .line 8
    .line 9
    iget-object v4, p0, Ly5/z1;->e:LP6/A;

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
    invoke-static/range {v0 .. v9}, Ly5/I1;->O1(Ly5/I1;Ljava/util/List;Ly4/d;ILP6/A;Landroid/widget/AdapterView;Landroid/view/View;IJ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
