.class public final LY5/a$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/a;->a(LY5/g;Ljava/lang/String;LO0/i;Loi/l;Loi/l;LO0/c;Lm1/k;FLV0/z;IZLz0/n;II)V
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
.field public final synthetic a:LY5/g;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:LO0/i;

.field public final synthetic d:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LY5/b$b;",
            "LY5/b$b;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LY5/b$b;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:LO0/c;

.field public final synthetic g:Lm1/k;

.field public final synthetic h:F

.field public final synthetic j:LV0/z;

.field public final synthetic k:I

.field public final synthetic l:Z

.field public final synthetic x:I

.field public final synthetic y:I


# direct methods
.method public constructor <init>(LY5/g;Ljava/lang/String;LO0/i;Loi/l;Loi/l;LO0/c;Lm1/k;FLV0/z;IZII)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LY5/g;",
            "Ljava/lang/String;",
            "LO0/i;",
            "Loi/l<",
            "-",
            "LY5/b$b;",
            "+",
            "LY5/b$b;",
            ">;",
            "Loi/l<",
            "-",
            "LY5/b$b;",
            "Lkotlin/Unit;",
            ">;",
            "LO0/c;",
            "Lm1/k;",
            "F",
            "LV0/z;",
            "IZII)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LY5/a$a;->a:LY5/g;

    .line 2
    .line 3
    iput-object p2, p0, LY5/a$a;->b:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, LY5/a$a;->c:LO0/i;

    .line 6
    .line 7
    iput-object p4, p0, LY5/a$a;->d:Loi/l;

    .line 8
    .line 9
    iput-object p5, p0, LY5/a$a;->e:Loi/l;

    .line 10
    .line 11
    iput-object p6, p0, LY5/a$a;->f:LO0/c;

    .line 12
    .line 13
    iput-object p7, p0, LY5/a$a;->g:Lm1/k;

    .line 14
    .line 15
    iput p8, p0, LY5/a$a;->h:F

    .line 16
    .line 17
    iput-object p9, p0, LY5/a$a;->j:LV0/z;

    .line 18
    .line 19
    iput p10, p0, LY5/a$a;->k:I

    .line 20
    .line 21
    iput-boolean p11, p0, LY5/a$a;->l:Z

    .line 22
    .line 23
    iput p12, p0, LY5/a$a;->x:I

    .line 24
    .line 25
    iput p13, p0, LY5/a$a;->y:I

    .line 26
    .line 27
    const/4 p1, 0x2

    .line 28
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 29
    .line 30
    .line 31
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v11, p1

    .line 2
    check-cast v11, Lz0/n;

    .line 3
    .line 4
    move-object/from16 v0, p2

    .line 5
    .line 6
    check-cast v0, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    iget v0, p0, LY5/a$a;->x:I

    .line 12
    .line 13
    or-int/lit8 v0, v0, 0x1

    .line 14
    .line 15
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 16
    .line 17
    .line 18
    move-result v12

    .line 19
    iget v0, p0, LY5/a$a;->y:I

    .line 20
    .line 21
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 22
    .line 23
    .line 24
    move-result v13

    .line 25
    iget v9, p0, LY5/a$a;->k:I

    .line 26
    .line 27
    iget-boolean v10, p0, LY5/a$a;->l:Z

    .line 28
    .line 29
    iget-object v0, p0, LY5/a$a;->a:LY5/g;

    .line 30
    .line 31
    iget-object v1, p0, LY5/a$a;->b:Ljava/lang/String;

    .line 32
    .line 33
    iget-object v2, p0, LY5/a$a;->c:LO0/i;

    .line 34
    .line 35
    iget-object v3, p0, LY5/a$a;->d:Loi/l;

    .line 36
    .line 37
    iget-object v4, p0, LY5/a$a;->e:Loi/l;

    .line 38
    .line 39
    iget-object v5, p0, LY5/a$a;->f:LO0/c;

    .line 40
    .line 41
    iget-object v6, p0, LY5/a$a;->g:Lm1/k;

    .line 42
    .line 43
    iget v7, p0, LY5/a$a;->h:F

    .line 44
    .line 45
    iget-object v8, p0, LY5/a$a;->j:LV0/z;

    .line 46
    .line 47
    invoke-static/range {v0 .. v13}, LY5/a;->a(LY5/g;Ljava/lang/String;LO0/i;Loi/l;Loi/l;LO0/c;Lm1/k;FLV0/z;IZLz0/n;II)V

    .line 48
    .line 49
    .line 50
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    .line 52
    return-object p0
.end method
