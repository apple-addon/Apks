.class public final Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;
.super Landroidx/lifecycle/AndroidViewModel;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R/\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u00068F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u0004\u0008\u000c\u0010\rR/\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\t\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;",
        "Landroidx/lifecycle/AndroidViewModel;",
        "Landroid/app/Application;",
        "application",
        "<init>",
        "(Landroid/app/Application;)V",
        "Lcom/apple/android/music/ui/modal/O0;",
        "<set-?>",
        "showBottomSheet$delegate",
        "Lz0/t0;",
        "getShowBottomSheet",
        "()Lcom/apple/android/music/ui/modal/O0;",
        "setShowBottomSheet",
        "(Lcom/apple/android/music/ui/modal/O0;)V",
        "showBottomSheet",
        "Lcom/apple/android/music/ui/modal/a;",
        "showAlertDialog$delegate",
        "getShowAlertDialog",
        "()Lcom/apple/android/music/ui/modal/a;",
        "setShowAlertDialog",
        "(Lcom/apple/android/music/ui/modal/a;)V",
        "showAlertDialog",
        "app_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final showAlertDialog$delegate:Lz0/t0;

.field private final showBottomSheet$delegate:Lz0/t0;


# direct methods
.method public constructor <init>(Landroid/app/Application;)V
    .locals 1

    .line 1
    const-string v0, "application"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Landroidx/lifecycle/AndroidViewModel;-><init>(Landroid/app/Application;)V

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iput-object v0, p0, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->showBottomSheet$delegate:Lz0/t0;

    .line 15
    .line 16
    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->showAlertDialog$delegate:Lz0/t0;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final getShowAlertDialog()Lcom/apple/android/music/ui/modal/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->showAlertDialog$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/ui/modal/a;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getShowBottomSheet()Lcom/apple/android/music/ui/modal/O0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->showBottomSheet$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lcom/apple/android/music/ui/modal/O0;

    .line 8
    .line 9
    return-object p0
.end method

.method public final setShowAlertDialog(Lcom/apple/android/music/ui/modal/a;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->showAlertDialog$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final setShowBottomSheet(Lcom/apple/android/music/ui/modal/O0;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/ui/fragment/ComposeHostViewModel;->showBottomSheet$delegate:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
