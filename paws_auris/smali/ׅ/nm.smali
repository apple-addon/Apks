.class public final Lׅ/nm;
.super Ljava/lang/Object;
.source "_"


# static fields
.field public static final synthetic х:I


# instance fields
.field public final A:Ljava/lang/String;

.field public final B:Ljava/util/List;

.field public final А:Lׅ/ba0;

.field public final В:Lׅ/k12;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-static {v0}, Lj$/util/DesugarCollections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lׅ/k12;Ljava/util/List;Lׅ/ba0;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/nm;->В:Lׅ/k12;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/nm;->B:Ljava/util/List;

    .line 7
    .line 8
    iput-object p3, p0, Lׅ/nm;->А:Lׅ/ba0;

    .line 9
    .line 10
    iput-object p4, p0, Lׅ/nm;->A:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method
