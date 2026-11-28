.class public Lcom/sun/jersey/core/spi/component/AnnotatedContext;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/sun/jersey/core/spi/component/ComponentContext;


# instance fields
.field private annotations:[Ljava/lang/annotation/Annotation;

.field private ao:Ljava/lang/reflect/AccessibleObject;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/reflect/AccessibleObject;)V
    .locals 1

    const/4 v0, 0x0

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;-><init>(Ljava/lang/reflect/AccessibleObject;[Ljava/lang/annotation/Annotation;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/reflect/AccessibleObject;[Ljava/lang/annotation/Annotation;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->ao:Ljava/lang/reflect/AccessibleObject;

    .line 6
    iput-object p2, p0, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->annotations:[Ljava/lang/annotation/Annotation;

    return-void
.end method

.method public constructor <init>([Ljava/lang/annotation/Annotation;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0, p1}, Lcom/sun/jersey/core/spi/component/AnnotatedContext;-><init>(Ljava/lang/reflect/AccessibleObject;[Ljava/lang/annotation/Annotation;)V

    return-void
.end method


# virtual methods
.method public getAccesibleObject()Ljava/lang/reflect/AccessibleObject;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->ao:Ljava/lang/reflect/AccessibleObject;

    .line 2
    .line 3
    return-object v0
.end method

.method public getAnnotations()[Ljava/lang/annotation/Annotation;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->annotations:[Ljava/lang/annotation/Annotation;

    .line 2
    .line 3
    return-object v0
.end method

.method public setAccessibleObject(Ljava/lang/reflect/AccessibleObject;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->ao:Ljava/lang/reflect/AccessibleObject;

    .line 2
    .line 3
    return-void
.end method

.method public setAnnotations([Ljava/lang/annotation/Annotation;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/sun/jersey/core/spi/component/AnnotatedContext;->annotations:[Ljava/lang/annotation/Annotation;

    .line 2
    .line 3
    return-void
.end method
