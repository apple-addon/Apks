.class public final LGd/b$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIg/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LGd/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LIg/d<",
        "LGd/n;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LGd/b$b;

.field public static final b:LIg/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LGd/b$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LGd/b$b;->a:LGd/b$b;

    .line 7
    .line 8
    const-string v0, "logRequest"

    .line 9
    .line 10
    invoke-static {v0}, LIg/c;->a(Ljava/lang/String;)LIg/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sput-object v0, LGd/b$b;->b:LIg/c;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final encode(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    check-cast p1, LGd/n;

    .line 2
    .line 3
    check-cast p2, LIg/e;

    .line 4
    .line 5
    sget-object p0, LGd/b$b;->b:LIg/c;

    .line 6
    .line 7
    invoke-virtual {p1}, LGd/n;->a()Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-interface {p2, p0, p1}, LIg/e;->d(LIg/c;Ljava/lang/Object;)LIg/e;

    .line 12
    .line 13
    .line 14
    return-void
.end method
