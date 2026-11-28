.class Lcom/apple/android/music/commerce/activities/StoreBaseActivity$1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/lifecycle/K;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/commerce/activities/StoreBaseActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/lifecycle/K<",
        "LG7/a;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/commerce/activities/StoreBaseActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$1;->this$0:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onChanged(LG7/a;)V
    .locals 2

    .line 2
    sget v0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->n0:I

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 3
    iget-object p0, p0, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$1;->this$0:Lcom/apple/android/music/commerce/activities/StoreBaseActivity;

    .line 4
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 5
    iget-object v0, p1, LG7/a;->c:Ljava/lang/String;

    .line 6
    iget-object v0, p1, LG7/a;->d:Ljava/lang/String;

    const-string v1, "tag_pipl"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 7
    new-instance p1, Lcom/apple/android/music/utils/K0;

    const-string v0, "pipl_required"

    invoke-direct {p1, v0}, Lcom/apple/android/music/utils/K0;-><init>(Ljava/lang/String;)V

    .line 8
    const-string v0, ""

    iput-object v0, p1, Lcom/apple/android/music/utils/K0;->c:Ljava/lang/String;

    .line 9
    iput-object v1, p1, Lcom/apple/android/music/utils/K0;->b:Ljava/lang/String;

    .line 10
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->q0(Lcom/apple/android/music/utils/K0;)V

    return-void

    .line 11
    :cond_0
    iget-object v0, p1, LG7/a;->c:Ljava/lang/String;

    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity;->i0(LG7/a;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onChanged(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LG7/a;

    invoke-virtual {p0, p1}, Lcom/apple/android/music/commerce/activities/StoreBaseActivity$1;->onChanged(LG7/a;)V

    return-void
.end method
