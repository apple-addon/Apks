.class public final Lud/a$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lud/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:Lud/c;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lud/c;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lud/h;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lud/c;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lud/c;",
            "Ljava/util/List<",
            "Lud/c;",
            ">;",
            "Ljava/util/List<",
            "Lud/h;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lud/a$a;->a:Lud/c;

    .line 5
    .line 6
    iput-object p2, p0, Lud/a$a;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lud/a$a;->c:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method
