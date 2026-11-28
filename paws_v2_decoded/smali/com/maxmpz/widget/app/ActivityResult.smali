.class public Lcom/maxmpz/widget/app/ActivityResult;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public final activity:Landroid/app/Activity;

.field public final data:Landroid/content/Intent;

.field public final request:I

.field public final result:I


# direct methods
.method public constructor <init>(Landroid/app/Activity;IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/maxmpz/widget/app/ActivityResult;->activity:Landroid/app/Activity;

    .line 5
    .line 6
    iput p2, p0, Lcom/maxmpz/widget/app/ActivityResult;->request:I

    .line 7
    .line 8
    iput p3, p0, Lcom/maxmpz/widget/app/ActivityResult;->result:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/maxmpz/widget/app/ActivityResult;->data:Landroid/content/Intent;

    .line 11
    .line 12
    return-void
.end method
