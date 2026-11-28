.class Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "ViewHolder"
.end annotation


# instance fields
.field private check_sampling:Landroid/widget/CheckBox;

.field private sampling_item_text:Landroid/widget/TextView;

.field final synthetic this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->this$0:Lcom/auraudio/music/ui/adapters/VolumnModeAdapter;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public static synthetic access$000(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->sampling_item_text:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$002(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;Landroid/widget/TextView;)Landroid/widget/TextView;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->sampling_item_text:Landroid/widget/TextView;

    .line 2
    .line 3
    return-object p1
.end method

.method public static synthetic access$100(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->check_sampling:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic access$102(Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;Landroid/widget/CheckBox;)Landroid/widget/CheckBox;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/VolumnModeAdapter$ViewHolder;->check_sampling:Landroid/widget/CheckBox;

    .line 2
    .line 3
    return-object p1
.end method
