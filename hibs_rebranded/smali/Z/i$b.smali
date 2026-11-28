.class public LZ/i$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LZ/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# static fields
.field public static final c:I = 0x0

.field public static final d:I = 0x1

.field public static final e:I = 0x2


# instance fields
.field public final a:I

.field public final b:[LZ/i$c;


# direct methods
.method public constructor <init>(I[LZ/i$c;)V
    .locals 0
    .param p2    # [LZ/i$c;
        .annotation build Lf/Q;
        .end annotation
    .end param
    .annotation build Lf/c0;
        value = {
            .enum Lf/c0$a;->c:Lf/c0$a;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LZ/i$b;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LZ/i$b;->b:[LZ/i$c;

    .line 7
    .line 8
    return-void
.end method

.method public static a(I[LZ/i$c;)LZ/i$b;
    .locals 1
    .param p1    # [LZ/i$c;
        .annotation build Lf/Q;
        .end annotation
    .end param

    .line 1
    new-instance v0, LZ/i$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, LZ/i$b;-><init>(I[LZ/i$c;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public b()[LZ/i$c;
    .locals 1

    .line 1
    iget-object v0, p0, LZ/i$b;->b:[LZ/i$c;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, LZ/i$b;->a:I

    .line 2
    .line 3
    return v0
.end method
