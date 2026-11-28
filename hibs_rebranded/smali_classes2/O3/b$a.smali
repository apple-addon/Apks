.class public final LO3/b$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO3/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public final a:LO3/d;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO3/d;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LO3/i;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LO3/d;Ljava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/d;",
            "Ljava/util/List<",
            "LO3/d;",
            ">;",
            "Ljava/util/List<",
            "LO3/i;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LO3/b$a;->a:LO3/d;

    .line 5
    .line 6
    iput-object p2, p0, LO3/b$a;->b:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, LO3/b$a;->c:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method
