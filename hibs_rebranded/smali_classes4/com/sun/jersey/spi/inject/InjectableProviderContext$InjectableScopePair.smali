.class public final Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/sun/jersey/spi/inject/InjectableProviderContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "InjectableScopePair"
.end annotation


# instance fields
.field public final cs:Lcom/sun/jersey/core/spi/component/ComponentScope;

.field public final i:Lcom/sun/jersey/spi/inject/Injectable;


# direct methods
.method public constructor <init>(Lcom/sun/jersey/spi/inject/Injectable;Lcom/sun/jersey/core/spi/component/ComponentScope;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;->i:Lcom/sun/jersey/spi/inject/Injectable;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/sun/jersey/spi/inject/InjectableProviderContext$InjectableScopePair;->cs:Lcom/sun/jersey/core/spi/component/ComponentScope;

    .line 7
    .line 8
    return-void
.end method
