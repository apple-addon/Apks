.class public final LY5/a$d;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/a;->c(LO0/i;LY5/b;Ljava/lang/String;LO0/c;Lm1/k;FLV0/z;ZLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:LY5/b;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:LO0/c;

.field public final synthetic e:Lm1/k;

.field public final synthetic f:F

.field public final synthetic g:LV0/z;

.field public final synthetic h:Z

.field public final synthetic j:I


# direct methods
.method public constructor <init>(LO0/i;LY5/b;Ljava/lang/String;LO0/c;Lm1/k;FLV0/z;ZI)V
    .locals 0

    .line 1
    iput-object p1, p0, LY5/a$d;->a:LO0/i;

    .line 2
    .line 3
    iput-object p2, p0, LY5/a$d;->b:LY5/b;

    .line 4
    .line 5
    iput-object p3, p0, LY5/a$d;->c:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, LY5/a$d;->d:LO0/c;

    .line 8
    .line 9
    iput-object p5, p0, LY5/a$d;->e:Lm1/k;

    .line 10
    .line 11
    iput p6, p0, LY5/a$d;->f:F

    .line 12
    .line 13
    iput-object p7, p0, LY5/a$d;->g:LV0/z;

    .line 14
    .line 15
    iput-boolean p8, p0, LY5/a$d;->h:Z

    .line 16
    .line 17
    iput p9, p0, LY5/a$d;->j:I

    .line 18
    .line 19
    const/4 p1, 0x2

    .line 20
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LY5/a$d;->j:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v9

    .line 17
    iget-object v6, p0, LY5/a$d;->g:LV0/z;

    .line 18
    .line 19
    iget-boolean v7, p0, LY5/a$d;->h:Z

    .line 20
    .line 21
    iget-object v0, p0, LY5/a$d;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LY5/a$d;->b:LY5/b;

    .line 24
    .line 25
    iget-object v2, p0, LY5/a$d;->c:Ljava/lang/String;

    .line 26
    .line 27
    iget-object v3, p0, LY5/a$d;->d:LO0/c;

    .line 28
    .line 29
    iget-object v4, p0, LY5/a$d;->e:Lm1/k;

    .line 30
    .line 31
    iget v5, p0, LY5/a$d;->f:F

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, LY5/a;->c(LO0/i;LY5/b;Ljava/lang/String;LO0/c;Lm1/k;FLV0/z;ZLz0/n;I)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
