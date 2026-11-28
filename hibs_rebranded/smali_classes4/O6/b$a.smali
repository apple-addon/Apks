.class public LO6/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LO6/b;


# direct methods
.method public constructor <init>(LO6/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO6/b$a;->a:LO6/b;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, LO6/b$a;->a:LO6/b;

    .line 2
    .line 3
    invoke-static {p1}, LO6/b;->j(LO6/b;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    sget v0, LO6/b;->l:I

    .line 8
    .line 9
    if-ne p1, v0, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, LO6/b$a;->a:LO6/b;

    .line 12
    .line 13
    invoke-static {p1}, LO6/b;->k(LO6/b;)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    xor-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    invoke-static {p1, v0}, LO6/b;->l(LO6/b;Z)Z

    .line 20
    .line 21
    .line 22
    iget-object p1, p0, LO6/b$a;->a:LO6/b;

    .line 23
    .line 24
    invoke-static {p1}, LO6/b;->m(LO6/b;)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    iget-object p1, p0, LO6/b$a;->a:LO6/b;

    .line 29
    .line 30
    iget-object p1, p1, LO6/b;->i:LO6/b$b;

    .line 31
    .line 32
    if-eqz p1, :cond_1

    .line 33
    .line 34
    invoke-interface {p1}, LO6/b$b;->Onclick()Ljava/lang/Void;

    .line 35
    .line 36
    .line 37
    :cond_1
    :goto_0
    return-void
.end method
