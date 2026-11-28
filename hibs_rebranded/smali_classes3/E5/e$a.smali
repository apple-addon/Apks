.class public LE5/e$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE5/e;->w(Li4/a;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LE5/e;


# direct methods
.method public constructor <init>(LE5/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LE5/e$a;->a:LE5/e;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    const v0, 0x7f0a07b9

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1, v0}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 9
    .line 10
    iget-object v1, p0, LE5/e$a;->a:LE5/e;

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-static {v1, p1, v0}, LE5/e;->u(LE5/e;Landroid/content/Context;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
