.class public final Lׅ/mi0;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/u00;


# static fields
.field public static final X:Lׅ/ki0;

.field public static final x:Lׅ/li0;

.field public static final Х:Lׅ/ki0;

.field public static final х:Lׅ/ji0;


# instance fields
.field public A:Z

.field public final B:Ljava/util/HashMap;

.field public final А:Lׅ/ji0;

.field public final В:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lׅ/ji0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lׅ/ji0;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lׅ/mi0;->х:Lׅ/ji0;

    .line 8
    .line 9
    new-instance v0, Lׅ/ki0;

    .line 10
    .line 11
    invoke-direct {v0, v1}, Lׅ/ki0;-><init>(I)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lׅ/mi0;->Х:Lׅ/ki0;

    .line 15
    .line 16
    new-instance v0, Lׅ/ki0;

    .line 17
    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {v0, v1}, Lׅ/ki0;-><init>(I)V

    .line 20
    .line 21
    .line 22
    sput-object v0, Lׅ/mi0;->X:Lׅ/ki0;

    .line 23
    .line 24
    new-instance v0, Lׅ/li0;

    .line 25
    .line 26
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    sput-object v0, Lׅ/mi0;->x:Lׅ/li0;

    .line 30
    .line 31
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lׅ/mi0;->В:Ljava/util/HashMap;

    .line 10
    .line 11
    new-instance v1, Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lׅ/mi0;->B:Ljava/util/HashMap;

    .line 17
    .line 18
    sget-object v2, Lׅ/mi0;->х:Lׅ/ji0;

    .line 19
    .line 20
    iput-object v2, p0, Lׅ/mi0;->А:Lׅ/ji0;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    iput-boolean v2, p0, Lׅ/mi0;->A:Z

    .line 24
    .line 25
    sget-object v2, Lׅ/mi0;->Х:Lׅ/ki0;

    .line 26
    .line 27
    const-class v3, Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    sget-object v2, Lׅ/mi0;->X:Lׅ/ki0;

    .line 36
    .line 37
    const-class v3, Ljava/lang/Boolean;

    .line 38
    .line 39
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    sget-object v2, Lׅ/mi0;->x:Lׅ/li0;

    .line 46
    .line 47
    const-class v3, Ljava/util/Date;

    .line 48
    .line 49
    invoke-virtual {v1, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    return-void
.end method


# virtual methods
.method public final В(Ljava/lang/Class;Lׅ/dz0;)Lׅ/u00;
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/mi0;->В:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    iget-object p2, p0, Lׅ/mi0;->B:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    return-object p0
.end method
