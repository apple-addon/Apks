.class public Ly5/c0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu4/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly5/c0;->U1(Ljava/util/List;II)V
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
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Ly5/c0;


# direct methods
.method public constructor <init>(Ly5/c0;Ljava/util/List;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Ly5/c0$b;->d:Ly5/c0;

    .line 2
    .line 3
    iput-object p2, p0, Ly5/c0$b;->a:Ljava/util/List;

    .line 4
    .line 5
    iput p3, p0, Ly5/c0$b;->b:I

    .line 6
    .line 7
    iput p4, p0, Ly5/c0$b;->c:I

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ly4/r;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Ly5/c0$b;->b(Ly4/r;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ly4/r;)V
    .locals 3

    .line 1
    iget-object p1, p0, Ly5/c0$b;->d:Ly5/c0;

    .line 2
    .line 3
    iget-object v0, p0, Ly5/c0$b;->a:Ljava/util/List;

    .line 4
    .line 5
    iget v1, p0, Ly5/c0$b;->b:I

    .line 6
    .line 7
    iget v2, p0, Ly5/c0$b;->c:I

    .line 8
    .line 9
    invoke-static {p1, v0, v1, v2}, Ly5/c0;->E1(Ly5/c0;Ljava/util/List;II)V

    .line 10
    .line 11
    .line 12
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
