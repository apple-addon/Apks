.class public final Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/storeapi/stores/AccountStore;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AccountTable"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R*\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\u0008\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0008\u0010\t\"\u0004\u0008\n\u0010\u000bR\u001e\u0010\u000c\u001a\u0004\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;",
        "",
        "<init>",
        "()V",
        "accounts",
        "Ljava/util/ArrayList;",
        "Lcom/apple/android/music/storeapi/model/Account;",
        "Lkotlin/collections/ArrayList;",
        "getAccounts",
        "()Ljava/util/ArrayList;",
        "setAccounts",
        "(Ljava/util/ArrayList;)V",
        "activeAccount",
        "",
        "getActiveAccount",
        "()Ljava/lang/Integer;",
        "setActiveAccount",
        "(Ljava/lang/Integer;)V",
        "Ljava/lang/Integer;",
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


# instance fields
.field private accounts:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/storeapi/model/Account;",
            ">;"
        }
    .end annotation
.end field

.field private activeAccount:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;->accounts:Ljava/util/ArrayList;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final getAccounts()Ljava/util/ArrayList;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/storeapi/model/Account;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;->accounts:Ljava/util/ArrayList;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getActiveAccount()Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;->activeAccount:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object p0
.end method

.method public final setAccounts(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/apple/android/music/storeapi/model/Account;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;->accounts:Ljava/util/ArrayList;

    .line 7
    .line 8
    return-void
.end method

.method public final setActiveAccount(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/AccountStore$AccountTable;->activeAccount:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method
