.class public final synthetic Lׅ/tc0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field public final synthetic В:Lׅ/tm;


# direct methods
.method public synthetic constructor <init>(Lׅ/tm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/tc0;->В:Lׅ/tm;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/tc0;->В:Lׅ/tm;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lׅ/tm;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/lang/Number;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
.end method
