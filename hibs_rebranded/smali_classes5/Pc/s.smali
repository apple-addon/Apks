.class public interface abstract LPc/s;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build LPc/l;
.end annotation

.annotation build Lac/h0;
    version = "1.3"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LPc/s$c;,
        LPc/s$b;,
        LPc/s$a;
    }
.end annotation


# static fields
.field public static final a:LPc/s$a;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, LPc/s$a;->a:LPc/s$a;

    .line 2
    .line 3
    sput-object v0, LPc/s;->a:LPc/s$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract a()LPc/r;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method
