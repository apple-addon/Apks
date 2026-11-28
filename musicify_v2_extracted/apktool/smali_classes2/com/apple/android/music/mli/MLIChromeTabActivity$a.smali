.class public final Lcom/apple/android/music/mli/MLIChromeTabActivity$a;
.super Le/t;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/mli/MLIChromeTabActivity;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic d:Lcom/apple/android/music/mli/MLIChromeTabActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/mli/MLIChromeTabActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/mli/MLIChromeTabActivity$a;->d:Lcom/apple/android/music/mli/MLIChromeTabActivity;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Le/t;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object p0, p0, Lcom/apple/android/music/mli/MLIChromeTabActivity$a;->d:Lcom/apple/android/music/mli/MLIChromeTabActivity;

    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroid/app/Activity;->setResult(I)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 8
    .line 9
    .line 10
    return-void
.end method
