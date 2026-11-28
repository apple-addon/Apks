package p740l0;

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
import com.apple.android.music.library3.librarypin.C13019q;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.audio.WavUtil;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntConsumer;
import kotlin.Unit;
import kotlin.jvm.internal.C19962D;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p032Ba.C0319i;
import p067D1.AbstractC0751f;
import p067D1.C0747b;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p067D1.C0763r;
import p112F3.C1255m;
import p131G1.C1483c;
import p149Gj.C1708A;
import p149Gj.C1723n;
import p170I.C2103d1;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p238L4.C3472n;
import p292Nj.C4059J0;
import p292Nj.C4101g;
import p292Nj.C4130u0;
import p292Nj.EnumC4056I;
import p356R.C4907d;
import p398T0.InterfaceC6251o;
import p424U5.C6632P;
import p438V0.C6989e0;
import p477X.C7519G;
import p558b0.C9664b1;
import p648g0.C18617w;
import p723k0.C19631a;
import p723k0.C19632b;
import p723k0.C19635e;
import p769n0.EnumC20716c;
import p786o1.C21004i;
import p803oi.InterfaceC21233l;
import p808p1.C21471o0;
import p808p1.InterfaceC21475p1;
import p902ui.C23539j;
import p985z1.C25654L;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25672c;
import p986z2.C25697b;

