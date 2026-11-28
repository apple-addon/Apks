.class public final LH/c$f;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/c;->a(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;Lz0/n;II)V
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
.field public final synthetic a:LI/C0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LI/C0<",
            "TS;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LO0/i;

.field public final synthetic c:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "LH/q<",
            "TS;>;",
            "LH/b0;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic d:LO0/c;

.field public final synthetic e:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TS;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic f:Loi/r;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/r<",
            "LH/m;",
            "TS;",
            "Lz0/n;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public constructor <init>(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI/C0<",
            "TS;>;",
            "LO0/i;",
            "Loi/l<",
            "-",
            "LH/q<",
            "TS;>;",
            "LH/b0;",
            ">;",
            "LO0/c;",
            "Loi/l<",
            "-TS;+",
            "Ljava/lang/Object;",
            ">;",
            "Loi/r<",
            "-",
            "LH/m;",
            "-TS;-",
            "Lz0/n;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;II)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LH/c$f;->a:LI/C0;

    .line 2
    .line 3
    iput-object p2, p0, LH/c$f;->b:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, LH/c$f;->c:Loi/l;

    .line 6
    .line 7
    iput-object p4, p0, LH/c$f;->d:LO0/c;

    .line 8
    .line 9
    iput-object p5, p0, LH/c$f;->e:Loi/l;

    .line 10
    .line 11
    iput-object p6, p0, LH/c$f;->f:Loi/r;

    .line 12
    .line 13
    iput p7, p0, LH/c$f;->g:I

    .line 14
    .line 15
    iput p8, p0, LH/c$f;->h:I

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LH/c$f;->g:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v7

    .line 17
    iget-object v0, p0, LH/c$f;->a:LI/C0;

    .line 18
    .line 19
    iget-object v3, p0, LH/c$f;->d:LO0/c;

    .line 20
    .line 21
    iget v8, p0, LH/c$f;->h:I

    .line 22
    .line 23
    iget-object v1, p0, LH/c$f;->b:LO0/i;

    .line 24
    .line 25
    iget-object v2, p0, LH/c$f;->c:Loi/l;

    .line 26
    .line 27
    iget-object v4, p0, LH/c$f;->e:Loi/l;

    .line 28
    .line 29
    iget-object v5, p0, LH/c$f;->f:Loi/r;

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, LH/c;->a(LI/C0;LO0/i;Loi/l;LO0/c;Loi/l;Loi/r;Lz0/n;II)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
