.class public final LGb/e$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LGb/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public a:LGb/b;

.field public b:LGb/g;

.field public c:J


# direct methods
.method public constructor <init>(LGb/b;LGb/g;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LGb/e$b;->a:LGb/b;

    .line 5
    .line 6
    iput-object p2, p0, LGb/e$b;->b:LGb/g;

    .line 7
    .line 8
    iput-wide p3, p0, LGb/e$b;->c:J

    .line 9
    .line 10
    return-void
.end method
