.class public Lz5/P$d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lz5/P;->N(Lu4/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lu4/a<",
        "Ly4/r;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lu4/a;

.field public final synthetic b:Lz5/P;


# direct methods
.method public constructor <init>(Lz5/P;Lu4/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lz5/P$d;->b:Lz5/P;

    .line 2
    .line 3
    iput-object p2, p0, Lz5/P$d;->a:Lu4/a;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lz5/P$d;->b(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ly4/r;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lz5/P$d;->b:Lz5/P;

    .line 2
    .line 3
    iget-object v0, p0, Lz5/P$d;->a:Lu4/a;

    .line 4
    .line 5
    invoke-static {p1, v0}, Lz5/P;->J(Lz5/P;Lu4/a;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public onFailed(Ljava/lang/Throwable;Ljava/lang/String;)V
    .locals 0

    .line 1
    return-void
.end method

.method public onStart()V
    .locals 0

    .line 1
    return-void
.end method
