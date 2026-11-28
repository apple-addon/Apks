.class public final LH/c$c;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V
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
.field public final synthetic a:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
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

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "TS;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic g:Loi/r;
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

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public constructor <init>(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "LO0/i;",
            "Loi/l<",
            "-",
            "LH/q<",
            "TS;>;",
            "LH/b0;",
            ">;",
            "LO0/c;",
            "Ljava/lang/String;",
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
    iput-object p1, p0, LH/c$c;->a:Ljava/lang/Object;

    .line 2
    .line 3
    iput-object p2, p0, LH/c$c;->b:LO0/i;

    .line 4
    .line 5
    iput-object p3, p0, LH/c$c;->c:Loi/l;

    .line 6
    .line 7
    iput-object p4, p0, LH/c$c;->d:LO0/c;

    .line 8
    .line 9
    iput-object p5, p0, LH/c$c;->e:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p6, p0, LH/c$c;->f:Loi/l;

    .line 12
    .line 13
    iput-object p7, p0, LH/c$c;->g:Loi/r;

    .line 14
    .line 15
    iput p8, p0, LH/c$c;->h:I

    .line 16
    .line 17
    iput p9, p0, LH/c$c;->j:I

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
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    iget p1, p0, LH/c$c;->h:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v8

    .line 17
    iget-object v4, p0, LH/c$c;->e:Ljava/lang/String;

    .line 18
    .line 19
    iget v9, p0, LH/c$c;->j:I

    .line 20
    .line 21
    iget-object v0, p0, LH/c$c;->a:Ljava/lang/Object;

    .line 22
    .line 23
    iget-object v1, p0, LH/c$c;->b:LO0/i;

    .line 24
    .line 25
    iget-object v2, p0, LH/c$c;->c:Loi/l;

    .line 26
    .line 27
    iget-object v3, p0, LH/c$c;->d:LO0/c;

    .line 28
    .line 29
    iget-object v5, p0, LH/c$c;->f:Loi/l;

    .line 30
    .line 31
    iget-object v6, p0, LH/c$c;->g:Loi/r;

    .line 32
    .line 33
    invoke-static/range {v0 .. v9}, LH/c;->b(Ljava/lang/Object;LO0/i;Loi/l;LO0/c;Ljava/lang/String;Loi/l;Loi/r;Lz0/n;II)V

    .line 34
    .line 35
    .line 36
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    .line 38
    return-object p0
.end method
