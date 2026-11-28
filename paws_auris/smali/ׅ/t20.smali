.class public final synthetic Lׅ/t20;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic A:Ljava/lang/Object;

.field public final synthetic B:I

.field public final synthetic X:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lׅ/t20;->B:I

    .line 2
    .line 3
    iput-object p1, p0, Lׅ/t20;->A:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lׅ/t20;->X:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    # PAWS: RuStore click handlers are removed; retain only the expiry support path.
    iget v0, p0, Lׅ/t20;->B:I
    if-nez v0, :cond_done

    iget-object v1, p0, Lׅ/t20;->A:Ljava/lang/Object;
    check-cast v1, Lcom/auris/audioplayer/dialogs/ExpiredActivity;

    iget-object p1, p0, Lׅ/t20;->X:Ljava/lang/Object;
    check-cast p1, Ljava/lang/String;

    sget v0, Lcom/auris/audioplayer/dialogs/ExpiredActivity;->g:I
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;
    move-result-object v0
    invoke-static {v0, p1}, Lׅ/qq0;->L(Landroid/content/Context;Ljava/lang/String;)V
    invoke-virtual {v1}, Lcom/auris/audioplayer/BaseDialogActivity;->collapseDialog()V

    :cond_done
    return-void
.end method
