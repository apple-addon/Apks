.class public LG6/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static h:I = 0x1

.field public static i:I = 0x2


# instance fields
.field public a:I

.field public b:Ljava/lang/String;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x2

    .line 25
    iput v0, p0, LG6/h;->a:I

    const/4 v0, -0x1

    .line 26
    iput v0, p0, LG6/h;->c:I

    const/4 v0, 0x0

    .line 27
    iput-object v0, p0, LG6/h;->e:Ljava/lang/String;

    .line 28
    iput-object v0, p0, LG6/h;->f:Ljava/lang/String;

    .line 29
    iput-object v0, p0, LG6/h;->g:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LG6/h;->e:Ljava/lang/String;

    .line 3
    iput-object v0, p0, LG6/h;->f:Ljava/lang/String;

    .line 4
    iput-object v0, p0, LG6/h;->g:[Ljava/lang/String;

    .line 5
    sget v0, LG6/h;->i:I

    iput v0, p0, LG6/h;->a:I

    .line 6
    iput-object p1, p0, LG6/h;->b:Ljava/lang/String;

    .line 7
    iput p2, p0, LG6/h;->c:I

    .line 8
    iput-object p3, p0, LG6/h;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, LG6/h;->e:Ljava/lang/String;

    .line 11
    sget v0, LG6/h;->h:I

    iput v0, p0, LG6/h;->a:I

    .line 12
    iput-object p1, p0, LG6/h;->b:Ljava/lang/String;

    .line 13
    iput p2, p0, LG6/h;->c:I

    .line 14
    iput-object p3, p0, LG6/h;->d:Ljava/lang/String;

    .line 15
    iput-object p4, p0, LG6/h;->f:Ljava/lang/String;

    .line 16
    iput-object p5, p0, LG6/h;->g:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 1

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    .line 18
    iput v0, p0, LG6/h;->c:I

    .line 19
    sget v0, LG6/h;->h:I

    iput v0, p0, LG6/h;->a:I

    .line 20
    iput-object p3, p0, LG6/h;->d:Ljava/lang/String;

    .line 21
    iput-object p1, p0, LG6/h;->e:Ljava/lang/String;

    .line 22
    iput-object p2, p0, LG6/h;->f:Ljava/lang/String;

    .line 23
    iput-object p4, p0, LG6/h;->g:[Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Lcom/auraudio/music/smartplayer/utils/CursorInfo;
    .locals 8

    .line 1
    iget v0, p0, LG6/h;->a:I

    .line 2
    .line 3
    sget v1, LG6/h;->h:I

    .line 4
    .line 5
    if-ne v0, v1, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/auraudio/music/smartplayer/utils/CursorInfo;

    .line 8
    .line 9
    iget-object v3, p0, LG6/h;->e:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v4, p0, LG6/h;->f:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v5, p0, LG6/h;->g:[Ljava/lang/String;

    .line 14
    .line 15
    iget-object v6, p0, LG6/h;->d:Ljava/lang/String;

    .line 16
    .line 17
    const/4 v7, 0x0

    .line 18
    move-object v2, v0

    .line 19
    invoke-direct/range {v2 .. v7}, Lcom/auraudio/music/smartplayer/utils/CursorInfo;-><init>(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/database/Cursor;)V

    .line 20
    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method
