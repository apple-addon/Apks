.class public final synthetic La9/t;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i$a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LO0/i$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La9/t;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, La9/t;->b:LO0/i$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    const/4 p2, 0x1

    .line 9
    invoke-static {p2}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    iget-object v0, p0, La9/t;->a:Ljava/lang/String;

    .line 14
    .line 15
    iget-object p0, p0, La9/t;->b:LO0/i$a;

    .line 16
    .line 17
    invoke-static {p2, p0, v0, p1}, La9/u;->a(ILO0/i$a;Ljava/lang/String;Lz0/n;)V

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
