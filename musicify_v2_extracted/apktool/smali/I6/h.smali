.class public final LI6/h;
.super LI6/V;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LI6/h$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LI6/V<",
        "Lx6/a;",
        ">;"
    }
.end annotation


# static fields
.field public static final i:Ljava/lang/String;


# instance fields
.field public final f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

.field public final g:LM6/d;

.field public final h:[Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, LI6/h$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LI6/h;->i:Ljava/lang/String;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ILcom/apple/android/medialibrary/library/a;Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;LM6/d;[Lkotlin/Pair;)V
    .locals 1

    .line 1
    sget-object v0, LI6/h;->i:Ljava/lang/String;

    .line 2
    .line 3
    invoke-direct {p0, p1, v0, p2}, LI6/V;-><init>(ILjava/lang/String;LG6/g;)V

    .line 4
    .line 5
    .line 6
    iput-object p3, p0, LI6/h;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 7
    .line 8
    iput-object p4, p0, LI6/h;->g:LM6/d;

    .line 9
    .line 10
    iput-object p5, p0, LI6/h;->h:[Lkotlin/Pair;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final u(Lzh/o;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lzh/o<",
            "-",
            "Lx6/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ApproveCollaborationCallback;

    .line 2
    .line 3
    iget-object v1, p0, LI6/V;->d:LAh/b;

    .line 4
    .line 5
    iget-object v2, p0, LI6/V;->c:LG6/g;

    .line 6
    .line 7
    invoke-direct {v0, p1, v1, v2}, Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ApproveCollaborationCallback;-><init>(Lzh/o;LAh/b;LG6/g;)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 11
    .line 12
    iget-object v1, p0, LI6/h;->h:[Lkotlin/Pair;

    .line 13
    .line 14
    array-length v2, v1

    .line 15
    int-to-long v2, v2

    .line 16
    invoke-direct {p1, v2, v3}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;-><init>(J)V

    .line 17
    .line 18
    .line 19
    new-instance v2, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 20
    .line 21
    invoke-direct {v2}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;-><init>()V

    .line 22
    .line 23
    .line 24
    const/4 v3, 0x0

    .line 25
    move v4, v3

    .line 26
    :goto_0
    array-length v5, v1

    .line 27
    if-ge v4, v5, :cond_1

    .line 28
    .line 29
    const/4 v5, 0x1

    .line 30
    new-array v5, v5, [Ljava/lang/String;

    .line 31
    .line 32
    aget-object v6, v1, v4

    .line 33
    .line 34
    invoke-virtual {v6}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    aput-object v6, v5, v3

    .line 39
    .line 40
    invoke-virtual {p1, v5}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->put([Ljava/lang/String;)Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;

    .line 41
    .line 42
    .line 43
    aget-object v5, v1, v4

    .line 44
    .line 45
    invoke-virtual {v5}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    check-cast v5, Ljava/lang/Boolean;

    .line 50
    .line 51
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_0

    .line 56
    .line 57
    const-wide/16 v5, 0x1

    .line 58
    .line 59
    goto :goto_1

    .line 60
    :cond_0
    const-wide/16 v5, 0x0

    .line 61
    .line 62
    :goto_1
    aget-object v7, v1, v4

    .line 63
    .line 64
    invoke-virtual {v7}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v7

    .line 68
    aget-object v8, v1, v4

    .line 69
    .line 70
    invoke-virtual {v8}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    filled-new-array {v5}, [Ljava/lang/Long;

    .line 85
    .line 86
    .line 87
    move-result-object v5

    .line 88
    invoke-virtual {v2, v5}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->put([Ljava/lang/Long;)Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;

    .line 89
    .line 90
    .line 91
    add-int/lit8 v4, v4, 0x1

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    array-length v4, v1

    .line 95
    :goto_2
    if-ge v3, v4, :cond_2

    .line 96
    .line 97
    aget-object v5, v1, v3

    .line 98
    .line 99
    invoke-virtual {v5}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v5

    .line 103
    aget-object v6, v1, v3

    .line 104
    .line 105
    invoke-virtual {v6}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    int-to-long v7, v3

    .line 110
    invoke-virtual {p1, v7, v8}, Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;->get(J)Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2, v7, v8}, Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;->get(J)J

    .line 114
    .line 115
    .line 116
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    add-int/lit8 v3, v3, 0x1

    .line 123
    .line 124
    goto :goto_2

    .line 125
    :cond_2
    iget-object v1, p0, LI6/h;->f:Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;

    .line 126
    .line 127
    invoke-virtual {v1}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryPtr;->get()Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;

    .line 128
    .line 129
    .line 130
    move-result-object v1

    .line 131
    iget-object p0, p0, LI6/h;->g:LM6/d;

    .line 132
    .line 133
    iget-object p0, p0, LM6/d;->a:Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;

    .line 134
    .line 135
    invoke-virtual {v1, p0, p1, v2, v0}, Lcom/apple/android/medialibrary/javanative/medialibrary/library/SVMediaLibrary$SVMediaLibraryNative;->approveCollaboration(Lcom/apple/android/medialibrary/javanative/medialibrary/query/SVItemInfo$SVItemInfoNativePtr;Lcom/apple/android/mediaservices/javanative/common/StringVector$StringVectorNative;Lcom/apple/android/mediaservices/javanative/common/Int64Vector$Int64VectorNative;Lcom/apple/android/medialibrary/javanative/medialibrary/callbacks/ApproveCollaborationCallback;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0}, Lorg/bytedeco/javacpp/Pointer;->deallocate()V

    .line 139
    .line 140
    .line 141
    return-void
.end method
