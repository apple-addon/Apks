.class public final LD1/r;
.super LD1/w;
.source "MusicApp"


# instance fields
.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LD1/w;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LD1/r;->f:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LD1/r;->g:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LD1/r;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method