/* JADX INFO: renamed from: l0.K0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class InputConnectionC20017K0 implements InputConnection {

    /* JADX INFO: renamed from: a */
    public final C20071i.c f64674a;

    /* JADX INFO: renamed from: b */
    public final C0212c<InterfaceC21233l<Object, Unit>> f64675b = new C0212c<>(0, new InterfaceC21233l[16]);

    /* JADX INFO: renamed from: c */
    public final C25697b f64676c;

    public InputConnectionC20017K0(C20071i.c cVar, EditorInfo editorInfo) {
        this.f64674a = cVar;
        C20015J0 c20015j0 = new C20015J0(this, false);
        C20013I0 c20013i0 = new C20013I0(this);
        if (editorInfo == null) {
            throw new NullPointerException("editorInfo must be non-null");
        }
        this.f64676c = new C25697b(c20015j0, c20013i0);
    }

    /* JADX INFO: renamed from: b */
    public final void m26554b(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        this.f64674a.f64884a.m26541a();
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        return false;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f64675b.m408o();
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
        return this.f64676c.commitContent(inputContentInfo, i10, bundle);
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
        this.f64674a.m26590a(new C6632P(i10, 1, charSequence.toString()));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(final int i10, final int i11) {
        final C20071i.c cVar = this.f64674a;
        cVar.m26590a(new InterfaceC21233l() { // from class: l0.p0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C19631a c19631a = (C19631a) obj;
                int i12 = i10;
                int i13 = i11;
                if (i12 < 0 || i13 < 0) {
                    C4907d.m7139a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i12 + " and " + i13 + " respectively.");
                }
                long j10 = c19631a.f63334d;
                C20071i.c cVar2 = cVar;
                long jM26592c = cVar2.m26592c(j10);
                int i14 = C25664W.f88246c;
                int i15 = (int) (4294967295L & jM26592c);
                int length = i15 + i13;
                int i16 = (i13 ^ length) & (i15 ^ length);
                C20005E0 c20005e0 = c19631a.f63332b;
                if (i16 < 0) {
                    length = c20005e0.length();
                }
                long jM26591b = cVar2.m26591b(C4130u0.m6260d(i15, Math.min(length, c20005e0.length())));
                C20098r0.m26641a(c19631a, C25664W.m31991g(jM26591b), C25664W.m31990f(jM26591b));
                int i17 = (int) (jM26592c >> 32);
                int i18 = i17 - i12;
                if (((i12 ^ i17) & (i17 ^ i18)) < 0) {
                    i18 = 0;
                }
                long jM26591b2 = cVar2.m26591b(C4130u0.m6260d(Math.max(0, i18), i17));
                C20098r0.m26641a(c19631a, C25664W.m31991g(jM26591b2), C25664W.m31990f(jM26591b2));
                return Unit.f64582a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(final int i10, final int i11) {
        this.f64674a.m26590a(new InterfaceC21233l() { // from class: l0.m0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C19631a c19631a = (C19631a) obj;
                int i12 = i10;
                int i13 = i11;
                if (i12 < 0 || i13 < 0) {
                    C4907d.m7139a("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i12 + " and " + i13 + " respectively.");
                }
                int i14 = 0;
                for (int i15 = 0; i15 < i12; i15++) {
                    int i16 = i14 + 1;
                    long j10 = c19631a.f63334d;
                    int i17 = C25664W.f88246c;
                    int i18 = (int) (j10 >> 32);
                    if (i18 <= i16) {
                        i14 = i18;
                        break;
                    }
                    C20005E0 c20005e0 = c19631a.f63332b;
                    i14 = (Character.isHighSurrogate(c20005e0.charAt((i18 - i16) + (-1))) && Character.isLowSurrogate(c20005e0.charAt(((int) (c19631a.f63334d >> 32)) - i16))) ? i14 + 2 : i16;
                }
                int length = 0;
                for (int i19 = 0; i19 < i13; i19++) {
                    int i20 = length + 1;
                    long j11 = c19631a.f63334d;
                    int i21 = C25664W.f88246c;
                    int i22 = ((int) (j11 & 4294967295L)) + i20;
                    C20005E0 c20005e1 = c19631a.f63332b;
                    if (i22 >= c20005e1.length()) {
                        length = c20005e1.length() - ((int) (c19631a.f63334d & 4294967295L));
                        break;
                    }
                    length = (Character.isHighSurrogate(c20005e1.charAt((((int) (c19631a.f63334d & 4294967295L)) + i20) + (-1))) && Character.isLowSurrogate(c20005e1.charAt(((int) (4294967295L & c19631a.f63334d)) + i20))) ? length + 2 : i20;
                }
                long j12 = c19631a.f63334d;
                int i23 = C25664W.f88246c;
                int i24 = (int) (j12 & 4294967295L);
                C20098r0.m26641a(c19631a, i24, length + i24);
                int i25 = (int) (c19631a.f63334d >> 32);
                C20098r0.m26641a(c19631a, i25 - i14, i25);
                return Unit.f64582a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return this.f64674a.f64884a.m26542b();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        this.f64674a.m26590a(new C2103d1(7));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        C20085m1 c20085m1 = this.f64674a.f64885b;
        return TextUtils.getCapsMode(c20085m1.m26627d(), C25664W.m31991g(c20085m1.m26627d().f63341d), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        Objects.toString(extractedTextRequest);
        C19632b c19632bM26627d = this.f64674a.f64885b.m26627d();
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = c19632bM26627d;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = c19632bM26627d.f63340c.length();
        extractedText.partialStartOffset = -1;
        long j10 = c19632bM26627d.f63341d;
        extractedText.selectionStart = C25664W.m31991g(j10);
        extractedText.selectionEnd = C25664W.m31990f(j10);
        extractedText.flags = !C1708A.m2850G(c19632bM26627d, '\n') ? 1 : 0;
        return extractedText;
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        C20085m1 c20085m1 = this.f64674a.f64885b;
        if (C25664W.m31988d(c20085m1.m26627d().f63341d)) {
            return null;
        }
        C19632b c19632bM26627d = c20085m1.m26627d();
        return c19632bM26627d.f63340c.subSequence(C25664W.m31991g(c19632bM26627d.f63341d), C25664W.m31990f(c19632bM26627d.f63341d)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        C19632b c19632bM26627d = this.f64674a.f64885b.m26627d();
        int iM31990f = C25664W.m31990f(c19632bM26627d.f63341d);
        int iM31990f2 = C25664W.m31990f(c19632bM26627d.f63341d);
        int length = iM31990f2 + i10;
        int i12 = (i10 ^ length) & (iM31990f2 ^ length);
        CharSequence charSequence = c19632bM26627d.f63340c;
        if (i12 < 0) {
            length = charSequence.length();
        }
        return charSequence.subSequence(iM31990f, Math.min(length, charSequence.length())).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        C19632b c19632bM26627d = this.f64674a.f64885b.m26627d();
        int iM31991g = C25664W.m31991g(c19632bM26627d.f63341d);
        int i12 = iM31991g - i10;
        if (((i10 ^ iM31991g) & (iM31991g ^ i12)) < 0) {
            i12 = 0;
        }
        return c19632bM26627d.f63340c.subSequence(Math.max(0, i12), C25664W.m31991g(c19632bM26627d.f63341d)).toString();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        switch (i10) {
            case R.id.selectAll:
                C20071i.c cVar = this.f64674a;
                cVar.m26590a(new C20087n0(0, cVar.f64885b.m26627d().f63340c.length(), cVar));
                break;
            case R.id.cut:
                m26554b(C13449BR.loading);
                break;
            case R.id.copy:
                m26554b(C13449BR.lyrics);
                break;
            case R.id.paste:
                m26554b(C13449BR.lyricsButtonOnClickListener);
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
        C20052b1.e.a.C26239a c26239a = this.f64674a.f64887d;
        if (c26239a != null) {
            C20052b1 c20052b1 = (C20052b1) c26239a.f64591a;
            c20052b1.getClass();
            if (c10 == 6) {
                ((InterfaceC6251o) C21004i.m27763a(c20052b1, C21471o0.f69652i)).mo8555d(1);
            } else if (c10 == 5) {
                ((InterfaceC6251o) C21004i.m27763a(c20052b1, C21471o0.f69652i)).mo8555d(2);
            } else if (c10 == 7) {
                c20052b1.m26579x2().mo28178b();
            }
            Unit unit = Unit.f64582a;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:96:0x0276  */
    @Override // android.view.inputmethod.InputConnection
    public final void performHandwritingGesture(HandwritingGesture handwritingGesture, Executor executor, final IntConsumer intConsumer) {
        final int iM26597a;
        int i10;
        C25659Q c25659qM26617c;
        int i11;
        Objects.toString(handwritingGesture);
        Objects.toString(executor);
        Objects.toString(intConsumer);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 34) {
            return;
        }
        C20071i.c cVar = this.f64674a;
        if (i12 >= 34) {
            boolean zM26559a = C20026P.m26559a(handwritingGesture);
            C20085m1 c20085m1 = cVar.f64885b;
            C20082l1 c20082l1 = cVar.f64890g;
            C0319i c0319i = cVar.f64891h;
            iM26597a = 1;
            if (zM26559a) {
                SelectGesture selectGestureM26563a = C20028Q.m26563a(handwritingGesture);
                long jM26611k = C20081l0.m26611k(c20082l1, C13019q.m16771s(selectGestureM26563a.getSelectionArea()), selectGestureM26563a.getGranularity() == 1 ? 1 : 0);
                if (C25664W.m31988d(jM26611k)) {
                    iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(selectGestureM26563a));
                } else {
                    c20085m1.m26631j(jM26611k);
                    if (c0319i != null) {
                        c0319i.invoke();
                    }
                }
            } else if (C20031S.m26564a(handwritingGesture)) {
                DeleteGesture deleteGestureM26566a = C20035U.m26566a(handwritingGesture);
                i11 = deleteGestureM26566a.getGranularity() == 1 ? 1 : 0;
                long jM26611k2 = C20081l0.m26611k(c20082l1, C13019q.m16771s(deleteGestureM26566a.getDeletionArea()), i11);
                if (C25664W.m31988d(jM26611k2)) {
                    iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(deleteGestureM26566a));
                } else {
                    if (i11 == 1) {
                        jM26611k2 = C20081l0.m26601a(jM26611k2, c20085m1.m26627d());
                    }
                    C20085m1.m26623i(c20085m1, "", jM26611k2, false, 12);
                }
            } else if (C20037V.m26567a(handwritingGesture)) {
                SelectRangeGesture selectRangeGestureM26568a = C20039W.m26568a(handwritingGesture);
                long jM26604d = C20081l0.m26604d(c20082l1, C13019q.m16771s(selectRangeGestureM26568a.getSelectionStartArea()), C13019q.m16771s(selectRangeGestureM26568a.getSelectionEndArea()), selectRangeGestureM26568a.getGranularity() == 1 ? 1 : 0);
                if (C25664W.m31988d(jM26604d)) {
                    iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(selectRangeGestureM26568a));
                } else {
                    c20085m1.m26631j(jM26604d);
                    if (c0319i != null) {
                        c0319i.invoke();
                    }
                }
            } else if (C3472n.m5400b(handwritingGesture)) {
                DeleteRangeGesture deleteRangeGestureM26570b = C20041X.m26570b(handwritingGesture);
                i11 = deleteRangeGestureM26570b.getGranularity() == 1 ? 1 : 0;
                long jM26604d2 = C20081l0.m26604d(c20082l1, C13019q.m16771s(deleteRangeGestureM26570b.getDeletionStartArea()), C13019q.m16771s(deleteRangeGestureM26570b.getDeletionEndArea()), i11);
                if (C25664W.m31988d(jM26604d2)) {
                    iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(deleteRangeGestureM26570b));
                } else {
                    if (i11 == 1) {
                        jM26604d2 = C20081l0.m26601a(jM26604d2, c20085m1.m26627d());
                    }
                    C20085m1.m26623i(c20085m1, "", jM26604d2, false, 12);
                }
            } else {
                boolean zM26583b = C20054c0.m26583b(handwritingGesture);
                InterfaceC21475p1 interfaceC21475p1 = cVar.f64892i;
                if (zM26583b) {
                    JoinOrSplitGesture joinOrSplitGestureM26587a = C20060e0.m26587a(handwritingGesture);
                    if (c20085m1.f64948a.m26202b() != c20085m1.f64948a.m26202b()) {
                        iM26597a = 3;
                    } else {
                        long jM26607g = C20081l0.m26607g(joinOrSplitGestureM26587a.getJoinOrSplitPoint());
                        C25659Q c25659qM26617c2 = c20082l1.m26617c();
                        int iM26609i = c25659qM26617c2 != null ? C20081l0.m26609i(c25659qM26617c2.f88232b, jM26607g, c20082l1.m26619e(), interfaceC21475p1) : -1;
                        if (iM26609i == -1 || ((c25659qM26617c = c20082l1.m26617c()) != null && C20081l0.m26605e(c25659qM26617c, iM26609i))) {
                            iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(joinOrSplitGestureM26587a));
                        } else {
                            long jM26606f = C20081l0.m26606f(iM26609i, c20085m1.m26627d());
                            if (C25664W.m31988d(jM26606f)) {
                                C20085m1.m26623i(c20085m1, " ", jM26606f, false, 12);
                            } else {
                                C20085m1.m26623i(c20085m1, "", jM26606f, false, 12);
                            }
                        }
                    }
                } else if (C20043Y.m26571a(handwritingGesture)) {
                    InsertGesture insertGestureM26572a = C20045Z.m26572a(handwritingGesture);
                    long jM26607g2 = C20081l0.m26607g(insertGestureM26572a.getInsertionPoint());
                    C25659Q c25659qM26617c3 = c20082l1.m26617c();
                    int iM26609i2 = c25659qM26617c3 != null ? C20081l0.m26609i(c25659qM26617c3.f88232b, jM26607g2, c20082l1.m26619e(), interfaceC21475p1) : -1;
                    if (iM26609i2 == -1) {
                        iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(insertGestureM26572a));
                    } else {
                        C20085m1.m26623i(c20085m1, insertGestureM26572a.getTextToInsert(), C4130u0.m6260d(iM26609i2, iM26609i2), false, 12);
                    }
                } else if (C20048a0.m26574b(handwritingGesture)) {
                    RemoveSpaceGesture removeSpaceGestureM26575a = C20051b0.m26575a(handwritingGesture);
                    long jM26602b = C20081l0.m26602b(c20082l1.m26617c(), C20081l0.m26607g(removeSpaceGestureM26575a.getStartPoint()), C20081l0.m26607g(removeSpaceGestureM26575a.getEndPoint()), c20082l1.m26619e(), interfaceC21475p1);
                    if (C25664W.m31988d(jM26602b)) {
                        iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(removeSpaceGestureM26575a));
                    } else {
                        C19962D c19962d = new C19962D();
                        c19962d.f64585a = -1;
                        C19962D c19962d2 = new C19962D();
                        c19962d2.f64585a = -1;
                        String strM2940g = new C1723n("\\s+").m2940g(C4130u0.m6271o(jM26602b, c20085m1.m26627d()), new C7519G(c19962d, 2, c19962d2));
                        int i13 = c19962d.f64585a;
                        if (i13 == -1 || (i10 = c19962d2.f64585a) == -1) {
                            iM26597a = C20075j0.m26597a(c20085m1, C18617w.m24743b(removeSpaceGestureM26575a));
                        } else {
                            int i14 = (int) (jM26602b >> 32);
                            long jM6260d = C4130u0.m6260d(i13 + i14, i14 + i10);
                            String strSubstring = strM2940g.substring(c19962d.f64585a, strM2940g.length() - (C25664W.m31989e(jM26602b) - c19962d2.f64585a));
                            C19981l.m26524f(strSubstring, "substring(...)");
                            C20085m1.m26623i(c20085m1, strSubstring, jM6260d, false, 12);
                        }
                    }
                } else {
                    iM26597a = 2;
                }
            }
        } else {
            iM26597a = 2;
        }
        if (intConsumer == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new Runnable() { // from class: l0.l
                @Override // java.lang.Runnable
                public final void run() {
                    intConsumer.accept(iM26597a);
                }
            });
        } else {
            intConsumer.accept(iM26597a);
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        Objects.toString(bundle);
        return this.f64676c.performPrivateCommand(str, bundle);
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean previewHandwritingGesture(PreviewableHandwritingGesture previewableHandwritingGesture, CancellationSignal cancellationSignal) {
        Objects.toString(previewableHandwritingGesture);
        Objects.toString(cancellationSignal);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 34) {
            return false;
        }
        C20071i.c cVar = this.f64674a;
        if (i10 >= 34) {
            boolean zM26559a = C20026P.m26559a(previewableHandwritingGesture);
            final C20085m1 c20085m1 = cVar.f64885b;
            C20082l1 c20082l1 = cVar.f64890g;
            if (zM26559a) {
                SelectGesture selectGestureM26563a = C20028Q.m26563a(previewableHandwritingGesture);
                C20075j0.m26599c(c20085m1, C20081l0.m26611k(c20082l1, C13019q.m16771s(selectGestureM26563a.getSelectionArea()), selectGestureM26563a.getGranularity() != 1 ? 0 : 1), 0);
            } else if (C20031S.m26564a(previewableHandwritingGesture)) {
                DeleteGesture deleteGestureM26566a = C20035U.m26566a(previewableHandwritingGesture);
                C20075j0.m26599c(c20085m1, C20081l0.m26611k(c20082l1, C13019q.m16771s(deleteGestureM26566a.getDeletionArea()), deleteGestureM26566a.getGranularity() == 1 ? 1 : 0), 1);
            } else if (C20037V.m26567a(previewableHandwritingGesture)) {
                SelectRangeGesture selectRangeGestureM26568a = C20039W.m26568a(previewableHandwritingGesture);
                C20075j0.m26599c(c20085m1, C20081l0.m26604d(c20082l1, C13019q.m16771s(selectRangeGestureM26568a.getSelectionStartArea()), C13019q.m16771s(selectRangeGestureM26568a.getSelectionEndArea()), selectRangeGestureM26568a.getGranularity() != 1 ? 0 : 1), 0);
            } else if (C3472n.m5400b(previewableHandwritingGesture)) {
                DeleteRangeGesture deleteRangeGestureM26570b = C20041X.m26570b(previewableHandwritingGesture);
                C20075j0.m26599c(c20085m1, C20081l0.m26604d(c20082l1, C13019q.m16771s(deleteRangeGestureM26570b.getDeletionStartArea()), C13019q.m16771s(deleteRangeGestureM26570b.getDeletionEndArea()), deleteRangeGestureM26570b.getGranularity() == 1 ? 1 : 0), 1);
            }
            if (cancellationSignal != null) {
                cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: l0.i0
                    @Override // android.os.CancellationSignal.OnCancelListener
                    public final void onCancel() {
                        C20085m1 c20085m2 = c20085m1;
                        C19635e c19635e = c20085m2.f64948a;
                        C9664b1 c9664b1 = c20085m2.f64949b;
                        EnumC20716c enumC20716c = EnumC20716c.MergeIfPossible;
                        c19635e.f63351b.m26195a().m26636b();
                        C19631a c19631a = c19635e.f63351b;
                        c19631a.f63337g = null;
                        c20085m2.m26633l(c19631a);
                        C19635e.m26201a(c19635e, c9664b1, true, enumC20716c);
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
        CursorAnchorInfo cursorAnchorInfoM26536a;
        C19998B c19998b = this.f64674a.f64889f;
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
        c19998b.f64616f = z10;
        c19998b.f64617g = z11;
        c19998b.f64618h = z13;
        c19998b.f64619i = z12;
        if (z14 && (cursorAnchorInfoM26536a = c19998b.m26536a()) != null) {
            c19998b.f64613c.m26640c(cursorAnchorInfoM26536a);
        }
        if (z15) {
            C4059J0 c4059j0 = c19998b.f64615e;
            if (c4059j0 == null || !c4059j0.isActive()) {
                c19998b.f64615e = C4101g.m6221c(c19998b.f64614d, null, EnumC4056I.UNDISPATCHED, new C19996A(c19998b, null), 1);
            }
        } else {
            C4059J0 c4059j1 = c19998b.f64615e;
            if (c4059j1 != null) {
                c4059j1.mo6132a(null);
            }
            c19998b.f64615e = null;
        }
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean sendKeyEvent(KeyEvent keyEvent) {
        Objects.toString(keyEvent);
        C20092p c20092p = this.f64674a.f64886c;
        c20092p.m26638a().dispatchKeyEventFromInputMethod(c20092p.f64974a, keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(final int i10, final int i11) {
        this.f64674a.m26590a(new InterfaceC21233l() { // from class: l0.q0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj) {
                C19631a c19631a = (C19631a) obj;
                if (c19631a.f63335e != null) {
                    c19631a.m26199e(null);
                }
                C20005E0 c20005e0 = c19631a.f63332b;
                int iM29860h = C23539j.m29860h(i10, 0, c20005e0.length());
                int iM29860h2 = C23539j.m29860h(i11, 0, c20005e0.length());
                if (iM29860h != iM29860h2) {
                    if (iM29860h < iM29860h2) {
                        c19631a.m26198d(null, iM29860h, iM29860h2);
                    } else {
                        c19631a.m26198d(null, iM29860h2, iM29860h);
                    }
                }
                return Unit.f64582a;
            }
        });
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:61:0x01b5  */
    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, final int i10) {
        C25654L c25654l;
        C25654L c25654l2;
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
                    c25654l = new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, C1255m.m2189c(((BackgroundColorSpan) obj).getBackgroundColor()), (C3077i) null, (C6989e0) null, 63487);
                } else if (obj instanceof ForegroundColorSpan) {
                    c25654l = new C25654L(C1255m.m2189c(((ForegroundColorSpan) obj).getForegroundColor()), 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, WavUtil.TYPE_WAVE_FORMAT_EXTENSIBLE);
                } else if (obj instanceof StrikethroughSpan) {
                    c25654l = new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, C3077i.f9989d, (C6989e0) null, 61439);
                } else if (obj instanceof StyleSpan) {
                    int style = ((StyleSpan) obj).getStyle();
                    if (style == 1) {
                        c25654l = new C25654L(0L, 0L, C0761p.f2518f, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65531);
                    } else if (style == 2) {
                        c25654l2 = new C25654L(0L, 0L, (C0761p) null, new C0759n(1), (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65527);
                        c25654l = c25654l2;
                    } else if (style != 3) {
                        c25654l = null;
                    } else {
                        c25654l = new C25654L(0L, 0L, C0761p.f2518f, new C0759n(1), (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65523);
                    }
                } else if (obj instanceof TypefaceSpan) {
                    TypefaceSpan typefaceSpan = (TypefaceSpan) obj;
                    String family = typefaceSpan.getFamily();
                    C0763r c0763r = AbstractC0751f.f2499e;
                    boolean zM26521c = C19981l.m26521c(family, c0763r.f2522f);
                    AbstractC0751f abstractC0751fM1359b = c0763r;
                    if (!zM26521c) {
                        C0763r c0763r2 = AbstractC0751f.f2498d;
                        boolean zM26521c2 = C19981l.m26521c(family, c0763r2.f2522f);
                        abstractC0751fM1359b = c0763r2;
                        if (!zM26521c2) {
                            C0763r c0763r3 = AbstractC0751f.f2496b;
                            boolean zM26521c3 = C19981l.m26521c(family, c0763r3.f2522f);
                            abstractC0751fM1359b = c0763r3;
                            if (!zM26521c3) {
                                C0763r c0763r4 = AbstractC0751f.f2497c;
                                boolean zM26521c4 = C19981l.m26521c(family, c0763r4.f2522f);
                                abstractC0751fM1359b = c0763r4;
                                if (!zM26521c4) {
                                    String family2 = typefaceSpan.getFamily();
                                    if (family2 == null || family2.length() == 0) {
                                        abstractC0751fM1359b = null;
                                    } else {
                                        Typeface typefaceCreate = Typeface.create(family2, 0);
                                        Typeface typeface = Typeface.DEFAULT;
                                        if (C19981l.m26521c(typefaceCreate, typeface) || C19981l.m26521c(typefaceCreate, Typeface.create(typeface, 0))) {
                                            typefaceCreate = null;
                                        }
                                        if (typefaceCreate != null) {
                                            abstractC0751fM1359b = C0747b.m1359b(typefaceCreate);
                                        } else {
                                            abstractC0751fM1359b = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    c25654l2 = new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, abstractC0751fM1359b, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65503);
                    c25654l = c25654l2;
                } else if (obj instanceof UnderlineSpan) {
                    c25654l = new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, (AbstractC0751f) null, (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, C3077i.f9988c, (C6989e0) null, 61439);
                } else {
                    c25654l = null;
                }
                if (c25654l != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(new C25672c.d(spanned.getSpanStart(obj), spanned.getSpanEnd(obj), c25654l));
                }
            }
            arrayList = arrayList2;
        }
        this.f64674a.m26590a(new InterfaceC21233l() { // from class: l0.o0
            @Override // p803oi.InterfaceC21233l
            public final Object invoke(Object obj2) {
                C19631a c19631a = (C19631a) obj2;
                C25664W c25664w = c19631a.f63335e;
                String str = string;
                ArrayList arrayList3 = arrayList;
                if (c25664w != null) {
                    long j10 = c25664w.f88247a;
                    int i11 = (int) (j10 >> 32);
                    C20098r0.m26642b(c19631a, i11, (int) (4294967295L & j10), str);
                    if (str.length() > 0) {
                        c19631a.m26198d(arrayList3, i11, str.length() + i11);
                    }
                } else {
                    long j11 = c19631a.f63334d;
                    int i12 = C25664W.f88246c;
                    int i13 = (int) (j11 >> 32);
                    C20098r0.m26642b(c19631a, i13, (int) (4294967295L & j11), str);
                    if (str.length() > 0) {
                        c19631a.m26198d(arrayList3, i13, str.length() + i13);
                    }
                }
                long j12 = c19631a.f63334d;
                int i14 = C25664W.f88246c;
                int i15 = (int) (j12 >> 32);
                int i16 = i10;
                int iM29860h = C23539j.m29860h(i16 > 0 ? (i15 + i16) - 1 : (i15 + i16) - str.length(), 0, c19631a.f63332b.length());
                c19631a.m26200f(C4130u0.m6260d(iM29860h, iM29860h));
                return Unit.f64582a;
            }
        });
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        C20071i.c cVar = this.f64674a;
        cVar.m26590a(new C20087n0(i10, i11, cVar));
        cVar.f64893j.invoke(Boolean.FALSE);
        return true;
    }
}
