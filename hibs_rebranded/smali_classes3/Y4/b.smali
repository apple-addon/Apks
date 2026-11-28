.class public LY4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Lio/objectbox/BoxStore;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljava/lang/Class;)LS9/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;)",
            "LS9/a<",
            "TT;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, LY4/b;->b()Lio/objectbox/BoxStore;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lio/objectbox/BoxStore;->j(Ljava/lang/Class;)LS9/a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static b()Lio/objectbox/BoxStore;
    .locals 1

    .line 1
    sget-object v0, LY4/b;->a:Lio/objectbox/BoxStore;

    .line 2
    .line 3
    return-object v0
.end method

.method public static c(Landroid/content/Context;)V
    .locals 1

    .line 1
    invoke-static {}, Lb5/a;->q()LS9/f;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-virtual {v0, p0}, LS9/f;->b(Ljava/lang/Object;)LS9/f;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p0}, LS9/f;->e()Lio/objectbox/BoxStore;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    sput-object p0, LY4/b;->a:Lio/objectbox/BoxStore;

    .line 18
    .line 19
    return-void
.end method
