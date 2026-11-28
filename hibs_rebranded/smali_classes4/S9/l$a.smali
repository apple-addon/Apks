.class public LS9/l$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LS9/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field public final a:Lca/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lca/a<",
            "Ljava/lang/Class;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljavax/annotation/Nullable;
    .end annotation
.end field

.field public final b:[I


# direct methods
.method public constructor <init>(Lca/a;[I)V
    .locals 0
    .param p1    # Lca/a;
        .annotation runtime Ljavax/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lca/a<",
            "Ljava/lang/Class;",
            ">;[I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS9/l$a;->a:Lca/a;

    .line 5
    .line 6
    iput-object p2, p0, LS9/l$a;->b:[I

    .line 7
    .line 8
    return-void
.end method

.method public static synthetic a(LS9/l$a;)[I
    .locals 0

    .line 1
    iget-object p0, p0, LS9/l$a;->b:[I

    .line 2
    .line 3
    return-object p0
.end method

.method public static synthetic b(LS9/l$a;)Lca/a;
    .locals 0

    .line 1
    iget-object p0, p0, LS9/l$a;->a:Lca/a;

    .line 2
    .line 3
    return-object p0
.end method
