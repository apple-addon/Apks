package p233l0;

import B0.c;
import Ba.C0966i;
import D1.f;
import D1.o;
import D1.p;
import D1.r;
import F3.m;
import Gj.A;
import I.d1;
import K1.i;
import L4.n;
import Nj.C1699g;
import Nj.C1727u0;
import Nj.I;
import Nj.J0;
import R.d;
import T0.InterfaceC2347o;
import U5.P;
import V0.e0;
import X.G;
import android.R;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import android.view.inputmethod.InsertGesture;
import android.view.inputmethod.JoinOrSplitGesture;
import android.view.inputmethod.PreviewableHandwritingGesture;
import android.view.inputmethod.RemoveSpaceGesture;
import android.view.inputmethod.SelectGesture;
import android.view.inputmethod.SelectRangeGesture;
import com.apple.android.music.library3.librarypin.q;
import com.apple.android.music.playback.BR;
import com.google.android.exoplayer2.audio.WavUtil;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import p024b0.C2991b1;
import p132g0.w;
import p213k0.a;
import p213k0.e;
import p291o1.C5567i;
import p308oi.l;
import p312p1.C5675o0;
import p312p1.p1;
import p425ui.j;
import p507z1.C7015c;
import p507z1.L;
import p507z1.Q;
import p507z1.W;
import p508z2.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K0 implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C5284i.c f63054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c<l<Object, Unit>> f63055b = new c<>(0, new l[16]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f63056c;

    public K0(C5284i.c cVar, EditorInfo editorInfo) {
        this.f63054a = cVar;
        J0 j10 = new J0(this, false);
        I0 i10 = new I0(this);
        if (editorInfo == null) {
            throw new NullPointerException("editorInfo must be non-null");
        }
        this.f63056c = new b(j10, i10);
    }

    public final void b(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f63054a.f63262a.a();
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f63055b.o();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        Objects.toString(completionInfo != null ? completionInfo.getText() : null);
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        Objects.toString(inputContentInfo);
        Objects.toString(bundle);
        return this.f63056c.commitContent(inputContentInfo, i10, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        this.f63054a.a(new P(i10, 1, charSequence.toString()));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(final int i10, final int i11) {
        final C5284i.c cVar = this.f63054a;
        cVar.a(new l() { // from class: l0.p0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                a aVar = (a) obj;
                int i12 = i10;
                int i13 = i11;
                if (i12 < 0 || i13 < 0) {
                    d.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i12 + " and " + i13 + " respectively.");
                }
                long j10 = aVar.f61732d;
                C5284i.c cVar2 = cVar;
                long jC = cVar2.c(j10);
                int i14 = W.f86328c;
                int i15 = (int) (4294967295L & jC);
                int length = i15 + i13;
                int i16 = (i13 ^ length) & (i15 ^ length);
                E0 e10 = aVar.f61730b;
                if (i16 < 0) {
                    length = e10.length();
                }
                long jB = cVar2.b(C1727u0.d(i15, Math.min(length, e10.length())));
                C5302r0.a(aVar, W.g(jB), W.f(jB));
                int i17 = (int) (jC >> 32);
                int i18 = i17 - i12;
                if (((i12 ^ i17) & (i17 ^ i18)) < 0) {
                    i18 = 0;
                }
                long jB2 = cVar2.b(C1727u0.d(Math.max(0, i18), i17));
                C5302r0.a(aVar, W.g(jB2), W.f(jB2));
                return Unit.f62964a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(final int i10, final int i11) {
        this.f63054a.a(new l() { // from class: l0.m0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                a aVar = (a) obj;
                int i12 = i10;
                int i13 = i11;
                if (i12 < 0 || i13 < 0) {
                    d.a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i12 + " and " + i13 + " respectively.");
                }
                int i14 = 0;
                for (int i15 = 0; i15 < i12; i15++) {
                    int i16 = i14 + 1;
                    long j10 = aVar.f61732d;
                    int i17 = W.f86328c;
                    int i18 = (int) (j10 >> 32);
                    if (i18 <= i16) {
                        i14 = i18;
                        break;
                    }
                    E0 e10 = aVar.f61730b;
                    i14 = (Character.isHighSurrogate(e10.charAt((i18 - i16) + (-1))) && Character.isLowSurrogate(e10.charAt(((int) (aVar.f61732d >> 32)) - i16))) ? i14 + 2 : i16;
                }
                int length = 0;
                for (int i19 = 0; i19 < i13; i19++) {
                    int i20 = length + 1;
                    long j11 = aVar.f61732d;
                    int i21 = W.f86328c;
                    int i22 = ((int) (j11 & 4294967295L)) + i20;
                    E0 e11 = aVar.f61730b;
                    if (i22 >= e11.length()) {
                        length = e11.length() - ((int) (aVar.f61732d & 4294967295L));
                        break;
                    }
                    length = (Character.isHighSurrogate(e11.charAt((((int) (aVar.f61732d & 4294967295L)) + i20) + (-1))) && Character.isLowSurrogate(e11.charAt(((int) (4294967295L & aVar.f61732d)) + i20))) ? length + 2 : i20;
                }
                long j12 = aVar.f61732d;
                int i23 = W.f86328c;
                int i24 = (int) (j12 & 4294967295L);
                C5302r0.a(aVar, i24, length + i24);
                int i25 = (int) (aVar.f61732d >> 32);
                C5302r0.a(aVar, i25 - i14, i25);
                return Unit.f62964a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return this.f63054a.f63262a.b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        this.f63054a.a(new d1(7));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        m1 m1Var = this.f63054a.f63263b;
        return TextUtils.getCapsMode(m1Var.d(), W.g(m1Var.d().f61739d), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        Objects.toString(extractedTextRequest);
        p213k0.b bVarD = this.f63054a.f63263b.d();
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = bVarD;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = bVarD.f61738c.length();
        extractedText.partialStartOffset = -1;
        long j10 = bVarD.f61739d;
        extractedText.selectionStart = W.g(j10);
        extractedText.selectionEnd = W.f(j10);
        extractedText.flags = !A.G(bVarD, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        m1 m1Var = this.f63054a.f63263b;
        if (W.d(m1Var.d().f61739d)) {
            return null;
        }
        p213k0.b bVarD = m1Var.d();
        return bVarD.f61738c.subSequence(W.g(bVarD.f61739d), W.f(bVarD.f61739d)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        p213k0.b bVarD = this.f63054a.f63263b.d();
        int iF = W.f(bVarD.f61739d);
        int iF2 = W.f(bVarD.f61739d);
        int length = iF2 + i10;
        int i12 = (i10 ^ length) & (iF2 ^ length);
        CharSequence charSequence = bVarD.f61738c;
        if (i12 < 0) {
            length = charSequence.length();
        }
        return charSequence.subSequence(iF, Math.min(length, charSequence.length())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        p213k0.b bVarD = this.f63054a.f63263b.d();
        int iG = W.g(bVarD.f61739d);
        int i12 = iG - i10;
        if (((i10 ^ iG) & (iG ^ i12)) < 0) {
            i12 = 0;
        }
        return bVarD.f61738c.subSequence(Math.max(0, i12), W.g(bVarD.f61739d)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        switch (i10) {
            case R.id.selectAll:
                C5284i.c cVar = this.f63054a;
                cVar.a(new C5295n0(0, cVar.f63263b.d().f61738c.length(), cVar));
                break;
            case R.id.cut:
                b(BR.loading);
                break;
            case R.id.copy:
                b(BR.lyrics);
                break;
            case R.id.paste:
                b(BR.lyricsButtonOnClickListener);
                break;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000a  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i10) {
        char c10;
        if (i10 != 0) {
            switch (i10) {
                case 2:
                    c10 = 2;
                    break;
                case 3:
                    c10 = 3;
                    break;
                case 4:
                    c10 = 4;
                    break;
                case 5:
                    c10 = 6;
                    break;
                case 6:
                    c10 = 7;
                    break;
                case 7:
                    c10 = 5;
                    break;
                default:
                    c10 = 1;
                    break;
            }
        } else {
            c10 = 1;
        }
        b1.e.a.C0750a c0750a = this.f63054a.f63265d;
        if (c0750a != null) {
            b1 b1Var = (b1) c0750a.f62973a;
            b1Var.getClass();
            if (c10 == 6) {
                ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(1);
            } else if (c10 == 5) {
                ((InterfaceC2347o) C5567i.a(b1Var, C5675o0.f67967i)).d(2);
            } else if (c10 == 7) {
                b1Var.x2().b();
            }
            Unit unit = Unit.f62964a;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0276  */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, final IntConsumer intConsumer) {
        final int iA;
        int i10;
        Q qC;
        int i11;
        Objects.toString(handwritingGesture);
        Objects.toString(executor);
        Objects.toString(intConsumer);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 34) {
            return;
        }
        C5284i.c cVar = this.f63054a;
        if (i12 >= 34) {
            boolean zA = P.a(handwritingGesture);
            m1 m1Var = cVar.f63263b;
            l1 l1Var = cVar.f63268g;
            C0966i c0966i = cVar.f63269h;
            iA = 1;
            if (zA) {
                SelectGesture selectGestureA = Q.a(handwritingGesture);
                long jK = C5291l0.k(l1Var, q.s(selectGestureA.getSelectionArea()), selectGestureA.getGranularity() == 1 ? 1 : 0);
                if (W.d(jK)) {
                    iA = C5287j0.a(m1Var, w.b(selectGestureA));
                } else {
                    m1Var.j(jK);
                    if (c0966i != null) {
                        c0966i.invoke();
                    }
                }
            } else if (S.a(handwritingGesture)) {
                DeleteGesture deleteGestureA = U.a(handwritingGesture);
                i11 = deleteGestureA.getGranularity() == 1 ? 1 : 0;
                long jK2 = C5291l0.k(l1Var, q.s(deleteGestureA.getDeletionArea()), i11);
                if (W.d(jK2)) {
                    iA = C5287j0.a(m1Var, w.b(deleteGestureA));
                } else {
                    if (i11 == 1) {
                        jK2 = C5291l0.a(jK2, m1Var.d());
                    }
                    m1.i(m1Var, "", jK2, false, 12);
                }
            } else if (V.a(handwritingGesture)) {
                SelectRangeGesture selectRangeGestureA = W.a(handwritingGesture);
                long jD = C5291l0.d(l1Var, q.s(selectRangeGestureA.getSelectionStartArea()), q.s(selectRangeGestureA.getSelectionEndArea()), selectRangeGestureA.getGranularity() == 1 ? 1 : 0);
                if (W.d(jD)) {
                    iA = C5287j0.a(m1Var, w.b(selectRangeGestureA));
                } else {
                    m1Var.j(jD);
                    if (c0966i != null) {
                        c0966i.invoke();
                    }
                }
            } else if (n.b(handwritingGesture)) {
                DeleteRangeGesture deleteRangeGestureB = X.b(handwritingGesture);
                i11 = deleteRangeGestureB.getGranularity() == 1 ? 1 : 0;
                long jD2 = C5291l0.d(l1Var, q.s(deleteRangeGestureB.getDeletionStartArea()), q.s(deleteRangeGestureB.getDeletionEndArea()), i11);
                if (W.d(jD2)) {
                    iA = C5287j0.a(m1Var, w.b(deleteRangeGestureB));
                } else {
                    if (i11 == 1) {
                        jD2 = C5291l0.a(jD2, m1Var.d());
                    }
                    m1.i(m1Var, "", jD2, false, 12);
                }
            } else {
                boolean zB = C5273c0.b(handwritingGesture);
                p1 p1Var = cVar.f63270i;
                if (zB) {
                    JoinOrSplitGesture joinOrSplitGestureA = C5277e0.a(handwritingGesture);
                    if (m1Var.f63325a.b() != m1Var.f63325a.b()) {
                        iA = 3;
                    } else {
                        long jG = C5291l0.g(joinOrSplitGestureA.getJoinOrSplitPoint());
                        Q qC2 = l1Var.c();
                        int i13 = qC2 != null ? C5291l0.i(qC2.f86314b, jG, l1Var.e(), p1Var) : -1;
                        if (i13 == -1 || ((qC = l1Var.c()) != null && C5291l0.e(qC, i13))) {
                            iA = C5287j0.a(m1Var, w.b(joinOrSplitGestureA));
                        } else {
                            long jF = C5291l0.f(i13, m1Var.d());
                            if (W.d(jF)) {
                                m1.i(m1Var, " ", jF, false, 12);
                            } else {
                                m1.i(m1Var, "", jF, false, 12);
                            }
                        }
                    }
                } else if (Y.a(handwritingGesture)) {
                    InsertGesture insertGestureA = Z.a(handwritingGesture);
                    long jG2 = C5291l0.g(insertGestureA.getInsertionPoint());
                    Q qC3 = l1Var.c();
                    int i14 = qC3 != null ? C5291l0.i(qC3.f86314b, jG2, l1Var.e(), p1Var) : -1;
                    if (i14 == -1) {
                        iA = C5287j0.a(m1Var, w.b(insertGestureA));
                    } else {
                        m1.i(m1Var, insertGestureA.getTextToInsert(), C1727u0.d(i14, i14), false, 12);
                    }
                } else if (C5269a0.b(handwritingGesture)) {
                    RemoveSpaceGesture removeSpaceGestureA = C5271b0.a(handwritingGesture);
                    long jB = C5291l0.b(l1Var.c(), C5291l0.g(removeSpaceGestureA.getStartPoint()), C5291l0.g(removeSpaceGestureA.getEndPoint()), l1Var.e(), p1Var);
                    if (W.d(jB)) {
                        iA = C5287j0.a(m1Var, w.b(removeSpaceGestureA));
                    } else {
                        D d10 = new D();
                        d10.f62967a = -1;
                        D d11 = new D();
                        d11.f62967a = -1;
                        String strG = new Gj.n("\\s+").g(C1727u0.o(jB, m1Var.d()), new G(d10, 2, d11));
                        int i15 = d10.f62967a;
                        if (i15 == -1 || (i10 = d11.f62967a) == -1) {
                            iA = C5287j0.a(m1Var, w.b(removeSpaceGestureA));
                        } else {
                            int i16 = (int) (jB >> 32);
                            long jD3 = C1727u0.d(i15 + i16, i16 + i10);
                            String strSubstring = strG.substring(d10.f62967a, strG.length() - (W.e(jB) - d11.f62967a));
                            kotlin.jvm.internal.l.f(strSubstring, "substring(...)");
                            m1.i(m1Var, strSubstring, jD3, false, 12);
                        }
                    }
                } else {
                    iA = 2;
                }
            }
        } else {
            iA = 2;
        }
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: l0.l
                @Override // java.lang.Runnable
                public final void run() {
                    intConsumer.accept(iA);
                }
            });
        } else {
            intConsumer.accept(iA);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return this.f63056c.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        Objects.toString(previewableHandwritingGesture);
        Objects.toString(cancellationSignal);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 34) {
            return false;
        }
        C5284i.c cVar = this.f63054a;
        if (i10 >= 34) {
            boolean zA = P.a(previewableHandwritingGesture);
            final m1 m1Var = cVar.f63263b;
            l1 l1Var = cVar.f63268g;
            if (zA) {
                SelectGesture selectGestureA = Q.a(previewableHandwritingGesture);
                C5287j0.c(m1Var, C5291l0.k(l1Var, q.s(selectGestureA.getSelectionArea()), selectGestureA.getGranularity() != 1 ? 0 : 1), 0);
            } else if (S.a(previewableHandwritingGesture)) {
                DeleteGesture deleteGestureA = U.a(previewableHandwritingGesture);
                C5287j0.c(m1Var, C5291l0.k(l1Var, q.s(deleteGestureA.getDeletionArea()), deleteGestureA.getGranularity() == 1 ? 1 : 0), 1);
            } else if (V.a(previewableHandwritingGesture)) {
                SelectRangeGesture selectRangeGestureA = W.a(previewableHandwritingGesture);
                C5287j0.c(m1Var, C5291l0.d(l1Var, q.s(selectRangeGestureA.getSelectionStartArea()), q.s(selectRangeGestureA.getSelectionEndArea()), selectRangeGestureA.getGranularity() != 1 ? 0 : 1), 0);
            } else if (n.b(previewableHandwritingGesture)) {
                DeleteRangeGesture deleteRangeGestureB = X.b(previewableHandwritingGesture);
                C5287j0.c(m1Var, C5291l0.d(l1Var, q.s(deleteRangeGestureB.getDeletionStartArea()), q.s(deleteRangeGestureB.getDeletionEndArea()), deleteRangeGestureB.getGranularity() == 1 ? 1 : 0), 1);
            }
            if (cancellationSignal != null) {
                cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: l0.i0
                    @Override // android.os.CancellationSignal.OnCancelListener
                    public final void onCancel() {
                        m1 m1Var2 = m1Var;
                        e eVar = m1Var2.f63325a;
                        C2991b1 c2991b1 = m1Var2.f63326b;
                        p270n0.c cVar2 = p270n0.c.MergeIfPossible;
                        eVar.f61749b.a().b();
                        a aVar = eVar.f61749b;
                        aVar.f61735g = null;
                        m1Var2.l(aVar);
                        e.a(eVar, c2991b1, true, cVar2);
                    }
                });
            }
            return true;
        }
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean reportFullscreenMode(boolean z10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean requestCursorUpdates(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        CursorAnchorInfo cursorAnchorInfoA;
        B b10 = this.f63054a.f63267f;
        boolean z13 = false;
        boolean z14 = (i10 & 1) != 0;
        boolean z15 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            z10 = (i10 & 16) != 0;
            z11 = (i10 & 8) != 0;
            boolean z16 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z13 = true;
            }
            if (z10 || z11 || z16 || z13) {
                z12 = z13;
                z13 = z16;
            } else if (i11 >= 34) {
                z12 = true;
                z13 = true;
                z10 = true;
                z11 = true;
            } else {
                z10 = true;
                z11 = true;
                z12 = z13;
                z13 = true;
            }
        } else {
            z10 = true;
            z11 = true;
            z12 = false;
        }
        b10.f62998f = z10;
        b10.f62999g = z11;
        b10.f63000h = z13;
        b10.f63001i = z12;
        if (z14 && (cursorAnchorInfoA = b10.a()) != null) {
            b10.f62995c.c(cursorAnchorInfoA);
        }
        if (z15) {
            J0 j10 = b10.f62997e;
            if (j10 == null || !j10.isActive()) {
                b10.f62997e = C1699g.c(b10.f62996d, null, I.UNDISPATCHED, new A(b10, null), 1);
            }
        } else {
            J0 j11 = b10.f62997e;
            if (j11 != null) {
                j11.a(null);
            }
            b10.f62997e = null;
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        C5298p c5298p = this.f63054a.f63264c;
        c5298p.a().dispatchKeyEventFromInputMethod(c5298p.f63351a, keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(final int i10, final int i11) {
        this.f63054a.a(new l() { // from class: l0.q0
            @Override // p308oi.l
            public final Object invoke(Object obj) {
                a aVar = (a) obj;
                if (aVar.f61733e != null) {
                    aVar.e(null);
                }
                E0 e10 = aVar.f61730b;
                int iH = j.h(i10, 0, e10.length());
                int iH2 = j.h(i11, 0, e10.length());
                if (iH != iH2) {
                    if (iH < iH2) {
                        aVar.d(null, iH, iH2);
                    } else {
                        aVar.d(null, iH2, iH);
                    }
                }
                return Unit.f62964a;
            }
        });
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b5  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, final int i10) {
        L l;
        L l10;
        Objects.toString(charSequence);
        if (charSequence == null) {
            return true;
        }
        final String string = charSequence.toString();
        final ArrayList arrayList = null;
        Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
        if (spanned != null) {
            ArrayList arrayList2 = null;
            for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
                if (obj instanceof BackgroundColorSpan) {
                    l = new L(0L, 0L, (p) null, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, m.c(((BackgroundColorSpan) obj).getBackgroundColor()), (i) null, (e0) null, 63487);
                } else if (obj instanceof ForegroundColorSpan) {
                    l = new L(m.c(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (p) null, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (i) null, (e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                } else if (obj instanceof StrikethroughSpan) {
                    l = new L(0L, 0L, (p) null, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, i.f9877d, (e0) null, 61439);
                } else if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if (style == 1) {
                        l = new L(0L, 0L, p.f2519f, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (i) null, (e0) null, 65531);
                    } else if (style == 2) {
                        l10 = new L(0L, 0L, (p) null, new D1.n(1), (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (i) null, (e0) null, 65527);
                        l = l10;
                    } else if (style != 3) {
                        l = null;
                    } else {
                        l = new L(0L, 0L, p.f2519f, new D1.n(1), (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (i) null, (e0) null, 65523);
                    }
                } else if (obj instanceof TypefaceSpan) {
                    TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                    String family = typefaceSpan.getFamily();
                    r rVar = f.f2500e;
                    boolean zC = kotlin.jvm.internal.l.c(family, rVar.f2523f);
                    f fVarB = rVar;
                    if (!zC) {
                        r rVar2 = f.f2499d;
                        boolean zC2 = kotlin.jvm.internal.l.c(family, rVar2.f2523f);
                        fVarB = rVar2;
                        if (!zC2) {
                            r rVar3 = f.f2497b;
                            boolean zC3 = kotlin.jvm.internal.l.c(family, rVar3.f2523f);
                            fVarB = rVar3;
                            if (!zC3) {
                                r rVar4 = f.f2498c;
                                boolean zC4 = kotlin.jvm.internal.l.c(family, rVar4.f2523f);
                                fVarB = rVar4;
                                if (!zC4) {
                                    String family2 = typefaceSpan.getFamily();
                                    if (family2 == null || family2.length() == 0) {
                                        fVarB = null;
                                    } else {
                                        Typeface typefaceCreate = Typeface.create(family2, 0);
                                        Typeface typeface = Typeface.DEFAULT;
                                        if (kotlin.jvm.internal.l.c(typefaceCreate, typeface) || kotlin.jvm.internal.l.c(typefaceCreate, Typeface.create(typeface, 0))) {
                                            typefaceCreate = null;
                                        }
                                        if (typefaceCreate != null) {
                                            fVarB = D1.b.b(typefaceCreate);
                                        } else {
                                            fVarB = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    l10 = new L(0L, 0L, (p) null, (D1.n) null, (o) null, fVarB, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, (i) null, (e0) null, 65503);
                    l = l10;
                } else if (obj instanceof UnderlineSpan) {
                    l = new L(0L, 0L, (p) null, (D1.n) null, (o) null, (f) null, (String) null, 0L, (K1.a) null, (K1.l) null, (G1.c) null, 0L, i.f9876c, (e0) null, 61439);
                } else {
                    l = null;
                }
                if (l != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(new C7015c.d(spanned.getSpanStart(obj), spanned.getSpanEnd(obj), l));
                }
            }
            arrayList = arrayList2;
        }
        this.f63054a.a(new l() { // from class: l0.o0
            @Override // p308oi.l
            public final Object invoke(Object obj2) {
                a aVar = (a) obj2;
                W w = aVar.f61733e;
                String str = string;
                ArrayList arrayList3 = arrayList;
                if (w != null) {
                    long j10 = w.f86329a;
                    int i11 = (int) (j10 >> 32);
                    C5302r0.b(aVar, i11, (int) (4294967295L & j10), str);
                    if (str.length() > 0) {
                        aVar.d(arrayList3, i11, str.length() + i11);
                    }
                } else {
                    long j11 = aVar.f61732d;
                    int i12 = W.f86328c;
                    int i13 = (int) (j11 >> 32);
                    C5302r0.b(aVar, i13, (int) (4294967295L & j11), str);
                    if (str.length() > 0) {
                        aVar.d(arrayList3, i13, str.length() + i13);
                    }
                }
                long j12 = aVar.f61732d;
                int i14 = W.f86328c;
                int i15 = (int) (j12 >> 32);
                int i16 = i10;
                int iH = j.h(i16 > 0 ? (i15 + i16) - 1 : (i15 + i16) - str.length(), 0, aVar.f61730b.length());
                aVar.f(C1727u0.d(iH, iH));
                return Unit.f62964a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        C5284i.c cVar = this.f63054a;
        cVar.a(new C5295n0(i10, i11, cVar));
        cVar.f63271j.invoke(Boolean.FALSE);
        return true;
    }
}
