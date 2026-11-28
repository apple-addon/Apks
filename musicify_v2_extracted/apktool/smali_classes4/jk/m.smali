.class public interface abstract Ljk/m;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final F:LMf/e;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LMf/e;

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-direct {v0, v1}, LMf/e;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljk/m;->F:LMf/e;

    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public abstract b(Ljk/u;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljk/u;",
            ")",
            "Ljava/util/List<",
            "Ljk/l;",
            ">;"
        }
    .end annotation
.end method

.method public abstract c(Ljk/u;Ljava/util/List;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljk/u;",
            "Ljava/util/List<",
            "Ljk/l;",
            ">;)V"
        }
    .end annotation
.end method
