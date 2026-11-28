.class public Lw7/i$f;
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
.field public final synthetic a:Lr7/L;

.field public final synthetic b:Lw7/i;


# direct methods
.method public constructor <init>(Lw7/i;Lr7/L;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw7/i$f;->b:Lw7/i;

    .line 2
    .line 3
    iput-object p2, p0, Lw7/i$f;->a:Lr7/L;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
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
    iget-object p1, p0, Lw7/i$f;->b:Lw7/i;

    .line 2
    .line 3
    invoke-virtual {p1}, LA7/u;->P()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    iget-object v0, p0, Lw7/i$f;->a:Lr7/L;

    .line 12
    .line 13
    invoke-static {v0, p1, p2}, Lr7/b0;->n(Lr7/L;[BLs7/a;)V

    .line 14
    .line 15
    .line 16
    iget-object p2, p0, Lw7/i$f;->b:Lw7/i;

    .line 17
    .line 18
    iget v0, p2, Lw7/i;->p:I

    .line 19
    .line 20
    array-length p1, p1

    .line 21
    add-int/2addr v0, p1

    .line 22
    iput v0, p2, Lw7/i;->p:I

    .line 23
    .line 24
    return-void
.end method
