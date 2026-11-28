.class public final synthetic LSb/T1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:LO0/i;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

.field public final synthetic d:LY7/a;

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:Loi/l;

.field public final synthetic g:Loi/l;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(LO0/i;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;LY7/a;Ljava/lang/String;Loi/l;Loi/l;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LSb/T1;->a:LO0/i;

    .line 5
    .line 6
    iput-object p2, p0, LSb/T1;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LSb/T1;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 9
    .line 10
    iput-object p4, p0, LSb/T1;->d:LY7/a;

    .line 11
    .line 12
    iput-object p5, p0, LSb/T1;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p6, p0, LSb/T1;->f:Loi/l;

    .line 15
    .line 16
    iput-object p7, p0, LSb/T1;->g:Loi/l;

    .line 17
    .line 18
    iput p8, p0, LSb/T1;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    iget p1, p0, LSb/T1;->h:I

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
    iget-object v5, p0, LSb/T1;->f:Loi/l;

    .line 18
    .line 19
    iget-object v6, p0, LSb/T1;->g:Loi/l;

    .line 20
    .line 21
    iget-object v0, p0, LSb/T1;->a:LO0/i;

    .line 22
    .line 23
    iget-object v1, p0, LSb/T1;->b:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v2, p0, LSb/T1;->c:Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;

    .line 26
    .line 27
    iget-object v3, p0, LSb/T1;->d:LY7/a;

    .line 28
    .line 29
    iget-object v4, p0, LSb/T1;->e:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static/range {v0 .. v8}, LSb/V1;->b(LO0/i;Ljava/lang/String;Lcom/apple/android/music/figarometrics/events/ComponentRenderEvent;LY7/a;Ljava/lang/String;Loi/l;Loi/l;Lz0/n;I)V

    .line 32
    .line 33
    .line 34
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    .line 36
    return-object p0
.end method
