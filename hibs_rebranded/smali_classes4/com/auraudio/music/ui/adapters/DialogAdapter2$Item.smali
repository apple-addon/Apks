.class public Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/DialogAdapter2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Item"
.end annotation


# instance fields
.field public icResId:I

.field public onClickListener:Landroid/view/View$OnClickListener;

.field public text:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->icResId:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->text:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/ui/adapters/DialogAdapter2$Item;->onClickListener:Landroid/view/View$OnClickListener;

    .line 9
    .line 10
    return-void
.end method
