.class public interface abstract LRc/O;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljc/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LRc/O$a;,
        LRc/O$b;
    }
.end annotation


# static fields
.field public static final A2:LRc/O$b;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LRc/O$b;->a:LRc/O$b;

    .line 2
    .line 3
    sput-object v0, LRc/O;->A2:LRc/O$b;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract A1(Ljc/g;Ljava/lang/Throwable;)V
    .param p1    # Ljc/g;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Throwable;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
.end method
