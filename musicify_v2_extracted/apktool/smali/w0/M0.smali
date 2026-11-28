.class public final synthetic Lw0/M0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Z

.field public final synthetic c:Loi/a;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Z

.field public final synthetic g:Z

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic j:Lw0/F0;

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLoi/a;ZZZZLjava/lang/String;Lw0/F0;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw0/M0;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/M0;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lw0/M0;->c:Loi/a;

    .line 9
    .line 10
    iput-boolean p4, p0, Lw0/M0;->d:Z

    .line 11
    .line 12
    iput-boolean p5, p0, Lw0/M0;->e:Z

    .line 13
    .line 14
    iput-boolean p6, p0, Lw0/M0;->f:Z

    .line 15
    .line 16
    iput-boolean p7, p0, Lw0/M0;->g:Z

    .line 17
    .line 18
    iput-object p8, p0, Lw0/M0;->h:Ljava/lang/String;

    .line 19
    .line 20
    iput-object p9, p0, Lw0/M0;->j:Lw0/F0;

    .line 21
    .line 22
    iput p10, p0, Lw0/M0;->k:I

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, Lw0/M0;->k:I

    .line 10
    .line 11
    or-int/lit8 p1, p1, 0x1

    .line 12
    .line 13
    invoke-static {p1}, Lcom/apple/android/music/library3/librarypin/o;->m(I)I

    .line 14
    .line 15
    .line 16
    move-result v10

    .line 17
    iget-object v8, p0, Lw0/M0;->j:Lw0/F0;

    .line 18
    .line 19
    iget-object v0, p0, Lw0/M0;->a:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v1, p0, Lw0/M0;->b:Z

    .line 22
    .line 23
    iget-object v2, p0, Lw0/M0;->c:Loi/a;

    .line 24
    .line 25
    iget-boolean v3, p0, Lw0/M0;->d:Z

    .line 26
    .line 27
    iget-boolean v4, p0, Lw0/M0;->e:Z

    .line 28
    .line 29
    iget-boolean v5, p0, Lw0/M0;->f:Z

    .line 30
    .line 31
    iget-boolean v6, p0, Lw0/M0;->g:Z

    .line 32
    .line 33
    iget-object v7, p0, Lw0/M0;->h:Ljava/lang/String;

    .line 34
    .line 35
    invoke-static/range {v0 .. v10}, Lw0/U0;->c(Ljava/lang/String;ZLoi/a;ZZZZLjava/lang/String;Lw0/F0;Lz0/n;I)V

    .line 36
    .line 37
    .line 38
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
