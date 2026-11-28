.class public LE5/f$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE5/f;->E(Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field public final synthetic c:I

.field public final synthetic d:LE5/f;


# direct methods
.method public constructor <init>(LE5/f;LP6/A;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LE5/f$d;->d:LE5/f;

    .line 2
    .line 3
    iput-object p2, p0, LE5/f$d;->a:LP6/A;

    .line 4
    .line 5
    iput-object p3, p0, LE5/f$d;->b:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 6
    .line 7
    iput p4, p0, LE5/f$d;->c:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, LE5/f$d;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LE5/f$d;->d:LE5/f;

    .line 7
    .line 8
    iget-object v0, p0, LE5/f$d;->b:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 9
    .line 10
    iget v1, p0, LE5/f$d;->c:I

    .line 11
    .line 12
    invoke-static {p1, v0, v1}, LE5/f;->A(LE5/f;Lcom/auraudio/music/tools/DspPluginItemInfo;I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
