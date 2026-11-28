.class public final LM5/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LM5/v;


# instance fields
.field public final c:LT1/c$d;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/MutableLiveData;LT1/c$d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LM5/w;->c:LT1/c$d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getResult()LZf/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LZf/q<",
            "LM5/v$a$c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LM5/w;->c:LT1/c$d;

    .line 2
    .line 3
    return-object p0
.end method
