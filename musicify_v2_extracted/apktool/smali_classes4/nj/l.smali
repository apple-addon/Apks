.class public interface abstract Lnj/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lnj/o;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnj/l$a;,
        Lnj/l$b;
    }
.end annotation


# static fields
.field public static final a:Lnj/l$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lnj/l$a;->a:Lnj/l$a;

    .line 2
    .line 3
    sput-object v0, Lnj/l;->a:Lnj/l$a;

    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public abstract a()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation
.end method

.method public abstract b(Ldj/f;LMi/c;)Ljava/util/Collection;
.end method

.method public abstract c()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation
.end method

.method public abstract e()Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ldj/f;",
            ">;"
        }
    .end annotation
.end method

.method public abstract f(Ldj/f;LMi/a;)Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ldj/f;",
            "LMi/a;",
            ")",
            "Ljava/util/Collection<",
            "+",
            "LEi/a0;",
            ">;"
        }
    .end annotation
.end method
