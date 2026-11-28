.class Lcom/sun/jersey/core/reflection/MethodList$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/reflection/MethodList$Filter;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/sun/jersey/core/reflection/MethodList;->hasNumParams(I)Lcom/sun/jersey/core/reflection/MethodList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/sun/jersey/core/reflection/MethodList;

.field final synthetic val$i:I


# direct methods
.method public constructor <init>(Lcom/sun/jersey/core/reflection/MethodList;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/MethodList$2;->this$0:Lcom/sun/jersey/core/reflection/MethodList;

    .line 2
    .line 3
    iput p2, p0, Lcom/sun/jersey/core/reflection/MethodList$2;->val$i:I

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
    invoke-virtual {p1}, Lcom/sun/jersey/core/reflection/AnnotatedMethod;->getParameterTypes()[Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    array-length p1, p1

    .line 6
    iget v0, p0, Lcom/sun/jersey/core/reflection/MethodList$2;->val$i:I

    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    return p1
.end method
