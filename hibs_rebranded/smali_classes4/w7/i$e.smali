.class public Lw7/i$e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw7/i;->f(Lv7/m;Lr7/L;Ls7/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lw7/j;

.field public final synthetic b:Lr7/L;

.field public final synthetic c:Lw7/i;


# direct methods
.method public constructor <init>(Lw7/i;Lw7/j;Lr7/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/i$e;->c:Lw7/i;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/i$e;->a:Lw7/j;

    .line 4
    .line 5
    iput-object p3, p0, Lw7/i$e;->b:Lr7/L;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Lu7/b;Ls7/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object p1, p0, Lw7/i$e;->a:Lw7/j;

    .line 2
    .line 3
    invoke-virtual {p1}, Lw7/j;->d()Lv7/B;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    iget-object v0, p0, Lw7/i$e;->c:Lw7/i;

    .line 8
    .line 9
    invoke-virtual {v0}, LA7/u;->Q()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Lv7/B;->o(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    iget-object v0, p0, Lw7/i$e;->b:Lr7/L;

    .line 22
    .line 23
    invoke-static {v0, p1, p2}, Lr7/b0;->n(Lr7/L;[BLs7/a;)V

    .line 24
    .line 25
    .line 26
    iget-object p2, p0, Lw7/i$e;->c:Lw7/i;

    .line 27
    .line 28
    iget v0, p2, Lw7/i;->p:I

    .line 29
    .line 30
    array-length p1, p1

    .line 31
    add-int/2addr v0, p1

    .line 32
    iput v0, p2, Lw7/i;->p:I

    .line 33
    .line 34
    return-void
.end method
