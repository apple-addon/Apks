package p233l0;

import Ba.c0;
import E1.C1043b;
import E1.C1049h;
import E1.C1050i;
import E1.C1055n;
import E1.C1057p;
import E1.G;
import E1.H;
import E1.I;
import E1.InterfaceC1051j;
import E1.L;
import E1.M;
import E5.c;
import I.l1;
import L4.n;
import Nj.C1727u0;
import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.DeleteGesture;
import android.view.inputmethod.DeleteRangeGesture;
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
import com.apple.android.music.common.C3457e0;
import com.apple.android.music.library3.librarypin.q;
import com.apple.android.music.playback.BR;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Unit;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.l;
import p024b0.G0;
import p024b0.O1;
import p024b0.U0;
import p042bi.v;
import p132g0.w;
import p311p0.p0;
import p312p1.p1;
import p507z1.C7015c;
import p507z1.W;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class F0 implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l1 f63035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f63036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U0 f63037c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f63038d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p1 f63039e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f63040f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public L f63041g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f63042h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f63043i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f63044j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f63045k = true;

    public F0(L l, l1 l1Var, boolean z10, U0 u9, p0 p0Var, p1 p1Var) {
        this.f63035a = l1Var;
        this.f63036b = z10;
        this.f63037c = u9;
        this.f63038d = p0Var;
        this.f63039e = p1Var;
        this.f63041g = l;
    }

    public final void b(InterfaceC1051j interfaceC1051j) {
        this.f63040f++;
        try {
            this.f63044j.add(interfaceC1051j);
        } finally {
            c();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z10 = this.f63045k;
        if (!z10) {
            return z10;
        }
        this.f63040f++;
        return true;
    }

    public final boolean c() {
        int i10 = this.f63040f - 1;
        this.f63040f = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.f63044j;
            if (!arrayList.isEmpty()) {
                ((C0) this.f63035a.f6796a).f63013c.invoke(v.O0(arrayList));
                arrayList.clear();
            }
        }
        return this.f63040f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f63045k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f63044j.clear();
        this.f63040f = 0;
        this.f63045k = false;
        C0 c10 = (C0) this.f63035a.f6796a;
        int size = c10.f63020j.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (l.c(((WeakReference) c10.f63020j.get(i10)).get(), this)) {
                c10.f63020j.remove(i10);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f63045k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f63045k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f63045k;
        return z10 ? this.f63036b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f63045k;
        if (z10) {
            b(new C1043b(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    public final void d(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f63045k;
        if (!z10) {
            return z10;
        }
        b(new C1049h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f63045k;
        if (!z10) {
            return z10;
        }
        b(new C1050i(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return c();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z10 = this.f63045k;
        if (!z10) {
            return z10;
        }
        b(new C1055n());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        L l = this.f63041g;
        return TextUtils.getCapsMode(l.f3071a.f86347b, W.g(l.f3072b), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f63043i = z10;
        if (z10) {
            this.f63042h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return c.c(this.f63041g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        if (W.d(this.f63041g.f3072b)) {
            return null;
        }
        return M.h(this.f63041g).f86347b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        return M.i(this.f63041g, i10).f86347b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        return M.j(this.f63041g, i10).f86347b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        boolean z10 = this.f63045k;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    b(new I(0, this.f63041g.f3071a.f86347b.length()));
                    break;
                case R.id.cut:
                    d(BR.loading);
                    return false;
                case R.id.copy:
                    d(BR.lyrics);
                    return false;
                case R.id.paste:
                    d(BR.lyricsButtonOnClickListener);
                    return false;
                default:
                    return false;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000a  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean performEditorAction(int i10) {
        int i11;
        boolean z10 = this.f63045k;
        if (z10) {
            z10 = true;
            if (i10 != 0) {
                switch (i10) {
                    case 2:
                        i11 = 2;
                        break;
                    case 3:
                        i11 = 3;
                        break;
                    case 4:
                        i11 = 4;
                        break;
                    case 5:
                        i11 = 6;
                        break;
                    case 6:
                        i11 = 7;
                        break;
                    case 7:
                        i11 = 5;
                        break;
                    default:
                        i11 = 1;
                        break;
                }
            } else {
                i11 = 1;
            }
            ((C0) this.f63035a.f6796a).f63014d.invoke(new C1057p(i11));
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, final IntConsumer intConsumer) {
        int i10;
        O1 o1D;
        O1 o1D2;
        int iB = 2;
        if (Build.VERSION.SDK_INT >= 34) {
            c0 c0Var = new c0(this, 9);
            U0 u9 = this.f63037c;
            final int i11 = 3;
            if (u9 != null) {
                C7015c c7015c = u9.f34399j;
                if (c7015c == null) {
                    iB = 3;
                } else {
                    O1 o1D3 = u9.d();
                    if (c7015c.equals(o1D3 != null ? o1D3.f34333a.f86313a.f86303a : null)) {
                        boolean zA = P.a(handwritingGesture);
                        p0 p0Var = this.f63038d;
                        if (zA) {
                            SelectGesture selectGestureA = Q.a(handwritingGesture);
                            long j10 = C5291l0.j(u9, q.s(selectGestureA.getSelectionArea()), selectGestureA.getGranularity() == 1 ? 1 : 0);
                            if (W.d(j10)) {
                                iB = C5287j0.b(w.b(selectGestureA), c0Var);
                            } else {
                                c0Var.invoke(new I((int) (j10 >> 32), (int) (j10 & 4294967295L)));
                                if (p0Var != null) {
                                    p0Var.h(true);
                                }
                                iB = 1;
                            }
                        } else if (S.a(handwritingGesture)) {
                            DeleteGesture deleteGestureA = U.a(handwritingGesture);
                            int i12 = deleteGestureA.getGranularity() != 1 ? 0 : 1;
                            long j11 = C5291l0.j(u9, q.s(deleteGestureA.getDeletionArea()), i12);
                            if (W.d(j11)) {
                                iB = C5287j0.b(w.b(deleteGestureA), c0Var);
                            } else {
                                C5287j0.d(j11, c7015c, i12 == 1, c0Var);
                                iB = 1;
                            }
                        } else if (V.a(handwritingGesture)) {
                            SelectRangeGesture selectRangeGestureA = W.a(handwritingGesture);
                            long jC = C5291l0.c(u9, q.s(selectRangeGestureA.getSelectionStartArea()), q.s(selectRangeGestureA.getSelectionEndArea()), selectRangeGestureA.getGranularity() == 1 ? 1 : 0);
                            if (W.d(jC)) {
                                iB = C5287j0.b(w.b(selectRangeGestureA), c0Var);
                            } else {
                                c0Var.invoke(new I((int) (jC >> 32), (int) (jC & 4294967295L)));
                                if (p0Var != null) {
                                    p0Var.h(true);
                                }
                                iB = 1;
                            }
                        } else if (n.b(handwritingGesture)) {
                            DeleteRangeGesture deleteRangeGestureB = X.b(handwritingGesture);
                            int i13 = deleteRangeGestureB.getGranularity() != 1 ? 0 : 1;
                            long jC2 = C5291l0.c(u9, q.s(deleteRangeGestureB.getDeletionStartArea()), q.s(deleteRangeGestureB.getDeletionEndArea()), i13);
                            if (W.d(jC2)) {
                                iB = C5287j0.b(w.b(deleteRangeGestureB), c0Var);
                            } else {
                                C5287j0.d(jC2, c7015c, i13 == 1, c0Var);
                                iB = 1;
                            }
                        } else {
                            boolean zB = C5273c0.b(handwritingGesture);
                            p1 p1Var = this.f63039e;
                            if (zB) {
                                JoinOrSplitGesture joinOrSplitGestureA = C5277e0.a(handwritingGesture);
                                if (p1Var == null) {
                                    iB = C5287j0.b(w.b(joinOrSplitGestureA), c0Var);
                                } else {
                                    long jG = C5291l0.g(joinOrSplitGestureA.getJoinOrSplitPoint());
                                    O1 o1D4 = u9.d();
                                    int i14 = o1D4 != null ? C5291l0.i(o1D4.f34333a.f86314b, jG, u9.c(), p1Var) : -1;
                                    if (i14 == -1 || ((o1D2 = u9.d()) != null && C5291l0.e(o1D2.f34333a, i14))) {
                                        iB = C5287j0.b(w.b(joinOrSplitGestureA), c0Var);
                                    } else {
                                        long jF = C5291l0.f(i14, c7015c);
                                        if (W.d(jF)) {
                                            int i15 = (int) (jF >> 32);
                                            c0Var.invoke(new C5289k0(new InterfaceC1051j[]{new I(i15, i15), new C1043b(" ", 1)}));
                                        } else {
                                            C5287j0.d(jF, c7015c, false, c0Var);
                                        }
                                        iB = 1;
                                    }
                                }
                            } else if (Y.a(handwritingGesture)) {
                                InsertGesture insertGestureA = Z.a(handwritingGesture);
                                if (p1Var == null) {
                                    iB = C5287j0.b(w.b(insertGestureA), c0Var);
                                } else {
                                    long jG2 = C5291l0.g(insertGestureA.getInsertionPoint());
                                    O1 o1D5 = u9.d();
                                    int i16 = o1D5 != null ? C5291l0.i(o1D5.f34333a.f86314b, jG2, u9.c(), p1Var) : -1;
                                    if (i16 == -1 || ((o1D = u9.d()) != null && C5291l0.e(o1D.f34333a, i16))) {
                                        iB = C5287j0.b(w.b(insertGestureA), c0Var);
                                    } else {
                                        c0Var.invoke(new C5289k0(new InterfaceC1051j[]{new I(i16, i16), new C1043b(insertGestureA.getTextToInsert(), 1)}));
                                        iB = 1;
                                    }
                                }
                            } else if (C5269a0.b(handwritingGesture)) {
                                RemoveSpaceGesture removeSpaceGestureA = C5271b0.a(handwritingGesture);
                                O1 o1D6 = u9.d();
                                long jB = C5291l0.b(o1D6 != null ? o1D6.f34333a : null, C5291l0.g(removeSpaceGestureA.getStartPoint()), C5291l0.g(removeSpaceGestureA.getEndPoint()), u9.c(), p1Var);
                                if (W.d(jB)) {
                                    iB = C5287j0.b(w.b(removeSpaceGestureA), c0Var);
                                } else {
                                    D d10 = new D();
                                    d10.f62967a = -1;
                                    D d11 = new D();
                                    d11.f62967a = -1;
                                    String strG = new Gj.n("\\s+").g(C1727u0.o(jB, c7015c), new C3457e0(d10, 4, d11));
                                    int i17 = d10.f62967a;
                                    if (i17 == -1 || (i10 = d11.f62967a) == -1) {
                                        iB = C5287j0.b(w.b(removeSpaceGestureA), c0Var);
                                    } else {
                                        int i18 = (int) (jB >> 32);
                                        String strSubstring = strG.substring(i17, strG.length() - (W.e(jB) - d11.f62967a));
                                        l.f(strSubstring, "substring(...)");
                                        c0Var.invoke(new C5289k0(new InterfaceC1051j[]{new I(i18 + i17, i18 + i10), new C1043b(strSubstring, 1)}));
                                        iB = 1;
                                    }
                                }
                            }
                        }
                    } else {
                        iB = 3;
                    }
                }
                i11 = iB;
            }
            if (intConsumer == null) {
                return;
            }
            if (executor != null) {
                executor.execute(new Runnable() { // from class: l0.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        intConsumer.accept(i11);
                    }
                });
            } else {
                intConsumer.accept(i11);
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f63045k;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        U0 u9;
        C7015c c7015c;
        if (Build.VERSION.SDK_INT >= 34 && (u9 = this.f63037c) != null && (c7015c = u9.f34399j) != null) {
            O1 o1D = u9.d();
            if (c7015c.equals(o1D != null ? o1D.f34333a.f86313a.f86303a : null)) {
                boolean zA = P.a(previewableHandwritingGesture);
                final p0 p0Var = this.f63038d;
                if (zA) {
                    SelectGesture selectGestureA = Q.a(previewableHandwritingGesture);
                    if (p0Var != null) {
                        long j10 = C5291l0.j(u9, q.s(selectGestureA.getSelectionArea()), selectGestureA.getGranularity() != 1 ? 0 : 1);
                        U0 u10 = p0Var.f67661d;
                        if (u10 != null) {
                            u10.f(j10);
                        }
                        U0 u11 = p0Var.f67661d;
                        if (u11 != null) {
                            u11.e(W.f86327b);
                        }
                        if (!W.d(j10)) {
                            p0Var.t(false);
                            p0Var.q(G0.None);
                        }
                    }
                } else if (S.a(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureA = U.a(previewableHandwritingGesture);
                    if (p0Var != null) {
                        long j11 = C5291l0.j(u9, q.s(deleteGestureA.getDeletionArea()), deleteGestureA.getGranularity() != 1 ? 0 : 1);
                        U0 u12 = p0Var.f67661d;
                        if (u12 != null) {
                            u12.e(j11);
                        }
                        U0 u13 = p0Var.f67661d;
                        if (u13 != null) {
                            u13.f(W.f86327b);
                        }
                        if (!W.d(j11)) {
                            p0Var.t(false);
                            p0Var.q(G0.None);
                        }
                    }
                } else if (V.a(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureA = W.a(previewableHandwritingGesture);
                    if (p0Var != null) {
                        long jC = C5291l0.c(u9, q.s(selectRangeGestureA.getSelectionStartArea()), q.s(selectRangeGestureA.getSelectionEndArea()), selectRangeGestureA.getGranularity() != 1 ? 0 : 1);
                        U0 u14 = p0Var.f67661d;
                        if (u14 != null) {
                            u14.f(jC);
                        }
                        U0 u15 = p0Var.f67661d;
                        if (u15 != null) {
                            u15.e(W.f86327b);
                        }
                        if (!W.d(jC)) {
                            p0Var.t(false);
                            p0Var.q(G0.None);
                        }
                    }
                } else if (n.b(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureB = X.b(previewableHandwritingGesture);
                    if (p0Var != null) {
                        long jC2 = C5291l0.c(u9, q.s(deleteRangeGestureB.getDeletionStartArea()), q.s(deleteRangeGestureB.getDeletionEndArea()), deleteRangeGestureB.getGranularity() != 1 ? 0 : 1);
                        U0 u16 = p0Var.f67661d;
                        if (u16 != null) {
                            u16.e(jC2);
                        }
                        U0 u17 = p0Var.f67661d;
                        if (u17 != null) {
                            u17.f(W.f86327b);
                        }
                        if (!W.d(jC2)) {
                            p0Var.t(false);
                            p0Var.q(G0.None);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: l0.h0
                        @Override // android.os.CancellationSignal.OnCancelListener
                        public final void onCancel() {
                            p0 p0Var2 = p0Var;
                            if (p0Var2 != null) {
                                U0 u18 = p0Var2.f67661d;
                                if (u18 != null) {
                                    u18.e(W.f86327b);
                                }
                                U0 u19 = p0Var2.f67661d;
                                if (u19 != null) {
                                    u19.f(W.f86327b);
                                }
                            }
                        }
                    });
                }
                return true;
            }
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
        boolean z13 = this.f63045k;
        if (!z13) {
            return z13;
        }
        boolean z14 = false;
        boolean z15 = (i10 & 1) != 0;
        boolean z16 = (i10 & 2) != 0;
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 33) {
            z10 = (i10 & 16) != 0;
            z11 = (i10 & 8) != 0;
            boolean z17 = (i10 & 4) != 0;
            if (i11 >= 34 && (i10 & 32) != 0) {
                z14 = true;
            }
            if (z10 || z11 || z17 || z14) {
                z12 = z14;
                z14 = z17;
            } else if (i11 >= 34) {
                z12 = true;
                z14 = true;
                z10 = true;
                z11 = true;
            } else {
                z10 = true;
                z11 = true;
                z12 = z14;
                z14 = true;
            }
        } else {
            z10 = true;
            z11 = true;
            z12 = false;
        }
        C5318z0 c5318z0 = ((C0) this.f63035a.f6796a).f63022m;
        synchronized (c5318z0.f63391c) {
            try {
                c5318z0.f63394f = z10;
                c5318z0.f63395g = z11;
                c5318z0.f63396h = z14;
                c5318z0.f63397i = z12;
                if (z15) {
                    c5318z0.f63393e = true;
                    if (c5318z0.f63398j != null) {
                        c5318z0.a();
                    }
                }
                c5318z0.f63392d = z16;
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [ai.k, java.lang.Object] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f63045k;
        if (!z10) {
            return z10;
        }
        ((BaseInputConnection) ((C0) this.f63035a.f6796a).f63021k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f63045k;
        if (z10) {
            b(new G(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f63045k;
        if (z10) {
            b(new H(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        boolean z10 = this.f63045k;
        if (!z10) {
            return z10;
        }
        b(new I(i10, i11));
        return true;
    }
}
