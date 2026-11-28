.class Lcom/sun/jersey/core/reflection/MethodList$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/reflection/MethodList$Filter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/reflection/MethodList;->hasReturnType(Ljava/lang/Class;)Lcom/sun/jersey/core/reflection/MethodList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/reflection/MethodList;

.field final synthetic val$r:Ljava/lang/Class;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/reflection/MethodList;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList$3;->this$0:Lcom/sun/jersey/core/reflection/MethodList;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/sun/jersey/core/reflection/MethodList$3;->val$r:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public keep(Lcom/sun/jersey/core/reflection/AnnotatedMethod;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getMethod()Ljava/lang/reflect/Method;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/sun/jersey/core/reflection/MethodList$3;->val$r:Ljava/lang/Class;

    .line 10
    .line 11
    if-ne p1, v0, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    return p1
.end method
