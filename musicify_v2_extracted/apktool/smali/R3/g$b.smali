.class public final LR3/g$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LR3/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:LR3/v;

.field public final b:LR3/f;

.field public final c:LR3/g$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LR3/g<",
            "TT;>.a;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LR3/v;LR3/f;LR3/g$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR3/g$b;->a:LR3/v;

    .line 5
    .line 6
    iput-object p2, p0, LR3/g$b;->b:LR3/f;

    .line 7
    .line 8
    iput-object p3, p0, LR3/g$b;->c:LR3/g$a;

    .line 9
    .line 10
    return-void
.end method
