package E1;

import android.R;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CompletionInfo;
import android.view.inputmethod.CorrectionInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;
import com.apple.android.music.playback.BR;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Unit;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public final class F implements InputConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S f3055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f3056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public L f3058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f3061g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3062h = true;

    public F(L l, S s10, boolean z10) {
        this.f3055a = s10;
        this.f3056b = z10;
        this.f3058d = l;
    }

    public final void b(InterfaceC1051j interfaceC1051j) {
        this.f3057c++;
        try {
            this.f3061g.add(interfaceC1051j);
        } finally {
            c();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z10 = this.f3062h;
        if (!z10) {
            return z10;
        }
        this.f3057c++;
        return true;
    }

    public final boolean c() {
        int i10 = this.f3057c - 1;
        this.f3057c = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.f3061g;
            if (!arrayList.isEmpty()) {
                ((P) this.f3055a.f3096a).f3082e.invoke(p042bi.v.O0(arrayList));
                arrayList.clear();
            }
        }
        return this.f3057c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f3062h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f3061g.clear();
        this.f3057c = 0;
        this.f3062h = false;
        P p8 = (P) this.f3055a.f3096a;
        int size = p8.f3086i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (kotlin.jvm.internal.l.c(((WeakReference) p8.f3086i.get(i10)).get(), this)) {
                p8.f3086i.remove(i10);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f3062h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f3062h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f3062h;
        return z10 ? this.f3056b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f3062h;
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
        boolean z10 = this.f3062h;
        if (!z10) {
            return z10;
        }
        b(new C1049h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f3062h;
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
        boolean z10 = this.f3062h;
        if (!z10) {
            return z10;
        }
        b(new C1055n());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        L l = this.f3058d;
        return TextUtils.getCapsMode(l.f3071a.f86347b, p507z1.W.g(l.f3072b), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f3060f = z10;
        if (z10) {
            this.f3059e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return C1059s.g(this.f3058d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        if (p507z1.W.d(this.f3058d.f3072b)) {
            return null;
        }
        return M.h(this.f3058d).f86347b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        return M.i(this.f3058d, i10).f86347b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        return M.j(this.f3058d, i10).f86347b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        boolean z10 = this.f3062h;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    b(new I(0, this.f3058d.f3071a.f86347b.length()));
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
        boolean z10 = this.f3062h;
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
            ((P) this.f3055a.f3096a).f3083f.invoke(new C1057p(i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f3062h;
        if (z10) {
            return true;
        }
        return z10;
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
        boolean z13 = this.f3062h;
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
        C1047f c1047f = ((P) this.f3055a.f3096a).l;
        synchronized (c1047f.f3113c) {
            try {
                c1047f.f3116f = z10;
                c1047f.f3117g = z11;
                c1047f.f3118h = z14;
                c1047f.f3119i = z12;
                if (z15) {
                    c1047f.f3115e = true;
                    if (c1047f.f3120j != null) {
                        c1047f.a();
                    }
                }
                c1047f.f3114d = z16;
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
        boolean z10 = this.f3062h;
        if (!z10) {
            return z10;
        }
        ((BaseInputConnection) ((P) this.f3055a.f3096a).f3087j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f3062h;
        if (z10) {
            b(new G(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f3062h;
        if (z10) {
            b(new H(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        boolean z10 = this.f3062h;
        if (!z10) {
            return z10;
        }
        b(new I(i10, i11));
        return true;
    }
}
