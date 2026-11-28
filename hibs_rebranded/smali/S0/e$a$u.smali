.class public final LS0/e$a$u;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS0/e$a;->f2(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/l<",
        "LY0/e;",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:I

.field public final synthetic c:Landroid/content/ContentValues;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:[Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS0/e$a$u;->a:Ljava/lang/String;

    .line 2
    .line 3
    iput p2, p0, LS0/e$a$u;->b:I

    .line 4
    .line 5
    iput-object p3, p0, LS0/e$a$u;->c:Landroid/content/ContentValues;

    .line 6
    .line 7
    iput-object p4, p0, LS0/e$a$u;->d:Ljava/lang/String;

    .line 8
    .line 9
    iput-object p5, p0, LS0/e$a$u;->e:[Ljava/lang/Object;

    .line 10
    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lzc/N;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final c(LY0/e;)Ljava/lang/Integer;
    .locals 7
    .param p1    # LY0/e;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    const-string v0, "db"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lzc/L;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v2, p0, LS0/e$a$u;->a:Ljava/lang/String;

    .line 7
    .line 8
    iget v3, p0, LS0/e$a$u;->b:I

    .line 9
    .line 10
    iget-object v4, p0, LS0/e$a$u;->c:Landroid/content/ContentValues;

    .line 11
    .line 12
    iget-object v5, p0, LS0/e$a$u;->d:Ljava/lang/String;

    .line 13
    .line 14
    iget-object v6, p0, LS0/e$a$u;->e:[Ljava/lang/Object;

    .line 15
    .line 16
    move-object v1, p1

    .line 17
    invoke-interface/range {v1 .. v6}, LY0/e;->f2(Ljava/lang/String;ILandroid/content/ContentValues;Ljava/lang/String;[Ljava/lang/Object;)I

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LY0/e;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS0/e$a$u;->c(LY0/e;)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
