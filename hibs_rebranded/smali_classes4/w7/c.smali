.class public Lw7/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw7/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw7/a<",
        "Lr7/G;",
        ">;"
    }
.end annotation


# static fields
.field public static b:Ljava/lang/String; = "application/binary"


# instance fields
.field public a:Lr7/G;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lr7/G;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lw7/c;->a:Lr7/G;

    return-void
.end method

.method public static synthetic a(Lw7/c;Ls7/a;Ljava/lang/Exception;Lr7/G;)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lw7/c;->c(Ls7/a;Ljava/lang/Exception;Lr7/G;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public M()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public b()Lr7/G;
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/c;->a:Lr7/G;

    .line 2
    .line 3
    return-object v0
.end method

.method public final synthetic c(Ls7/a;Ljava/lang/Exception;Lr7/G;)V
    .locals 0

    .line 1
    iput-object p3, p0, Lw7/c;->a:Lr7/G;

    .line 2
    .line 3
    invoke-interface {p1, p2}, Ls7/a;->onCompleted(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public f(Lv7/m;Lr7/L;Ls7/a;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lw7/c;->a:Lr7/G;

    .line 2
    .line 3
    invoke-static {p2, p1, p3}, Lr7/b0;->m(Lr7/L;Lr7/G;Ls7/a;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw7/c;->b()Lr7/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getContentType()Ljava/lang/String;
    .locals 1

    .line 1
    sget-object v0, Lw7/c;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public length()I
    .locals 1

    .line 1
    iget-object v0, p0, Lw7/c;->a:Lr7/G;

    .line 2
    .line 3
    invoke-virtual {v0}, Lr7/G;->P()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public s(Lr7/I;Ls7/a;)V
    .locals 1

    .line 1
    new-instance v0, LB7/b;

    .line 2
    .line 3
    invoke-direct {v0}, LB7/b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p1}, LB7/b;->c(Lr7/I;)Lu7/B;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Lw7/b;

    .line 11
    .line 12
    invoke-direct {v0, p0, p2}, Lw7/b;-><init>(Lw7/c;Ls7/a;)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lu7/B;->N0(Lu7/C;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
