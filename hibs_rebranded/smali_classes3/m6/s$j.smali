.class public Lm6/s$j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lm6/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "j"
.end annotation


# instance fields
.field public a:Lm6/u;

.field public final synthetic b:Lm6/s;


# direct methods
.method public constructor <init>(Lm6/s;Lm6/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lm6/s$j;->b:Lm6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lm6/s$j;->a:Lm6/u;

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(Lm6/s$j;)Lm6/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lm6/s$j;->a:Lm6/u;

    .line 2
    .line 3
    return-object p0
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
    invoke-static {}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->getInstance()Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    new-instance p2, Lm6/s$j$a;

    .line 6
    .line 7
    invoke-direct {p2, p0, p3}, Lm6/s$j$a;-><init>(Lm6/s$j;I)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/auraudio/music/smartplayer/online/tidal/TidalManager;->isSubscriptionHiFi(Lc6/a;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
