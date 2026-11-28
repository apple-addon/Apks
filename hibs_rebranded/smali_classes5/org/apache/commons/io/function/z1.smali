.class public final synthetic Lorg/apache/commons/io/function/z1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lorg/apache/commons/io/function/IORunnable;


# instance fields
.field public final synthetic a:Ljava/lang/Runnable;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Runnable;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/apache/commons/io/function/z1;->a:Ljava/lang/Runnable;

    return-void
.end method


# virtual methods
.method public synthetic asRunnable()Ljava/lang/Runnable;
    .locals 1

    .line 1
    invoke-static {p0}, Lorg/apache/commons/io/function/e0;->a(Lorg/apache/commons/io/function/IORunnable;)Ljava/lang/Runnable;

    move-result-object v0

    return-object v0
.end method

.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/apache/commons/io/function/z1;->a:Ljava/lang/Runnable;

    invoke-static {v0}, Lorg/apache/commons/io/function/UncheckedIOBaseStream;->c(Ljava/lang/Runnable;)V

    return-void
.end method
