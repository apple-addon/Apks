.class public final synthetic Lb3/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lg3/a;

.field public final synthetic c:LH0/h;


# direct methods
.method public synthetic constructor <init>(JLg3/a;LH0/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lb3/l;->a:J

    .line 5
    .line 6
    iput-object p3, p0, Lb3/l;->b:Lg3/a;

    .line 7
    .line 8
    iput-object p4, p0, Lb3/l;->c:LH0/h;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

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
    const/16 p1, 0x181

    .line 10
    .line 11
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 12
    .line 13
    .line 14
    move-result v5

    .line 15
    iget-object v2, p0, Lb3/l;->b:Lg3/a;

    .line 16
    .line 17
    iget-object v3, p0, Lb3/l;->c:LH0/h;

    .line 18
    .line 19
    iget-wide v0, p0, Lb3/l;->a:J

    .line 20
    .line 21
    invoke-static/range {v0 .. v5}, Lb3/t;->b(JLg3/a;LH0/h;Lz0/n;I)V

    .line 22
    .line 23
    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0
.end method
