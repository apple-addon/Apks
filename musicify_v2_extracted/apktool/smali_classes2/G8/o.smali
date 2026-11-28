.class public final synthetic LG8/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:LG8/x;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(JLG8/x;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, LG8/o;->a:LG8/x;

    .line 5
    .line 6
    iput-wide p1, p0, LG8/o;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 9

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    const-string v0, "it"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sget-object v1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 20
    .line 21
    iget-object v2, p0, LG8/o;->a:LG8/x;

    .line 22
    .line 23
    if-eq v0, v1, :cond_0

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    new-instance v0, Ljava/lang/StringBuilder;

    .line 37
    .line 38
    const-string v1, "Error when setting the item to downloaded after download complete errorCode: "

    .line 39
    .line 40
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {v2, p1}, LG8/x;->k(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    :cond_0
    new-instance v7, Lcom/apple/android/music/model/Playlist;

    .line 54
    .line 55
    invoke-direct {v7}, Lcom/apple/android/music/model/Playlist;-><init>()V

    .line 56
    .line 57
    .line 58
    iget-wide p0, p0, LG8/o;->b:J

    .line 59
    .line 60
    invoke-virtual {v7, p0, p1}, Lcom/apple/android/music/model/BaseContentItem;->setPersistentId(J)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 64
    .line 65
    .line 66
    new-instance v3, LC8/h;

    .line 67
    .line 68
    sget-object v4, LC8/h$a;->ON_COLLECTION_DOWNLOADED:LC8/h$a;

    .line 69
    .line 70
    const/4 v6, 0x0

    .line 71
    const/4 v8, 0x6

    .line 72
    const/4 v5, 0x0

    .line 73
    invoke-direct/range {v3 .. v8}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V

    .line 74
    .line 75
    .line 76
    iget-object p0, v2, LG8/x;->a:LXh/b;

    .line 77
    .line 78
    invoke-virtual {p0, v3}, LXh/b;->c(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    return-void
.end method
