.class public abstract Lcom/airbnb/epoxy/paging/PagedListEpoxyController;
.super Lcom/airbnb/epoxy/r;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/airbnb/epoxy/paging/PagedListEpoxyController$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/airbnb/epoxy/r;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008&\u0018\u0000 &*\u0004\u0008\u0000\u0010\u00012\u00020\u0002:\u0001\'B+\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u000e\u0008\u0002\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ!\u0010\u0010\u001a\u00020\n2\u0010\u0010\u000f\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u000e0\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J%\u0010\u0015\u001a\u0006\u0012\u0002\u0008\u00030\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0014\u001a\u0004\u0018\u00018\u0000H&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J9\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\n\u0010\u0019\u001a\u0006\u0012\u0002\u0008\u00030\u000e2\u0006\u0010\u001a\u001a\u00020\u00122\u000c\u0010\u001b\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u000eH\u0014\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001d\u0010 \u001a\u00020\n2\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001e\u00a2\u0006\u0004\u0008 \u0010!J\r\u0010\"\u001a\u00020\n\u00a2\u0006\u0004\u0008\"\u0010\u000cR\u001a\u0010$\u001a\u0008\u0012\u0004\u0012\u00028\u00000#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%\u00a8\u0006("
    }
    d2 = {
        "Lcom/airbnb/epoxy/paging/PagedListEpoxyController;",
        "T",
        "Lcom/airbnb/epoxy/r;",
        "Landroid/os/Handler;",
        "modelBuildingHandler",
        "diffingHandler",
        "Landroidx/recyclerview/widget/m$e;",
        "itemDiffCallback",
        "<init>",
        "(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;)V",
        "",
        "buildModels",
        "()V",
        "",
        "Lcom/airbnb/epoxy/w;",
        "models",
        "addModels",
        "(Ljava/util/List;)V",
        "",
        "currentPosition",
        "item",
        "buildItemModel",
        "(ILjava/lang/Object;)Lcom/airbnb/epoxy/w;",
        "Lcom/airbnb/epoxy/J;",
        "holder",
        "boundModel",
        "position",
        "previouslyBoundModel",
        "onModelBound",
        "(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V",
        "Landroidx/paging/T;",
        "newList",
        "submitList",
        "(Landroidx/paging/T;)V",
        "requestForcedModelBuild",
        "Lo6/e;",
        "modelCache",
        "Lo6/e;",
        "Companion",
        "b",
        "epoxy-paging_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x7,
        0x1
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$b;

.field private static final DEFAULT_ITEM_DIFF_CALLBACK:Landroidx/recyclerview/widget/m$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/recyclerview/widget/m$e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final modelCache:Lo6/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo6/e<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->Companion:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$b;

    .line 7
    .line 8
    new-instance v0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$a;

    .line 9
    .line 10
    invoke-direct {v0}, Landroidx/recyclerview/widget/m$e;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->DEFAULT_ITEM_DIFF_CALLBACK:Landroidx/recyclerview/widget/m$e;

    .line 14
    .line 15
    return-void
.end method

.method public constructor <init>()V
    .locals 6

    .line 1
    const/4 v4, 0x7

    const/4 v5, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;ILkotlin/jvm/internal/g;)V

    return-void
.end method

