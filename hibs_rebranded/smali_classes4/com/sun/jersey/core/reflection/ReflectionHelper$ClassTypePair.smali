.class public Lcom/sun/jersey/core/reflection/ReflectionHelper$ClassTypePair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/core/reflection/ReflectionHelper;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ClassTypePair"
.end annotation


# instance fields
.field public final c:Ljava/lang/Class;

.field public final t:Ljava/lang/reflect/Type;


# direct methods
.method public constructor <init>(Ljava/lang/Class;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p1}, Lcom/sun/jersey/core/reflection/ReflectionHelper$ClassTypePair;-><init>(Ljava/lang/Class;Ljava/lang/reflect/Type;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Class;Ljava/lang/reflect/Type;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/sun/jersey/core/reflection/ReflectionHelper$ClassTypePair;->c:Ljava/lang/Class;

    .line 4
    iput-object p2, p0, Lcom/sun/jersey/core/reflection/ReflectionHelper$ClassTypePair;->t:Ljava/lang/reflect/Type;

    return-void
.end method
