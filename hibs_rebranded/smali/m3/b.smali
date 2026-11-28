.class public final synthetic Lm3/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/view/View;

.field public final synthetic b:Lcom/facebook/appevents/aam/MetadataViewObserver;


# direct methods
.method public synthetic constructor <init>(Landroid/view/View;Lcom/facebook/appevents/aam/MetadataViewObserver;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm3/b;->a:Landroid/view/View;

    .line 5
    .line 6
    iput-object p2, p0, Lm3/b;->b:Lcom/facebook/appevents/aam/MetadataViewObserver;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm3/b;->a:Landroid/view/View;

    .line 2
    .line 3
    iget-object v1, p0, Lm3/b;->b:Lcom/facebook/appevents/aam/MetadataViewObserver;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lcom/facebook/appevents/aam/MetadataViewObserver;->a(Landroid/view/View;Lcom/facebook/appevents/aam/MetadataViewObserver;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
