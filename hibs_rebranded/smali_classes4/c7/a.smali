.class public Lc7/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc7/a$b;
    }
.end annotation


# instance fields
.field public final a:Ld7/d;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ld7/c;

    invoke-direct {v0}, Ld7/c;-><init>()V

    iput-object v0, p0, Lc7/a;->a:Ld7/d;

    return-void
.end method

.method public synthetic constructor <init>(Lc7/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lc7/a;-><init>()V

    return-void
.end method

.method public static b()Lc7/a;
    .locals 1

    .line 1
    invoke-static {}, Lc7/a$b;->a()Lc7/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public a()Ld7/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lc7/a;->a:Ld7/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()V
    .locals 1

    .line 1
    iget-object v0, p0, Lc7/a;->a:Ld7/d;

    .line 2
    .line 3
    invoke-interface {v0}, Ld7/d;->shutdown()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
