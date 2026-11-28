.class public LU2/e;
.super LT2/q;
.source "SourceFile"

# interfaces
.implements LU2/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU2/e$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LT2/q<",
        "Landroid/os/ParcelFileDescriptor;",
        ">;",
        "LU2/b<",
        "Landroid/net/Uri;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .line 1
    const-class v0, LT2/d;

    invoke-static {v0, p1}, LI2/l;->b(Ljava/lang/Class;Landroid/content/Context;)LT2/l;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LU2/e;-><init>(Landroid/content/Context;LT2/l;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LT2/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LT2/l<",
            "LT2/d;",
            "Landroid/os/ParcelFileDescriptor;",
            ">;)V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, LT2/q;-><init>(Landroid/content/Context;LT2/l;)V

    return-void
.end method


# virtual methods
.method public b(Landroid/content/Context;Ljava/lang/String;)LN2/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            ")",
            "LN2/c<",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN2/e;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v0, p1, p2}, LN2/e;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public c(Landroid/content/Context;Landroid/net/Uri;)LN2/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/net/Uri;",
            ")",
            "LN2/c<",
            "Landroid/os/ParcelFileDescriptor;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LN2/f;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, LN2/f;-><init>(Landroid/content/Context;Landroid/net/Uri;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
