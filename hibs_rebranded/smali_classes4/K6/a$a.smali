.class public LK6/a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LL6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LL6/a<",
        "TT;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LK6/a;


# direct methods
.method public constructor <init>(LK6/a;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LK6/a$a;->b:LK6/a;

    .line 2
    .line 3
    iput p2, p0, LK6/a$a;->a:I

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, LK6/a$a;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public b(Ljava/lang/Object;I)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I)Z"
        }
    .end annotation

    .line 1
    const/4 p1, 0x1

    .line 2
    return p1
.end method

.method public c(LL6/c;Ljava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LL6/c;",
            "TT;I)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LK6/a$a;->b:LK6/a;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2, p3}, LK6/a;->l(LL6/c;Ljava/lang/Object;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
