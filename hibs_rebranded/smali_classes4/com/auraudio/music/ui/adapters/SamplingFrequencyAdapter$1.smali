.class Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

.field final synthetic val$holder:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$1;->this$0:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$1;->val$holder:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onFocusChange(Landroid/view/View;Z)V
    .locals 1

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$1;->val$holder:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;

    .line 8
    .line 9
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->Samping_Frequency_F:Landroid/widget/RelativeLayout;

    .line 10
    .line 11
    const v0, 0x7f0603db

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {}, Lcom/auraudio/music/skinloader/a;->n()Lcom/auraudio/music/skinloader/a;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iget-object p2, p0, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$1;->val$holder:Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;

    .line 23
    .line 24
    iget-object p2, p2, Lcom/auraudio/music/ui/adapters/SamplingFrequencyAdapter$ViewHolder;->Samping_Frequency_F:Landroid/widget/RelativeLayout;

    .line 25
    .line 26
    const v0, 0x7f06040c

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p2, v0}, Lcom/auraudio/music/skinloader/a;->t0(Landroid/view/View;I)V

    .line 30
    .line 31
    .line 32
    :goto_0
    return-void
.end method
