.class public final LNc/o$c;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LNc/o;->e(Ljava/lang/CharSequence;I)LKc/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/a<",
        "LNc/m;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LNc/o;

.field public final synthetic b:Ljava/lang/CharSequence;

.field public final synthetic c:I


# direct methods
.method public constructor <init>(LNc/o;Ljava/lang/CharSequence;I)V
    .locals 0

    .line 1
    iput-object p1, p0, LNc/o$c;->a:LNc/o;

    .line 2
    .line 3
    iput-object p2, p0, LNc/o$c;->b:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iput p3, p0, LNc/o$c;->c:I

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final c()LNc/m;
    .locals 3
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation

    .line 1
    iget-object v0, p0, LNc/o$c;->a:LNc/o;

    .line 2
    .line 3
    iget-object v1, p0, LNc/o$c;->b:Ljava/lang/CharSequence;

    .line 4
    .line 5
    iget v2, p0, LNc/o$c;->c:I

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LNc/o;->c(Ljava/lang/CharSequence;I)LNc/m;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LNc/o$c;->c()LNc/m;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
