.class public Lu8/a$c;
.super Lu8/a$g;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu8/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lu8/a$g<",
        "Lx8/e;",
        "Lv8/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic d:Lu8/a;


# direct methods
.method public constructor <init>(Lu8/a;J)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu8/a$c;->d:Lu8/a;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2, p3}, Lu8/a$g;-><init>(Lu8/a;J)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Lx8/i;)Lv8/g;
    .locals 0

    .line 1
    check-cast p1, Lx8/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lu8/a$c;->f(Lx8/e;)Lv8/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public c(JLjava/lang/Long;)Lw8/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/lang/Long;",
            ")",
            "Lw8/d<",
            "+",
            "Lx8/b<",
            "+",
            "Lx8/j<",
            "Lx8/e;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lw8/d$c;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p3}, Lw8/d$c;-><init>(JLjava/lang/Long;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "NetrShareEnum[2]"

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lx8/e;)Lv8/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lu8/a$c;->d:Lu8/a;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lu8/a;->v(Lu8/a;Lx8/e;)Lv8/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
