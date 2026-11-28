.class public LM6/U1$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/U1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "d"
.end annotation


# instance fields
.field public final synthetic a:LM6/U1;


# direct methods
.method public constructor <init>(LM6/U1;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM6/U1$d;->a:LM6/U1;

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
    iget-object p1, p0, LM6/U1$d;->a:LM6/U1;

    .line 2
    .line 3
    invoke-static {p1, p3}, LM6/U1;->O1(LM6/U1;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
