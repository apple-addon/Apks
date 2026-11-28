.class public Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lja/I;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->notifyPosiiotn(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lja/I<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 2
    .line 3
    iput p2, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->I3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/TextView;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 13
    .line 14
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 15
    .line 16
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->F3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/SeekBar;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-virtual {p1}, Landroid/widget/ProgressBar;->getMax()I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 25
    .line 26
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 27
    .line 28
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 29
    .line 30
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->F3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)Landroid/widget/SeekBar;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->a:I

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/widget/ProgressBar;->setProgress(I)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 4
    .line 5
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->N3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 2
    .line 3
    iget-object p1, p1, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 4
    .line 5
    invoke-static {p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->N3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->a(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public onSubscribe(Loa/c;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f$c;->b:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity$f;->a:Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;

    .line 4
    .line 5
    invoke-static {v0, p1}, Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;->v3(Lcom/auraudio/music/Activity/Activity3/RoonSettingsActivity;Loa/c;)Loa/c;

    .line 6
    .line 7
    .line 8
    return-void
.end method
