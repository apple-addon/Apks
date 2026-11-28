.class public final Ll0/K0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/inputmethod/InputConnection;


# instance fields
.field public final a:Ll0/i$c;

.field public final b:LB0/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LB0/c<",
            "Loi/l<",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Lz2/b;


# direct methods
.method public constructor <init>(Ll0/i$c;Landroid/view/inputmethod/EditorInfo;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ll0/K0;->a:Ll0/i$c;

    .line 5
    .line 6
    new-instance p1, LB0/c;

    .line 7
    .line 8
    const/16 v0, 0x10

    .line 9
    .line 10
    new-array v0, v0, [Loi/l;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {p1, v1, v0}, LB0/c;-><init>(I[Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Ll0/K0;->b:LB0/c;

    .line 17
    .line 18
    new-instance p1, Ll0/J0;

    .line 19
    .line 20
    invoke-direct {p1, p0, v1}, Landroid/view/inputmethod/InputConnectionWrapper;-><init>(Landroid/view/inputmethod/InputConnection;Z)V

    .line 21
    .line 22
    .line 23
    new-instance v0, Ll0/I0;

    .line 24
    .line 25
    invoke-direct {v0, p0}, Ll0/I0;-><init>(Ll0/K0;)V

    .line 26
    .line 27
    .line 28
    if-eqz p2, :cond_0

    .line 29
    .line 30
    new-instance p2, Lz2/b;

    .line 31
    .line 32
    invoke-direct {p2, p1, v0}, Lz2/b;-><init>(Landroid/view/inputmethod/InputConnection;Lz2/c;)V

    .line 33
    .line 34
    .line 35
    iput-object p2, p0, Ll0/K0;->c:Lz2/b;

    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 39
    .line 40
    const-string p1, "editorInfo must be non-null"

    .line 41
    .line 42
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p0
.end method


# virtual methods
.method public final b(I)V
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
    invoke-virtual {p0, v0}, Ll0/K0;->sendKeyEvent(Landroid/view/KeyEvent;)Z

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
    invoke-virtual {p0, v0}, Ll0/K0;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public final beginBatchEdit()Z
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/i$c;->a:Ll0/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Ll0/E;->a()V

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0
.end method

.method public final clearMetaKeyStates(I)Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final closeConnection()V
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/K0;->b:LB0/c;

    .line 2
    .line 3
    invoke-virtual {p0}, LB0/c;->o()V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public final commitCompletion(Landroid/view/inputmethod/CompletionInfo;)Z
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/inputmethod/CompletionInfo;->getText()Ljava/lang/CharSequence;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    return p0
.end method

.method public final commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Ll0/K0;->c:Lz2/b;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2, p3}, Lz2/b;->commitContent(Landroid/view/inputmethod/InputContentInfo;ILandroid/os/Bundle;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method

.method public final commitCorrection(Landroid/view/inputmethod/CorrectionInfo;)Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public final commitText(Ljava/lang/CharSequence;I)Z
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    new-instance v1, LU5/P;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    invoke-direct {v1, p2, v2, p1}, LU5/P;-><init>(IILjava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Ll0/i$c;->a(Loi/l;)V

    .line 21
    .line 22
    .line 23
    return v0
.end method

.method public final deleteSurroundingText(II)Z
    .locals 1

    .line 1
    new-instance v0, Ll0/p0;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2, p0}, Ll0/p0;-><init>(IILl0/i$c;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ll0/i$c;->a(Loi/l;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method public final deleteSurroundingTextInCodePoints(II)Z
    .locals 1

    .line 1
    new-instance v0, Ll0/m0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Ll0/m0;-><init>(II)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ll0/i$c;->a(Loi/l;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method public final endBatchEdit()Z
    .locals 0

    .line 1
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/i$c;->a:Ll0/E;

    .line 4
    .line 5
    invoke-virtual {p0}, Ll0/E;->b()Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public final finishComposingText()Z
    .locals 2

    .line 1
    new-instance v0, LI/d1;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, v1}, LI/d1;-><init>(I)V

    .line 5
    .line 6
    .line 7
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ll0/i$c;->a(Loi/l;)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x1

    .line 13
    return p0
.end method

.method public final getCursorCapsMode(I)I
    .locals 3

    .line 1
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/i$c;->b:Ll0/m1;

    .line 4
    .line 5
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    iget-wide v1, p0, Lk0/b;->d:J

    .line 14
    .line 15
    invoke-static {v1, v2}, Lz1/W;->g(J)I

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    invoke-static {v0, p0, p1}, Landroid/text/TextUtils;->getCapsMode(Ljava/lang/CharSequence;II)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    return p0
.end method

.method public final getExtractedText(Landroid/view/inputmethod/ExtractedTextRequest;I)Landroid/view/inputmethod/ExtractedText;
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 5
    .line 6
    iget-object p0, p0, Ll0/i$c;->b:Ll0/m1;

    .line 7
    .line 8
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    new-instance p1, Landroid/view/inputmethod/ExtractedText;

    .line 13
    .line 14
    invoke-direct {p1}, Landroid/view/inputmethod/ExtractedText;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p0, p1, Landroid/view/inputmethod/ExtractedText;->text:Ljava/lang/CharSequence;

    .line 18
    .line 19
    const/4 p2, 0x0

    .line 20
    iput p2, p1, Landroid/view/inputmethod/ExtractedText;->startOffset:I

    .line 21
    .line 22
    iget-object p2, p0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 23
    .line 24
    invoke-interface {p2}, Ljava/lang/CharSequence;->length()I

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    iput p2, p1, Landroid/view/inputmethod/ExtractedText;->partialEndOffset:I

    .line 29
    .line 30
    const/4 p2, -0x1

    .line 31
    iput p2, p1, Landroid/view/inputmethod/ExtractedText;->partialStartOffset:I

    .line 32
    .line 33
    iget-wide v0, p0, Lk0/b;->d:J

    .line 34
    .line 35
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 36
    .line 37
    .line 38
    move-result p2

    .line 39
    iput p2, p1, Landroid/view/inputmethod/ExtractedText;->selectionStart:I

    .line 40
    .line 41
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 42
    .line 43
    .line 44
    move-result p2

    .line 45
    iput p2, p1, Landroid/view/inputmethod/ExtractedText;->selectionEnd:I

    .line 46
    .line 47
    const/16 p2, 0xa

    .line 48
    .line 49
    invoke-static {p0, p2}, LGj/A;->G(Ljava/lang/CharSequence;C)Z

    .line 50
    .line 51
    .line 52
    move-result p0

    .line 53
    xor-int/lit8 p0, p0, 0x1

    .line 54
    .line 55
    iput p0, p1, Landroid/view/inputmethod/ExtractedText;->flags:I

    .line 56
    .line 57
    return-object p1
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
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/i$c;->b:Ll0/m1;

    .line 4
    .line 5
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-wide v0, p1, Lk0/b;->d:J

    .line 10
    .line 11
    invoke-static {v0, v1}, Lz1/W;->d(J)Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p0, 0x0

    .line 18
    return-object p0

    .line 19
    :cond_0
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    iget-wide v0, p0, Lk0/b;->d:J

    .line 24
    .line 25
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 26
    .line 27
    .line 28
    move-result p1

    .line 29
    iget-wide v0, p0, Lk0/b;->d:J

    .line 30
    .line 31
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    iget-object p0, p0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 36
    .line 37
    invoke-interface {p0, p1, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method public final getTextAfterCursor(II)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/i$c;->b:Ll0/m1;

    .line 4
    .line 5
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-wide v0, p0, Lk0/b;->d:J

    .line 10
    .line 11
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    iget-wide v0, p0, Lk0/b;->d:J

    .line 16
    .line 17
    invoke-static {v0, v1}, Lz1/W;->f(J)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int v1, v0, p1

    .line 22
    .line 23
    xor-int/2addr v0, v1

    .line 24
    xor-int/2addr p1, v1

    .line 25
    and-int/2addr p1, v0

    .line 26
    iget-object p0, p0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 27
    .line 28
    if-gez p1, :cond_0

    .line 29
    .line 30
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    :cond_0
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    invoke-interface {p0, p2, p1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p0

    .line 50
    return-object p0
.end method

.method public final getTextBeforeCursor(II)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/i$c;->b:Ll0/m1;

    .line 4
    .line 5
    invoke-virtual {p0}, Ll0/m1;->d()Lk0/b;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    iget-wide v0, p0, Lk0/b;->d:J

    .line 10
    .line 11
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 12
    .line 13
    .line 14
    move-result p2

    .line 15
    sub-int v0, p2, p1

    .line 16
    .line 17
    xor-int/2addr p1, p2

    .line 18
    xor-int/2addr p2, v0

    .line 19
    and-int/2addr p1, p2

    .line 20
    const/4 p2, 0x0

    .line 21
    if-gez p1, :cond_0

    .line 22
    .line 23
    move v0, p2

    .line 24
    :cond_0
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    iget-wide v0, p0, Lk0/b;->d:J

    .line 29
    .line 30
    invoke-static {v0, v1}, Lz1/W;->g(J)I

    .line 31
    .line 32
    .line 33
    move-result p2

    .line 34
    iget-object p0, p0, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 35
    .line 36
    invoke-interface {p0, p1, p2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object p0

    .line 44
    return-object p0
.end method

.method public final performContextMenuAction(I)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    packed-switch p1, :pswitch_data_0

    .line 3
    .line 4
    .line 5
    return v0

    .line 6
    :pswitch_0
    const/16 p1, 0x117

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Ll0/K0;->b(I)V

    .line 9
    .line 10
    .line 11
    return v0

    .line 12
    :pswitch_1
    const/16 p1, 0x116

    .line 13
    .line 14
    invoke-virtual {p0, p1}, Ll0/K0;->b(I)V

    .line 15
    .line 16
    .line 17
    return v0

    .line 18
    :pswitch_2
    const/16 p1, 0x115

    .line 19
    .line 20
    invoke-virtual {p0, p1}, Ll0/K0;->b(I)V

    .line 21
    .line 22
    .line 23
    return v0

    .line 24
    :pswitch_3
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 25
    .line 26
    iget-object p1, p0, Ll0/i$c;->b:Ll0/m1;

    .line 27
    .line 28
    invoke-virtual {p1}, Ll0/m1;->d()Lk0/b;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    iget-object p1, p1, Lk0/b;->c:Ljava/lang/CharSequence;

    .line 33
    .line 34
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    new-instance v1, Ll0/n0;

    .line 39
    .line 40
    invoke-direct {v1, v0, p1, p0}, Ll0/n0;-><init>(IILl0/i$c;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v1}, Ll0/i$c;->a(Loi/l;)V

    .line 44
    .line 45
    .line 46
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
    .locals 5

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x6

    .line 3
    const/4 v2, 0x7

    .line 4
    const/4 v3, 0x5

    .line 5
    const/4 v4, 0x1

    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    packed-switch p1, :pswitch_data_0

    .line 9
    .line 10
    .line 11
    :cond_0
    move p1, v4

    .line 12
    goto :goto_0

    .line 13
    :pswitch_0
    move p1, v3

    .line 14
    goto :goto_0

    .line 15
    :pswitch_1
    move p1, v2

    .line 16
    goto :goto_0

    .line 17
    :pswitch_2
    move p1, v1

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
    move p1, v0

    .line 24
    :goto_0
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 25
    .line 26
    iget-object p0, p0, Ll0/i$c;->d:Ll0/b1$e$a$a;

    .line 27
    .line 28
    if-eqz p0, :cond_4

    .line 29
    .line 30
    iget-object p0, p0, Lkotlin/jvm/internal/a;->a:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Ll0/b1;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 35
    .line 36
    .line 37
    if-ne p1, v1, :cond_1

    .line 38
    .line 39
    sget-object p1, Lp1/o0;->i:Lz0/E1;

    .line 40
    .line 41
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    check-cast p0, LT0/o;

    .line 46
    .line 47
    invoke-interface {p0, v4}, LT0/o;->d(I)Z

    .line 48
    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_1
    if-ne p1, v3, :cond_2

    .line 52
    .line 53
    sget-object p1, Lp1/o0;->i:Lz0/E1;

    .line 54
    .line 55
    invoke-static {p0, p1}, Lo1/i;->a(Lo1/h;Lz0/C;)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object p0

    .line 59
    check-cast p0, LT0/o;

    .line 60
    .line 61
    invoke-interface {p0, v0}, LT0/o;->d(I)Z

    .line 62
    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_2
    if-ne p1, v2, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, Ll0/b1;->x2()Lp1/a1;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    invoke-interface {p0}, Lp1/a1;->b()V

    .line 72
    .line 73
    .line 74
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 75
    .line 76
    :cond_4
    return v4

    .line 77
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
    .locals 19

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v3, 0x22

    .line 17
    .line 18
    if-ge v2, v3, :cond_0

    .line 19
    .line 20
    goto/16 :goto_9

    .line 21
    .line 22
    :cond_0
    move-object/from16 v4, p0

    .line 23
    .line 24
    iget-object v4, v4, Ll0/K0;->a:Ll0/i$c;

    .line 25
    .line 26
    if-lt v2, v3, :cond_1b

    .line 27
    .line 28
    invoke-static/range {p1 .. p1}, Ll0/P;->a(Ljava/lang/Object;)Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    iget-object v5, v4, Ll0/i$c;->b:Ll0/m1;

    .line 33
    .line 34
    iget-object v3, v4, Ll0/i$c;->g:Ll0/l1;

    .line 35
    .line 36
    iget-object v6, v4, Ll0/i$c;->h:LBa/i;

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    const/4 v11, 0x1

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    invoke-static/range {p1 .. p1}, Ll0/Q;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-static {v2}, Ll0/L;->a(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 51
    .line 52
    .line 53
    move-result-object v4

    .line 54
    invoke-static {v2}, Ll0/M;->a(Landroid/view/inputmethod/SelectGesture;)I

    .line 55
    .line 56
    .line 57
    move-result v8

    .line 58
    if-eq v8, v11, :cond_1

    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_1
    move v7, v11

    .line 62
    :goto_0
    invoke-static {v3, v4, v7}, Ll0/l0;->k(Ll0/l1;LU0/d;I)J

    .line 63
    .line 64
    .line 65
    move-result-wide v3

    .line 66
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-eqz v7, :cond_2

    .line 71
    .line 72
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 73
    .line 74
    .line 75
    move-result-object v2

    .line 76
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 77
    .line 78
    .line 79
    move-result v11

    .line 80
    goto/16 :goto_8

    .line 81
    .line 82
    :cond_2
    invoke-virtual {v5, v3, v4}, Ll0/m1;->j(J)V

    .line 83
    .line 84
    .line 85
    if-eqz v6, :cond_1c

    .line 86
    .line 87
    invoke-virtual {v6}, LBa/i;->invoke()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    goto/16 :goto_8

    .line 91
    .line 92
    :cond_3
    invoke-static/range {p1 .. p1}, Ll0/S;->a(Ljava/lang/Object;)Z

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-eqz v2, :cond_7

    .line 97
    .line 98
    invoke-static/range {p1 .. p1}, Ll0/U;->a(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    invoke-static {v2}, Ll0/J;->a(Landroid/view/inputmethod/DeleteGesture;)I

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-eq v4, v11, :cond_4

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_4
    move v7, v11

    .line 110
    :goto_1
    invoke-static {v2}, Ll0/K;->a(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 115
    .line 116
    .line 117
    move-result-object v4

    .line 118
    invoke-static {v3, v4, v7}, Ll0/l0;->k(Ll0/l1;LU0/d;I)J

    .line 119
    .line 120
    .line 121
    move-result-wide v3

    .line 122
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-eqz v6, :cond_5

    .line 127
    .line 128
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 133
    .line 134
    .line 135
    move-result v11

    .line 136
    goto/16 :goto_8

    .line 137
    .line 138
    :cond_5
    if-ne v7, v11, :cond_6

    .line 139
    .line 140
    invoke-virtual {v5}, Ll0/m1;->d()Lk0/b;

    .line 141
    .line 142
    .line 143
    move-result-object v2

    .line 144
    invoke-static {v3, v4, v2}, Ll0/l0;->a(JLjava/lang/CharSequence;)J

    .line 145
    .line 146
    .line 147
    move-result-wide v3

    .line 148
    :cond_6
    move-wide v7, v3

    .line 149
    const/16 v10, 0xc

    .line 150
    .line 151
    const-string v6, ""

    .line 152
    .line 153
    const/4 v9, 0x0

    .line 154
    invoke-static/range {v5 .. v10}, Ll0/m1;->i(Ll0/m1;Ljava/lang/String;JZI)V

    .line 155
    .line 156
    .line 157
    goto/16 :goto_8

    .line 158
    .line 159
    :cond_7
    invoke-static/range {p1 .. p1}, Ll0/V;->a(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v2

    .line 163
    if-eqz v2, :cond_a

    .line 164
    .line 165
    invoke-static/range {p1 .. p1}, Ll0/W;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-static {v2}, Lk2/b;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 170
    .line 171
    .line 172
    move-result-object v4

    .line 173
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 174
    .line 175
    .line 176
    move-result-object v4

    .line 177
    invoke-static {v2}, Ll0/T;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 178
    .line 179
    .line 180
    move-result-object v8

    .line 181
    invoke-static {v8}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 182
    .line 183
    .line 184
    move-result-object v8

    .line 185
    invoke-static {v2}, Ll0/d0;->a(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 186
    .line 187
    .line 188
    move-result v9

    .line 189
    if-eq v9, v11, :cond_8

    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_8
    move v7, v11

    .line 193
    :goto_2
    invoke-static {v3, v4, v8, v7}, Ll0/l0;->d(Ll0/l1;LU0/d;LU0/d;I)J

    .line 194
    .line 195
    .line 196
    move-result-wide v3

    .line 197
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 198
    .line 199
    .line 200
    move-result v7

    .line 201
    if-eqz v7, :cond_9

    .line 202
    .line 203
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 204
    .line 205
    .line 206
    move-result-object v2

    .line 207
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 208
    .line 209
    .line 210
    move-result v11

    .line 211
    goto/16 :goto_8

    .line 212
    .line 213
    :cond_9
    invoke-virtual {v5, v3, v4}, Ll0/m1;->j(J)V

    .line 214
    .line 215
    .line 216
    if-eqz v6, :cond_1c

    .line 217
    .line 218
    invoke-virtual {v6}, LBa/i;->invoke()Ljava/lang/Object;

    .line 219
    .line 220
    .line 221
    goto/16 :goto_8

    .line 222
    .line 223
    :cond_a
    invoke-static/range {p1 .. p1}, LL4/n;->b(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v2

    .line 227
    if-eqz v2, :cond_e

    .line 228
    .line 229
    invoke-static/range {p1 .. p1}, Ll0/X;->b(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 230
    .line 231
    .line 232
    move-result-object v2

    .line 233
    invoke-static {v2}, Lg0/x;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    if-eq v4, v11, :cond_b

    .line 238
    .line 239
    goto :goto_3

    .line 240
    :cond_b
    move v7, v11

    .line 241
    :goto_3
    invoke-static {v2}, Ll0/f0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 242
    .line 243
    .line 244
    move-result-object v4

    .line 245
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 246
    .line 247
    .line 248
    move-result-object v4

    .line 249
    invoke-static {v2}, Ll0/g0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 250
    .line 251
    .line 252
    move-result-object v6

    .line 253
    invoke-static {v6}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    invoke-static {v3, v4, v6, v7}, Ll0/l0;->d(Ll0/l1;LU0/d;LU0/d;I)J

    .line 258
    .line 259
    .line 260
    move-result-wide v3

    .line 261
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 262
    .line 263
    .line 264
    move-result v6

    .line 265
    if-eqz v6, :cond_c

    .line 266
    .line 267
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 268
    .line 269
    .line 270
    move-result-object v2

    .line 271
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 272
    .line 273
    .line 274
    move-result v11

    .line 275
    goto/16 :goto_8

    .line 276
    .line 277
    :cond_c
    if-ne v7, v11, :cond_d

    .line 278
    .line 279
    invoke-virtual {v5}, Ll0/m1;->d()Lk0/b;

    .line 280
    .line 281
    .line 282
    move-result-object v2

    .line 283
    invoke-static {v3, v4, v2}, Ll0/l0;->a(JLjava/lang/CharSequence;)J

    .line 284
    .line 285
    .line 286
    move-result-wide v3

    .line 287
    :cond_d
    move-wide v7, v3

    .line 288
    const/16 v10, 0xc

    .line 289
    .line 290
    const-string v6, ""

    .line 291
    .line 292
    const/4 v9, 0x0

    .line 293
    invoke-static/range {v5 .. v10}, Ll0/m1;->i(Ll0/m1;Ljava/lang/String;JZI)V

    .line 294
    .line 295
    .line 296
    goto/16 :goto_8

    .line 297
    .line 298
    :cond_e
    invoke-static/range {p1 .. p1}, Ll0/c0;->b(Ljava/lang/Object;)Z

    .line 299
    .line 300
    .line 301
    move-result v2

    .line 302
    const/4 v6, -0x1

    .line 303
    iget-object v4, v4, Ll0/i$c;->i:Lp1/p1;

    .line 304
    .line 305
    if-eqz v2, :cond_14

    .line 306
    .line 307
    invoke-static/range {p1 .. p1}, Ll0/e0;->a(Ljava/lang/Object;)Landroid/view/inputmethod/JoinOrSplitGesture;

    .line 308
    .line 309
    .line 310
    move-result-object v2

    .line 311
    iget-object v7, v5, Ll0/m1;->a:Lk0/e;

    .line 312
    .line 313
    invoke-virtual {v7}, Lk0/e;->b()Lk0/b;

    .line 314
    .line 315
    .line 316
    move-result-object v7

    .line 317
    iget-object v8, v5, Ll0/m1;->a:Lk0/e;

    .line 318
    .line 319
    invoke-virtual {v8}, Lk0/e;->b()Lk0/b;

    .line 320
    .line 321
    .line 322
    move-result-object v8

    .line 323
    if-eq v7, v8, :cond_f

    .line 324
    .line 325
    const/4 v11, 0x3

    .line 326
    goto/16 :goto_8

    .line 327
    .line 328
    :cond_f
    invoke-static {v2}, Ll0/N;->a(Landroid/view/inputmethod/JoinOrSplitGesture;)Landroid/graphics/PointF;

    .line 329
    .line 330
    .line 331
    move-result-object v7

    .line 332
    invoke-static {v7}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 333
    .line 334
    .line 335
    move-result-wide v7

    .line 336
    invoke-virtual {v3}, Ll0/l1;->c()Lz1/Q;

    .line 337
    .line 338
    .line 339
    move-result-object v9

    .line 340
    if-eqz v9, :cond_10

    .line 341
    .line 342
    iget-object v9, v9, Lz1/Q;->b:Lz1/s;

    .line 343
    .line 344
    invoke-virtual {v3}, Ll0/l1;->e()Lm1/A;

    .line 345
    .line 346
    .line 347
    move-result-object v10

    .line 348
    invoke-static {v9, v7, v8, v10, v4}, Ll0/l0;->i(Lz1/s;JLm1/A;Lp1/p1;)I

    .line 349
    .line 350
    .line 351
    move-result v4

    .line 352
    goto :goto_4

    .line 353
    :cond_10
    move v4, v6

    .line 354
    :goto_4
    if-eq v4, v6, :cond_13

    .line 355
    .line 356
    invoke-virtual {v3}, Ll0/l1;->c()Lz1/Q;

    .line 357
    .line 358
    .line 359
    move-result-object v3

    .line 360
    if-eqz v3, :cond_11

    .line 361
    .line 362
    invoke-static {v3, v4}, Ll0/l0;->e(Lz1/Q;I)Z

    .line 363
    .line 364
    .line 365
    move-result v3

    .line 366
    if-ne v3, v11, :cond_11

    .line 367
    .line 368
    goto :goto_5

    .line 369
    :cond_11
    invoke-virtual {v5}, Ll0/m1;->d()Lk0/b;

    .line 370
    .line 371
    .line 372
    move-result-object v2

    .line 373
    invoke-static {v4, v2}, Ll0/l0;->f(ILjava/lang/CharSequence;)J

    .line 374
    .line 375
    .line 376
    move-result-wide v7

    .line 377
    invoke-static {v7, v8}, Lz1/W;->d(J)Z

    .line 378
    .line 379
    .line 380
    move-result v2

    .line 381
    if-eqz v2, :cond_12

    .line 382
    .line 383
    const/4 v9, 0x0

    .line 384
    const/16 v10, 0xc

    .line 385
    .line 386
    const-string v6, " "

    .line 387
    .line 388
    invoke-static/range {v5 .. v10}, Ll0/m1;->i(Ll0/m1;Ljava/lang/String;JZI)V

    .line 389
    .line 390
    .line 391
    goto/16 :goto_8

    .line 392
    .line 393
    :cond_12
    const/16 v10, 0xc

    .line 394
    .line 395
    const/4 v9, 0x0

    .line 396
    const-string v6, ""

    .line 397
    .line 398
    invoke-static/range {v5 .. v10}, Ll0/m1;->i(Ll0/m1;Ljava/lang/String;JZI)V

    .line 399
    .line 400
    .line 401
    goto/16 :goto_8

    .line 402
    .line 403
    :cond_13
    :goto_5
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 404
    .line 405
    .line 406
    move-result-object v2

    .line 407
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 408
    .line 409
    .line 410
    move-result v11

    .line 411
    goto/16 :goto_8

    .line 412
    .line 413
    :cond_14
    invoke-static/range {p1 .. p1}, Ll0/Y;->a(Ljava/lang/Object;)Z

    .line 414
    .line 415
    .line 416
    move-result v2

    .line 417
    if-eqz v2, :cond_17

    .line 418
    .line 419
    invoke-static/range {p1 .. p1}, Ll0/Z;->a(Ljava/lang/Object;)Landroid/view/inputmethod/InsertGesture;

    .line 420
    .line 421
    .line 422
    move-result-object v2

    .line 423
    invoke-static {v2}, LK3/B;->b(Landroid/view/inputmethod/InsertGesture;)Landroid/graphics/PointF;

    .line 424
    .line 425
    .line 426
    move-result-object v7

    .line 427
    invoke-static {v7}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 428
    .line 429
    .line 430
    move-result-wide v7

    .line 431
    invoke-virtual {v3}, Ll0/l1;->c()Lz1/Q;

    .line 432
    .line 433
    .line 434
    move-result-object v9

    .line 435
    if-eqz v9, :cond_15

    .line 436
    .line 437
    iget-object v9, v9, Lz1/Q;->b:Lz1/s;

    .line 438
    .line 439
    invoke-virtual {v3}, Ll0/l1;->e()Lm1/A;

    .line 440
    .line 441
    .line 442
    move-result-object v3

    .line 443
    invoke-static {v9, v7, v8, v3, v4}, Ll0/l0;->i(Lz1/s;JLm1/A;Lp1/p1;)I

    .line 444
    .line 445
    .line 446
    move-result v3

    .line 447
    goto :goto_6

    .line 448
    :cond_15
    move v3, v6

    .line 449
    :goto_6
    if-ne v3, v6, :cond_16

    .line 450
    .line 451
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 452
    .line 453
    .line 454
    move-result-object v2

    .line 455
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 456
    .line 457
    .line 458
    move-result v11

    .line 459
    goto/16 :goto_8

    .line 460
    .line 461
    :cond_16
    invoke-static {v2}, LK3/C;->b(Landroid/view/inputmethod/InsertGesture;)Ljava/lang/String;

    .line 462
    .line 463
    .line 464
    move-result-object v6

    .line 465
    invoke-static {v3, v3}, LNj/u0;->d(II)J

    .line 466
    .line 467
    .line 468
    move-result-wide v7

    .line 469
    const/16 v10, 0xc

    .line 470
    .line 471
    const/4 v9, 0x0

    .line 472
    invoke-static/range {v5 .. v10}, Ll0/m1;->i(Ll0/m1;Ljava/lang/String;JZI)V

    .line 473
    .line 474
    .line 475
    goto/16 :goto_8

    .line 476
    .line 477
    :cond_17
    invoke-static/range {p1 .. p1}, Ll0/a0;->b(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    move-result v2

    .line 481
    if-eqz v2, :cond_1b

    .line 482
    .line 483
    invoke-static/range {p1 .. p1}, Ll0/b0;->a(Ljava/lang/Object;)Landroid/view/inputmethod/RemoveSpaceGesture;

    .line 484
    .line 485
    .line 486
    move-result-object v2

    .line 487
    invoke-virtual {v3}, Ll0/l1;->c()Lz1/Q;

    .line 488
    .line 489
    .line 490
    move-result-object v12

    .line 491
    invoke-static {v2}, LK3/D;->a(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    .line 492
    .line 493
    .line 494
    move-result-object v7

    .line 495
    invoke-static {v7}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 496
    .line 497
    .line 498
    move-result-wide v13

    .line 499
    invoke-static {v2}, Ll0/I;->a(Landroid/view/inputmethod/RemoveSpaceGesture;)Landroid/graphics/PointF;

    .line 500
    .line 501
    .line 502
    move-result-object v7

    .line 503
    invoke-static {v7}, Ll0/l0;->g(Landroid/graphics/PointF;)J

    .line 504
    .line 505
    .line 506
    move-result-wide v15

    .line 507
    invoke-virtual {v3}, Ll0/l1;->e()Lm1/A;

    .line 508
    .line 509
    .line 510
    move-result-object v17

    .line 511
    move-object/from16 v18, v4

    .line 512
    .line 513
    invoke-static/range {v12 .. v18}, Ll0/l0;->b(Lz1/Q;JJLm1/A;Lp1/p1;)J

    .line 514
    .line 515
    .line 516
    move-result-wide v3

    .line 517
    invoke-static {v3, v4}, Lz1/W;->d(J)Z

    .line 518
    .line 519
    .line 520
    move-result v7

    .line 521
    if-eqz v7, :cond_18

    .line 522
    .line 523
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 524
    .line 525
    .line 526
    move-result-object v2

    .line 527
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 528
    .line 529
    .line 530
    move-result v11

    .line 531
    goto :goto_8

    .line 532
    :cond_18
    new-instance v7, Lkotlin/jvm/internal/D;

    .line 533
    .line 534
    invoke-direct {v7}, Lkotlin/jvm/internal/D;-><init>()V

    .line 535
    .line 536
    .line 537
    iput v6, v7, Lkotlin/jvm/internal/D;->a:I

    .line 538
    .line 539
    new-instance v8, Lkotlin/jvm/internal/D;

    .line 540
    .line 541
    invoke-direct {v8}, Lkotlin/jvm/internal/D;-><init>()V

    .line 542
    .line 543
    .line 544
    iput v6, v8, Lkotlin/jvm/internal/D;->a:I

    .line 545
    .line 546
    invoke-virtual {v5}, Ll0/m1;->d()Lk0/b;

    .line 547
    .line 548
    .line 549
    move-result-object v9

    .line 550
    invoke-static {v3, v4, v9}, LNj/u0;->o(JLjava/lang/CharSequence;)Ljava/lang/String;

    .line 551
    .line 552
    .line 553
    move-result-object v9

    .line 554
    new-instance v10, LGj/n;

    .line 555
    .line 556
    const-string v12, "\\s+"

    .line 557
    .line 558
    invoke-direct {v10, v12}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 559
    .line 560
    .line 561
    new-instance v12, LX/G;

    .line 562
    .line 563
    const/4 v13, 0x2

    .line 564
    invoke-direct {v12, v7, v13, v8}, LX/G;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 565
    .line 566
    .line 567
    invoke-virtual {v10, v9, v12}, LGj/n;->g(Ljava/lang/String;Loi/l;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v9

    .line 571
    iget v10, v7, Lkotlin/jvm/internal/D;->a:I

    .line 572
    .line 573
    if-eq v10, v6, :cond_1a

    .line 574
    .line 575
    iget v12, v8, Lkotlin/jvm/internal/D;->a:I

    .line 576
    .line 577
    if-ne v12, v6, :cond_19

    .line 578
    .line 579
    goto :goto_7

    .line 580
    :cond_19
    const/16 v2, 0x20

    .line 581
    .line 582
    shr-long v13, v3, v2

    .line 583
    .line 584
    long-to-int v2, v13

    .line 585
    add-int/2addr v10, v2

    .line 586
    add-int/2addr v2, v12

    .line 587
    invoke-static {v10, v2}, LNj/u0;->d(II)J

    .line 588
    .line 589
    .line 590
    move-result-wide v12

    .line 591
    iget v2, v7, Lkotlin/jvm/internal/D;->a:I

    .line 592
    .line 593
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 594
    .line 595
    .line 596
    move-result v6

    .line 597
    invoke-static {v3, v4}, Lz1/W;->e(J)I

    .line 598
    .line 599
    .line 600
    move-result v3

    .line 601
    iget v4, v8, Lkotlin/jvm/internal/D;->a:I

    .line 602
    .line 603
    sub-int/2addr v3, v4

    .line 604
    sub-int/2addr v6, v3

    .line 605
    invoke-virtual {v9, v2, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 606
    .line 607
    .line 608
    move-result-object v6

    .line 609
    const-string v2, "substring(...)"

    .line 610
    .line 611
    invoke-static {v6, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 612
    .line 613
    .line 614
    const/16 v10, 0xc

    .line 615
    .line 616
    const/4 v9, 0x0

    .line 617
    move-wide v7, v12

    .line 618
    invoke-static/range {v5 .. v10}, Ll0/m1;->i(Ll0/m1;Ljava/lang/String;JZI)V

    .line 619
    .line 620
    .line 621
    goto :goto_8

    .line 622
    :cond_1a
    :goto_7
    invoke-static {v2}, Lg0/w;->b(Ljava/lang/Object;)Landroid/view/inputmethod/HandwritingGesture;

    .line 623
    .line 624
    .line 625
    move-result-object v2

    .line 626
    invoke-static {v5, v2}, Ll0/j0;->a(Ll0/m1;Landroid/view/inputmethod/HandwritingGesture;)I

    .line 627
    .line 628
    .line 629
    move-result v11

    .line 630
    goto :goto_8

    .line 631
    :cond_1b
    const/4 v11, 0x2

    .line 632
    :cond_1c
    :goto_8
    if-nez v1, :cond_1d

    .line 633
    .line 634
    :goto_9
    return-void

    .line 635
    :cond_1d
    if-eqz v0, :cond_1e

    .line 636
    .line 637
    new-instance v2, Ll0/l;

    .line 638
    .line 639
    invoke-direct {v2, v1, v11}, Ll0/l;-><init>(Ljava/util/function/IntConsumer;I)V

    .line 640
    .line 641
    .line 642
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 643
    .line 644
    .line 645
    return-void

    .line 646
    :cond_1e
    invoke-interface {v1, v11}, Ljava/util/function/IntConsumer;->accept(I)V

    .line 647
    .line 648
    .line 649
    return-void
.end method

.method public final performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z
    .locals 0

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Ll0/K0;->c:Lz2/b;

    .line 5
    .line 6
    invoke-virtual {p0, p1, p2}, Landroid/view/inputmethod/InputConnectionWrapper;->performPrivateCommand(Ljava/lang/String;Landroid/os/Bundle;)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method public final previewHandwritingGesture(Landroid/view/inputmethod/PreviewableHandwritingGesture;Landroid/os/CancellationSignal;)Z
    .locals 5

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/16 v2, 0x22

    .line 11
    .line 12
    if-ge v0, v2, :cond_0

    .line 13
    .line 14
    return v1

    .line 15
    :cond_0
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 16
    .line 17
    if-lt v0, v2, :cond_9

    .line 18
    .line 19
    invoke-static {p1}, Ll0/P;->a(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    iget-object v2, p0, Ll0/i$c;->b:Ll0/m1;

    .line 24
    .line 25
    iget-object p0, p0, Ll0/i$c;->g:Ll0/l1;

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-static {p1}, Ll0/Q;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectGesture;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-static {p1}, Ll0/L;->a(Landroid/view/inputmethod/SelectGesture;)Landroid/graphics/RectF;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-static {p1}, Ll0/M;->a(Landroid/view/inputmethod/SelectGesture;)I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eq p1, v3, :cond_1

    .line 47
    .line 48
    move p1, v1

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    move p1, v3

    .line 51
    :goto_0
    invoke-static {p0, v0, p1}, Ll0/l0;->k(Ll0/l1;LU0/d;I)J

    .line 52
    .line 53
    .line 54
    move-result-wide p0

    .line 55
    invoke-static {v2, p0, p1, v1}, Ll0/j0;->c(Ll0/m1;JI)V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_4

    .line 59
    .line 60
    :cond_2
    invoke-static {p1}, Ll0/S;->a(Ljava/lang/Object;)Z

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    if-eqz v0, :cond_4

    .line 65
    .line 66
    invoke-static {p1}, Ll0/U;->a(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteGesture;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-static {p1}, Ll0/K;->a(Landroid/view/inputmethod/DeleteGesture;)Landroid/graphics/RectF;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-static {p1}, Ll0/J;->a(Landroid/view/inputmethod/DeleteGesture;)I

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    if-eq p1, v3, :cond_3

    .line 83
    .line 84
    goto :goto_1

    .line 85
    :cond_3
    move v1, v3

    .line 86
    :goto_1
    invoke-static {p0, v0, v1}, Ll0/l0;->k(Ll0/l1;LU0/d;I)J

    .line 87
    .line 88
    .line 89
    move-result-wide p0

    .line 90
    invoke-static {v2, p0, p1, v3}, Ll0/j0;->c(Ll0/m1;JI)V

    .line 91
    .line 92
    .line 93
    goto :goto_4

    .line 94
    :cond_4
    invoke-static {p1}, Ll0/V;->a(Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    if-eqz v0, :cond_6

    .line 99
    .line 100
    invoke-static {p1}, Ll0/W;->a(Ljava/lang/Object;)Landroid/view/inputmethod/SelectRangeGesture;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    invoke-static {p1}, Lk2/b;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-static {p1}, Ll0/T;->a(Landroid/view/inputmethod/SelectRangeGesture;)Landroid/graphics/RectF;

    .line 113
    .line 114
    .line 115
    move-result-object v4

    .line 116
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 117
    .line 118
    .line 119
    move-result-object v4

    .line 120
    invoke-static {p1}, Ll0/d0;->a(Landroid/view/inputmethod/SelectRangeGesture;)I

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    if-eq p1, v3, :cond_5

    .line 125
    .line 126
    move p1, v1

    .line 127
    goto :goto_2

    .line 128
    :cond_5
    move p1, v3

    .line 129
    :goto_2
    invoke-static {p0, v0, v4, p1}, Ll0/l0;->d(Ll0/l1;LU0/d;LU0/d;I)J

    .line 130
    .line 131
    .line 132
    move-result-wide p0

    .line 133
    invoke-static {v2, p0, p1, v1}, Ll0/j0;->c(Ll0/m1;JI)V

    .line 134
    .line 135
    .line 136
    goto :goto_4

    .line 137
    :cond_6
    invoke-static {p1}, LL4/n;->b(Ljava/lang/Object;)Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_9

    .line 142
    .line 143
    invoke-static {p1}, Ll0/X;->b(Ljava/lang/Object;)Landroid/view/inputmethod/DeleteRangeGesture;

    .line 144
    .line 145
    .line 146
    move-result-object p1

    .line 147
    invoke-static {p1}, Ll0/f0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    invoke-static {v0}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    invoke-static {p1}, Ll0/g0;->a(Landroid/view/inputmethod/DeleteRangeGesture;)Landroid/graphics/RectF;

    .line 156
    .line 157
    .line 158
    move-result-object v4

    .line 159
    invoke-static {v4}, Lcom/apple/android/music/library3/librarypin/q;->s(Landroid/graphics/RectF;)LU0/d;

    .line 160
    .line 161
    .line 162
    move-result-object v4

    .line 163
    invoke-static {p1}, Lg0/x;->a(Landroid/view/inputmethod/DeleteRangeGesture;)I

    .line 164
    .line 165
    .line 166
    move-result p1

    .line 167
    if-eq p1, v3, :cond_7

    .line 168
    .line 169
    goto :goto_3

    .line 170
    :cond_7
    move v1, v3

    .line 171
    :goto_3
    invoke-static {p0, v0, v4, v1}, Ll0/l0;->d(Ll0/l1;LU0/d;LU0/d;I)J

    .line 172
    .line 173
    .line 174
    move-result-wide p0

    .line 175
    invoke-static {v2, p0, p1, v3}, Ll0/j0;->c(Ll0/m1;JI)V

    .line 176
    .line 177
    .line 178
    :goto_4
    if-eqz p2, :cond_8

    .line 179
    .line 180
    new-instance p0, Ll0/i0;

    .line 181
    .line 182
    invoke-direct {p0, v2}, Ll0/i0;-><init>(Ll0/m1;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {p2, p0}, Landroid/os/CancellationSignal;->setOnCancelListener(Landroid/os/CancellationSignal$OnCancelListener;)V

    .line 186
    .line 187
    .line 188
    :cond_8
    return v3

    .line 189
    :cond_9
    return v1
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
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    iget-object p0, p0, Ll0/i$c;->f:Ll0/B;

    .line 4
    .line 5
    and-int/lit8 v0, p1, 0x1

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move v0, v1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move v0, v2

    .line 14
    :goto_0
    and-int/lit8 v3, p1, 0x2

    .line 15
    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    move v3, v1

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
    move v5, v1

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
    move v6, v1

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
    move v7, v1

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
    move v2, v1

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
    move p1, v1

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
    move v5, v1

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
    move v5, v1

    .line 81
    move v6, v5

    .line 82
    move p1, v2

    .line 83
    :goto_5
    iput-boolean v5, p0, Ll0/B;->f:Z

    .line 84
    .line 85
    iput-boolean v6, p0, Ll0/B;->g:Z

    .line 86
    .line 87
    iput-boolean v2, p0, Ll0/B;->h:Z

    .line 88
    .line 89
    iput-boolean p1, p0, Ll0/B;->i:Z

    .line 90
    .line 91
    if-eqz v0, :cond_9

    .line 92
    .line 93
    invoke-virtual {p0}, Ll0/B;->a()Landroid/view/inputmethod/CursorAnchorInfo;

    .line 94
    .line 95
    .line 96
    move-result-object p1

    .line 97
    if-eqz p1, :cond_9

    .line 98
    .line 99
    iget-object v0, p0, Ll0/B;->c:Ll0/p;

    .line 100
    .line 101
    invoke-virtual {v0, p1}, Ll0/p;->c(Landroid/view/inputmethod/CursorAnchorInfo;)V

    .line 102
    .line 103
    .line 104
    :cond_9
    const/4 p1, 0x0

    .line 105
    if-eqz v3, :cond_b

    .line 106
    .line 107
    iget-object v0, p0, Ll0/B;->e:LNj/J0;

    .line 108
    .line 109
    if-eqz v0, :cond_a

    .line 110
    .line 111
    invoke-virtual {v0}, LNj/x0;->isActive()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-ne v0, v1, :cond_a

    .line 116
    .line 117
    goto :goto_6

    .line 118
    :cond_a
    sget-object v0, LNj/I;->UNDISPATCHED:LNj/I;

    .line 119
    .line 120
    new-instance v2, Ll0/A;

    .line 121
    .line 122
    invoke-direct {v2, p0, p1}, Ll0/A;-><init>(Ll0/B;Lkotlin/coroutines/Continuation;)V

    .line 123
    .line 124
    .line 125
    iget-object v3, p0, Ll0/B;->d:LNj/G;

    .line 126
    .line 127
    invoke-static {v3, p1, v0, v2, v1}, LNj/g;->c(LNj/G;Lei/e;LNj/I;Loi/p;I)LNj/J0;

    .line 128
    .line 129
    .line 130
    move-result-object p1

    .line 131
    iput-object p1, p0, Ll0/B;->e:LNj/J0;

    .line 132
    .line 133
    goto :goto_6

    .line 134
    :cond_b
    iget-object v0, p0, Ll0/B;->e:LNj/J0;

    .line 135
    .line 136
    if-eqz v0, :cond_c

    .line 137
    .line 138
    invoke-virtual {v0, p1}, LNj/x0;->a(Ljava/util/concurrent/CancellationException;)V

    .line 139
    .line 140
    .line 141
    :cond_c
    iput-object p1, p0, Ll0/B;->e:LNj/J0;

    .line 142
    .line 143
    :goto_6
    return v1
.end method

.method public final sendKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 5
    .line 6
    iget-object p0, p0, Ll0/i$c;->c:Ll0/p;

    .line 7
    .line 8
    invoke-virtual {p0}, Ll0/p;->a()Landroid/view/inputmethod/InputMethodManager;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object p0, p0, Ll0/p;->a:Landroid/view/View;

    .line 13
    .line 14
    invoke-virtual {v0, p0, p1}, Landroid/view/inputmethod/InputMethodManager;->dispatchKeyEventFromInputMethod(Landroid/view/View;Landroid/view/KeyEvent;)V

    .line 15
    .line 16
    .line 17
    const/4 p0, 0x1

    .line 18
    return p0
.end method

.method public final setComposingRegion(II)Z
    .locals 1

    .line 1
    new-instance v0, Ll0/q0;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Ll0/q0;-><init>(II)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ll0/i$c;->a(Loi/l;)V

    .line 9
    .line 10
    .line 11
    const/4 p0, 0x1

    .line 12
    return p0
.end method

.method public final setComposingText(Ljava/lang/CharSequence;I)Z
    .locals 34

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x1

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return v1

    .line 10
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    instance-of v3, v0, Landroid/text/Spanned;

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    if-eqz v3, :cond_1

    .line 18
    .line 19
    check-cast v0, Landroid/text/Spanned;

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    move-object v0, v4

    .line 23
    :goto_0
    if-eqz v0, :cond_15

    .line 24
    .line 25
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const-class v5, Ljava/lang/Object;

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    invoke-interface {v0, v6, v3, v5}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    array-length v5, v3

    .line 37
    move-object v8, v4

    .line 38
    move v7, v6

    .line 39
    :goto_1
    if-ge v7, v5, :cond_14

    .line 40
    .line 41
    aget-object v9, v3, v7

    .line 42
    .line 43
    instance-of v10, v9, Landroid/text/style/BackgroundColorSpan;

    .line 44
    .line 45
    if-eqz v10, :cond_2

    .line 46
    .line 47
    new-instance v11, Lz1/L;

    .line 48
    .line 49
    move-object v10, v9

    .line 50
    check-cast v10, Landroid/text/style/BackgroundColorSpan;

    .line 51
    .line 52
    invoke-virtual {v10}, Landroid/text/style/BackgroundColorSpan;->getBackgroundColor()I

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    invoke-static {v10}, LF3/m;->c(I)J

    .line 57
    .line 58
    .line 59
    move-result-wide v26

    .line 60
    const/16 v28, 0x0

    .line 61
    .line 62
    const/16 v29, 0x0

    .line 63
    .line 64
    const-wide/16 v12, 0x0

    .line 65
    .line 66
    const-wide/16 v14, 0x0

    .line 67
    .line 68
    const/16 v16, 0x0

    .line 69
    .line 70
    const/16 v17, 0x0

    .line 71
    .line 72
    const/16 v18, 0x0

    .line 73
    .line 74
    const/16 v19, 0x0

    .line 75
    .line 76
    const/16 v20, 0x0

    .line 77
    .line 78
    const-wide/16 v21, 0x0

    .line 79
    .line 80
    const/16 v23, 0x0

    .line 81
    .line 82
    const/16 v24, 0x0

    .line 83
    .line 84
    const/16 v25, 0x0

    .line 85
    .line 86
    const v30, 0xf7ff

    .line 87
    .line 88
    .line 89
    invoke-direct/range {v11 .. v30}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 90
    .line 91
    .line 92
    goto/16 :goto_7

    .line 93
    .line 94
    :cond_2
    instance-of v10, v9, Landroid/text/style/ForegroundColorSpan;

    .line 95
    .line 96
    if-eqz v10, :cond_3

    .line 97
    .line 98
    new-instance v11, Lz1/L;

    .line 99
    .line 100
    move-object v10, v9

    .line 101
    check-cast v10, Landroid/text/style/ForegroundColorSpan;

    .line 102
    .line 103
    invoke-virtual {v10}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    .line 104
    .line 105
    .line 106
    move-result v10

    .line 107
    invoke-static {v10}, LF3/m;->c(I)J

    .line 108
    .line 109
    .line 110
    move-result-wide v12

    .line 111
    const/16 v28, 0x0

    .line 112
    .line 113
    const/16 v29, 0x0

    .line 114
    .line 115
    const-wide/16 v14, 0x0

    .line 116
    .line 117
    const/16 v16, 0x0

    .line 118
    .line 119
    const/16 v17, 0x0

    .line 120
    .line 121
    const/16 v18, 0x0

    .line 122
    .line 123
    const/16 v19, 0x0

    .line 124
    .line 125
    const/16 v20, 0x0

    .line 126
    .line 127
    const-wide/16 v21, 0x0

    .line 128
    .line 129
    const/16 v23, 0x0

    .line 130
    .line 131
    const/16 v24, 0x0

    .line 132
    .line 133
    const/16 v25, 0x0

    .line 134
    .line 135
    const-wide/16 v26, 0x0

    .line 136
    .line 137
    const v30, 0xfffe

    .line 138
    .line 139
    .line 140
    invoke-direct/range {v11 .. v30}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 141
    .line 142
    .line 143
    goto/16 :goto_7

    .line 144
    .line 145
    :cond_3
    instance-of v10, v9, Landroid/text/style/StrikethroughSpan;

    .line 146
    .line 147
    if-eqz v10, :cond_4

    .line 148
    .line 149
    new-instance v11, Lz1/L;

    .line 150
    .line 151
    sget-object v28, LK1/i;->d:LK1/i;

    .line 152
    .line 153
    const-wide/16 v26, 0x0

    .line 154
    .line 155
    const/16 v29, 0x0

    .line 156
    .line 157
    const-wide/16 v12, 0x0

    .line 158
    .line 159
    const-wide/16 v14, 0x0

    .line 160
    .line 161
    const/16 v16, 0x0

    .line 162
    .line 163
    const/16 v17, 0x0

    .line 164
    .line 165
    const/16 v18, 0x0

    .line 166
    .line 167
    const/16 v19, 0x0

    .line 168
    .line 169
    const/16 v20, 0x0

    .line 170
    .line 171
    const-wide/16 v21, 0x0

    .line 172
    .line 173
    const/16 v23, 0x0

    .line 174
    .line 175
    const/16 v24, 0x0

    .line 176
    .line 177
    const/16 v25, 0x0

    .line 178
    .line 179
    const v30, 0xefff

    .line 180
    .line 181
    .line 182
    invoke-direct/range {v11 .. v30}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 183
    .line 184
    .line 185
    goto/16 :goto_7

    .line 186
    .line 187
    :cond_4
    instance-of v10, v9, Landroid/text/style/StyleSpan;

    .line 188
    .line 189
    if-eqz v10, :cond_9

    .line 190
    .line 191
    move-object v10, v9

    .line 192
    check-cast v10, Landroid/text/style/StyleSpan;

    .line 193
    .line 194
    invoke-virtual {v10}, Landroid/text/style/StyleSpan;->getStyle()I

    .line 195
    .line 196
    .line 197
    move-result v10

    .line 198
    if-eq v10, v1, :cond_8

    .line 199
    .line 200
    const/4 v11, 0x2

    .line 201
    if-eq v10, v11, :cond_7

    .line 202
    .line 203
    const/4 v11, 0x3

    .line 204
    if-eq v10, v11, :cond_6

    .line 205
    .line 206
    :cond_5
    move-object v11, v4

    .line 207
    goto/16 :goto_7

    .line 208
    .line 209
    :cond_6
    new-instance v12, Lz1/L;

    .line 210
    .line 211
    sget-object v17, LD1/p;->f:LD1/p;

    .line 212
    .line 213
    new-instance v10, LD1/n;

    .line 214
    .line 215
    invoke-direct {v10, v1}, LD1/n;-><init>(I)V

    .line 216
    .line 217
    .line 218
    const/16 v30, 0x0

    .line 219
    .line 220
    const v31, 0xfff3

    .line 221
    .line 222
    .line 223
    const-wide/16 v13, 0x0

    .line 224
    .line 225
    const-wide/16 v15, 0x0

    .line 226
    .line 227
    const/16 v19, 0x0

    .line 228
    .line 229
    const/16 v20, 0x0

    .line 230
    .line 231
    const/16 v21, 0x0

    .line 232
    .line 233
    const-wide/16 v22, 0x0

    .line 234
    .line 235
    const/16 v24, 0x0

    .line 236
    .line 237
    const/16 v25, 0x0

    .line 238
    .line 239
    const/16 v26, 0x0

    .line 240
    .line 241
    const-wide/16 v27, 0x0

    .line 242
    .line 243
    const/16 v29, 0x0

    .line 244
    .line 245
    move-object/from16 v18, v10

    .line 246
    .line 247
    invoke-direct/range {v12 .. v31}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 248
    .line 249
    .line 250
    move-object v11, v12

    .line 251
    goto/16 :goto_7

    .line 252
    .line 253
    :cond_7
    new-instance v13, Lz1/L;

    .line 254
    .line 255
    new-instance v10, LD1/n;

    .line 256
    .line 257
    invoke-direct {v10, v1}, LD1/n;-><init>(I)V

    .line 258
    .line 259
    .line 260
    const/16 v31, 0x0

    .line 261
    .line 262
    const v32, 0xfff7

    .line 263
    .line 264
    .line 265
    const-wide/16 v14, 0x0

    .line 266
    .line 267
    const-wide/16 v16, 0x0

    .line 268
    .line 269
    const/16 v18, 0x0

    .line 270
    .line 271
    const/16 v20, 0x0

    .line 272
    .line 273
    const/16 v21, 0x0

    .line 274
    .line 275
    const/16 v22, 0x0

    .line 276
    .line 277
    const-wide/16 v23, 0x0

    .line 278
    .line 279
    const/16 v25, 0x0

    .line 280
    .line 281
    const/16 v26, 0x0

    .line 282
    .line 283
    const/16 v27, 0x0

    .line 284
    .line 285
    const-wide/16 v28, 0x0

    .line 286
    .line 287
    const/16 v30, 0x0

    .line 288
    .line 289
    move-object/from16 v19, v10

    .line 290
    .line 291
    invoke-direct/range {v13 .. v32}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 292
    .line 293
    .line 294
    :goto_2
    move-object v11, v13

    .line 295
    goto/16 :goto_7

    .line 296
    .line 297
    :cond_8
    new-instance v14, Lz1/L;

    .line 298
    .line 299
    sget-object v19, LD1/p;->f:LD1/p;

    .line 300
    .line 301
    const/16 v32, 0x0

    .line 302
    .line 303
    const v33, 0xfffb

    .line 304
    .line 305
    .line 306
    const-wide/16 v15, 0x0

    .line 307
    .line 308
    const-wide/16 v17, 0x0

    .line 309
    .line 310
    const/16 v20, 0x0

    .line 311
    .line 312
    const/16 v21, 0x0

    .line 313
    .line 314
    const/16 v22, 0x0

    .line 315
    .line 316
    const/16 v23, 0x0

    .line 317
    .line 318
    const-wide/16 v24, 0x0

    .line 319
    .line 320
    const/16 v26, 0x0

    .line 321
    .line 322
    const/16 v27, 0x0

    .line 323
    .line 324
    const/16 v28, 0x0

    .line 325
    .line 326
    const-wide/16 v29, 0x0

    .line 327
    .line 328
    const/16 v31, 0x0

    .line 329
    .line 330
    invoke-direct/range {v14 .. v33}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 331
    .line 332
    .line 333
    move-object v11, v14

    .line 334
    goto/16 :goto_7

    .line 335
    .line 336
    :cond_9
    instance-of v10, v9, Landroid/text/style/TypefaceSpan;

    .line 337
    .line 338
    if-eqz v10, :cond_11

    .line 339
    .line 340
    move-object v10, v9

    .line 341
    check-cast v10, Landroid/text/style/TypefaceSpan;

    .line 342
    .line 343
    invoke-virtual {v10}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v11

    .line 347
    sget-object v12, LD1/f;->e:LD1/r;

    .line 348
    .line 349
    iget-object v13, v12, LD1/r;->f:Ljava/lang/String;

    .line 350
    .line 351
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 352
    .line 353
    .line 354
    move-result v13

    .line 355
    if-eqz v13, :cond_a

    .line 356
    .line 357
    :goto_3
    move-object/from16 v21, v12

    .line 358
    .line 359
    goto :goto_6

    .line 360
    :cond_a
    sget-object v12, LD1/f;->d:LD1/r;

    .line 361
    .line 362
    iget-object v13, v12, LD1/r;->f:Ljava/lang/String;

    .line 363
    .line 364
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 365
    .line 366
    .line 367
    move-result v13

    .line 368
    if-eqz v13, :cond_b

    .line 369
    .line 370
    goto :goto_3

    .line 371
    :cond_b
    sget-object v12, LD1/f;->b:LD1/r;

    .line 372
    .line 373
    iget-object v13, v12, LD1/r;->f:Ljava/lang/String;

    .line 374
    .line 375
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    move-result v13

    .line 379
    if-eqz v13, :cond_c

    .line 380
    .line 381
    goto :goto_3

    .line 382
    :cond_c
    sget-object v12, LD1/f;->c:LD1/r;

    .line 383
    .line 384
    iget-object v13, v12, LD1/r;->f:Ljava/lang/String;

    .line 385
    .line 386
    invoke-static {v11, v13}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    move-result v11

    .line 390
    if-eqz v11, :cond_d

    .line 391
    .line 392
    goto :goto_3

    .line 393
    :cond_d
    invoke-virtual {v10}, Landroid/text/style/TypefaceSpan;->getFamily()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object v10

    .line 397
    if-eqz v10, :cond_10

    .line 398
    .line 399
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 400
    .line 401
    .line 402
    move-result v11

    .line 403
    if-nez v11, :cond_e

    .line 404
    .line 405
    goto :goto_5

    .line 406
    :cond_e
    invoke-static {v10, v6}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 407
    .line 408
    .line 409
    move-result-object v10

    .line 410
    sget-object v11, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 411
    .line 412
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 413
    .line 414
    .line 415
    move-result v12

    .line 416
    if-nez v12, :cond_f

    .line 417
    .line 418
    invoke-static {v11, v6}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 419
    .line 420
    .line 421
    move-result-object v11

    .line 422
    invoke-static {v10, v11}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v11

    .line 426
    if-nez v11, :cond_f

    .line 427
    .line 428
    goto :goto_4

    .line 429
    :cond_f
    move-object v10, v4

    .line 430
    :goto_4
    if-eqz v10, :cond_10

    .line 431
    .line 432
    invoke-static {v10}, LD1/b;->b(Landroid/graphics/Typeface;)LD1/s;

    .line 433
    .line 434
    .line 435
    move-result-object v10

    .line 436
    move-object v12, v10

    .line 437
    goto :goto_3

    .line 438
    :cond_10
    :goto_5
    move-object v12, v4

    .line 439
    goto :goto_3

    .line 440
    :goto_6
    new-instance v13, Lz1/L;

    .line 441
    .line 442
    const/16 v31, 0x0

    .line 443
    .line 444
    const v32, 0xffdf

    .line 445
    .line 446
    .line 447
    const-wide/16 v14, 0x0

    .line 448
    .line 449
    const-wide/16 v16, 0x0

    .line 450
    .line 451
    const/16 v18, 0x0

    .line 452
    .line 453
    const/16 v19, 0x0

    .line 454
    .line 455
    const/16 v20, 0x0

    .line 456
    .line 457
    const/16 v22, 0x0

    .line 458
    .line 459
    const-wide/16 v23, 0x0

    .line 460
    .line 461
    const/16 v25, 0x0

    .line 462
    .line 463
    const/16 v26, 0x0

    .line 464
    .line 465
    const/16 v27, 0x0

    .line 466
    .line 467
    const-wide/16 v28, 0x0

    .line 468
    .line 469
    const/16 v30, 0x0

    .line 470
    .line 471
    invoke-direct/range {v13 .. v32}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 472
    .line 473
    .line 474
    goto/16 :goto_2

    .line 475
    .line 476
    :cond_11
    instance-of v10, v9, Landroid/text/style/UnderlineSpan;

    .line 477
    .line 478
    if-eqz v10, :cond_5

    .line 479
    .line 480
    new-instance v11, Lz1/L;

    .line 481
    .line 482
    sget-object v28, LK1/i;->c:LK1/i;

    .line 483
    .line 484
    const-wide/16 v26, 0x0

    .line 485
    .line 486
    const/16 v29, 0x0

    .line 487
    .line 488
    const-wide/16 v12, 0x0

    .line 489
    .line 490
    const-wide/16 v14, 0x0

    .line 491
    .line 492
    const/16 v16, 0x0

    .line 493
    .line 494
    const/16 v17, 0x0

    .line 495
    .line 496
    const/16 v18, 0x0

    .line 497
    .line 498
    const/16 v19, 0x0

    .line 499
    .line 500
    const/16 v20, 0x0

    .line 501
    .line 502
    const-wide/16 v21, 0x0

    .line 503
    .line 504
    const/16 v23, 0x0

    .line 505
    .line 506
    const/16 v24, 0x0

    .line 507
    .line 508
    const/16 v25, 0x0

    .line 509
    .line 510
    const v30, 0xefff

    .line 511
    .line 512
    .line 513
    invoke-direct/range {v11 .. v30}, Lz1/L;-><init>(JJLD1/p;LD1/n;LD1/o;LD1/f;Ljava/lang/String;JLK1/a;LK1/l;LG1/c;JLK1/i;LV0/e0;I)V

    .line 514
    .line 515
    .line 516
    :goto_7
    if-eqz v11, :cond_13

    .line 517
    .line 518
    if-nez v8, :cond_12

    .line 519
    .line 520
    new-instance v8, Ljava/util/ArrayList;

    .line 521
    .line 522
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 523
    .line 524
    .line 525
    :cond_12
    new-instance v10, Lz1/c$d;

    .line 526
    .line 527
    invoke-interface {v0, v9}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    .line 528
    .line 529
    .line 530
    move-result v12

    .line 531
    invoke-interface {v0, v9}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    .line 532
    .line 533
    .line 534
    move-result v9

    .line 535
    invoke-direct {v10, v12, v9, v11}, Lz1/c$d;-><init>(IILjava/lang/Object;)V

    .line 536
    .line 537
    .line 538
    invoke-interface {v8, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 539
    .line 540
    .line 541
    :cond_13
    add-int/lit8 v7, v7, 0x1

    .line 542
    .line 543
    goto/16 :goto_1

    .line 544
    .line 545
    :cond_14
    move-object v4, v8

    .line 546
    :cond_15
    new-instance v0, Ll0/o0;

    .line 547
    .line 548
    move/from16 v3, p2

    .line 549
    .line 550
    invoke-direct {v0, v3, v2, v4}, Ll0/o0;-><init>(ILjava/lang/String;Ljava/util/ArrayList;)V

    .line 551
    .line 552
    .line 553
    move-object/from16 v2, p0

    .line 554
    .line 555
    iget-object v2, v2, Ll0/K0;->a:Ll0/i$c;

    .line 556
    .line 557
    invoke-virtual {v2, v0}, Ll0/i$c;->a(Loi/l;)V

    .line 558
    .line 559
    .line 560
    return v1
.end method

.method public final setSelection(II)Z
    .locals 1

    .line 1
    iget-object p0, p0, Ll0/K0;->a:Ll0/i$c;

    .line 2
    .line 3
    new-instance v0, Ll0/n0;

    .line 4
    .line 5
    invoke-direct {v0, p1, p2, p0}, Ll0/n0;-><init>(IILl0/i$c;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0, v0}, Ll0/i$c;->a(Loi/l;)V

    .line 9
    .line 10
    .line 11
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object p0, p0, Ll0/i$c;->j:LS/g0;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, LS/g0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0
.end method
