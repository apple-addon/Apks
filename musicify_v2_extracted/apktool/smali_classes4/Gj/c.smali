.class public final LGj/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LFj/i;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LFj/i<",
        "Lui/f;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Ljava/lang/CharSequence;

.field public final b:I

.field public final c:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/CharSequence;",
            "Ljava/lang/Integer;",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/CharSequence;ILoi/p;)V
    .locals 1

    .line 1
    const-string v0, "input"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LGj/c;->a:Ljava/lang/CharSequence;

    .line 10
    .line 11
    iput p2, p0, LGj/c;->b:I

    .line 12
    .line 13
    iput-object p3, p0, LGj/c;->c:Loi/p;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final iterator()Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lui/f;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LGj/c$a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, LGj/c$a;-><init>(LGj/c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