.method public constructor <init>(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/os/Handler;",
            "Landroid/os/Handler;",
            "Landroidx/recyclerview/widget/m$e<",
            "TT;>;)V"
        }
    .end annotation

    const-string v0, "modelBuildingHandler"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "diffingHandler"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "itemDiffCallback"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1, p2}, Lcom/airbnb/epoxy/r;-><init>(Landroid/os/Handler;Landroid/os/Handler;)V

    .line 7
    new-instance p2, Lo6/e;

    .line 8
    new-instance v0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;

    invoke-direct {v0, p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;-><init>(Lcom/airbnb/epoxy/paging/PagedListEpoxyController;)V

    .line 9
    new-instance v1, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;

    invoke-direct {v1, p0}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;-><init>(Lcom/airbnb/epoxy/paging/PagedListEpoxyController;)V

    .line 10
    invoke-direct {p2, v0, v1, p3, p1}, Lo6/e;-><init>(Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;Lcom/airbnb/epoxy/paging/PagedListEpoxyController$d;Landroidx/recyclerview/widget/m$e;Landroid/os/Handler;)V

    iput-object p2, p0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->modelCache:Lo6/e;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;ILkotlin/jvm/internal/g;)V
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    .line 2
    sget-object p1, Lcom/airbnb/epoxy/r;->defaultModelBuildingHandler:Landroid/os/Handler;

    const-string p5, "defaultModelBuildingHandler"

    invoke-static {p1, p5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 3
    sget-object p2, Lcom/airbnb/epoxy/r;->defaultDiffingHandler:Landroid/os/Handler;

    const-string p5, "defaultDiffingHandler"

    invoke-static {p2, p5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    .line 4
    sget-object p3, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->DEFAULT_ITEM_DIFF_CALLBACK:Landroidx/recyclerview/widget/m$e;

    const-string p4, "null cannot be cast to non-null type androidx.recyclerview.widget.DiffUtil.ItemCallback<T of com.airbnb.epoxy.paging.PagedListEpoxyController>"

    invoke-static {p3, p4}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;-><init>(Landroid/os/Handler;Landroid/os/Handler;Landroidx/recyclerview/widget/m$e;)V

    return-void
.end method

.method public static final synthetic access$getDEFAULT_ITEM_DIFF_CALLBACK$cp()Landroidx/recyclerview/widget/m$e;
    .locals 1

    .line 1
    sget-object v0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->DEFAULT_ITEM_DIFF_CALLBACK:Landroidx/recyclerview/widget/m$e;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public addModels(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/airbnb/epoxy/w<",
            "*>;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "models"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-super {p0, p1}, Lcom/airbnb/epoxy/r;->add(Ljava/util/List;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public abstract buildItemModel(ILjava/lang/Object;)Lcom/airbnb/epoxy/w;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITT;)",
            "Lcom/airbnb/epoxy/w<",
            "*>;"
        }
    .end annotation
.end method

.method public final buildModels()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->modelCache:Lo6/e;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, v0, Lo6/e;->g:Lo6/c;

    .line 5
    .line 6
    invoke-virtual {v1}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 13
    .line 14
    :cond_0
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    iget-object v3, v0, Lo6/e;->c:Landroid/os/Handler;

    .line 19
    .line 20
    invoke-virtual {v3}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-static {v2, v3}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    if-nez v2, :cond_3

    .line 30
    .line 31
    move-object v2, v1

    .line 32
    check-cast v2, Ljava/lang/Iterable;

    .line 33
    .line 34
    new-instance v4, Ljava/util/ArrayList;

    .line 35
    .line 36
    const/16 v5, 0xa

    .line 37
    .line 38
    invoke-static {v2, v5}, Lbi/p;->A(Ljava/lang/Iterable;I)I

    .line 39
    .line 40
    .line 41
    move-result v5

    .line 42
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 43
    .line 44
    .line 45
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    add-int/lit8 v6, v3, 0x1

    .line 60
    .line 61
    if-ltz v3, :cond_1

    .line 62
    .line 63
    iget-object v7, v0, Lo6/e;->a:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;

    .line 64
    .line 65
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 66
    .line 67
    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v7, v3, v5}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object v3

    .line 73
    check-cast v3, Lcom/airbnb/epoxy/w;

    .line 74
    .line 75
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move v3, v6

    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception p0

    .line 81
    goto/16 :goto_3

    .line 82
    .line 83
    :cond_1
    invoke-static {}, Lbi/o;->z()V

    .line 84
    .line 85
    .line 86
    const/4 p0, 0x0

    .line 87
    throw p0

    .line 88
    :cond_2
    iget-object v2, v0, Lo6/e;->c:Landroid/os/Handler;

    .line 89
    .line 90
    new-instance v3, LAk/k;

    .line 91
    .line 92
    const/4 v5, 0x2

    .line 93
    invoke-direct {v3, v0, v1, v4, v5}, LAk/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    monitor-exit v0

    .line 100
    goto :goto_2

    .line 101
    :cond_3
    :try_start_1
    iget-object v2, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 102
    .line 103
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-static {v3, v2}, Lui/j;->n(II)Lui/f;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {v2}, Lui/d;->iterator()Ljava/util/Iterator;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    :cond_4
    :goto_1
    move-object v3, v2

    .line 116
    check-cast v3, Lui/e;

    .line 117
    .line 118
    iget-boolean v3, v3, Lui/e;->c:Z

    .line 119
    .line 120
    if-eqz v3, :cond_5

    .line 121
    .line 122
    move-object v3, v2

    .line 123
    check-cast v3, Lbi/D;

    .line 124
    .line 125
    invoke-virtual {v3}, Lbi/D;->a()I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    iget-object v4, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    if-nez v4, :cond_4

    .line 136
    .line 137
    iget-object v4, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 138
    .line 139
    iget-object v5, v0, Lo6/e;->a:Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;

    .line 140
    .line 141
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    .line 143
    .line 144
    move-result-object v6

    .line 145
    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v7

    .line 149
    invoke-virtual {v5, v6, v7}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController$c;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-virtual {v4, v3, v5}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    goto :goto_1

    .line 157
    :cond_5
    iget-object v1, v0, Lo6/e;->e:Ljava/lang/Integer;

    .line 158
    .line 159
    if-eqz v1, :cond_6

    .line 160
    .line 161
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 162
    .line 163
    .line 164
    move-result v1

    .line 165
    iget-object v2, v0, Lo6/e;->g:Lo6/c;

    .line 166
    .line 167
    invoke-virtual {v2}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    if-eqz v2, :cond_6

    .line 172
    .line 173
    iget-object v3, v2, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 174
    .line 175
    invoke-virtual {v3}, Landroidx/paging/V;->getSize()I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    if-lez v4, :cond_6

    .line 180
    .line 181
    invoke-virtual {v3}, Landroidx/paging/V;->getSize()I

    .line 182
    .line 183
    .line 184
    move-result v3

    .line 185
    add-int/lit8 v3, v3, -0x1

    .line 186
    .line 187
    invoke-static {v1, v3}, Ljava/lang/Math;->min(II)I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    invoke-virtual {v2, v1}, Landroidx/paging/T;->s(I)V

    .line 192
    .line 193
    .line 194
    :cond_6
    iget-object v4, v0, Lo6/e;->d:Ljava/util/ArrayList;

    .line 195
    .line 196
    const-string v1, "null cannot be cast to non-null type kotlin.collections.List<com.airbnb.epoxy.EpoxyModel<*>>"

    .line 197
    .line 198
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->e(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 199
    .line 200
    .line 201
    monitor-exit v0

    .line 202
    :goto_2
    invoke-virtual {p0, v4}, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->addModels(Ljava/util/List;)V

    .line 203
    .line 204
    .line 205
    return-void

    .line 206
    :goto_3
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 207
    throw p0
.end method

.method public onModelBound(Lcom/airbnb/epoxy/J;Lcom/airbnb/epoxy/w;ILcom/airbnb/epoxy/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/airbnb/epoxy/J;",
            "Lcom/airbnb/epoxy/w<",
            "*>;I",
            "Lcom/airbnb/epoxy/w<",
            "*>;)V"
        }
    .end annotation

    .line 1
    const-string p4, "holder"

    .line 2
    .line 3
    invoke-static {p1, p4}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "boundModel"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->modelCache:Lo6/e;

    .line 12
    .line 13
    iget-object p1, p0, Lo6/e;->g:Lo6/c;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroidx/paging/a;->a()Landroidx/paging/T;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    if-eqz p1, :cond_0

    .line 20
    .line 21
    iget-object p2, p1, Landroidx/paging/T;->d:Landroidx/paging/V;

    .line 22
    .line 23
    invoke-virtual {p2}, Landroidx/paging/V;->getSize()I

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    if-lez p4, :cond_0

    .line 28
    .line 29
    invoke-virtual {p2}, Landroidx/paging/V;->getSize()I

    .line 30
    .line 31
    .line 32
    move-result p2

    .line 33
    add-int/lit8 p2, p2, -0x1

    .line 34
    .line 35
    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    invoke-virtual {p1, p2}, Landroidx/paging/T;->s(I)V

    .line 40
    .line 41
    .line 42
    :cond_0
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    iput-object p1, p0, Lo6/e;->e:Ljava/lang/Integer;

    .line 47
    .line 48
    return-void
.end method

.method public final requestForcedModelBuild()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->modelCache:Lo6/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, LR1/a;

    .line 7
    .line 8
    const/4 v2, 0x5

    .line 9
    invoke-direct {v1, v0, v2}, LR1/a;-><init>(Ljava/lang/Object;I)V

    .line 10
    .line 11
    .line 12
    iget-object v0, v0, Lo6/e;->c:Landroid/os/Handler;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/airbnb/epoxy/r;->requestModelBuild()V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final submitList(Landroidx/paging/T;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/T<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lcom/airbnb/epoxy/paging/PagedListEpoxyController;->modelCache:Lo6/e;

    .line 2
    .line 3
    monitor-enter p0

    .line 4
    const/4 v0, 0x1

    .line 5
    :try_start_0
    iput-boolean v0, p0, Lo6/e;->f:Z

    .line 6
    .line 7
    iget-object v0, p0, Lo6/e;->g:Lo6/c;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroidx/paging/a;->d(Landroidx/paging/T;)V

    .line 10
    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p0, Lo6/e;->f:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    monitor-exit p0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception p1

    .line 18
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    throw p1
.end method
