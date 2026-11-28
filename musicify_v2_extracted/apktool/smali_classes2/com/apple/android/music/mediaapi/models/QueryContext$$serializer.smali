.class public final synthetic Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lfk/C;


# annotations
.annotation runtime Lai/d;
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/mediaapi/models/QueryContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "$serializer"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lfk/C<",
        "Lcom/apple/android/music/mediaapi/models/QueryContext;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c7\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00100\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "com/apple/android/music/mediaapi/models/QueryContext.$serializer",
        "Lfk/C;",
        "Lcom/apple/android/music/mediaapi/models/QueryContext;",
        "<init>",
        "()V",
        "Lek/d;",
        "encoder",
        "value",
        "",
        "serialize",
        "(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContext;)V",
        "Lek/c;",
        "decoder",
        "deserialize",
        "(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContext;",
        "",
        "Lbk/c;",
        "childSerializers",
        "()[Lbk/c;",
        "Ldk/e;",
        "descriptor",
        "Ldk/e;",
        "getDescriptor",
        "()Ldk/e;",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;

.field private static final descriptor:Ldk/e;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;

    .line 7
    .line 8
    new-instance v1, Lfk/b0;

    .line 9
    .line 10
    const-string v2, "com.apple.android.music.mediaapi.models.QueryContext"

    .line 11
    .line 12
    const/16 v3, 0x14

    .line 13
    .line 14
    invoke-direct {v1, v2, v0, v3}, Lfk/b0;-><init>(Ljava/lang/String;Lfk/C;I)V

    .line 15
    .line 16
    .line 17
    const-string v0, "id"

    .line 18
    .line 19
    const/4 v2, 0x1

    .line 20
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    const-string v0, "type"

    .line 24
    .line 25
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    const-string v0, "href"

    .line 29
    .line 30
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 31
    .line 32
    .line 33
    const-string v0, "next"

    .line 34
    .line 35
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 36
    .line 37
    .line 38
    const-string v0, "attributes"

    .line 39
    .line 40
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 41
    .line 42
    .line 43
    const-string v0, "relationships"

    .line 44
    .line 45
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 46
    .line 47
    .line 48
    const-string v0, "views"

    .line 49
    .line 50
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 51
    .line 52
    .line 53
    const-string v0, "meta"

    .line 54
    .line 55
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 56
    .line 57
    .line 58
    const-string v0, "libraryAttributes"

    .line 59
    .line 60
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 61
    .line 62
    .line 63
    const-string v0, "continuousPlayback"

    .line 64
    .line 65
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 66
    .line 67
    .line 68
    const-string v0, "isFromLibrary"

    .line 69
    .line 70
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 71
    .line 72
    .line 73
    const-string v0, "searchPrefix"

    .line 74
    .line 75
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 76
    .line 77
    .line 78
    const-string v0, "associatedMonth"

    .line 79
    .line 80
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 81
    .line 82
    .line 83
    const-string v0, "answer"

    .line 84
    .line 85
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 86
    .line 87
    .line 88
    const-string v0, "text"

    .line 89
    .line 90
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 91
    .line 92
    .line 93
    const-string v0, "citations"

    .line 94
    .line 95
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 96
    .line 97
    .line 98
    const-string v0, "links"

    .line 99
    .line 100
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 101
    .line 102
    .line 103
    const-string v0, "disclaimer"

    .line 104
    .line 105
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 106
    .line 107
    .line 108
    const-string v0, "dataSetId"

    .line 109
    .line 110
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 111
    .line 112
    .line 113
    const-string v0, "searchTerm"

    .line 114
    .line 115
    invoke-virtual {v1, v0, v2}, Lfk/b0;->j(Ljava/lang/String;Z)V

    .line 116
    .line 117
    .line 118
    sput-object v1, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->descriptor:Ldk/e;

    .line 119
    .line 120
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final childSerializers()[Lbk/c;
    .locals 23
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lbk/c<",
            "*>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/apple/android/music/mediaapi/models/QueryContext;->access$get$childSerializers$cp()[Lbk/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lfk/o0;->a:Lfk/o0;

    .line 6
    .line 7
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    sget-object v6, Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;

    .line 24
    .line 25
    invoke-static {v6}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 26
    .line 27
    .line 28
    move-result-object v6

    .line 29
    sget-object v7, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    .line 30
    .line 31
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 32
    .line 33
    .line 34
    move-result-object v8

    .line 35
    invoke-static {v7}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    sget-object v9, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    .line 40
    .line 41
    invoke-static {v9}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 42
    .line 43
    .line 44
    move-result-object v9

    .line 45
    sget-object v10, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    .line 46
    .line 47
    invoke-static {v10}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 48
    .line 49
    .line 50
    move-result-object v10

    .line 51
    sget-object v11, Lfk/h;->a:Lfk/h;

    .line 52
    .line 53
    invoke-static {v11}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 54
    .line 55
    .line 56
    move-result-object v12

    .line 57
    invoke-static {v11}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 62
    .line 63
    .line 64
    move-result-object v13

    .line 65
    sget-object v14, Lfk/J;->a:Lfk/J;

    .line 66
    .line 67
    invoke-static {v14}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 68
    .line 69
    .line 70
    move-result-object v14

    .line 71
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 72
    .line 73
    .line 74
    move-result-object v15

    .line 75
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 76
    .line 77
    .line 78
    move-result-object v16

    .line 79
    const/16 v17, 0xf

    .line 80
    .line 81
    aget-object v18, v0, v17

    .line 82
    .line 83
    invoke-static/range {v18 .. v18}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 84
    .line 85
    .line 86
    move-result-object v18

    .line 87
    const/16 v19, 0x10

    .line 88
    .line 89
    aget-object v0, v0, v19

    .line 90
    .line 91
    invoke-static {v0}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 96
    .line 97
    .line 98
    move-result-object v20

    .line 99
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 100
    .line 101
    .line 102
    move-result-object v21

    .line 103
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 104
    .line 105
    .line 106
    move-result-object v1

    .line 107
    move-object/from16 p0, v0

    .line 108
    .line 109
    const/16 v0, 0x14

    .line 110
    .line 111
    new-array v0, v0, [Lbk/c;

    .line 112
    .line 113
    const/16 v22, 0x0

    .line 114
    .line 115
    aput-object v2, v0, v22

    .line 116
    .line 117
    const/4 v2, 0x1

    .line 118
    aput-object v3, v0, v2

    .line 119
    .line 120
    const/4 v2, 0x2

    .line 121
    aput-object v4, v0, v2

    .line 122
    .line 123
    const/4 v2, 0x3

    .line 124
    aput-object v5, v0, v2

    .line 125
    .line 126
    const/4 v2, 0x4

    .line 127
    aput-object v6, v0, v2

    .line 128
    .line 129
    const/4 v2, 0x5

    .line 130
    aput-object v8, v0, v2

    .line 131
    .line 132
    const/4 v2, 0x6

    .line 133
    aput-object v7, v0, v2

    .line 134
    .line 135
    const/4 v2, 0x7

    .line 136
    aput-object v9, v0, v2

    .line 137
    .line 138
    const/16 v2, 0x8

    .line 139
    .line 140
    aput-object v10, v0, v2

    .line 141
    .line 142
    const/16 v2, 0x9

    .line 143
    .line 144
    aput-object v12, v0, v2

    .line 145
    .line 146
    const/16 v2, 0xa

    .line 147
    .line 148
    aput-object v11, v0, v2

    .line 149
    .line 150
    const/16 v2, 0xb

    .line 151
    .line 152
    aput-object v13, v0, v2

    .line 153
    .line 154
    const/16 v2, 0xc

    .line 155
    .line 156
    aput-object v14, v0, v2

    .line 157
    .line 158
    const/16 v2, 0xd

    .line 159
    .line 160
    aput-object v15, v0, v2

    .line 161
    .line 162
    const/16 v2, 0xe

    .line 163
    .line 164
    aput-object v16, v0, v2

    .line 165
    .line 166
    aput-object v18, v0, v17

    .line 167
    .line 168
    aput-object p0, v0, v19

    .line 169
    .line 170
    const/16 v2, 0x11

    .line 171
    .line 172
    aput-object v20, v0, v2

    .line 173
    .line 174
    const/16 v2, 0x12

    .line 175
    .line 176
    aput-object v21, v0, v2

    .line 177
    .line 178
    const/16 v2, 0x13

    .line 179
    .line 180
    aput-object v1, v0, v2

    .line 181
    .line 182
    return-object v0
.end method

.method public final deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContext;
    .locals 29

    move-object/from16 v0, p1

    const-string v1, "decoder"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->descriptor:Ldk/e;

    invoke-interface {v0, v1}, Lek/c;->e(Ldk/e;)Lek/a;

    move-result-object v0

    invoke-static {}, Lcom/apple/android/music/mediaapi/models/QueryContext;->access$get$childSerializers$cp()[Lbk/c;

    move-result-object v2

    const/4 v5, 0x0

    move-object/from16 v16, v2

    move-object v2, v5

    move-object v3, v2

    move-object v4, v3

    move-object v6, v4

    move-object v7, v6

    move-object v8, v7

    move-object v9, v8

    move-object v10, v9

    move-object v11, v10

    move-object v12, v11

    move-object v13, v12

    move-object v15, v13

    move-object/from16 v17, v15

    move-object/from16 v18, v17

    move-object/from16 v19, v18

    move-object/from16 v20, v19

    move-object/from16 v21, v20

    move-object/from16 v22, v21

    move-object/from16 v24, v22

    const/4 v14, 0x0

    const/16 v23, 0x1

    :goto_0
    if-eqz v23, :cond_0

    move-object/from16 v25, v15

    invoke-interface {v0, v1}, Lek/a;->v0(Ldk/e;)I

    move-result v15

    packed-switch v15, :pswitch_data_0

    new-instance v0, Lbk/k;

    invoke-direct {v0, v15}, Lbk/k;-><init>(I)V

    throw v0

    :pswitch_0
    sget-object v15, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v26, v5

    const/16 v5, 0x13

    invoke-interface {v0, v1, v5, v15, v13}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v13, v5

    check-cast v13, Ljava/lang/String;

    const/high16 v5, 0x80000

    :goto_1
    or-int/2addr v14, v5

    :goto_2
    move-object/from16 v15, v25

    :goto_3
    move-object/from16 v5, v26

    goto :goto_0

    :pswitch_1
    move-object/from16 v26, v5

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    const/16 v15, 0x12

    invoke-interface {v0, v1, v15, v5, v12}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v12, v5

    check-cast v12, Ljava/lang/String;

    const/high16 v5, 0x40000

    goto :goto_1

    :pswitch_2
    move-object/from16 v26, v5

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    const/16 v15, 0x11

    invoke-interface {v0, v1, v15, v5, v11}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v11, v5

    check-cast v11, Ljava/lang/String;

    const/high16 v5, 0x20000

    goto :goto_1

    :pswitch_3
    move-object/from16 v26, v5

    const/16 v5, 0x10

    aget-object v15, v16, v5

    invoke-interface {v0, v1, v5, v15, v10}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v10, v5

    check-cast v10, [Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;

    const/high16 v5, 0x10000

    goto :goto_1

    :pswitch_4
    move-object/from16 v26, v5

    const/16 v5, 0xf

    aget-object v15, v16, v5

    invoke-interface {v0, v1, v5, v15, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v9, v5

    check-cast v9, [Lcom/apple/android/music/mediaapi/models/internals/Citation;

    const v5, 0x8000

    goto :goto_1

    :pswitch_5
    move-object/from16 v26, v5

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    const/16 v15, 0xe

    invoke-interface {v0, v1, v15, v5, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, Ljava/lang/String;

    or-int/lit16 v14, v14, 0x4000

    goto :goto_2

    :pswitch_6
    move-object/from16 v26, v5

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    const/16 v15, 0xd

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    or-int/lit16 v14, v14, 0x2000

    goto :goto_2

    :pswitch_7
    move-object/from16 v26, v5

    sget-object v5, Lfk/J;->a:Lfk/J;

    const/16 v15, 0xc

    invoke-interface {v0, v1, v15, v5, v3}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    or-int/lit16 v14, v14, 0x1000

    goto :goto_2

    :pswitch_8
    move-object/from16 v26, v5

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    const/16 v15, 0xb

    invoke-interface {v0, v1, v15, v5, v4}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    or-int/lit16 v14, v14, 0x800

    goto/16 :goto_2

    :pswitch_9
    move-object/from16 v26, v5

    sget-object v5, Lfk/h;->a:Lfk/h;

    const/16 v15, 0xa

    invoke-interface {v0, v1, v15, v5, v7}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Ljava/lang/Boolean;

    or-int/lit16 v14, v14, 0x400

    goto/16 :goto_2

    :pswitch_a
    move-object/from16 v26, v5

    sget-object v5, Lfk/h;->a:Lfk/h;

    const/16 v15, 0x9

    invoke-interface {v0, v1, v15, v5, v6}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Ljava/lang/Boolean;

    or-int/lit16 v14, v14, 0x200

    goto/16 :goto_2

    :pswitch_b
    move-object/from16 v26, v5

    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes$$serializer;

    const/16 v15, 0x8

    move-object/from16 v27, v2

    move-object/from16 v2, v26

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;

    or-int/lit16 v14, v14, 0x100

    move-object/from16 v15, v25

    :goto_4
    move-object/from16 v2, v27

    goto/16 :goto_0

    :pswitch_c
    move-object/from16 v27, v2

    move-object v2, v5

    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Meta$$serializer;

    const/4 v15, 0x7

    move-object/from16 v26, v2

    move-object/from16 v2, v25

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v15, v2

    check-cast v15, Lcom/apple/android/music/mediaapi/models/internals/Meta;

    or-int/lit16 v14, v14, 0x80

    :goto_5
    move-object/from16 v5, v26

    goto :goto_4

    :pswitch_d
    move-object/from16 v27, v2

    move-object/from16 v26, v5

    move-object/from16 v2, v25

    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    const/4 v15, 0x6

    move-object/from16 v2, v24

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v24, v2

    check-cast v24, Ljava/util/Map;

    or-int/lit8 v14, v14, 0x40

    :goto_6
    move-object/from16 v15, v25

    goto :goto_5

    :pswitch_e
    move-object/from16 v27, v2

    move-object/from16 v26, v5

    move-object/from16 v2, v24

    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/RelationshipMapSerializer;

    const/4 v15, 0x5

    move-object/from16 v2, v22

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v22, v2

    check-cast v22, Ljava/util/Map;

    or-int/lit8 v14, v14, 0x20

    goto :goto_6

    :pswitch_f
    move-object/from16 v27, v2

    move-object/from16 v26, v5

    move-object/from16 v2, v22

    sget-object v5, Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/internals/Attributes$$serializer;

    const/4 v15, 0x4

    move-object/from16 v2, v21

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v21, v2

    check-cast v21, Lcom/apple/android/music/mediaapi/models/internals/Attributes;

    or-int/lit8 v14, v14, 0x10

    goto :goto_6

    :pswitch_10
    move-object/from16 v27, v2

    move-object/from16 v26, v5

    move-object/from16 v2, v21

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    const/4 v15, 0x3

    move-object/from16 v2, v20

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, Ljava/lang/String;

    or-int/lit8 v14, v14, 0x8

    goto :goto_6

    :pswitch_11
    move-object/from16 v27, v2

    move-object/from16 v26, v5

    move-object/from16 v2, v20

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    const/4 v15, 0x2

    move-object/from16 v2, v19

    invoke-interface {v0, v1, v15, v5, v2}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Ljava/lang/String;

    or-int/lit8 v14, v14, 0x4

    goto :goto_6

    :pswitch_12
    move-object/from16 v27, v2

    move-object/from16 v26, v5

    move-object/from16 v2, v19

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    move/from16 v15, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move/from16 v18, v15

    const/4 v15, 0x1

    invoke-interface {v0, v1, v15, v5, v9}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    or-int/lit8 v14, v14, 0x2

    move-object/from16 v9, v23

    move-object/from16 v15, v25

    move-object/from16 v2, v27

    move/from16 v23, v18

    move-object/from16 v18, v5

    goto/16 :goto_3

    :pswitch_13
    move/from16 v15, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v18

    move/from16 v18, v15

    move-object/from16 v27, v2

    move-object/from16 v26, v5

    move-object/from16 v2, v19

    const/4 v15, 0x1

    sget-object v5, Lfk/o0;->a:Lfk/o0;

    move-object/from16 v15, v22

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v17, v16

    move-object/from16 v16, v26

    move-object/from16 v26, v12

    move-object/from16 v12, v21

    move-object/from16 v21, v27

    move-object/from16 v27, v13

    move-object v13, v15

    const/4 v15, 0x0

    invoke-interface {v0, v1, v15, v5, v8}, Lek/a;->z0(Ldk/e;ILbk/b;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    or-int/lit8 v14, v14, 0x1

    move-object/from16 v8, v17

    move-object/from16 v17, v5

    move-object/from16 v5, v16

    move-object/from16 v16, v8

    move/from16 v8, v18

    move-object/from16 v18, v9

    move-object/from16 v9, v23

    move/from16 v23, v8

    move-object/from16 v2, v21

    move-object/from16 v8, v22

    move-object/from16 v15, v25

    move-object/from16 v21, v12

    move-object/from16 v22, v13

    move-object/from16 v12, v26

    :goto_7
    move-object/from16 v13, v27

    goto/16 :goto_0

    :pswitch_14
    move-object/from16 v23, v9

    move-object/from16 v26, v12

    move-object/from16 v27, v13

    move-object/from16 v9, v18

    move-object/from16 v12, v21

    move-object/from16 v13, v22

    const/4 v15, 0x0

    move-object/from16 v21, v2

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v2, v19

    move-object/from16 v17, v16

    move-object/from16 v16, v5

    move-object/from16 v16, v17

    move-object/from16 v2, v21

    move-object/from16 v9, v23

    move-object/from16 v17, v8

    move-object/from16 v21, v12

    move/from16 v23, v15

    move-object/from16 v8, v22

    move-object/from16 v15, v25

    move-object/from16 v12, v26

    move-object/from16 v22, v13

    goto :goto_7

    :cond_0
    move-object/from16 v16, v5

    move-object/from16 v23, v9

    move-object/from16 v26, v12

    move-object/from16 v27, v13

    move-object/from16 v25, v15

    move-object/from16 v9, v18

    move-object/from16 v12, v21

    move-object/from16 v13, v22

    move-object/from16 v21, v2

    move-object/from16 v22, v8

    move-object/from16 v8, v17

    move-object/from16 v2, v19

    invoke-interface {v0, v1}, Lek/a;->c(Ldk/e;)V

    move-object/from16 v17, v6

    new-instance v6, Lcom/apple/android/music/mediaapi/models/QueryContext;

    const/16 v28, 0x0

    move-object/from16 v19, v4

    move-object/from16 v18, v7

    move v7, v14

    move-object/from16 v14, v24

    move-object/from16 v24, v10

    move-object/from16 v25, v11

    move-object/from16 v11, v20

    move-object v10, v2

    move-object/from16 v20, v3

    invoke-direct/range {v6 .. v28}, Lcom/apple/android/music/mediaapi/models/QueryContext;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;[Lcom/apple/android/music/mediaapi/models/internals/Citation;[Lcom/apple/android/music/mediaapi/models/internals/QueryContextLink;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V

    return-object v6

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public bridge synthetic deserialize(Lek/c;)Ljava/lang/Object;
    .locals 0

    .line 2
    invoke-virtual {p0, p1}, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->deserialize(Lek/c;)Lcom/apple/android/music/mediaapi/models/QueryContext;

    move-result-object p0

    return-object p0
.end method

.method public final getDescriptor()Ldk/e;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->descriptor:Ldk/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContext;)V
    .locals 0

    const-string p0, "encoder"

    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "value"

    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object p0, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->descriptor:Ldk/e;

    invoke-interface {p1, p0}, Lek/d;->e(Ldk/e;)Lek/b;

    move-result-object p1

    invoke-static {p2, p1, p0}, Lcom/apple/android/music/mediaapi/models/QueryContext;->write$Self$SV_MediaApi_release(Lcom/apple/android/music/mediaapi/models/QueryContext;Lek/b;Ldk/e;)V

    invoke-interface {p1, p0}, Lek/b;->c(Ldk/e;)V

    return-void
.end method

.method public bridge synthetic serialize(Lek/d;Ljava/lang/Object;)V
    .locals 0

    .line 2
    check-cast p2, Lcom/apple/android/music/mediaapi/models/QueryContext;

    invoke-virtual {p0, p1, p2}, Lcom/apple/android/music/mediaapi/models/QueryContext$$serializer;->serialize(Lek/d;Lcom/apple/android/music/mediaapi/models/QueryContext;)V

    return-void
.end method

.method public bridge synthetic typeParametersSerializers()[Lbk/c;
    .locals 0

    .line 1
    sget-object p0, Lfk/c0;->a:[Lbk/c;

    .line 2
    .line 3
    return-object p0
.end method
