.class public LE9/b;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:J

.field public c:I


# direct methods
.method public constructor <init>(IJLjava/lang/String;)V
    .locals 0

    .line 6
    invoke-direct {p0, p4, p2, p3}, LE9/b;-><init>(Ljava/lang/String;J)V

    .line 7
    iput-object p4, p0, LE9/b;->a:Ljava/lang/String;

    .line 8
    iput-wide p2, p0, LE9/b;->b:J

    .line 9
    invoke-virtual {p0, p1}, LE9/b;->a(I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LE9/b;->a:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;J)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, LE9/b;->a:Ljava/lang/String;

    .line 5
    iput-wide p2, p0, LE9/b;->b:J

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 0

    .line 1
    iput p1, p0, LE9/b;->c:I

    .line 2
    .line 3
    return-void
.end method
