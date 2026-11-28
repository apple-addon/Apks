.class public final synthetic Lׅ/se;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic A:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

.field public final synthetic B:Lׅ/te;

.field public final synthetic H:Lׅ/ls0;

.field public final synthetic K:Lׅ/ue;

.field public final synthetic X:J

.field public final synthetic x:Lׅ/m22;

.field public final synthetic y:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lׅ/te;Lcom/maxmpz/audioplayer/scanner/TagAndMeta;JLׅ/m22;Ljava/lang/String;Lׅ/ue;Lׅ/ls0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/se;->B:Lׅ/te;

    .line 5
    .line 6
    iput-object p2, p0, Lׅ/se;->A:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 7
    .line 8
    iput-wide p3, p0, Lׅ/se;->X:J

    .line 9
    .line 10
    iput-object p5, p0, Lׅ/se;->x:Lׅ/m22;

    .line 11
    .line 12
    iput-object p6, p0, Lׅ/se;->y:Ljava/lang/String;

    .line 13
    .line 14
    iput-object p7, p0, Lׅ/se;->K:Lׅ/ue;

    .line 15
    .line 16
    iput-object p8, p0, Lׅ/se;->H:Lׅ/ls0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 9

    .line 1
    iget-object v0, p0, Lׅ/se;->B:Lׅ/te;

    .line 2
    .line 3
    iget-object v1, v0, Lׅ/te;->X:Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;

    .line 4
    .line 5
    iget-object v2, p0, Lׅ/se;->A:Lcom/maxmpz/audioplayer/scanner/TagAndMeta;

    .line 6
    .line 7
    iget-wide v3, p0, Lׅ/se;->X:J

    .line 8
    .line 9
    iget-object v5, p0, Lׅ/se;->x:Lׅ/m22;

    .line 10
    .line 11
    iget-object v6, p0, Lׅ/se;->y:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v7, p0, Lׅ/se;->K:Lׅ/ue;

    .line 14
    .line 15
    iget-object v8, p0, Lׅ/se;->H:Lׅ/ls0;

    .line 16
    .line 17
    invoke-virtual/range {v1 .. v8}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->К(Lcom/maxmpz/audioplayer/scanner/TagAndMeta;JLׅ/m22;Ljava/lang/String;Lׅ/ue;Lׅ/ls0;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/maxmpz/audioplayer/dialogs/BaseTagActivity;->Н()V

    .line 21
    .line 22
    .line 23
    return-void
.end method
