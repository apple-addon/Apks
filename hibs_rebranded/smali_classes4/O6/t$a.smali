.class public LO6/t$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/t;->m()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LO6/t;


# direct methods
.method public constructor <init>(LO6/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO6/t$a;->a:LO6/t;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LO6/t$a;->a:LO6/t;

    .line 2
    .line 3
    invoke-static {p1}, LO6/t;->j(LO6/t;)Lcom/auraudio/music/ui/adapters3/q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1, p3}, Lcom/auraudio/music/ui/adapters3/q;->g(I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
