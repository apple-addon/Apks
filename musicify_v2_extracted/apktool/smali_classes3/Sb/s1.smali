.class public final LSb/s1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LSb/m1;


# instance fields
.field public final synthetic a:Landroidx/fragment/app/o;

.field public final synthetic b:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Lh/k;",
            ">;>;"
        }
    .end annotation
.end field

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Landroid/net/Uri;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;Loi/a;Loi/a;Lkotlin/jvm/internal/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/o;",
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Lh/k;",
            ">;>;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Loi/a<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/internal/F<",
            "Lh/c<",
            "Landroid/net/Uri;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/s1;->a:Landroidx/fragment/app/o;

    .line 5
    .line 6
    iput-object p2, p0, LSb/s1;->b:Lkotlin/jvm/internal/F;

    .line 7
    .line 8
    iput-object p3, p0, LSb/s1;->c:Loi/a;

    .line 9
    .line 10
    iput-object p4, p0, LSb/s1;->d:Loi/a;

    .line 11
    .line 12
    iput-object p5, p0, LSb/s1;->e:Lkotlin/jvm/internal/F;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 8

    .line 1
    iget-object v5, p0, LSb/s1;->a:Landroidx/fragment/app/o;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p2

    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    invoke-virtual {p2}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    if-eqz p2, :cond_1

    .line 22
    .line 23
    const-string v1, "android.hardware.camera.any"

    .line 24
    .line 25
    invoke-virtual {p2, v1}, Landroid/content/pm/PackageManager;->hasSystemFeature(Ljava/lang/String;)Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-ne p2, v0, :cond_1

    .line 30
    .line 31
    const p2, 0x7f030020

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const p2, 0x7f030021

    .line 36
    .line 37
    .line 38
    :goto_0
    new-instance v7, Landroid/app/AlertDialog$Builder;

    .line 39
    .line 40
    new-instance v1, Lo/d;

    .line 41
    .line 42
    invoke-virtual {v5}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    const v3, 0x7f150005

    .line 47
    .line 48
    .line 49
    invoke-direct {v1, v2, v3}, Lo/d;-><init>(Landroid/content/Context;I)V

    .line 50
    .line 51
    .line 52
    invoke-direct {v7, v1}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v7, v0}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    .line 56
    .line 57
    .line 58
    invoke-virtual {v7, p1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    .line 59
    .line 60
    .line 61
    invoke-virtual {v5}, Landroidx/fragment/app/o;->requireContext()Landroid/content/Context;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getStringArray(I)[Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    const-string p1, "getStringArray(...)"

    .line 74
    .line 75
    invoke-static {v1, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    move-object p1, v1

    .line 79
    check-cast p1, [Ljava/lang/CharSequence;

    .line 80
    .line 81
    new-instance v0, LSb/n1;

    .line 82
    .line 83
    iget-object v2, p0, LSb/s1;->b:Lkotlin/jvm/internal/F;

    .line 84
    .line 85
    iget-object v3, p0, LSb/s1;->c:Loi/a;

    .line 86
    .line 87
    iget-object v4, p0, LSb/s1;->d:Loi/a;

    .line 88
    .line 89
    iget-object v6, p0, LSb/s1;->e:Lkotlin/jvm/internal/F;

    .line 90
    .line 91
    invoke-direct/range {v0 .. v6}, LSb/n1;-><init>([Ljava/lang/String;Lkotlin/jvm/internal/F;Loi/a;Loi/a;Landroidx/fragment/app/o;Lkotlin/jvm/internal/F;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v7, p1, v0}, Landroid/app/AlertDialog$Builder;->setItems([Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v7}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    .line 98
    .line 99
    .line 100
    move-result-object p0

    .line 101
    invoke-virtual {p0}, Landroid/app/Dialog;->show()V

    .line 102
    .line 103
    .line 104
    return-void
.end method
