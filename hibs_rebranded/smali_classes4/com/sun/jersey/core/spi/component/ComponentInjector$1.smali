.class Lcom/sun/jersey/core/spi/component/ComponentInjector$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/security/PrivilegedAction;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/spi/component/ComponentInjector;->setFieldValue(Ljava/lang/Object;Ljava/lang/reflect/Field;Ljava/lang/Object;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/security/PrivilegedAction<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/spi/component/ComponentInjector;

.field final synthetic val$f:Ljava/lang/reflect/Field;

.field final synthetic val$resource:Ljava/lang/Object;

.field final synthetic val$value:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/spi/component/ComponentInjector;Ljava/lang/reflect/Field;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->this$0:Lcom/sun/jersey/core/spi/component/ComponentInjector;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$f:Ljava/lang/reflect/Field;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$resource:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$value:Ljava/lang/Object;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()Ljava/lang/Object;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$f:Ljava/lang/reflect/Field;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/reflect/AccessibleObject;->isAccessible()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$f:Ljava/lang/reflect/Field;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :catch_0
    move-exception v0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$f:Ljava/lang/reflect/Field;

    .line 19
    .line 20
    iget-object v1, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$resource:Ljava/lang/Object;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/sun/jersey/core/spi/component/ComponentInjector$1;->val$value:Ljava/lang/Object;

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 25
    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    return-object v0

    .line 29
    :goto_1
    new-instance v1, Ljava/lang/RuntimeException;

    .line 30
    .line 31
    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 32
    .line 33
    .line 34
    throw v1
.end method
