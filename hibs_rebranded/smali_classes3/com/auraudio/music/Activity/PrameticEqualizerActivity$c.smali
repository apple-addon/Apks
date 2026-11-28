.class public Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Activity/PrameticEqualizerActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation


# instance fields
.field public a:I

.field public b:LE4/a;

.field public final synthetic c:Lcom/auraudio/music/Activity/PrameticEqualizerActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/PrameticEqualizerActivity;LE4/a;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;->c:Lcom/auraudio/music/Activity/PrameticEqualizerActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;->b:LE4/a;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;->a:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    iget v0, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;->a:I

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Activity/PrameticEqualizerActivity$c;->b:LE4/a;

    .line 8
    .line 9
    invoke-virtual {v1}, LE4/a;->c()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p1, v0, v1, p2}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
