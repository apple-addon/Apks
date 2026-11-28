.class public Lr7/U$o;
.super Lr7/U$q;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr7/U;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "o"
.end annotation


# instance fields
.field public final b:Lr7/Z;

.field public final synthetic c:Lr7/U;


# direct methods
.method public constructor <init>(Lr7/U;Lr7/Z;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lr7/U$o;->c:Lr7/U;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lr7/U$q;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iput-object p2, p0, Lr7/U$o;->b:Lr7/Z;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public a(Lr7/I;Lr7/G;)Lr7/U$q;
    .locals 1

    .line 1
    iget-object p1, p0, Lr7/U$o;->b:Lr7/Z;

    .line 2
    .line 3
    invoke-static {p1}, Lr7/U;->b(Lr7/Z;)Ljava/lang/reflect/Method;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-virtual {p1, p2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 9
    .line 10
    .line 11
    :try_start_0
    iget-object p2, p0, Lr7/U$o;->b:Lr7/Z;

    .line 12
    .line 13
    iget-object v0, p0, Lr7/U$o;->c:Lr7/U;

    .line 14
    .line 15
    invoke-static {v0}, Lr7/U;->a(Lr7/U;)Ljava/util/ArrayList;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {p1, p2, v0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :catch_0
    move-exception p1

    .line 28
    const-string p2, "PushParser"

    .line 29
    .line 30
    const-string v0, "Error while invoking tap callback"

    .line 31
    .line 32
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 33
    .line 34
    .line 35
    :goto_0
    iget-object p1, p0, Lr7/U$o;->c:Lr7/U;

    .line 36
    .line 37
    invoke-static {p1}, Lr7/U;->a(Lr7/U;)Ljava/util/ArrayList;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 42
    .line 43
    .line 44
    const/4 p1, 0x0

    .line 45
    return-object p1
.end method
