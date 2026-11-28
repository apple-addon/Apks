.class public final synthetic LSb/o1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh/b;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lkotlin/jvm/internal/F;

.field public final synthetic d:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroidx/fragment/app/o;Ljava/lang/String;Lkotlin/jvm/internal/F;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/o1;->a:Landroidx/fragment/app/o;

    .line 5
    .line 6
    iput-object p2, p0, LSb/o1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/o1;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    iput-object p4, p0, LSb/o1;->d:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Landroid/net/Uri;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, LSb/o1;->a:Landroidx/fragment/app/o;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget-object v2, p0, LSb/o1;->b:Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {v1, p1, v2}, Lcom/apple/android/music/utils/l0;->c(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    new-instance v1, Landroid/content/Intent;

    .line 21
    .line 22
    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    const-class v2, Lcom/apple/android/music/common/activity/ChoosePictureActivity;

    .line 27
    .line 28
    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    const-string v0, "Mode"

    .line 32
    .line 33
    const/4 v2, 0x2

    .line 34
    invoke-virtual {v1, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LSb/o1;->d:Ljava/lang/String;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const-string v2, "titleOfPage"

    .line 42
    .line 43
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    :cond_0
    const-string v0, "Image"

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {v1, v0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 53
    .line 54
    .line 55
    iget-object p0, p0, LSb/o1;->c:Lkotlin/jvm/internal/F;

    .line 56
    .line 57
    iget-object p0, p0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p0, Lh/c;

    .line 60
    .line 61
    if-eqz p0, :cond_1

    .line 62
    .line 63
    const/4 p1, 0x0

    .line 64
    invoke-virtual {p0, v1, p1}, Lh/c;->a(Ljava/lang/Object;Lk2/d$a;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void
.end method
