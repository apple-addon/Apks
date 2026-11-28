.class public Lio/gsonfire/gson/e$a;
.super LM9/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/gsonfire/gson/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LM9/a<",
        "LM9/g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic b:Lio/gsonfire/gson/e;


# direct methods
.method public constructor <init>(Lio/gsonfire/gson/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/gsonfire/gson/e$a;->b:Lio/gsonfire/gson/e;

    .line 2
    .line 3
    invoke-direct {p0}, LM9/a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic d(Ljava/lang/reflect/AccessibleObject;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/reflect/Method;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lio/gsonfire/gson/e$a;->f(Ljava/lang/reflect/Method;)LM9/g;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public f(Ljava/lang/reflect/Method;)LM9/g;
    .locals 2

    .line 1
    new-instance v0, LM9/g;

    .line 2
    .line 3
    invoke-static {}, Lio/gsonfire/gson/e;->a()Ljava/util/Set;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, p1, v1}, LM9/g;-><init>(Ljava/lang/reflect/Method;Ljava/util/Set;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method
