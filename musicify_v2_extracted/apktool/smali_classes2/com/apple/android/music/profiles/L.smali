.class public final synthetic Lcom/apple/android/music/profiles/L;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/D;

.field public final synthetic b:Lcom/apple/android/music/profiles/W$d;

.field public final synthetic c:Lcom/apple/android/music/profiles/o0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/D;Lcom/apple/android/music/profiles/W$d;Lcom/apple/android/music/profiles/o0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/L;->a:Lcom/apple/android/music/profiles/D;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/L;->b:Lcom/apple/android/music/profiles/W$d;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/L;->c:Lcom/apple/android/music/profiles/o0;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/profiles/L;->a:Lcom/apple/android/music/profiles/D;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/profiles/D;->a:Loi/p;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/apple/android/music/profiles/L;->b:Lcom/apple/android/music/profiles/W$d;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/apple/android/music/profiles/W$d;->e:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/profiles/L;->c:Lcom/apple/android/music/profiles/o0;

    .line 10
    .line 11
    invoke-interface {v0, v1, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
