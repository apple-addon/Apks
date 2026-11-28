package p740l0;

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
import bi.C10083v;
import com.apple.android.music.common.C11841e0;
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.C13449BR;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0308c0;
import p089E1.C0947G;
import p089E1.C0948H;
import p089E1.C0949I;
import p089E1.C0952L;
import p089E1.C0953M;
import p089E1.C0967b;
import p089E1.C0973h;
import p089E1.C0974i;
import p089E1.C0979n;
import p089E1.C0981p;
import p089E1.InterfaceC0975j;
import p093E5.C1001c;
import p149Gj.C1723n;
import p170I.C2127l1;
import p238L4.C3472n;
import p292Nj.C4130u0;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p558b0.EnumC9600G0;
import p648g0.C18617w;
import p807p0.C21353p0;
import p808p1.InterfaceC21475p1;
import p985z1.C25664W;
import p985z1.C25672c;

/* JADX INFO: renamed from: l0.F0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class InputConnectionC20007F0 implements InputConnection {

    /* JADX INFO: renamed from: a */
    public final C2127l1 f64655a;

    /* JADX INFO: renamed from: b */
    public final boolean f64656b;

    /* JADX INFO: renamed from: c */
    public final C9641U0 f64657c;

    /* JADX INFO: renamed from: d */
    public final C21353p0 f64658d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC21475p1 f64659e;

    /* JADX INFO: renamed from: f */
    public int f64660f;

    /* JADX INFO: renamed from: g */
    public C0952L f64661g;

    /* JADX INFO: renamed from: h */
    public int f64662h;

    /* JADX INFO: renamed from: i */
    public boolean f64663i;

    /* JADX INFO: renamed from: j */
    public final ArrayList f64664j = new ArrayList();

    /* JADX INFO: renamed from: k */
    public boolean f64665k = true;

    public InputConnectionC20007F0(C0952L c0952l, C2127l1 c2127l1, boolean z10, C9641U0 c9641u0, C21353p0 c21353p0, InterfaceC21475p1 interfaceC21475p1) {
        this.f64655a = c2127l1;
        this.f64656b = z10;
        this.f64657c = c9641u0;
        this.f64658d = c21353p0;
        this.f64659e = interfaceC21475p1;
        this.f64661g = c0952l;
    }

    /* JADX INFO: renamed from: b */
    public final void m26546b(InterfaceC0975j interfaceC0975j) {
        this.f64660f++;
        try {
            this.f64664j.add(interfaceC0975j);
        } finally {
            m26547c();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z10 = this.f64665k;
        if (!z10) {
            return z10;
        }
        this.f64660f++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26547c() {
        int i10 = this.f64660f - 1;
        this.f64660f = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.f64664j;
            if (!arrayList.isEmpty()) {
                ((C20001C0) this.f64655a.f6861a).f64632c.invoke(C10083v.m14428O0(arrayList));
                arrayList.clear();
            }
        }
        return this.f64660f > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f64665k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f64664j.clear();
        this.f64660f = 0;
        this.f64665k = false;
        C20001C0 c20001c0 = (C20001C0) this.f64655a.f6861a;
        int size = c20001c0.f64639j.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C19981l.m26521c(((WeakReference) c20001c0.f64639j.get(i10)).get(), this)) {
                c20001c0.f64639j.remove(i10);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f64665k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f64665k;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f64665k;
        return z10 ? this.f64656b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f64665k;
        if (z10) {
            m26546b(new C0967b(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m26548d(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f64665k;
        if (!z10) {
            return z10;
        }
        m26546b(new C0973h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f64665k;
        if (!z10) {
            return z10;
        }
        m26546b(new C0974i(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m26547c();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z10 = this.f64665k;
        if (!z10) {
            return z10;
        }
        m26546b(new C0979n());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        C0952L c0952l = this.f64661g;
        return TextUtils.getCapsMode(c0952l.f3074a.f88265b, C25664W.m31991g(c0952l.f3075b), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f64663i = z10;
        if (z10) {
            this.f64662h = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return C1001c.m1721c(this.f64661g);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        if (C25664W.m31988d(this.f64661g.f3075b)) {
            return null;
        }
        return C0953M.m1667h(this.f64661g).f88265b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        return C0953M.m1668i(this.f64661g, i10).f88265b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        return C0953M.m1669j(this.f64661g, i10).f88265b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        boolean z10 = this.f64665k;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    m26546b(new C0949I(0, this.f64661g.f3074a.f88265b.length()));
                    break;
                case R.id.cut:
                    m26548d(C13449BR.loading);
                    return false;
                case R.id.copy:
                    m26548d(C13449BR.lyrics);
                    return false;
                case R.id.paste:
                    m26548d(C13449BR.lyricsButtonOnClickListener);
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
        boolean z10 = this.f64665k;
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
            ((C20001C0) this.f64655a.f6861a).f64633d.invoke(new C0981p(i11));
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, final IntConsumer intConsumer) {
        int i10;
        C9625O1 c9625o1M14004d;
        C9625O1 c9625o1M14004d2;
        int iM26598b = 2;
        if (Build.VERSION.SDK_INT >= 34) {
            C0308c0 c0308c0 = new C0308c0(this, 9);
            C9641U0 c9641u0 = this.f64657c;
            final int i11 = 3;
            if (c9641u0 != null) {
                C25672c c25672c = c9641u0.f34926j;
                if (c25672c == null) {
                    iM26598b = 3;
                } else {
                    C9625O1 c9625o1M14004d3 = c9641u0.m14004d();
                    if (c25672c.equals(c9625o1M14004d3 != null ? c9625o1M14004d3.f34860a.f88231a.f88221a : null)) {
                        boolean zM26559a = C20026P.m26559a(handwritingGesture);
                        C21353p0 c21353p0 = this.f64658d;
                        if (zM26559a) {
                            SelectGesture selectGestureM26563a = C20028Q.m26563a(handwritingGesture);
                            long jM26610j = C20081l0.m26610j(c9641u0, C13019q.m16771s(selectGestureM26563a.getSelectionArea()), selectGestureM26563a.getGranularity() == 1 ? 1 : 0);
                            if (C25664W.m31988d(jM26610j)) {
                                iM26598b = C20075j0.m26598b(C18617w.m24743b(selectGestureM26563a), c0308c0);
                            } else {
                                c0308c0.invoke(new C0949I((int) (jM26610j >> 32), (int) (jM26610j & 4294967295L)));
                                if (c21353p0 != null) {
                                    c21353p0.m28115h(true);
                                }
                                iM26598b = 1;
                            }
                        } else if (C20031S.m26564a(handwritingGesture)) {
                            DeleteGesture deleteGestureM26566a = C20035U.m26566a(handwritingGesture);
                            int i12 = deleteGestureM26566a.getGranularity() != 1 ? 0 : 1;
                            long jM26610j2 = C20081l0.m26610j(c9641u0, C13019q.m16771s(deleteGestureM26566a.getDeletionArea()), i12);
                            if (C25664W.m31988d(jM26610j2)) {
                                iM26598b = C20075j0.m26598b(C18617w.m24743b(deleteGestureM26566a), c0308c0);
                            } else {
                                C20075j0.m26600d(jM26610j2, c25672c, i12 == 1, c0308c0);
                                iM26598b = 1;
                            }
                        } else if (C20037V.m26567a(handwritingGesture)) {
                            SelectRangeGesture selectRangeGestureM26568a = C20039W.m26568a(handwritingGesture);
                            long jM26603c = C20081l0.m26603c(c9641u0, C13019q.m16771s(selectRangeGestureM26568a.getSelectionStartArea()), C13019q.m16771s(selectRangeGestureM26568a.getSelectionEndArea()), selectRangeGestureM26568a.getGranularity() == 1 ? 1 : 0);
                            if (C25664W.m31988d(jM26603c)) {
                                iM26598b = C20075j0.m26598b(C18617w.m24743b(selectRangeGestureM26568a), c0308c0);
                            } else {
                                c0308c0.invoke(new C0949I((int) (jM26603c >> 32), (int) (jM26603c & 4294967295L)));
                                if (c21353p0 != null) {
                                    c21353p0.m28115h(true);
                                }
                                iM26598b = 1;
                            }
                        } else if (C3472n.m5400b(handwritingGesture)) {
                            DeleteRangeGesture deleteRangeGestureM26570b = C20041X.m26570b(handwritingGesture);
                            int i13 = deleteRangeGestureM26570b.getGranularity() != 1 ? 0 : 1;
                            long jM26603c2 = C20081l0.m26603c(c9641u0, C13019q.m16771s(deleteRangeGestureM26570b.getDeletionStartArea()), C13019q.m16771s(deleteRangeGestureM26570b.getDeletionEndArea()), i13);
                            if (C25664W.m31988d(jM26603c2)) {
                                iM26598b = C20075j0.m26598b(C18617w.m24743b(deleteRangeGestureM26570b), c0308c0);
                            } else {
                                C20075j0.m26600d(jM26603c2, c25672c, i13 == 1, c0308c0);
                                iM26598b = 1;
                            }
                        } else {
                            boolean zM26583b = C20054c0.m26583b(handwritingGesture);
                            InterfaceC21475p1 interfaceC21475p1 = this.f64659e;
                            if (zM26583b) {
                                JoinOrSplitGesture joinOrSplitGestureM26587a = C20060e0.m26587a(handwritingGesture);
                                if (interfaceC21475p1 == null) {
                                    iM26598b = C20075j0.m26598b(C18617w.m24743b(joinOrSplitGestureM26587a), c0308c0);
                                } else {
                                    long jM26607g = C20081l0.m26607g(joinOrSplitGestureM26587a.getJoinOrSplitPoint());
                                    C9625O1 c9625o1M14004d4 = c9641u0.m14004d();
                                    int iM26609i = c9625o1M14004d4 != null ? C20081l0.m26609i(c9625o1M14004d4.f34860a.f88232b, jM26607g, c9641u0.m14003c(), interfaceC21475p1) : -1;
                                    if (iM26609i == -1 || ((c9625o1M14004d2 = c9641u0.m14004d()) != null && C20081l0.m26605e(c9625o1M14004d2.f34860a, iM26609i))) {
                                        iM26598b = C20075j0.m26598b(C18617w.m24743b(joinOrSplitGestureM26587a), c0308c0);
                                    } else {
                                        long jM26606f = C20081l0.m26606f(iM26609i, c25672c);
                                        if (C25664W.m31988d(jM26606f)) {
                                            int i14 = (int) (jM26606f >> 32);
                                            c0308c0.invoke(new C20078k0(new InterfaceC0975j[]{new C0949I(i14, i14), new C0967b(" ", 1)}));
                                        } else {
                                            C20075j0.m26600d(jM26606f, c25672c, false, c0308c0);
                                        }
                                        iM26598b = 1;
                                    }
                                }
                            } else if (C20043Y.m26571a(handwritingGesture)) {
                                InsertGesture insertGestureM26572a = C20045Z.m26572a(handwritingGesture);
                                if (interfaceC21475p1 == null) {
                                    iM26598b = C20075j0.m26598b(C18617w.m24743b(insertGestureM26572a), c0308c0);
                                } else {
                                    long jM26607g2 = C20081l0.m26607g(insertGestureM26572a.getInsertionPoint());
                                    C9625O1 c9625o1M14004d5 = c9641u0.m14004d();
                                    int iM26609i2 = c9625o1M14004d5 != null ? C20081l0.m26609i(c9625o1M14004d5.f34860a.f88232b, jM26607g2, c9641u0.m14003c(), interfaceC21475p1) : -1;
                                    if (iM26609i2 == -1 || ((c9625o1M14004d = c9641u0.m14004d()) != null && C20081l0.m26605e(c9625o1M14004d.f34860a, iM26609i2))) {
                                        iM26598b = C20075j0.m26598b(C18617w.m24743b(insertGestureM26572a), c0308c0);
                                    } else {
                                        c0308c0.invoke(new C20078k0(new InterfaceC0975j[]{new C0949I(iM26609i2, iM26609i2), new C0967b(insertGestureM26572a.getTextToInsert(), 1)}));
                                        iM26598b = 1;
                                    }
                                }
                            } else if (C20048a0.m26574b(handwritingGesture)) {
                                RemoveSpaceGesture removeSpaceGestureM26575a = C20051b0.m26575a(handwritingGesture);
                                C9625O1 c9625o1M14004d6 = c9641u0.m14004d();
                                long jM26602b = C20081l0.m26602b(c9625o1M14004d6 != null ? c9625o1M14004d6.f34860a : null, C20081l0.m26607g(removeSpaceGestureM26575a.getStartPoint()), C20081l0.m26607g(removeSpaceGestureM26575a.getEndPoint()), c9641u0.m14003c(), interfaceC21475p1);
                                if (C25664W.m31988d(jM26602b)) {
                                    iM26598b = C20075j0.m26598b(C18617w.m24743b(removeSpaceGestureM26575a), c0308c0);
                                } else {
                                    C19962D c19962d = new C19962D();
                                    c19962d.f64585a = -1;
                                    C19962D c19962d2 = new C19962D();
                                    c19962d2.f64585a = -1;
                                    String strM2940g = new C1723n("\\s+").m2940g(C4130u0.m6271o(jM26602b, c25672c), new C11841e0(c19962d, 4, c19962d2));
                                    int i15 = c19962d.f64585a;
                                    if (i15 == -1 || (i10 = c19962d2.f64585a) == -1) {
                                        iM26598b = C20075j0.m26598b(C18617w.m24743b(removeSpaceGestureM26575a), c0308c0);
                                    } else {
                                        int i16 = (int) (jM26602b >> 32);
                                        String strSubstring = strM2940g.substring(i15, strM2940g.length() - (C25664W.m31989e(jM26602b) - c19962d2.f64585a));
                                        C19981l.m26524f(strSubstring, "substring(...)");
                                        c0308c0.invoke(new C20078k0(new InterfaceC0975j[]{new C0949I(i16 + i15, i16 + i10), new C0967b(strSubstring, 1)}));
                                        iM26598b = 1;
                                    }
                                }
                            }
                        }
                    } else {
                        iM26598b = 3;
                    }
                }
                i11 = iM26598b;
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
        boolean z10 = this.f64665k;
        if (z10) {
            return true;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        C9641U0 c9641u0;
        C25672c c25672c;
        if (Build.VERSION.SDK_INT >= 34 && (c9641u0 = this.f64657c) != null && (c25672c = c9641u0.f34926j) != null) {
            C9625O1 c9625o1M14004d = c9641u0.m14004d();
            if (c25672c.equals(c9625o1M14004d != null ? c9625o1M14004d.f34860a.f88231a.f88221a : null)) {
                boolean zM26559a = C20026P.m26559a(previewableHandwritingGesture);
                final C21353p0 c21353p0 = this.f64658d;
                if (zM26559a) {
                    SelectGesture selectGestureM26563a = C20028Q.m26563a(previewableHandwritingGesture);
                    if (c21353p0 != null) {
                        long jM26610j = C20081l0.m26610j(c9641u0, C13019q.m16771s(selectGestureM26563a.getSelectionArea()), selectGestureM26563a.getGranularity() != 1 ? 0 : 1);
                        C9641U0 c9641u1 = c21353p0.f69342d;
                        if (c9641u1 != null) {
                            c9641u1.m14006f(jM26610j);
                        }
                        C9641U0 c9641u2 = c21353p0.f69342d;
                        if (c9641u2 != null) {
                            c9641u2.m14005e(C25664W.f88245b);
                        }
                        if (!C25664W.m31988d(jM26610j)) {
                            c21353p0.m28127t(false);
                            c21353p0.m28124q(EnumC9600G0.None);
                        }
                    }
                } else if (C20031S.m26564a(previewableHandwritingGesture)) {
                    DeleteGesture deleteGestureM26566a = C20035U.m26566a(previewableHandwritingGesture);
                    if (c21353p0 != null) {
                        long jM26610j2 = C20081l0.m26610j(c9641u0, C13019q.m16771s(deleteGestureM26566a.getDeletionArea()), deleteGestureM26566a.getGranularity() != 1 ? 0 : 1);
                        C9641U0 c9641u3 = c21353p0.f69342d;
                        if (c9641u3 != null) {
                            c9641u3.m14005e(jM26610j2);
                        }
                        C9641U0 c9641u4 = c21353p0.f69342d;
                        if (c9641u4 != null) {
                            c9641u4.m14006f(C25664W.f88245b);
                        }
                        if (!C25664W.m31988d(jM26610j2)) {
                            c21353p0.m28127t(false);
                            c21353p0.m28124q(EnumC9600G0.None);
                        }
                    }
                } else if (C20037V.m26567a(previewableHandwritingGesture)) {
                    SelectRangeGesture selectRangeGestureM26568a = C20039W.m26568a(previewableHandwritingGesture);
                    if (c21353p0 != null) {
                        long jM26603c = C20081l0.m26603c(c9641u0, C13019q.m16771s(selectRangeGestureM26568a.getSelectionStartArea()), C13019q.m16771s(selectRangeGestureM26568a.getSelectionEndArea()), selectRangeGestureM26568a.getGranularity() != 1 ? 0 : 1);
                        C9641U0 c9641u5 = c21353p0.f69342d;
                        if (c9641u5 != null) {
                            c9641u5.m14006f(jM26603c);
                        }
                        C9641U0 c9641u6 = c21353p0.f69342d;
                        if (c9641u6 != null) {
                            c9641u6.m14005e(C25664W.f88245b);
                        }
                        if (!C25664W.m31988d(jM26603c)) {
                            c21353p0.m28127t(false);
                            c21353p0.m28124q(EnumC9600G0.None);
                        }
                    }
                } else if (C3472n.m5400b(previewableHandwritingGesture)) {
                    DeleteRangeGesture deleteRangeGestureM26570b = C20041X.m26570b(previewableHandwritingGesture);
                    if (c21353p0 != null) {
                        long jM26603c2 = C20081l0.m26603c(c9641u0, C13019q.m16771s(deleteRangeGestureM26570b.getDeletionStartArea()), C13019q.m16771s(deleteRangeGestureM26570b.getDeletionEndArea()), deleteRangeGestureM26570b.getGranularity() != 1 ? 0 : 1);
                        C9641U0 c9641u7 = c21353p0.f69342d;
                        if (c9641u7 != null) {
                            c9641u7.m14005e(jM26603c2);
                        }
                        C9641U0 c9641u8 = c21353p0.f69342d;
                        if (c9641u8 != null) {
                            c9641u8.m14006f(C25664W.f88245b);
                        }
                        if (!C25664W.m31988d(jM26603c2)) {
                            c21353p0.m28127t(false);
                            c21353p0.m28124q(EnumC9600G0.None);
                        }
                    }
                }
                if (cancellationSignal != null) {
                    cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: l0.h0
                        @Override // android.os.CancellationSignal.OnCancelListener
                        public final void onCancel() {
                            C21353p0 c21353p1 = c21353p0;
                            if (c21353p1 != null) {
                                C9641U0 c9641u9 = c21353p1.f69342d;
                                if (c9641u9 != null) {
                                    c9641u9.m14005e(C25664W.f88245b);
                                }
                                C9641U0 c9641u10 = c21353p1.f69342d;
                                if (c9641u10 != null) {
                                    c9641u10.m14006f(C25664W.f88245b);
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
        boolean z13 = this.f64665k;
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
        C20114z0 c20114z0 = ((C20001C0) this.f64655a.f6861a).f64642m;
        synchronized (c20114z0.f65014c) {
            try {
                c20114z0.f65017f = z10;
                c20114z0.f65018g = z11;
                c20114z0.f65019h = z14;
                c20114z0.f65020i = z12;
                if (z15) {
                    c20114z0.f65016e = true;
                    if (c20114z0.f65021j != null) {
                        c20114z0.m26655a();
                    }
                }
                c20114z0.f65015d = z16;
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [ai.k, java.lang.Object] */
    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        boolean z10 = this.f64665k;
        if (!z10) {
            return z10;
        }
        ((BaseInputConnection) ((C20001C0) this.f64655a.f6861a).f64640k.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f64665k;
        if (z10) {
            m26546b(new C0947G(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f64665k;
        if (z10) {
            m26546b(new C0948H(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        boolean z10 = this.f64665k;
        if (!z10) {
            return z10;
        }
        m26546b(new C0949I(i10, i11));
        return true;
    }
}
