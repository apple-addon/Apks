.class public final synthetic Lb9/T;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lg8/a;

.field public final synthetic c:LO0/i$a;

.field public final synthetic d:F

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lg8/a;LO0/i$a;FII)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/T;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lb9/T;->b:Lg8/a;

    .line 7
    .line 8
    iput-object p3, p0, Lb9/T;->c:LO0/i$a;

    .line 9
    .line 10
    iput p4, p0, Lb9/T;->d:F

    .line 11
    .line 12
    iput p6, p0, Lb9/T;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    iget-object v1, p0, Lb9/T;->b:Lg8/a;

    .line 15
    .line 16
    iget v3, p0, Lb9/T;->d:F

    .line 17
    .line 18
    iget v6, p0, Lb9/T;->e:I

    .line 19
    .line 20
    iget-object v0, p0, Lb9/T;->a:Ljava/lang/String;

    .line 21
    .line 22
    iget-object v2, p0, Lb9/T;->c:LO0/i$a;

    .line 23
    .line 24
    invoke-static/range {v0 .. v6}, Lb9/U;->a(Ljava/lang/String;Lg8/a;LO0/i$a;FLz0/n;II)V

    .line 25
    .line 26
    .line 27
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    .line 29
    return-object p0
.end method
