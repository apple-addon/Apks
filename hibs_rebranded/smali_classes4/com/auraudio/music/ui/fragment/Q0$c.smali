.class public Lcom/auraudio/music/ui/fragment/Q0$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Q0;->S1(Lcom/auraudio/music/tools/DspPluginItemInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LP6/A;

.field public final synthetic b:Lcom/auraudio/music/tools/DspPluginItemInfo;

.field public final synthetic c:Lcom/auraudio/music/ui/fragment/Q0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Q0;LP6/A;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$c;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/fragment/Q0$c;->a:LP6/A;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/auraudio/music/ui/fragment/Q0$c;->b:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$c;->a:LP6/A;

    .line 2
    .line 3
    invoke-virtual {p1}, LP6/A;->dismiss()V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$c;->c:Lcom/auraudio/music/ui/fragment/Q0;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/Q0$c;->b:Lcom/auraudio/music/tools/DspPluginItemInfo;

    .line 9
    .line 10
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/Q0;->x1(Lcom/auraudio/music/ui/fragment/Q0;Lcom/auraudio/music/tools/DspPluginItemInfo;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
