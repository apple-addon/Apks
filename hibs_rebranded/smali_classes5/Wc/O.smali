.class public interface abstract LWc/O;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWc/O$a;
    }
.end annotation


# static fields
.field public static final a:LWc/O$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LWc/O$a;->a:LWc/O$a;

    .line 2
    .line 3
    sput-object v0, LWc/O;->a:LWc/O$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract a(LWc/U;)LWc/i;
    .param p1    # LWc/U;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LWc/U<",
            "Ljava/lang/Integer;",
            ">;)",
            "LWc/i<",
            "LWc/M;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method
