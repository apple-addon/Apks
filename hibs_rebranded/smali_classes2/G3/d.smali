.class public interface abstract LG3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements La4/t;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LG3/d$a;,
        LG3/d$b;
    }
.end annotation


# static fields
.field public static final B:Lv3/n$d;

.field public static final F:Lv3/u$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lv3/n$d;

    .line 2
    .line 3
    invoke-direct {v0}, Lv3/n$d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG3/d;->B:Lv3/n$d;

    .line 7
    .line 8
    invoke-static {}, Lv3/u$b;->d()Lv3/u$b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    sput-object v0, LG3/d;->F:Lv3/u$b;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public abstract a(LI3/i;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;)",
            "Ljava/util/List<",
            "LG3/y;",
            ">;"
        }
    .end annotation
.end method

.method public abstract b(LG3/b;)Lv3/n$d;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract c()LG3/y;
.end method

.method public abstract d(LI3/i;Ljava/lang/Class;)Lv3/u$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/u$b;"
        }
    .end annotation
.end method

.method public abstract e()LO3/h;
.end method

.method public abstract f()Z
.end method

.method public abstract g(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation
.end method

.method public abstract getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<A::",
            "Ljava/lang/annotation/Annotation;",
            ">(",
            "Ljava/lang/Class<",
            "TA;>;)TA;"
        }
    .end annotation
.end method

.method public abstract getMetadata()LG3/x;
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract getType()LG3/j;
.end method

.method public abstract h(LQ3/l;LG3/E;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LG3/l;
        }
    .end annotation
.end method

.method public abstract i()LG3/y;
.end method

.method public abstract isRequired()Z
.end method

.method public abstract j(LI3/i;Ljava/lang/Class;)Lv3/n$d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/i<",
            "*>;",
            "Ljava/lang/Class<",
            "*>;)",
            "Lv3/n$d;"
        }
    .end annotation
.end method
