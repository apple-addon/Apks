package p089E1;

import ai.InterfaceC8527d;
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
import bi.C10083v;
import com.apple.android.music.playback.C13449BR;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p985z1.C25664W;

/* JADX INFO: renamed from: E1.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public final class InputConnectionC0946F implements InputConnection {

    /* JADX INFO: renamed from: a */
    public final C0958S f3058a;

    /* JADX INFO: renamed from: b */
    public final boolean f3059b;

    /* JADX INFO: renamed from: c */
    public int f3060c;

    /* JADX INFO: renamed from: d */
    public C0952L f3061d;

    /* JADX INFO: renamed from: e */
    public int f3062e;

    /* JADX INFO: renamed from: f */
    public boolean f3063f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f3064g = new ArrayList();

    /* JADX INFO: renamed from: h */
    public boolean f3065h = true;

    public InputConnectionC0946F(C0952L c0952l, C0958S c0958s, boolean z10) {
        this.f3058a = c0958s;
        this.f3059b = z10;
        this.f3061d = c0952l;
    }

    /* JADX INFO: renamed from: b */
    public final void m1656b(InterfaceC0975j interfaceC0975j) {
        this.f3060c++;
        try {
            this.f3064g.add(interfaceC0975j);
        } finally {
            m1657c();
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean beginBatchEdit() {
        boolean z10 = this.f3065h;
        if (!z10) {
            return z10;
        }
        this.f3060c++;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m1657c() {
        int i10 = this.f3060c - 1;
        this.f3060c = i10;
        if (i10 == 0) {
            ArrayList arrayList = this.f3064g;
            if (!arrayList.isEmpty()) {
                ((C0956P) this.f3058a.f3100a).f3085e.invoke(C10083v.m14428O0(arrayList));
                arrayList.clear();
            }
        }
        return this.f3060c > 0;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean clearMetaKeyStates(int i10) {
        boolean z10 = this.f3065h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final void closeConnection() {
        this.f3064g.clear();
        this.f3060c = 0;
        this.f3065h = false;
        C0956P c0956p = (C0956P) this.f3058a.f3100a;
        int size = c0956p.f3089i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (C19981l.m26521c(((WeakReference) c0956p.f3089i.get(i10)).get(), this)) {
                c0956p.f3089i.remove(i10);
                return;
            }
        }
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCompletion(CompletionInfo completionInfo) {
        boolean z10 = this.f3065h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i10, Bundle bundle) {
        boolean z10 = this.f3065h;
        if (z10) {
            return false;
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitCorrection(CorrectionInfo correctionInfo) {
        boolean z10 = this.f3065h;
        return z10 ? this.f3059b : z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean commitText(CharSequence charSequence, int i10) {
        boolean z10 = this.f3065h;
        if (z10) {
            m1656b(new C0967b(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public final void m1658d(int i10) {
        sendKeyEvent(new KeyEvent(0, i10));
        sendKeyEvent(new KeyEvent(1, i10));
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i10, int i11) {
        boolean z10 = this.f3065h;
        if (!z10) {
            return z10;
        }
        m1656b(new C0973h(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i10, int i11) {
        boolean z10 = this.f3065h;
        if (!z10) {
            return z10;
        }
        m1656b(new C0974i(i10, i11));
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean endBatchEdit() {
        return m1657c();
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean finishComposingText() {
        boolean z10 = this.f3065h;
        if (!z10) {
            return z10;
        }
        m1656b(new C0979n());
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final int getCursorCapsMode(int i10) {
        C0952L c0952l = this.f3061d;
        return TextUtils.getCapsMode(c0952l.f3074a.f88265b, C25664W.m31991g(c0952l.f3075b), i10);
    }

    @Override // android.view.inputmethod.InputConnection
    public final ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i10) {
        boolean z10 = (i10 & 1) != 0;
        this.f3063f = z10;
        if (z10) {
            this.f3062e = extractedTextRequest != null ? extractedTextRequest.token : 0;
        }
        return C0984s.m1705g(this.f3061d);
    }

    @Override // android.view.inputmethod.InputConnection
    public final Handler getHandler() {
        return null;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getSelectedText(int i10) {
        if (C25664W.m31988d(this.f3061d.f3075b)) {
            return null;
        }
        return C0953M.m1667h(this.f3061d).f88265b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextAfterCursor(int i10, int i11) {
        return C0953M.m1668i(this.f3061d, i10).f88265b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final CharSequence getTextBeforeCursor(int i10, int i11) {
        return C0953M.m1669j(this.f3061d, i10).f88265b;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performContextMenuAction(int i10) {
        boolean z10 = this.f3065h;
        if (z10) {
            z10 = false;
            switch (i10) {
                case R.id.selectAll:
                    m1656b(new C0949I(0, this.f3061d.f3074a.f88265b.length()));
                    break;
                case R.id.cut:
                    m1658d(C13449BR.loading);
                    return false;
                case R.id.copy:
                    m1658d(C13449BR.lyrics);
                    return false;
                case R.id.paste:
                    m1658d(C13449BR.lyricsButtonOnClickListener);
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
        boolean z10 = this.f3065h;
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
            ((C0956P) this.f3058a.f3100a).f3086f.invoke(new C0981p(i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean performPrivateCommand(String str, Bundle bundle) {
        boolean z10 = this.f3065h;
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
        boolean z13 = this.f3065h;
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
        C0971f c0971f = ((C0956P) this.f3058a.f3100a).f3092l;
        synchronized (c0971f.f3117c) {
            try {
                c0971f.f3120f = z10;
                c0971f.f3121g = z11;
                c0971f.f3122h = z14;
                c0971f.f3123i = z12;
                if (z15) {
                    c0971f.f3119e = true;
                    if (c0971f.f3124j != null) {
                        c0971f.m1685a();
                    }
                }
                c0971f.f3118d = z16;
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
        boolean z10 = this.f3065h;
        if (!z10) {
            return z10;
        }
        ((BaseInputConnection) ((C0956P) this.f3058a.f3100a).f3090j.getValue()).sendKeyEvent(keyEvent);
        return true;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingRegion(int i10, int i11) {
        boolean z10 = this.f3065h;
        if (z10) {
            m1656b(new C0947G(i10, i11));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setComposingText(CharSequence charSequence, int i10) {
        boolean z10 = this.f3065h;
        if (z10) {
            m1656b(new C0948H(String.valueOf(charSequence), i10));
        }
        return z10;
    }

    @Override // android.view.inputmethod.InputConnection
    public final boolean setSelection(int i10, int i11) {
        boolean z10 = this.f3065h;
        if (!z10) {
            return z10;
        }
        m1656b(new C0949I(i10, i11));
        return true;
    }
}
