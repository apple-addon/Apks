.class public final synthetic LG4/I;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZ3/r;
.implements LC3/w$a;
.implements LC3/o;
.implements LDh/h;
.implements Lcom/google/android/exoplayer2/extractor/ExtractorsFactory;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LG4/I;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;Z)V
    .locals 0

    .line 2
    const/4 p1, 0x1

    iput p1, p0, LG4/I;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Ljava/lang/StringBuilder;Ljava/util/List;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static c(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/H;)Lvi/j;
    .locals 1

    .line 1
    new-instance v0, Lkotlin/jvm/internal/r;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1, p2, p3}, Lkotlin/jvm/internal/r;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lkotlin/jvm/internal/H;->e(Lkotlin/jvm/internal/q;)Lvi/j;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ4/n4;

    .line 2
    .line 3
    invoke-virtual {p1}, LJ4/n4;->x()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public createExtractors()[LZ3/n;
    .locals 6

    const/4 p0, 0x0

    .line 2
    new-instance v0, LG4/J;

    sget-object v3, Lw4/n$a;->a:Lw4/n$a$a;

    .line 3
    new-instance v4, LC3/U;

    const-wide/16 v1, 0x0

    invoke-direct {v4, v1, v2}, LC3/U;-><init>(J)V

    new-instance v5, LG4/i;

    .line 4
    sget-object v1, LUf/E;->b:LUf/E$b;

    .line 5
    sget-object v1, LUf/l0;->e:LUf/l0;

    .line 6
    invoke-direct {v5, p0, v1}, LG4/i;-><init>(ILjava/util/List;)V

    const/4 v2, 0x1

    const/4 v1, 0x1

    .line 7
    invoke-direct/range {v0 .. v5}, LG4/J;-><init>(IILw4/n$a;LC3/U;LG4/i;)V

    const/4 v1, 0x1

    .line 8
    new-array v1, v1, [LZ3/n;

    aput-object v0, v1, p0

    return-object v1
.end method

.method public createExtractors()[Lcom/google/android/exoplayer2/extractor/Extractor;
    .locals 0

    .line 1
    invoke-static {}, Lcom/google/android/exoplayer2/extractor/mkv/MatroskaExtractor;->a()[Lcom/google/android/exoplayer2/extractor/Extractor;

    move-result-object p0

    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget p0, p0, LG4/I;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lz3/F$c;

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    invoke-interface {p1, p0}, Lz3/F$c;->onVolumeChanged(F)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :pswitch_0
    check-cast p1, LJ3/b;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public test(Ljava/lang/Object;)Z
    .locals 0

    .line 1
    check-cast p1, Lv6/c;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/apple/android/music/playback/queue/LibraryCollectionPlaybackQueueItemProvider;->b(Lv6/c;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
