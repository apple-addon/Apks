.class public Lcom/sun/jersey/core/reflection/ReflectionHelper$DeclaringClassInterfacePair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/reflection/ReflectionHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "DeclaringClassInterfacePair"
.end annotation


# instance fields
.field public final concreteClass:Ljava/lang/Class;

.field public final declaringClass:Ljava/lang/Class;

.field public final genericInterface:Ljava/lang/reflect/Type;


# direct methods
.method private constructor <init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Type;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/ReflectionHelper$DeclaringClassInterfacePair;->concreteClass:Ljava/lang/Class;

    .line 4
    iput-object p2, p0, Lcom/sun/jersey/core/reflection/ReflectionHelper$DeclaringClassInterfacePair;->declaringClass:Ljava/lang/Class;

    .line 5
    iput-object p3, p0, Lcom/sun/jersey/core/reflection/ReflectionHelper$DeclaringClassInterfacePair;->genericInterface:Ljava/lang/reflect/Type;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Type;Lcom/sun/jersey/core/reflection/ReflectionHelper$1;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/sun/jersey/core/reflection/ReflectionHelper$DeclaringClassInterfacePair;-><init>(Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/reflect/Type;)V

    return-void
.end method
