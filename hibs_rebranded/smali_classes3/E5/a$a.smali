.class public LE5/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LE5/a;->t(Li4/a;Lcom/auraudio/music/tools/DspPluginItemInfo;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Li4/a;

.field public final synthetic b:LE5/a;


# direct methods
.method public constructor <init>(LE5/a;Li4/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LE5/a$a;->b:LE5/a;

    .line 2
    .line 3
    iput-object p2, p0, LE5/a$a;->a:Li4/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/hiby/music/sdk/util/DspUtil;->getInstance()Lcom/hiby/music/sdk/util/DspUtil;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, LE5/a$a;->a:Li4/a;

    .line 6
    .line 7
    invoke-virtual {v1}, Li4/a;->c()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    sget-object v2, LE5/a;->d:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2, p2}, Lcom/hiby/music/sdk/util/DspUtil;->SetDspInfoInt(ILjava/lang/String;I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-static {p1, p2}, Lcom/auraudio/music/tools/DspManagerUtils;->saveCurrentDspData(Landroid/content/Context;Z)V

    .line 26
    .line 27
    .line 28
    return-void
.end method
