.class public Lcom/apple/android/music/commerce/model/CommerceBaseResponse;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0016\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0004\u0008\u0012\u0010\u0013R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019\"\u0004\u0008\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u0006\"\u0004\u0008\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\"\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;",
        "",
        "<init>",
        "()V",
        "",
        "getUserPresentableError",
        "()Ljava/lang/String;",
        "Landroid/os/Bundle;",
        "getErrorAsBundle",
        "()Landroid/os/Bundle;",
        "",
        "hasError",
        "()Z",
        "Ljava/lang/Integer;",
        "responseCode",
        "Ljava/lang/Integer;",
        "getResponseCode",
        "()Ljava/lang/Integer;",
        "setResponseCode",
        "(Ljava/lang/Integer;)V",
        "",
        "LJ7/c;",
        "errors",
        "[LJ7/c;",
        "getErrors",
        "()[LJ7/c;",
        "setErrors",
        "([LJ7/c;)V",
        "error",
        "Ljava/lang/String;",
        "getError",
        "setError",
        "(Ljava/lang/String;)V",
        "Lcom/apple/android/music/commerce/model/ErrorDialog;",
        "dialog",
        "Lcom/apple/android/music/commerce/model/ErrorDialog;",
        "getDialog",
        "()Lcom/apple/android/music/commerce/model/ErrorDialog;",
        "setDialog",
        "(Lcom/apple/android/music/commerce/model/ErrorDialog;)V",
        "Companion",
        "StoreApi_musicRelease"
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
.field public static final Companion:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;


# instance fields
.field private dialog:Lcom/apple/android/music/commerce/model/ErrorDialog;

.field private error:Ljava/lang/String;

.field private errors:[LJ7/c;

.field private responseCode:Ljava/lang/Integer;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->Companion:Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final getDialog()Lcom/apple/android/music/commerce/model/ErrorDialog;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->dialog:Lcom/apple/android/music/commerce/model/ErrorDialog;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getError()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->error:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getErrorAsBundle()Landroid/os/Bundle;
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getUserPresentableError()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, Landroid/os/Bundle;

    .line 8
    .line 9
    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    .line 10
    .line 11
    .line 12
    const-string v1, "dialog_message"

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->getUserPresentableError()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {v0, v1, p0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object v0

    .line 22
    :cond_0
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method

.method public final getErrors()[LJ7/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->errors:[LJ7/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getResponseCode()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->responseCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public getUserPresentableError()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->error:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final hasError()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->error:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_2

    .line 5
    .line 6
    iget-object p0, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->errors:[LJ7/c;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p0, :cond_1

    .line 10
    .line 11
    array-length p0, p0

    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    move p0, v1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    move p0, v0

    .line 17
    :goto_0
    xor-int/2addr p0, v1

    .line 18
    if-ne p0, v1, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    return v0

    .line 22
    :cond_2
    :goto_1
    return v1
.end method

.method public final setDialog(Lcom/apple/android/music/commerce/model/ErrorDialog;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->dialog:Lcom/apple/android/music/commerce/model/ErrorDialog;

    .line 2
    .line 3
    return-void
.end method

.method public final setError(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->error:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final setErrors([LJ7/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->errors:[LJ7/c;

    .line 2
    .line 3
    return-void
.end method

.method public final setResponseCode(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/commerce/model/CommerceBaseResponse;->responseCode:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
