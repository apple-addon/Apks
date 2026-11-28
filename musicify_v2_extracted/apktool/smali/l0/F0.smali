.class public final Ll0/F0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/inputmethod/InputConnection;


# instance fields
.field public final a:LI/l1;

.field public final b:Z

.field public final c:Lb0/U0;

.field public final d:Lp0/p0;

.field public final e:Lp1/p1;

.field public f:I

.field public g:LE1/L;

.field public h:I

.field public i:Z

.field public final j:Ljava/util/ArrayList;

.field public k:Z


# direct methods
.method public constructor <init>(LE1/L;LI/l1;ZLb0/U0;Lp0/p0;Lp1/p1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Ll0/F0;->a:LI/l1;

    .line 5
    .line 6
    iput-boolean p3, p0, Ll0/F0;->b:Z

    .line 7
    .line 8
    iput-object p4, p0, Ll0/F0;->c:Lb0/U0;

    .line 9
    .line 10
    iput-object p5, p0, Ll0/F0;->d:Lp0/p0;

    .line 11
    .line 12
    iput-object p6, p0, Ll0/F0;->e:Lp1/p1;

    .line 13
    .line 14
    iput-object p1, p0, Ll0/F0;->g:LE1/L;

    .line 15
    .line 16
    new-instance p1, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object p1, p0, Ll0/F0;->j:Ljava/util/ArrayList;

    .line 22
    .line 23
    const/4 p1, 0x1

    .line 24
    iput-boolean p1, p0, Ll0/F0;->k:Z

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final b(LE1/j;)V
    .locals 1

    .line 1
    iget v0, p0, Ll0/F0;->f:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Ll0/F0;->f:I

    .line 6
    .line 7
    :try_start_0
    iget-object v0, p0, Ll0/F0;->j:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Ll0/F0;->c()Z

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    invoke-virtual {p0}, Ll0/F0;->c()Z

    .line 18
    .line 19
    .line 20
    throw p1
.end method

.method public final beginBatchEdit()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Ll0/F0;->f:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    add-int/2addr v0, v1

    .line 9
    iput v0, p0, Ll0/F0;->f:I

    .line 10
    .line 11
    return v1

    .line 12
    :cond_0
    return v0
.end method

.method public final c()Z
    .locals 3

    .line 1
    iget v0, p0, Ll0/F0;->f:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 4
    .line 5
    iput v0, p0, Ll0/F0;->f:I

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ll0/F0;->j:Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    invoke-static {v0}, Lbi/v;->O0(Ljava/util/Collection;)Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    iget-object v2, p0, Ll0/F0;->a:LI/l1;

    .line 22
    .line 23
    iget-object v2, v2, LI/l1;->a:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v2, Ll0/C0;

    .line 26
    .line 27
    iget-object v2, v2, Ll0/C0;->c:Loi/l;

    .line 28
    .line 29
    invoke-interface {v2, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget p0, p0, Ll0/F0;->f:I

    .line 36
    .line 37
    if-lez p0, :cond_1

    .line 38
    .line 39
    const/4 p0, 0x1

    .line 40
    return p0

    .line 41
    :cond_1
    const/4 p0, 0x0

    .line 42
    return p0
.end method

.method public final clearMetaKeyStates(I)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    return p0
.end method

.method public final closeConnection()V
    .locals 4

    .line 1
    iget-object v0, p0, Ll0/F0;->j:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Ll0/F0;->f:I

    .line 8
    .line 9
    iput-boolean v0, p0, Ll0/F0;->k:Z

    .line 10
    .line 11
    iget-object v1, p0, Ll0/F0;->a:LI/l1;

    .line 12
    .line 13
    iget-object v1, v1, LI/l1;->a:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Ll0/C0;

    .line 16
    .line 17
    iget-object v2, v1, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    :goto_0
    if-ge v0, v2, :cond_1

    .line 24
    .line 25
    iget-object v3, v1, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    check-cast v3, Ljava/lang/ref/WeakReference;

    .line 32
    .line 33
    invoke-virtual {v3}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3, p0}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_0

    .line 42
    .line 43
    iget-object p0, v1, Ll0/C0;->j:Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-void
.end method

.method public final commitCompletion(Landroid/view/inputmethod/CompletionInfo;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    return p0
.end method

.method public final commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    :cond_0
    return p0
.end method

.method public final commitCorrection(Landroid/view/inputmethod/CorrectionInfo;)Z
    .locals 0

    .line 1
    iget-boolean p1, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-boolean p0, p0, Ll0/F0;->b:Z

    .line 6
    .line 7
    return p0

    .line 8
    :cond_0
    return p1
.end method

.method public final commitText(Ljava/lang/CharSequence;I)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LE1/b;

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1, p2}, LE1/b;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, Ll0/F0;->b(LE1/j;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return v0
.end method

.method public final d(I)V
    .locals 2

    .line 1
    new-instance v0, Landroid/view/KeyEvent;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1, p1}, Landroid/view/KeyEvent;-><init>(II)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Ll0/F0;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    new-instance v0, Landroid/view/KeyEvent;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    invoke-direct {v0, v1, p1}, Landroid/view/KeyEvent;-><init>(II)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Ll0/F0;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final deleteSurroundingText(II)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LE1/h;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, LE1/h;-><init>(II)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ll0/F0;->b(LE1/j;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    return v0
.end method

.method public final deleteSurroundingTextInCodePoints(II)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LE1/i;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, LE1/i;-><init>(II)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ll0/F0;->b(LE1/j;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    return v0
.end method

.method public final endBatchEdit()Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Ll0/F0;->c()Z

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public final finishComposingText()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LE1/n;

    .line 6
    .line 7
    invoke-direct {v0}, LE1/n;-><init>()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ll0/F0;->b(LE1/j;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    return v0
.end method

.method public final getCursorCapsMode(I)I
    .locals 3

    .line 1
    iget-object p0, p0, Ll0/F0;->g:LE1/L;

    .line 2
    .line 3
    iget-object v0, p0, LE1/L;->a:Lz1/c;

    .line 4
    .line 5
    iget-object v0, v0, Lz1/c;->b:Ljava/lang/String;

    .line 6
    .line 7
    iget-wide v1, p0, LE1/L;->b:J

    .line 8
    .line 9
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    invoke-static {v0, p0, p1}, Landroid/text/TextUtils;->getCapsMode(Ljava/lang/CharSequence;II)I

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method public final getExtractedText(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p2, v0

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz p2, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    move v0, v1

    .line 8
    :goto_0
    iput-boolean v0, p0, Ll0/F0;->i:Z

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    iget v1, p1, Landroid/view/inputmethod/ExtractedTextRequest;->token:I

    .line 15
    .line 16
    :cond_1
    iput v1, p0, Ll0/F0;->h:I

    .line 17
    .line 18
    :cond_2
    iget-object p0, p0, Ll0/F0;->g:LE1/L;

    .line 19
    .line 20
    invoke-static {p0}, LE5/c;->c(LE1/L;)Landroid/view/inputmethod/ExtractedText;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method

.method public final getHandler()Landroid/os/Handler;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final getSelectedText(I)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object p1, p0, Ll0/F0;->g:LE1/L;

    .line 2
    .line 3
    iget-wide v0, p1, LE1/L;->b:J

    .line 4
    .line 5
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    const/4 p0, 0x0

    .line 12
    return-object p0

    .line 13
    :cond_0
    iget-object p0, p0, Ll0/F0;->g:LE1/L;

    .line 14
    .line 15
    invoke-static {p0}, LE1/M;->h(LE1/L;)Lz1/c;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 20
    .line 21
    return-object p0
.end method

.method public final getTextAfterCursor(II)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/F0;->g:LE1/L;

    .line 2
    .line 3
    invoke-static {p0, p1}, LE1/M;->i(LE1/L;I)Lz1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final getTextBeforeCursor(II)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/F0;->g:LE1/L;

    .line 2
    .line 3
    invoke-static {p0, p1}, LE1/M;->j(LE1/L;I)Lz1/c;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    iget-object p0, p0, Lz1/c;->b:Ljava/lang/String;

    .line 8
    .line 9
    return-object p0
.end method

.method public final performContextMenuAction(I)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    packed-switch p1, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    return v0

    .line 10
    :pswitch_0
    const/16 p1, 0x117

    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ll0/F0;->d(I)V

    .line 13
    .line 14
    .line 15
    return v0

    .line 16
    :pswitch_1
    const/16 p1, 0x116

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Ll0/F0;->d(I)V

    .line 19
    .line 20
    .line 21
    return v0

    .line 22
    :pswitch_2
    const/16 p1, 0x115

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Ll0/F0;->d(I)V

    .line 25
    .line 26
    .line 27
    return v0

    .line 28
    :pswitch_3
    new-instance p1, LE1/I;

    .line 29
    .line 30
    iget-object v1, p0, Ll0/F0;->g:LE1/L;

    .line 31
    .line 32
    iget-object v1, v1, LE1/L;->a:Lz1/c;

    .line 33
    .line 34
    iget-object v1, v1, Lz1/c;->b:Ljava/lang/String;

    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    invoke-direct {p1, v0, v1}, LE1/I;-><init>(II)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, p1}, Ll0/F0;->b(LE1/j;)V

    .line 44
    .line 45
    .line 46
    :cond_0
    return v0

    .line 47
    :pswitch_data_0
    .packed-switch 0x102001f
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final performEditorAction(I)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    packed-switch p1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    :cond_0
    move p1, v0

    .line 12
    goto :goto_0

    .line 13
    :pswitch_0
    const/4 p1, 0x5

    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    const/4 p1, 0x7

    .line 16
    goto :goto_0

    .line 17
    :pswitch_2
    const/4 p1, 0x6

    .line 18
    goto :goto_0

    .line 19
    :pswitch_3
    const/4 p1, 0x4

    .line 20
    goto :goto_0

    .line 21
    :pswitch_4
    const/4 p1, 0x3

    .line 22
    goto :goto_0

    .line 23
    :pswitch_5
    const/4 p1, 0x2

    .line 24
    :goto_0
    iget-object p0, p0, Ll0/F0;->a:LI/l1;

    .line 25
    .line 26
    iget-object p0, p0, LI/l1;->a:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Ll0/C0;

    .line 29
    .line 30
    iget-object p0, p0, Ll0/C0;->d:Loi/l;

    .line 31
    .line 32
    new-instance v1, LE1/p;

    .line 33
    .line 34
    invoke-direct {v1, p1}, LE1/p;-><init>(I)V

    .line 35
    .line 36
    .line 37
    invoke-interface {p0, v1}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    :cond_1
    return v0

    .line 41
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final performHandwritingGesture(Landroid/view/inputmethod/HandwritingGesture;Ljava/util/concurrent/Executor;Ljava/util/function/IntConsumer;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p2

    .line 4
    .line 5
    move-object/from16 v2, p3

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 11
    .line 12
    const/16 v7, 0x22

    .line 13
    .line 14
    if-lt v6, v7, :cond_25

    .line 15
    .line 16
    new-instance v6, LBa/c0;

    .line 17
    .line 18
    const/16 v7, 0x9

    .line 19
    .line 20
    invoke-direct {v6, v0, v7}, LBa/c0;-><init>(Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    iget-object v7, v0, Ll0/F0;->c:Lb0/U0;

    .line 24
    .line 25
    const/4 v8, 0x3

    .line 26
    if-eqz v7, :cond_22

    .line 27
    .line 28
    iget-object v9, v7, Lb0/U0;->j:Lz1/c;

    .line 29
    .line 30
    if-nez v9, :cond_0

    .line 31
    .line 32
    :goto_0
    move v3, v8

    .line 33
    goto/16 :goto_c

    .line 34
    .line 35
    :cond_0
    invoke-virtual {v7}, Lb0/U0;->d()Lb0/O1;

    .line 36
    .line 37
    .line 38
    move-result-object v10

    .line 39
    const/4 v11, 0x0

    .line 40
    if-eqz v10, :cond_1

    .line 41
    .line 42
    iget-object v10, v10, Lb0/O1;->a:Lz1/Q;

    .line 43
    .line 44
    iget-object v10, v10, Lz1/Q;->a:Lz1/P;

    .line 45
    .line 46
    iget-object v10, v10, Lz1/P;->a:Lz1/c;

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_1
    move-object v10, v11

    .line 50
    :goto_1
    invoke-virtual {v9, v10}, Lz1/c;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v10

    .line 54
    if-nez v10, :cond_2

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    invoke-static/range {p1 .. p1}, Ll0/P;->a(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v8

    .line 61
    const-wide v12, 0xffffffffL

    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    const/16 v10, 0x20

    .line 67
    .line 68
    iget-object v14, v0, Ll0/F0;->d:Lp0/p0;

    .line 69
    .line 70
    if-eqz v8, :cond_6

    .line 71
    .line 72
    invoke-static/range {p1 .. p1}, Ll0/Q;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-static {v0}, Ll0/L;->a(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-static {v0}, Ll0/M;->a(Landroid/view/inputmethod/SelectGesture;)I

    .line 85
    .line 86
    .line 87
    move-result v8

    .line 88
    if-eq v8, v4, :cond_3

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    move v5, v4

    .line 92
    :goto_2
    invoke-static {v7, v3, v5}, Ll0/l0;->j(Lb0/U0;LU0/d;I)J

    .line 93
    .line 94
    .line 95
    move-result-wide v7

    .line 96
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    if-eqz v3, :cond_4

    .line 101
    .line 102
    invoke-static {v0}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    goto/16 :goto_c

    .line 111
    .line 112
    :cond_4
    new-instance v0, LE1/I;

    .line 113
    .line 114
    shr-long v9, v7, v10

    .line 115
    .line 116
    long-to-int v3, v9

    .line 117
    and-long/2addr v7, v12

    .line 118
    long-to-int v5, v7

    .line 119
    invoke-direct {v0, v3, v5}, LE1/I;-><init>(II)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v6, v0}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    if-eqz v14, :cond_5

    .line 126
    .line 127
    invoke-virtual {v14, v4}, Lp0/p0;->h(Z)V

    .line 128
    .line 129
    .line 130
    :cond_5
    :goto_3
    move v3, v4

    .line 131
    goto/16 :goto_c

    .line 132
    .line 133
    :cond_6
    invoke-static/range {p1 .. p1}, Ll0/S;->a(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    if-eqz v8, :cond_a

    .line 138
    .line 139
    invoke-static/range {p1 .. p1}, Ll0/U;->a(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    invoke-static {v0}, Ll0/J;->a(Landroid/view/inputmethod/DeleteGesture;)I

    .line 144
    .line 145
    .line 146
    move-result v3

    .line 147
    if-eq v3, v4, :cond_7

    .line 148
    .line 149
    move v3, v5

    .line 150
    goto :goto_4

    .line 151
    :cond_7
    move v3, v4

    .line 152
    :goto_4
    invoke-static {v0}, Ll0/K;->a(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 153
    .line 154
    .line 155
    move-result-object v8

    .line 156
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 157
    .line 158
    .line 159
    move-result-object v8

    .line 160
    invoke-static {v7, v8, v3}, Ll0/l0;->j(Lb0/U0;LU0/d;I)J

    .line 161
    .line 162
    .line 163
    move-result-wide v7

    .line 164
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 165
    .line 166
    .line 167
    move-result v10

    .line 168
    if-eqz v10, :cond_8

    .line 169
    .line 170
    invoke-static {v0}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 175
    .line 176
    .line 177
    move-result v3

    .line 178
    goto/16 :goto_c

    .line 179
    .line 180
    :cond_8
    if-ne v3, v4, :cond_9

    .line 181
    .line 182
    move v5, v4

    .line 183
    :cond_9
    invoke-static {v7, v8, v9, v5, v6}, Ll0/j0;->d(JLz1/c;ZLBa/c0;)V

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_a
    invoke-static/range {p1 .. p1}, Ll0/V;->a(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v8

    .line 191
    if-eqz v8, :cond_d

    .line 192
    .line 193
    invoke-static/range {p1 .. p1}, Ll0/W;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 194
    .line 195
    .line 196
    move-result-object v0

    .line 197
    invoke-static {v0}, Lk2/b;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 198
    .line 199
    .line 200
    move-result-object v3

    .line 201
    invoke-static {v3}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 202
    .line 203
    .line 204
    move-result-object v3

    .line 205
    invoke-static {v0}, Ll0/T;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 210
    .line 211
    .line 212
    move-result-object v8

    .line 213
    invoke-static {v0}, Ll0/d0;->a(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 214
    .line 215
    .line 216
    move-result v9

    .line 217
    if-eq v9, v4, :cond_b

    .line 218
    .line 219
    goto :goto_5

    .line 220
    :cond_b
    move v5, v4

    .line 221
    :goto_5
    invoke-static {v7, v3, v8, v5}, Ll0/l0;->c(Lb0/U0;LU0/d;LU0/d;I)J

    .line 222
    .line 223
    .line 224
    move-result-wide v7

    .line 225
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    if-eqz v3, :cond_c

    .line 230
    .line 231
    invoke-static {v0}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 232
    .line 233
    .line 234
    move-result-object v0

    .line 235
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    goto/16 :goto_c

    .line 240
    .line 241
    :cond_c
    new-instance v0, LE1/I;

    .line 242
    .line 243
    shr-long v9, v7, v10

    .line 244
    .line 245
    long-to-int v3, v9

    .line 246
    and-long/2addr v7, v12

    .line 247
    long-to-int v5, v7

    .line 248
    invoke-direct {v0, v3, v5}, LE1/I;-><init>(II)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v6, v0}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    .line 253
    .line 254
    if-eqz v14, :cond_5

    .line 255
    .line 256
    invoke-virtual {v14, v4}, Lp0/p0;->h(Z)V

    .line 257
    .line 258
    .line 259
    goto/16 :goto_3

    .line 260
    .line 261
    :cond_d
    invoke-static/range {p1 .. p1}, LL4/n;->b(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    move-result v8

    .line 265
    if-eqz v8, :cond_11

    .line 266
    .line 267
    invoke-static/range {p1 .. p1}, Ll0/X;->b(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    invoke-static {v0}, Lg0/x;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 272
    .line 273
    .line 274
    move-result v3

    .line 275
    if-eq v3, v4, :cond_e

    .line 276
    .line 277
    move v3, v5

    .line 278
    goto :goto_6

    .line 279
    :cond_e
    move v3, v4

    .line 280
    :goto_6
    invoke-static {v0}, Ll0/f0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 281
    .line 282
    .line 283
    move-result-object v8

    .line 284
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 285
    .line 286
    .line 287
    move-result-object v8

    .line 288
    invoke-static {v0}, Ll0/g0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 289
    .line 290
    .line 291
    move-result-object v10

    .line 292
    invoke-static {v10}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 293
    .line 294
    .line 295
    move-result-object v10

    .line 296
    invoke-static {v7, v8, v10, v3}, Ll0/l0;->c(Lb0/U0;LU0/d;LU0/d;I)J

    .line 297
    .line 298
    .line 299
    move-result-wide v7

    .line 300
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 301
    .line 302
    .line 303
    move-result v10

    .line 304
    if-eqz v10, :cond_f

    .line 305
    .line 306
    invoke-static {v0}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 307
    .line 308
    .line 309
    move-result-object v0

    .line 310
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    goto/16 :goto_c

    .line 315
    .line 316
    :cond_f
    if-ne v3, v4, :cond_10

    .line 317
    .line 318
    move v5, v4

    .line 319
    :cond_10
    invoke-static {v7, v8, v9, v5, v6}, Ll0/j0;->d(JLz1/c;ZLBa/c0;)V

    .line 320
    .line 321
    .line 322
    goto/16 :goto_3

    .line 323
    .line 324
    :cond_11
    invoke-static/range {p1 .. p1}, Ll0/c0;->b(Ljava/lang/Object;)Z

    .line 325
    .line 326
    .line 327
    move-result v8

    .line 328
    const/4 v12, -0x1

    .line 329
    iget-object v0, v0, Ll0/F0;->e:Lp1/p1;

    .line 330
    .line 331
    if-eqz v8, :cond_17

    .line 332
    .line 333
    invoke-static/range {p1 .. p1}, Ll0/e0;->a(Ljava/lang/Object;)Landroid/view/inputmethod/JoinOrSplitGesture;

    .line 334
    .line 335
    .line 336
    move-result-object v8

    .line 337
    if-nez v0, :cond_12

    .line 338
    .line 339
    invoke-static {v8}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 340
    .line 341
    .line 342
    move-result-object v0

    .line 343
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 344
    .line 345
    .line 346
    move-result v3

    .line 347
    goto/16 :goto_c

    .line 348
    .line 349
    :cond_12
    invoke-static {v8}, Ll0/N;->a(Landroid/view/inputmethod/JoinOrSplitGesture;)Landroid/graphics/PointF;

    .line 350
    .line 351
    .line 352
    move-result-object v11

    .line 353
    invoke-static {v11}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 354
    .line 355
    .line 356
    move-result-wide v13

    .line 357
    invoke-virtual {v7}, Lb0/U0;->d()Lb0/O1;

    .line 358
    .line 359
    .line 360
    move-result-object v11

    .line 361
    if-eqz v11, :cond_13

    .line 362
    .line 363
    iget-object v11, v11, Lb0/O1;->a:Lz1/Q;

    .line 364
    .line 365
    iget-object v11, v11, Lz1/Q;->b:Lz1/s;

    .line 366
    .line 367
    invoke-virtual {v7}, Lb0/U0;->c()Lm1/A;

    .line 368
    .line 369
    .line 370
    move-result-object v15

    .line 371
    invoke-static {v11, v13, v14, v15, v0}, Ll0/l0;->i(Lz1/s;JLm1/A;Lp1/p1;)I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    goto :goto_7

    .line 376
    :cond_13
    move v0, v12

    .line 377
    :goto_7
    if-eq v0, v12, :cond_16

    .line 378
    .line 379
    invoke-virtual {v7}, Lb0/U0;->d()Lb0/O1;

    .line 380
    .line 381
    .line 382
    move-result-object v7

    .line 383
    if-eqz v7, :cond_14

    .line 384
    .line 385
    iget-object v7, v7, Lb0/O1;->a:Lz1/Q;

    .line 386
    .line 387
    invoke-static {v7, v0}, Ll0/l0;->e(Lz1/Q;I)Z

    .line 388
    .line 389
    .line 390
    move-result v7

    .line 391
    if-ne v7, v4, :cond_14

    .line 392
    .line 393
    goto :goto_8

    .line 394
    :cond_14
    invoke-static {v0, v9}, Ll0/l0;->f(ILjava/lang/CharSequence;)J

    .line 395
    .line 396
    .line 397
    move-result-wide v7

    .line 398
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 399
    .line 400
    .line 401
    move-result v0

    .line 402
    if-eqz v0, :cond_15

    .line 403
    .line 404
    shr-long/2addr v7, v10

    .line 405
    long-to-int v0, v7

    .line 406
    new-instance v7, LE1/I;

    .line 407
    .line 408
    invoke-direct {v7, v0, v0}, LE1/I;-><init>(II)V

    .line 409
    .line 410
    .line 411
    new-instance v0, LE1/b;

    .line 412
    .line 413
    const-string v8, " "

    .line 414
    .line 415
    invoke-direct {v0, v8, v4}, LE1/b;-><init>(Ljava/lang/String;I)V

    .line 416
    .line 417
    .line 418
    new-array v3, v3, [LE1/j;

    .line 419
    .line 420
    aput-object v7, v3, v5

    .line 421
    .line 422
    aput-object v0, v3, v4

    .line 423
    .line 424
    new-instance v0, Ll0/k0;

    .line 425
    .line 426
    invoke-direct {v0, v3}, Ll0/k0;-><init>([LE1/j;)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v6, v0}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 430
    .line 431
    .line 432
    goto/16 :goto_3

    .line 433
    .line 434
    :cond_15
    invoke-static {v7, v8, v9, v5, v6}, Ll0/j0;->d(JLz1/c;ZLBa/c0;)V

    .line 435
    .line 436
    .line 437
    goto/16 :goto_3

    .line 438
    .line 439
    :cond_16
    :goto_8
    invoke-static {v8}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 440
    .line 441
    .line 442
    move-result-object v0

    .line 443
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    goto/16 :goto_c

    .line 448
    .line 449
    :cond_17
    invoke-static/range {p1 .. p1}, Ll0/Y;->a(Ljava/lang/Object;)Z

    .line 450
    .line 451
    .line 452
    move-result v8

    .line 453
    if-eqz v8, :cond_1c

    .line 454
    .line 455
    invoke-static/range {p1 .. p1}, Ll0/Z;->a(Ljava/lang/Object;)Landroid/view/inputmethod/InsertGesture;

    .line 456
    .line 457
    .line 458
    move-result-object v8

    .line 459
    if-nez v0, :cond_18

    .line 460
    .line 461
    invoke-static {v8}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 462
    .line 463
    .line 464
    move-result-object v0

    .line 465
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    goto/16 :goto_c

    .line 470
    .line 471
    :cond_18
    invoke-static {v8}, LK3/B;->b(Landroid/view/inputmethod/InsertGesture;)Landroid/graphics/PointF;

    .line 472
    .line 473
    .line 474
    move-result-object v9

    .line 475
    invoke-static {v9}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 476
    .line 477
    .line 478
    move-result-wide v9

    .line 479
    invoke-virtual {v7}, Lb0/U0;->d()Lb0/O1;

    .line 480
    .line 481
    .line 482
    move-result-object v11

    .line 483
    if-eqz v11, :cond_19

    .line 484
    .line 485
    iget-object v11, v11, Lb0/O1;->a:Lz1/Q;

    .line 486
    .line 487
    iget-object v11, v11, Lz1/Q;->b:Lz1/s;

    .line 488
    .line 489
    invoke-virtual {v7}, Lb0/U0;->c()Lm1/A;

    .line 490
    .line 491
    .line 492
    move-result-object v13

    .line 493
    invoke-static {v11, v9, v10, v13, v0}, Ll0/l0;->i(Lz1/s;JLm1/A;Lp1/p1;)I

    .line 494
    .line 495
    .line 496
    move-result v0

    .line 497
    goto :goto_9

    .line 498
    :cond_19
    move v0, v12

    .line 499
    :goto_9
    if-eq v0, v12, :cond_1b

    .line 500
    .line 501
    invoke-virtual {v7}, Lb0/U0;->d()Lb0/O1;

    .line 502
    .line 503
    .line 504
    move-result-object v7

    .line 505
    if-eqz v7, :cond_1a

    .line 506
    .line 507
    iget-object v7, v7, Lb0/O1;->a:Lz1/Q;

    .line 508
    .line 509
    invoke-static {v7, v0}, Ll0/l0;->e(Lz1/Q;I)Z

    .line 510
    .line 511
    .line 512
    move-result v7

    .line 513
    if-ne v7, v4, :cond_1a

    .line 514
    .line 515
    goto :goto_a

    .line 516
    :cond_1a
    invoke-static {v8}, LK3/C;->b(Landroid/view/inputmethod/InsertGesture;)Ljava/lang/String;

    .line 517
    .line 518
    .line 519
    move-result-object v7

    .line 520
    new-instance v8, LE1/I;

    .line 521
    .line 522
    invoke-direct {v8, v0, v0}, LE1/I;-><init>(II)V

    .line 523
    .line 524
    .line 525
    new-instance v0, LE1/b;

    .line 526
    .line 527
    invoke-direct {v0, v7, v4}, LE1/b;-><init>(Ljava/lang/String;I)V

    .line 528
    .line 529
    .line 530
    new-array v3, v3, [LE1/j;

    .line 531
    .line 532
    aput-object v8, v3, v5

    .line 533
    .line 534
    aput-object v0, v3, v4

    .line 535
    .line 536
    new-instance v0, Ll0/k0;

    .line 537
    .line 538
    invoke-direct {v0, v3}, Ll0/k0;-><init>([LE1/j;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v6, v0}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    goto/16 :goto_3

    .line 545
    .line 546
    :cond_1b
    :goto_a
    invoke-static {v8}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 547
    .line 548
    .line 549
    move-result-object v0

    .line 550
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 551
    .line 552
    .line 553
    move-result v3

    .line 554
    goto/16 :goto_c

    .line 555
    .line 556
    :cond_1c
    invoke-static/range {p1 .. p1}, Ll0/a0;->b(Ljava/lang/Object;)Z

    .line 557
    .line 558
    .line 559
    move-result v8

    .line 560
    if-eqz v8, :cond_21

    .line 561
    .line 562
    invoke-static/range {p1 .. p1}, Ll0/b0;->a(Ljava/lang/Object;)Landroid/view/inputmethod/RemoveSpaceGesture;

    .line 563
    .line 564
    .line 565
    move-result-object v8

    .line 566
    invoke-virtual {v7}, Lb0/U0;->d()Lb0/O1;

    .line 567
    .line 568
    .line 569
    move-result-object v13

    .line 570
    if-eqz v13, :cond_1d

    .line 571
    .line 572
    iget-object v11, v13, Lb0/O1;->a:Lz1/Q;

    .line 573
    .line 574
    :cond_1d
    move-object v13, v11

    .line 575
    invoke-static {v8}, LK3/D;->a(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    .line 576
    .line 577
    .line 578
    move-result-object v11

    .line 579
    invoke-static {v11}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 580
    .line 581
    .line 582
    move-result-wide v14

    .line 583
    invoke-static {v8}, Ll0/I;->a(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    .line 584
    .line 585
    .line 586
    move-result-object v11

    .line 587
    invoke-static {v11}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 588
    .line 589
    .line 590
    move-result-wide v16

    .line 591
    invoke-virtual {v7}, Lb0/U0;->c()Lm1/A;

    .line 592
    .line 593
    .line 594
    move-result-object v18

    .line 595
    move-object/from16 v19, v0

    .line 596
    .line 597
    invoke-static/range {v13 .. v19}, Ll0/l0;->b(Lz1/Q;JJLm1/A;Lp1/p1;)J

    .line 598
    .line 599
    .line 600
    move-result-wide v13

    .line 601
    invoke-static {v13, v14}, Lz1/W;->d(J)Z

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    if-eqz v0, :cond_1e

    .line 606
    .line 607
    invoke-static {v8}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 608
    .line 609
    .line 610
    move-result-object v0

    .line 611
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 612
    .line 613
    .line 614
    move-result v3

    .line 615
    goto :goto_c

    .line 616
    :cond_1e
    new-instance v0, Lkotlin/jvm/internal/D;

    .line 617
    .line 618
    invoke-direct {v0}, Lkotlin/jvm/internal/D;-><init>()V

    .line 619
    .line 620
    .line 621
    iput v12, v0, Lkotlin/jvm/internal/D;->a:I

    .line 622
    .line 623
    new-instance v7, Lkotlin/jvm/internal/D;

    .line 624
    .line 625
    invoke-direct {v7}, Lkotlin/jvm/internal/D;-><init>()V

    .line 626
    .line 627
    .line 628
    iput v12, v7, Lkotlin/jvm/internal/D;->a:I

    .line 629
    .line 630
    invoke-static {v13, v14, v9}, LNj/u0;->o(JLjava/lang/CharSequence;)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    move-result-object v9

    .line 634
    new-instance v11, LGj/n;

    .line 635
    .line 636
    const-string v15, "\\s+"

    .line 637
    .line 638
    invoke-direct {v11, v15}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 639
    .line 640
    .line 641
    new-instance v15, Lcom/apple/android/music/common/e0;

    .line 642
    .line 643
    move/from16 v16, v5

    .line 644
    .line 645
    const/4 v5, 0x4

    .line 646
    invoke-direct {v15, v0, v5, v7}, Lcom/apple/android/music/common/e0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 647
    .line 648
    .line 649
    invoke-virtual {v11, v9, v15}, LGj/n;->g(Ljava/lang/String;Loi/l;)Ljava/lang/String;

    .line 650
    .line 651
    .line 652
    move-result-object v5

    .line 653
    iget v0, v0, Lkotlin/jvm/internal/D;->a:I

    .line 654
    .line 655
    if-eq v0, v12, :cond_20

    .line 656
    .line 657
    iget v9, v7, Lkotlin/jvm/internal/D;->a:I

    .line 658
    .line 659
    if-ne v9, v12, :cond_1f

    .line 660
    .line 661
    goto :goto_b

    .line 662
    :cond_1f
    shr-long v10, v13, v10

    .line 663
    .line 664
    long-to-int v8, v10

    .line 665
    add-int v10, v8, v0

    .line 666
    .line 667
    add-int/2addr v8, v9

    .line 668
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 669
    .line 670
    .line 671
    move-result v9

    .line 672
    invoke-static {v13, v14}, Lz1/W;->e(J)I

    .line 673
    .line 674
    .line 675
    move-result v11

    .line 676
    iget v7, v7, Lkotlin/jvm/internal/D;->a:I

    .line 677
    .line 678
    sub-int/2addr v11, v7

    .line 679
    sub-int/2addr v9, v11

    .line 680
    invoke-virtual {v5, v0, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    const-string v5, "substring(...)"

    .line 685
    .line 686
    invoke-static {v0, v5}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 687
    .line 688
    .line 689
    new-instance v5, LE1/I;

    .line 690
    .line 691
    invoke-direct {v5, v10, v8}, LE1/I;-><init>(II)V

    .line 692
    .line 693
    .line 694
    new-instance v7, LE1/b;

    .line 695
    .line 696
    invoke-direct {v7, v0, v4}, LE1/b;-><init>(Ljava/lang/String;I)V

    .line 697
    .line 698
    .line 699
    new-array v0, v3, [LE1/j;

    .line 700
    .line 701
    aput-object v5, v0, v16

    .line 702
    .line 703
    aput-object v7, v0, v4

    .line 704
    .line 705
    new-instance v3, Ll0/k0;

    .line 706
    .line 707
    invoke-direct {v3, v0}, Ll0/k0;-><init>([LE1/j;)V

    .line 708
    .line 709
    .line 710
    invoke-virtual {v6, v3}, LBa/c0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    goto/16 :goto_3

    .line 714
    .line 715
    :cond_20
    :goto_b
    invoke-static {v8}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 716
    .line 717
    .line 718
    move-result-object v0

    .line 719
    invoke-static {v0, v6}, Ll0/j0;->b(Landroid/view/inputmethod/HandwritingGesture;LBa/c0;)I

    .line 720
    .line 721
    .line 722
    move-result v3

    .line 723
    :cond_21
    :goto_c
    move v8, v3

    .line 724
    :cond_22
    if-nez v2, :cond_23

    .line 725
    .line 726
    goto :goto_d

    .line 727
    :cond_23
    if-eqz v1, :cond_24

    .line 728
    .line 729
    new-instance v0, Ll0/k;

    .line 730
    .line 731
    invoke-direct {v0, v2, v8}, Ll0/k;-><init>(Ljava/util/function/IntConsumer;I)V

    .line 732
    .line 733
    .line 734
    invoke-interface {v1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 735
    .line 736
    .line 737
    return-void

    .line 738
    :cond_24
    invoke-interface {v2, v8}, Ljava/util/function/IntConsumer;->accept(I)V

    .line 739
    .line 740
    .line 741
    :cond_25
    :goto_d
    return-void
.end method

.method public final performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x1

    .line 6
    :cond_0
    return p0
.end method

.method public final previewHandwritingGesture(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z
    .locals 6

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x22

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-lt v0, v1, :cond_14

    .line 7
    .line 8
    iget-object v0, p0, Ll0/F0;->c:Lb0/U0;

    .line 9
    .line 10
    if-eqz v0, :cond_14

    .line 11
    .line 12
    iget-object v1, v0, Lb0/U0;->j:Lz1/c;

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto/16 :goto_6

    .line 17
    .line 18
    :cond_0
    invoke-virtual {v0}, Lb0/U0;->d()Lb0/O1;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    iget-object v3, v3, Lb0/O1;->a:Lz1/Q;

    .line 25
    .line 26
    iget-object v3, v3, Lz1/Q;->a:Lz1/P;

    .line 27
    .line 28
    iget-object v3, v3, Lz1/P;->a:Lz1/c;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 v3, 0x0

    .line 32
    :goto_0
    invoke-virtual {v1, v3}, Lz1/c;->equals(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    goto/16 :goto_6

    .line 39
    .line 40
    :cond_2
    invoke-static {p1}, Ll0/P;->a(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget-object p0, p0, Ll0/F0;->d:Lp0/p0;

    .line 45
    .line 46
    const/4 v3, 0x1

    .line 47
    if-eqz v1, :cond_6

    .line 48
    .line 49
    invoke-static {p1}, Ll0/Q;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    if-eqz p0, :cond_12

    .line 54
    .line 55
    invoke-static {p1}, Ll0/L;->a(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {p1}, Ll0/M;->a(Landroid/view/inputmethod/SelectGesture;)I

    .line 64
    .line 65
    .line 66
    move-result p1

    .line 67
    if-eq p1, v3, :cond_3

    .line 68
    .line 69
    move p1, v2

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    move p1, v3

    .line 72
    :goto_1
    invoke-static {v0, v1, p1}, Ll0/l0;->j(Lb0/U0;LU0/d;I)J

    .line 73
    .line 74
    .line 75
    move-result-wide v0

    .line 76
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 77
    .line 78
    if-eqz p1, :cond_4

    .line 79
    .line 80
    invoke-virtual {p1, v0, v1}, Lb0/U0;->f(J)V

    .line 81
    .line 82
    .line 83
    :cond_4
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 84
    .line 85
    if-eqz p1, :cond_5

    .line 86
    .line 87
    sget-wide v4, Lz1/W;->b:J

    .line 88
    .line 89
    invoke-virtual {p1, v4, v5}, Lb0/U0;->e(J)V

    .line 90
    .line 91
    .line 92
    :cond_5
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-nez p1, :cond_12

    .line 97
    .line 98
    invoke-virtual {p0, v2}, Lp0/p0;->t(Z)V

    .line 99
    .line 100
    .line 101
    sget-object p1, Lb0/G0;->None:Lb0/G0;

    .line 102
    .line 103
    invoke-virtual {p0, p1}, Lp0/p0;->q(Lb0/G0;)V

    .line 104
    .line 105
    .line 106
    goto/16 :goto_5

    .line 107
    .line 108
    :cond_6
    invoke-static {p1}, Ll0/S;->a(Ljava/lang/Object;)Z

    .line 109
    .line 110
    .line 111
    move-result v1

    .line 112
    if-eqz v1, :cond_a

    .line 113
    .line 114
    invoke-static {p1}, Ll0/U;->a(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    if-eqz p0, :cond_12

    .line 119
    .line 120
    invoke-static {p1}, Ll0/K;->a(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    invoke-static {p1}, Ll0/J;->a(Landroid/view/inputmethod/DeleteGesture;)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-eq p1, v3, :cond_7

    .line 133
    .line 134
    move p1, v2

    .line 135
    goto :goto_2

    .line 136
    :cond_7
    move p1, v3

    .line 137
    :goto_2
    invoke-static {v0, v1, p1}, Ll0/l0;->j(Lb0/U0;LU0/d;I)J

    .line 138
    .line 139
    .line 140
    move-result-wide v0

    .line 141
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 142
    .line 143
    if-eqz p1, :cond_8

    .line 144
    .line 145
    invoke-virtual {p1, v0, v1}, Lb0/U0;->e(J)V

    .line 146
    .line 147
    .line 148
    :cond_8
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 149
    .line 150
    if-eqz p1, :cond_9

    .line 151
    .line 152
    sget-wide v4, Lz1/W;->b:J

    .line 153
    .line 154
    invoke-virtual {p1, v4, v5}, Lb0/U0;->f(J)V

    .line 155
    .line 156
    .line 157
    :cond_9
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 158
    .line 159
    .line 160
    move-result p1

    .line 161
    if-nez p1, :cond_12

    .line 162
    .line 163
    invoke-virtual {p0, v2}, Lp0/p0;->t(Z)V

    .line 164
    .line 165
    .line 166
    sget-object p1, Lb0/G0;->None:Lb0/G0;

    .line 167
    .line 168
    invoke-virtual {p0, p1}, Lp0/p0;->q(Lb0/G0;)V

    .line 169
    .line 170
    .line 171
    goto/16 :goto_5

    .line 172
    .line 173
    :cond_a
    invoke-static {p1}, Ll0/V;->a(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    if-eqz v1, :cond_e

    .line 178
    .line 179
    invoke-static {p1}, Ll0/W;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    if-eqz p0, :cond_12

    .line 184
    .line 185
    invoke-static {p1}, Lk2/b;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 186
    .line 187
    .line 188
    move-result-object v1

    .line 189
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 190
    .line 191
    .line 192
    move-result-object v1

    .line 193
    invoke-static {p1}, Ll0/T;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 194
    .line 195
    .line 196
    move-result-object v4

    .line 197
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 198
    .line 199
    .line 200
    move-result-object v4

    .line 201
    invoke-static {p1}, Ll0/d0;->a(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 202
    .line 203
    .line 204
    move-result p1

    .line 205
    if-eq p1, v3, :cond_b

    .line 206
    .line 207
    move p1, v2

    .line 208
    goto :goto_3

    .line 209
    :cond_b
    move p1, v3

    .line 210
    :goto_3
    invoke-static {v0, v1, v4, p1}, Ll0/l0;->c(Lb0/U0;LU0/d;LU0/d;I)J

    .line 211
    .line 212
    .line 213
    move-result-wide v0

    .line 214
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 215
    .line 216
    if-eqz p1, :cond_c

    .line 217
    .line 218
    invoke-virtual {p1, v0, v1}, Lb0/U0;->f(J)V

    .line 219
    .line 220
    .line 221
    :cond_c
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 222
    .line 223
    if-eqz p1, :cond_d

    .line 224
    .line 225
    sget-wide v4, Lz1/W;->b:J

    .line 226
    .line 227
    invoke-virtual {p1, v4, v5}, Lb0/U0;->e(J)V

    .line 228
    .line 229
    .line 230
    :cond_d
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 231
    .line 232
    .line 233
    move-result p1

    .line 234
    if-nez p1, :cond_12

    .line 235
    .line 236
    invoke-virtual {p0, v2}, Lp0/p0;->t(Z)V

    .line 237
    .line 238
    .line 239
    sget-object p1, Lb0/G0;->None:Lb0/G0;

    .line 240
    .line 241
    invoke-virtual {p0, p1}, Lp0/p0;->q(Lb0/G0;)V

    .line 242
    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_e
    invoke-static {p1}, LL4/n;->b(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    if-eqz v1, :cond_14

    .line 250
    .line 251
    invoke-static {p1}, Ll0/X;->b(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    if-eqz p0, :cond_12

    .line 256
    .line 257
    invoke-static {p1}, Ll0/f0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-static {v1}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 262
    .line 263
    .line 264
    move-result-object v1

    .line 265
    invoke-static {p1}, Ll0/g0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 266
    .line 267
    .line 268
    move-result-object v4

    .line 269
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 270
    .line 271
    .line 272
    move-result-object v4

    .line 273
    invoke-static {p1}, Lg0/x;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 274
    .line 275
    .line 276
    move-result p1

    .line 277
    if-eq p1, v3, :cond_f

    .line 278
    .line 279
    move p1, v2

    .line 280
    goto :goto_4

    .line 281
    :cond_f
    move p1, v3

    .line 282
    :goto_4
    invoke-static {v0, v1, v4, p1}, Ll0/l0;->c(Lb0/U0;LU0/d;LU0/d;I)J

    .line 283
    .line 284
    .line 285
    move-result-wide v0

    .line 286
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 287
    .line 288
    if-eqz p1, :cond_10

    .line 289
    .line 290
    invoke-virtual {p1, v0, v1}, Lb0/U0;->e(J)V

    .line 291
    .line 292
    .line 293
    :cond_10
    iget-object p1, p0, Lp0/p0;->d:Lb0/U0;

    .line 294
    .line 295
    if-eqz p1, :cond_11

    .line 296
    .line 297
    sget-wide v4, Lz1/W;->b:J

    .line 298
    .line 299
    invoke-virtual {p1, v4, v5}, Lb0/U0;->f(J)V

    .line 300
    .line 301
    .line 302
    :cond_11
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 303
    .line 304
    .line 305
    move-result p1

    .line 306
    if-nez p1, :cond_12

    .line 307
    .line 308
    invoke-virtual {p0, v2}, Lp0/p0;->t(Z)V

    .line 309
    .line 310
    .line 311
    sget-object p1, Lb0/G0;->None:Lb0/G0;

    .line 312
    .line 313
    invoke-virtual {p0, p1}, Lp0/p0;->q(Lb0/G0;)V

    .line 314
    .line 315
    .line 316
    :cond_12
    :goto_5
    if-eqz p2, :cond_13

    .line 317
    .line 318
    new-instance p1, Ll0/h0;

    .line 319
    .line 320
    invoke-direct {p1, p0}, Ll0/h0;-><init>(Lp0/p0;)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p2, p1}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    .line 324
    .line 325
    .line 326
    :cond_13
    return v3

    .line 327
    :cond_14
    :goto_6
    return v2
.end method

.method public final reportFullscreenMode(Z)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final requestCursorUpdates(I)Z
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-boolean v1, p0, Ll0/F0;->k:Z

    .line 3
    .line 4
    if-eqz v1, :cond_a

    .line 5
    .line 6
    and-int/lit8 v1, p1, 0x1

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    move v1, v0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v1, v2

    .line 14
    :goto_0
    and-int/lit8 v3, p1, 0x2

    .line 15
    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    move v3, v0

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move v3, v2

    .line 21
    :goto_1
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 22
    .line 23
    const/16 v5, 0x21

    .line 24
    .line 25
    if-lt v4, v5, :cond_8

    .line 26
    .line 27
    and-int/lit8 v5, p1, 0x10

    .line 28
    .line 29
    if-eqz v5, :cond_2

    .line 30
    .line 31
    move v5, v0

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move v5, v2

    .line 34
    :goto_2
    and-int/lit8 v6, p1, 0x8

    .line 35
    .line 36
    if-eqz v6, :cond_3

    .line 37
    .line 38
    move v6, v0

    .line 39
    goto :goto_3

    .line 40
    :cond_3
    move v6, v2

    .line 41
    :goto_3
    and-int/lit8 v7, p1, 0x4

    .line 42
    .line 43
    if-eqz v7, :cond_4

    .line 44
    .line 45
    move v7, v0

    .line 46
    goto :goto_4

    .line 47
    :cond_4
    move v7, v2

    .line 48
    :goto_4
    const/16 v8, 0x22

    .line 49
    .line 50
    if-lt v4, v8, :cond_5

    .line 51
    .line 52
    and-int/lit8 p1, p1, 0x20

    .line 53
    .line 54
    if-eqz p1, :cond_5

    .line 55
    .line 56
    move v2, v0

    .line 57
    :cond_5
    if-nez v5, :cond_7

    .line 58
    .line 59
    if-nez v6, :cond_7

    .line 60
    .line 61
    if-nez v7, :cond_7

    .line 62
    .line 63
    if-nez v2, :cond_7

    .line 64
    .line 65
    if-lt v4, v8, :cond_6

    .line 66
    .line 67
    move p1, v0

    .line 68
    move v2, p1

    .line 69
    move v5, v2

    .line 70
    move v6, v5

    .line 71
    goto :goto_5

    .line 72
    :cond_6
    move v5, v0

    .line 73
    move v6, v5

    .line 74
    move p1, v2

    .line 75
    move v2, v6

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    move p1, v2

    .line 78
    move v2, v7

    .line 79
    goto :goto_5

    .line 80
    :cond_8
    move v5, v0

    .line 81
    move v6, v5

    .line 82
    move p1, v2

    .line 83
    :goto_5
    iget-object p0, p0, Ll0/F0;->a:LI/l1;

    .line 84
    .line 85
    iget-object p0, p0, LI/l1;->a:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast p0, Ll0/C0;

    .line 88
    .line 89
    iget-object p0, p0, Ll0/C0;->m:Ll0/z0;

    .line 90
    .line 91
    iget-object v4, p0, Ll0/z0;->c:Ljava/lang/Object;

    .line 92
    .line 93
    monitor-enter v4

    .line 94
    :try_start_0
    iput-boolean v5, p0, Ll0/z0;->f:Z

    .line 95
    .line 96
    iput-boolean v6, p0, Ll0/z0;->g:Z

    .line 97
    .line 98
    iput-boolean v2, p0, Ll0/z0;->h:Z

    .line 99
    .line 100
    iput-boolean p1, p0, Ll0/z0;->i:Z

    .line 101
    .line 102
    if-eqz v1, :cond_9

    .line 103
    .line 104
    iput-boolean v0, p0, Ll0/z0;->e:Z

    .line 105
    .line 106
    iget-object p1, p0, Ll0/z0;->j:LE1/L;

    .line 107
    .line 108
    if-eqz p1, :cond_9

    .line 109
    .line 110
    invoke-virtual {p0}, Ll0/z0;->a()V

    .line 111
    .line 112
    .line 113
    goto :goto_6

    .line 114
    :catchall_0
    move-exception p0

    .line 115
    goto :goto_7

    .line 116
    :cond_9
    :goto_6
    iput-boolean v3, p0, Ll0/z0;->d:Z

    .line 117
    .line 118
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 119
    .line 120
    monitor-exit v4

    .line 121
    return v0

    .line 122
    :goto_7
    monitor-exit v4

    .line 123
    throw p0

    .line 124
    :cond_a
    return v1
.end method

.method public final sendKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Ll0/F0;->a:LI/l1;

    .line 6
    .line 7
    iget-object p0, p0, LI/l1;->a:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Ll0/C0;

    .line 10
    .line 11
    iget-object p0, p0, Ll0/C0;->k:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {p0}, Lai/k;->getValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Landroid/view/inputmethod/BaseInputConnection;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Landroid/view/inputmethod/BaseInputConnection;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    .line 20
    .line 21
    .line 22
    const/4 p0, 0x1

    .line 23
    return p0

    .line 24
    :cond_0
    return v0
.end method

.method public final setComposingRegion(II)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LE1/G;

    .line 6
    .line 7
    invoke-direct {v1, p1, p2}, LE1/G;-><init>(II)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v1}, Ll0/F0;->b(LE1/j;)V

    .line 11
    .line 12
    .line 13
    :cond_0
    return v0
.end method

.method public final setComposingText(Ljava/lang/CharSequence;I)Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v1, LE1/H;

    .line 6
    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    invoke-direct {v1, p1, p2}, LE1/H;-><init>(Ljava/lang/String;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, Ll0/F0;->b(LE1/j;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return v0
.end method

.method public final setSelection(II)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Ll0/F0;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LE1/I;

    .line 6
    .line 7
    invoke-direct {v0, p1, p2}, LE1/I;-><init>(II)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Ll0/F0;->b(LE1/j;)V

    .line 11
    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    return p0

    .line 15
    :cond_0
    return v0
.end method
