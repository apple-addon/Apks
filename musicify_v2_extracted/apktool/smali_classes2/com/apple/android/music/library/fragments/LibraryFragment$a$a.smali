.class public final Lcom/apple/android/music/library/fragments/LibraryFragment$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/library/fragments/LibraryFragment$a;->c(I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/library/fragments/LibraryFragment$a;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/library/fragments/LibraryFragment$a;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a$a;->b:Lcom/apple/android/music/library/fragments/LibraryFragment$a;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a$a;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a$a;->b:Lcom/apple/android/music/library/fragments/LibraryFragment$a;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/apple/android/music/library/fragments/LibraryFragment$a;->b:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 4
    .line 5
    iget-object v2, v1, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 6
    .line 7
    if-eqz v2, :cond_1

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/apple/android/music/common/BaseActivityFragment;->dismissKeyboard()V

    .line 10
    .line 11
    .line 12
    iget-object v0, v0, Lcom/apple/android/music/library/fragments/LibraryFragment$a;->b:Lcom/apple/android/music/library/fragments/LibraryFragment;

    .line 13
    .line 14
    iget-object v1, v0, Lcom/apple/android/music/library/fragments/LibraryFragment;->a0:Ld9/f;

    .line 15
    .line 16
    iget-object v2, v1, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-lez v2, :cond_0

    .line 25
    .line 26
    iget-object v2, v1, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 27
    .line 28
    invoke-virtual {v2}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    iget p0, p0, Lcom/apple/android/music/library/fragments/LibraryFragment$a$a;->a:I

    .line 33
    .line 34
    if-lt v2, p0, :cond_0

    .line 35
    .line 36
    iget-object v2, v1, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 37
    .line 38
    invoke-virtual {v2}, Lcom/apple/android/music/common/w0;->getItemCount()I

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-ge p0, v2, :cond_0

    .line 43
    .line 44
    iget-object v1, v1, Ld9/f;->i:Lcom/apple/android/music/common/w0;

    .line 45
    .line 46
    invoke-virtual {v1, p0}, Lcom/apple/android/music/common/w0;->getItemAtIndex(I)Lcom/apple/android/music/model/CollectionItemView;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    goto :goto_0

    .line 51
    :cond_0
    const/4 p0, 0x0

    .line 52
    :goto_0
    if-eqz p0, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-static {v0, p0}, Lcom/apple/android/music/metrics/b;->C(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 59
    .line 60
    .line 61
    :cond_1
    return-void
.end method
